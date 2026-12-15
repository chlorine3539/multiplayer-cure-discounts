# Multiplayer Cure Discounts

A Fabric mod that shares zombie-villager curing discounts between all players, including players who are offline when the cure happens. It supports dedicated servers and Open to LAN worlds.

## Behavior

- When vanilla updates a villager's special trade prices, the mod keeps the trading player's normal weighted gossip reputation except for their own cure-specific `MAJOR_POSITIVE` gossip, then adds the strongest `MAJOR_POSITIVE` cure gossip recorded for that villager across all player UUIDs.
- The curing player does **not** need to be online. Vanilla saves villager gossip by player UUID, so the cure discount survives disconnects and server restarts.
- The discount is per villager. Curing one villager does not directly give discounts with unrelated villagers.
- For Open to LAN worlds, the host must install the mod; players joining the LAN world do not need it.
- Only cure-related `MAJOR_POSITIVE` gossip is shared. Other gossip, including trading reputation and negative reputation, remains personal to each player.
- The mod reads vanilla's existing gossip data; it does not copy or rewrite gossip or add separate persistent storage.
- Hero of the Village and other vanilla trade modifiers remain player-specific and unchanged.

## Build

Requirements: Java 25 and Gradle 9.8.2 or newer.

```sh
gradle build
```

The built JAR will be in `build/libs/`.

The repository's GitHub Actions workflow builds the project on pushes and pull requests.
