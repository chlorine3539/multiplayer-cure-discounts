package dev.chlorine3539.multiplayervillagerdiscounts.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * Makes each villager use the highest positive reputation held by any online
 * player when calculating the reputation part of a trade's special price.
 *
 * The actual gossip data is not copied or modified. Vanilla still calculates
 * Hero of the Village and all other player-specific trade behavior normally.
 */
@Mixin(Villager.class)
public abstract class VillagerDiscountMixin {
    @Shadow
    public abstract int getPlayerReputation(Player player);

    @ModifyArg(
        method = "updateSpecialPrices",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/npc/villager/Villager;getPlayerReputation(Lnet/minecraft/world/entity/player/Player;)I"
        ),
        index = 0
    )
    private Player multiplayerVillagerDiscounts$useBestOnlineReputation(Player tradingPlayer) {
        if (!(tradingPlayer.level() instanceof ServerLevel serverLevel)) {
            return tradingPlayer;
        }

        // A positive reputation from another online player can provide the shared
        // discount. If nobody has positive reputation, keep the trader's own
        // reputation (including any personal penalty) unchanged.
        int bestReputation = Math.max(0, getPlayerReputation(tradingPlayer));

        Player bestPlayer = tradingPlayer;

        for (ServerPlayer onlinePlayer : serverLevel.getServer().getPlayerList().getPlayers()) {
            int reputation = getPlayerReputation(onlinePlayer);
            if (reputation > bestReputation) {
                bestReputation = reputation;
                bestPlayer = onlinePlayer;
            }
        }

        return bestPlayer;
    }
}
