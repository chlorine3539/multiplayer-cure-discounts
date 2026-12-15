# Multiplayer Villager Discounts

A server-side Fabric mod for Minecraft **26.3** (Fabric Loader **0.20.1**) that shares the strongest positive reputation recorded by each villager across all players, whether they are online or offline.

## Behavior

When vanilla updates a villager's special trade prices, the mod checks that villager's saved gossip for every player UUID and uses the highest positive reputation for the reputation-based part of the price calculation.

- A player who cures a zombie villager can provide that villager's cure-related discount to every player trading with it, even after the curing player disconnects or the server restarts.
- The discount is calculated per villager. Curing one villager does not directly change the reputation of other villagers.
- The mod reads vanilla's existing villager gossip data. It does not copy, rewrite, or separately persist reputation.
- Other positive gossip (such as trading reputation) is shared too, but still decays and is removed according to vanilla rules.
- If no player has positive reputation with that villager, the trading player's own reputation is used, including a personal negative reputation.
- Hero of the Village and other vanilla trade modifiers remain player-specific and unchanged.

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
3. Have Player A disconnect, then have Player B trade with that same villager.
4. Verify that Player B receives the cure-related reputation discount.
5. Restart the server and verify the discount is still available after Player B reconnects.
6. Check that unrelated villagers, vanilla gossip decay, negative reputation, and Hero of the Village still behave as expected.

The repository's GitHub Actions workflow builds the project on pushes and pull requests.
