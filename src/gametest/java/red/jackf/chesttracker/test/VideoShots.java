package red.jackf.chesttracker.test;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.fabricmc.fabric.api.client.gametest.v1.screenshot.TestScreenshotOptions;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.ChatVisiblity;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import red.jackf.chesttracker.api.memory.CommonKeys;
import red.jackf.chesttracker.impl.gui.screen.ChestTrackerScreen;
import red.jackf.chesttracker.impl.gui.widget.ItemListWidget;
import red.jackf.chesttracker.impl.memory.MemoryBankAccessImpl;
import red.jackf.chesttracker.impl.scan.ScanReceiver;
import red.jackf.chesttracker.impl.waypoint.Waypoints;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Frames for the YouTube video, taken when the CTM_VIDEO environment variable names an output folder.
 * One frame per tick (20 per second); scenes.txt lists the first frame of every scene for the editing script.
 * Not a test: it only stages scenes.
 */
final class VideoShots {
    private static final int WIDTH = 1920;
    private static final int HEIGHT = 1080;

    private final ClientGameTestContext context;
    private final Path frames;
    private final StringBuilder scenes = new StringBuilder();
    private int frame = 0;

    private VideoShots(ClientGameTestContext context, Path output) {
        this.context = context;
        this.frames = output.resolve("frames");
    }

    static void run(ClientGameTestContext context, Path output) {
        new VideoShots(context, output).record(output);
    }

