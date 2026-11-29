![Chest Tracker Plus: search an item by name and find its chest](https://raw.githubusercontent.com/BRUNOXUU/ChestTracker-Plus/main/assets/banner.gif)

![Fabric](https://img.shields.io/badge/loader-Fabric-dbd0b4) ![Minecraft 1.21.5 to 26.3](https://img.shields.io/badge/Minecraft-1.21.5%20to%2026.3-62b47a) ![Client and server](https://img.shields.io/badge/side-client%20%2B%20optional%20server-5b8def) ![License LGPL-3.0](https://img.shields.io/badge/license-LGPL--3.0-blue) [![Source on GitHub](https://img.shields.io/badge/source-GitHub-181717?logo=github)](https://github.com/BRUNOXUU/ChestTracker-Plus)

**Find any item in your world in seconds.** Chest Tracker Plus is a fork of [Chest Tracker (Unofficial port)](https://modrinth.com/mod/chest-tracker-port) for Minecraft 1.21.5 to 26.3, which continues JackFred's original [Chest Tracker](https://modrinth.com/mod/chest-tracker). Everything the port does still works, and this fork adds a lot more.

> ✅ **Works on any server, singleplayer or multiplayer.** The mod only needs to be on the server for the world scan commands.

## 🎬 See it in action
[![Chest Tracker Plus on YouTube](https://img.youtube.com/vi/TVq9Fyx_OPg/maxresdefault.jpg)](https://www.youtube.com/watch?v=TVq9Fyx_OPg)

## 🚀 Quick start
1. Install [Fabric API](https://modrinth.com/mod/fabric-api), [YACL](https://modrinth.com/mod/yacl) and this mod. Remove the original Chest Tracker.
2. Open your chests as you play, or have an operator run `/chesttracker scan new` to record every container in the world at once.
3. Press the `` ` `` key (below Esc), type an item name and see where it is.

## ⚖️ Port vs. Plus

| | Chest Tracker (port) | **Chest Tracker Plus** |
|---|:---:|:---:|
| Remembers the containers you open | ✅ | ✅ |
| Searches items by name | ✅ | ✅ |
| Scans every container in the world at once | ❌ | ✅ |
| Groups chests by name | ❌ | ✅ |
| Shows the distance to the nearest container | ❌ | ✅ |
| Lists the containers holding the most of an item | ❌ | ✅ |
| Waypoint beam visible through walls | ❌ | ✅ |
| Lights up every container on left click | ❌ | ✅ |
| 10 day memory lifetime | ❌ | ✅ |

## 🔎 Scan every container in the world
- **`/chesttracker scan new`** (operators) reads every chest, barrel and shulker box in the Overworld, the Nether, the End and modded dimensions, straight from the saved world, without loading chunks.
- **`/chesttracker scan`** (everyone) loads the last scan from a file, so it doesn't weigh on the server. Anything you saw yourself after that scan is kept.
- Every player online is updated after a scan, and containers that no longer exist leave everyone's memory.
- The server can scan by itself every day, at 03:00 Brasília time by default, even with nobody online.

## 📦 Group chests by name
Rename a few chests "BLOCKS" and a **BLOCKS** group appears in the new Containers panel, linking all of them wherever they are.

![Containers panel](https://raw.githubusercontent.com/BRUNOXUU/ChestTracker-Plus/main/assets/containers-panel.png)

## 📍 Where is it, and where is most of it?
Hover an item to see how far away the nearest container holding it is, and the 3 containers holding the most of it. Hold Shift to list all of them.

![Most items first](https://raw.githubusercontent.com/BRUNOXUU/ChestTracker-Plus/main/assets/most-items.png)

## 🌟 Waypoints with a light beam
Right-click an item and choose *Add waypoint* or *Mark the one with most*. A beam rises from the container and it glows through walls, even underground or past your render distance. It clears when you open the container, or with *Clear waypoints*.

![Waypoint beam](https://raw.githubusercontent.com/BRUNOXUU/ChestTracker-Plus/main/assets/beam.gif)

## ✨ Left click highlight
Click an item and every listed container holding it lights up.

![Left click highlight](https://raw.githubusercontent.com/BRUNOXUU/ChestTracker-Plus/main/assets/highlight.gif)

## 🧠 Memory that lasts
A new **10 days** memory lifetime, now the default. A scan also makes the item list range infinite, so far chests show up.

<details>
<summary><b>⚙️ Server settings</b></summary>

`config/chesttrackermelhor/servidor.properties` (changes apply without a restart):

```properties
nucleos=2                       # CPU cores for scan new
horarios_scan=03:00             # daily scans, comma separated; empty disables
fuso_horario=America/Sao_Paulo  # time zone of the times above
```

The saved scan lives in `<world>/chesttrackermelhor/containers.dat`.
</details>

## 📥 Requirements
- **Client:** [Fabric API](https://modrinth.com/mod/fabric-api) and [YACL](https://modrinth.com/mod/yacl).
- **Server (optional, for the scan commands):** the same jar and Fabric API. A dedicated server doesn't need YACL.
- **Remove the original Chest Tracker**: both use the same mod id. Your existing memories keep working.

<details>
<summary><b>⚠️ Good to know</b></summary>

- The scan reads chests, barrels and shulker boxes. Ender chests are per player and are not scanned.
- Unopened loot chests are skipped, because their items don't exist until someone opens them.
- Minecraft doesn't record who placed a block, so the scan can't tell player chests from generated ones. Empty unnamed containers are discarded, as Chest Tracker always does.
- Client and server need the same version for the scan commands. Everything else works on any server.
- On 1.21.9 the waypoint shows as a column through walls, without the textured beacon beam.
</details>

## 🗂️ Versions
The `main` branch is Minecraft 26.3. Every other supported version has its own branch with the same features: `26.2`, `26.1.2`, `26.1.1`, `26.1`, `1.21.11`, `1.21.10`, `1.21.9`, `1.21.8`, `1.21.7`, `1.21.6` and `1.21.5`. The jars are on [Modrinth](https://modrinth.com/mod/chest-tracker-plus/versions) and in the [GitHub releases](https://github.com/BRUNOXUU/ChestTracker-Plus/releases).

## 📜 Credits
- Original mod: **JackFred**. Unofficial port: **ponuing**. Changes in this fork: **BRUNU**.
- Embeds [Where Is It](https://modrinth.com/mod/where-is-it-port), JackFredLib and [Searchables](https://modrinth.com/mod/searchables).
- Found a bug? [Open an issue on GitHub](https://github.com/BRUNOXUU/ChestTracker-Plus/issues).

<details>
<summary><b>🇧🇷 Em português</b></summary>

**Ache qualquer item do seu mundo em segundos.** O Chest Tracker Plus é um fork do [Chest Tracker (Unofficial port)](https://modrinth.com/mod/chest-tracker-port) para Minecraft 1.21.5 a 26.3, que continua o [Chest Tracker](https://modrinth.com/mod/chest-tracker) original do JackFred. Tudo que o port faz continua funcionando, e este fork acrescenta muito mais.

> ✅ **Funciona em qualquer servidor, no singleplayer ou no multiplayer.** O mod só precisa estar no servidor para os comandos de varredura do mundo.

🎬 [Veja o mod funcionando no YouTube](https://www.youtube.com/watch?v=TVq9Fyx_OPg).

### 🚀 Começo rápido
1. Instale a Fabric API, o YACL e este mod. Remova o Chest Tracker original.
2. Abra seus baús enquanto joga, ou peça para um operador rodar `/chesttracker scan new` para registrar todos os containers do mundo de uma vez.
3. Aperte a tecla `` ` `` (abaixo do Esc), digite o nome de um item e veja onde ele está.

### 🔎 Varredura de todos os containers do mundo
- **`/chesttracker scan new`** (operadores) lê todos os baús, barris e shulker boxes do Overworld, Nether, End e dimensões de mods, direto do mundo salvo, sem carregar chunks.
- **`/chesttracker scan`** (todos) carrega a última varredura de um arquivo, sem pesar no servidor. O que você mesmo viu depois dessa varredura é mantido.
- Todos os jogadores online são atualizados depois de uma varredura, e os containers que não existem mais saem da memória de todos.
- O servidor pode fazer a varredura sozinho todo dia, às 03:00 de Brasília por padrão, mesmo sem ninguém online.

### 📦 Grupos de baús por nome
Renomeie alguns baús como "BLOCOS" e aparece o grupo **BLOCOS** no novo painel Containers, ligando todos eles, estejam onde estiverem.

### 📍 Onde está, e onde tem mais?
Passe o mouse em um item para ver a distância até o container mais próximo que tem esse item, e os 3 containers com mais quantidade dele. Segure Shift para ver todos.

### 🌟 Waypoints com feixe de luz
Clique com o botão direito em um item e escolha *Marcar waypoint* ou *Marcar o que tem mais*. Um feixe sobe do container, que brilha através das paredes, mesmo debaixo da terra ou além da distância de renderização. Ele sai quando você abre o container ou pelo botão *Limpar waypoints*.

### ✨ Destaque no clique esquerdo
Clique em um item e todos os containers listados que têm esse item acendem.

### 🧠 Memória que dura
Nova duração de **10 dias** para as memórias, que agora é o padrão. A varredura também deixa infinito o alcance da lista de itens, para os baús distantes aparecerem.

### ⚙️ Configuração do servidor
`config/chesttrackermelhor/servidor.properties` (vale sem reiniciar): `nucleos` (núcleos do scan new, padrão 2), `horarios_scan` (horários diários, padrão 03:00) e `fuso_horario` (padrão America/Sao_Paulo). A varredura salva fica em `<mundo>/chesttrackermelhor/containers.dat`.

### 📥 Requisitos
- **Cliente:** Fabric API e YACL.
- **Servidor (opcional, para os comandos de varredura):** o mesmo jar e a Fabric API. O servidor dedicado não precisa do YACL.
- **Remova o Chest Tracker original**: os dois usam o mesmo id. Suas memórias atuais continuam funcionando.

### ⚠️ Bom saber
- A varredura lê baús, barris e shulker boxes. O baú do End é de cada jogador e não entra.
- Baús de loot nunca abertos são ignorados, porque os itens ainda não existem.
- O Minecraft não registra quem colocou um bloco, então a varredura não separa baús de jogadores dos gerados pelo mundo.
- Cliente e servidor precisam da mesma versão para os comandos de varredura. O resto funciona em qualquer servidor.
- Na 1.21.9 o waypoint aparece como uma coluna que atravessa paredes, sem a textura do feixe de sinalizador.

### 📜 Créditos
Mod original: **JackFred**. Port não oficial: **ponuing**. Alterações deste fork: **BRUNU**. Inclui Where Is It, JackFredLib e Searchables. Achou um bug? [Abra uma issue no GitHub](https://github.com/BRUNOXUU/ChestTracker-Plus/issues).
</details>
