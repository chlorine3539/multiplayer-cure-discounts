# Multiplayer Villager Discounts

A server-side Fabric mod for Minecraft **26.3** (Fabric Loader **0.20.1**) that lets players share the strongest positive reputation discount held by anyone currently online.

## Behavior

When vanilla updates a villager's special trade prices, the mod checks the reputation that villager has for each connected player and uses the highest positive reputation for the reputation-based part of the price calculation.

- A player curing a zombie villager can provide the cure-related reputation discount to other players trading with that same villager.
- The discount is calculated per villager; curing one villager does not directly change the reputation of other villagers.
- The mod does not copy, rewrite, or delete gossip data.
- If nobody online has positive reputation with that villager, the trading player's own reputation is used, including a personal negative reputation.
- Vanilla still calculates Hero of the Village and other trade modifiers normally.

### Online-player scope

The shared contribution is calculated from **currently connected players**. If the player who earned a reputation discount disconnects, their reputation no longer contributes to the shared calculation until they reconnect. The villager's vanilla gossip data remains saved as usual.

## Installation

1. Install Fabric Loader **0.20.1** on the Minecraft 26.3 server.
2. Put the mod JAR in the server's `mods` directory.
3. Start the server.

This is a server-side mod. Other players do not need to install it on their clients.

## Build

Requirements: Java 25 and Gradle 9.8.2 or newer.

```sh
gradle build
```

The built JAR will be in `build/libs/`.

## Manual test

1. Start a Minecraft 26.3 Fabric server with this mod and connect two players.
2. Have Player A cure a zombie villager.
3. Have Player B open trades with that cured villager and verify that the reputation discount is applied.
4. Disconnect Player A and verify that their reputation no longer contributes to the shared discount.
5. Check that unrelated villagers and Hero of the Village discounts still behave as expected.

The repository's GitHub Actions workflow builds the project on pushes and pull requests.