    private void record(Path output) {
        context.runOnClient(mc -> {
            mc.options.getSoundSourceOptionInstance(SoundSource.MASTER).set(0.0);
            mc.options.chatVisibility().set(ChatVisiblity.HIDDEN);
        });
        context.getInput().resizeWindow(WIDTH, HEIGHT);
        context.waitTicks(5);
        context.runOnClient(mc -> {
            mc.options.guiScale().set(4);
            mc.resizeGui();
        });
        context.waitTicks(5);

        try (TestSingleplayerContext world = context.worldBuilder().create()) {
            world.getConnection().waitForChunksRender();
            TestServerContext server = world.getServer();
            server.runCommand("time set noon");
            server.runCommand("weather clear");
            server.runCommand("gamerule doDaylightCycle false");

            int g = server.computeOnServer(s -> s.overworld().getHeight(Heightmap.Types.MOTION_BLOCKING, 0, 4));
            BlockPos ores = new BlockPos(6, g, 4);
            BlockPos buried = new BlockPos(20, g, 4);
            BlockPos mostStone = new BlockPos(-10, g, 4);
            server.runOnServer(s -> {
                ServerLevel level = s.overworld();
                GalleryShots.place(level, new BlockPos(0, g, 4), Blocks.CHEST.defaultBlockState(), "Blocks", Items.COBBLESTONE, 64);
                GalleryShots.place(level, new BlockPos(2, g, 4), Blocks.CHEST.defaultBlockState(), "Blocks", Items.COBBLESTONE, 48);
                GalleryShots.place(level, new BlockPos(4, g, 4), Blocks.BARREL.defaultBlockState(), "Food", Items.BREAD, 32);
                GalleryShots.place(level, ores, Blocks.CHEST.defaultBlockState(), "Ores", Items.DIAMOND, 12);
                GalleryShots.place(level, new BlockPos(8, g, 4), Blocks.CHEST.defaultBlockState(), "Ores", Items.GOLD_INGOT, 40);
                GalleryShots.place(level, buried, Blocks.CHEST.defaultBlockState(), "Ores", Items.EMERALD, 9);
                GalleryShots.place(level, new BlockPos(-4, g, 4), Blocks.CHEST.defaultBlockState(), "Stone", Items.COBBLESTONE, 64);
                GalleryShots.place(level, new BlockPos(-6, g, 4), Blocks.CHEST.defaultBlockState(), "Stone", Items.COBBLESTONE, 320);
                GalleryShots.place(level, new BlockPos(-8, g, 4), Blocks.CHEST.defaultBlockState(), "Stone", Items.COBBLESTONE, 960);
                GalleryShots.place(level, mostStone, Blocks.CHEST.defaultBlockState(), "Stone", Items.COBBLESTONE, 1728);
            });
            server.runCommand("fill 16 %d 0 24 %d 8 minecraft:stone replace minecraft:air".formatted(g, g + 6));
            server.runCommand("setblock 20 %d 4 minecraft:air".formatted(g + 1));

            context.runOnClient(mc -> MemoryBankAccessImpl.INSTANCE.loadOrCreate("video", "video"));
            int before = ScanReceiver.finishedScans;
            context.runOnClient(mc -> mc.getConnection().sendCommand("chesttracker scan new"));
            context.waitFor(mc -> ScanReceiver.finishedScans > before, 2400);
            server.runCommand("gamemode spectator @p");
            context.runOnClient(mc -> GalleryShots.hideHud(mc, true));
            context.waitTicks(20);

            // 1. glide along the storage row
            scene("intro");
            for (int i = 0; i < 70; i++) {
                double t = ease(i / 69.0);
                double x = lerp(-14, 10, t);
                cam(x, g + 2.3, -0.5, x + 2.5, g + 0.5, 4.5);
                shoot();
            }

            // 2. search by name, then the tooltip
            cam(4.5, g + 2.6, -3, 4.5, g + 0.5, 4.5);
            context.setScreen(() -> new ChestTrackerScreen(null));
            context.waitForScreen(ChestTrackerScreen.class);
            scene("search");
            hold(8);
            type("diamond", 3);
            hold(8);
            scene("tooltip");
            hoverFirstItem();
            hold(45);

            // 3. right-click menu and the waypoint
            scene("menu");
            rightClickFirstItem();
            hold(25);
            context.runOnClient(mc -> Waypoints.add(CommonKeys.OVERWORLD, ores, List.of()));
            context.setScreen(() -> null);
            context.waitTicks(3);

            // 4. fly toward the beam
            scene("beam");
            for (int i = 0; i < 90; i++) {
                double t = ease(i / 89.0);
                cam(lerp(1, 5.5, t), lerp(g + 9, g + 2.4, t), lerp(-30, -4, t), 6.5, g + 3.5, 4.5);
                shoot();
            }
            context.runOnClient(mc -> Waypoints.clear());

            // 5. a buried chest seen through the hill
            context.runOnClient(mc -> Waypoints.add(CommonKeys.OVERWORLD, buried, List.of()));
            scene("walls");
            for (int i = 0; i < 70; i++) {
                double a = Math.toRadians(lerp(-125, -60, ease(i / 69.0)));
                cam(20.5 + 14 * Math.cos(a), g + 5, 4.5 + 14 * Math.sin(a), 20.5, g + 2, 4.5);
                shoot();
            }
            context.runOnClient(mc -> Waypoints.clear());

            // 6. the containers holding the most, and marking the largest
            cam(-3, g + 2.6, -3, -7, g + 0.5, 4.5);
            context.setScreen(() -> new ChestTrackerScreen(null));
            context.waitForScreen(ChestTrackerScreen.class);
            scene("most");
            type("cobblestone", 2);
            hoverFirstItem();
            hold(50);
            scene("mark-most");
            rightClickFirstItem();
            hold(22);
            context.runOnClient(mc -> Waypoints.add(CommonKeys.OVERWORLD, mostStone, List.of()));
            context.setScreen(() -> null);
            context.waitTicks(3);
            scene("most-beam");
            for (int i = 0; i < 45; i++) {
                double t = ease(i / 44.0);
                cam(lerp(-2, -6, t), g + 3, lerp(-7, -4, t), -9.5, g + 3, 4.5);
                shoot();
            }
            context.runOnClient(mc -> Waypoints.clear());

            // 7. a left click lights up every chest holding the item
            context.setScreen(() -> new ChestTrackerScreen(null));
            context.waitForScreen(ChestTrackerScreen.class);
            scene("click");
            type("cobblestone", 1);
            hoverFirstItem();
            hold(8);
            context.runOnClient(mc -> {
                ItemListWidget list = GalleryShots.itemList(mc);
                mc.gui.screen().mouseClicked(new MouseButtonEvent(list.getX() + 9, list.getY() + 9,
                        new MouseButtonInfo(InputConstants.MOUSE_BUTTON_LEFT, 0)), false);
            });
            context.setScreen(() -> null);
            context.waitTicks(2);
            scene("highlight");
            for (int i = 0; i < 75; i++) {
                double t = ease(i / 74.0);
                double x = lerp(-13, 4, t);
                cam(x, g + 3.2, -4, x + 2, g + 0.5, 4.5);
                shoot();
            }

            // 8. scanning the whole world from chat
            context.runOnClient(mc -> {
                mc.options.chatVisibility().set(ChatVisiblity.FULL);
                GalleryShots.hideHud(mc, false);
            });
            cam(-1, g + 3, -6, -1, g + 0.5, 4.5);
            context.setScreen(() -> new ChatScreen("", false));
            context.waitForScreen(ChatScreen.class);
            scene("scan");
            hold(5);
            type("/chesttracker scan new", 2);
            hold(8);
            int again = ScanReceiver.finishedScans;
            context.setScreen(() -> null);
            context.runOnClient(mc -> mc.getConnection().sendCommand("chesttracker scan new"));
            scene("scan-done");
            hold(20);
            context.waitFor(mc -> ScanReceiver.finishedScans > again, 2400);
        }

        try {
            Files.writeString(output.resolve("scenes.txt"), scenes.toString() + "end " + frame + "\n");
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private void scene(String name) {
        scenes.append(name).append(' ').append(frame).append('\n');
    }

    /** Captures the current frame, then advances one tick. */
    private void shoot() {
        context.takeScreenshot(TestScreenshotOptions.of("%05d".formatted(frame++)).withDestinationDir(frames).disableCounterPrefix());
        context.waitTicks(1);
    }

    private void hold(int count) {
        for (int i = 0; i < count; i++) shoot();
    }

    /** Types into the focused screen's first text box, one character every {@code every} frames. */
    private void type(String text, int every) {
        for (int n = 1; n <= text.length(); n++) {
            String value = text.substring(0, n);
            context.runOnClient(mc -> {
                EditBox box = mc.gui.screen().children().stream().filter(EditBox.class::isInstance).map(EditBox.class::cast).findFirst().orElseThrow();
                box.setFocused(true);
                box.setValue(value);
            });
            hold(every);
        }
    }

    private void hoverFirstItem() {
        double[] cursor = context.computeOnClient(mc -> {
            ItemListWidget list = GalleryShots.itemList(mc);
            double scale = mc.getWindow().getGuiScale();
            return new double[]{(list.getX() + 9) * scale, (list.getY() + 9) * scale};
        });
        context.getInput().setCursorPos(cursor[0], cursor[1]);
    }

    private void rightClickFirstItem() {
        context.runOnClient(mc -> {
            ItemListWidget list = GalleryShots.itemList(mc);
            mc.gui.screen().mouseClicked(new MouseButtonEvent(list.getX() + 9, list.getY() + 9,
                    new MouseButtonInfo(InputConstants.MOUSE_BUTTON_RIGHT, 0)), false);
        });
    }

    /** Puts the camera at the eye position (x, y, z) looking at (tx, ty, tz), with no interpolation from the last tick. */
    private void cam(double x, double y, double z, double tx, double ty, double tz) {
        double dx = tx - x, dy = ty - y, dz = tz - z;
        float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
        float pitch = (float) -Math.toDegrees(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));
        context.runOnClient(mc -> {
            var player = mc.player;
            player.snapTo(x, y - player.getEyeHeight(), z, yaw, pitch);
            player.setYHeadRot(yaw);
            player.setDeltaMovement(0, 0, 0);
            player.setOldPosAndRot();
        });
    }

    private static double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }

    private static double ease(double t) {
        return t * t * (3 - 2 * t);
    }
}
