package dev.chlorine3539.multiplayervillagerdiscounts.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Shares the strongest positive reputation for this villager among online
 * players, while leaving vanilla's other trade modifiers player-specific.
 */
@Mixin(Villager.class)
public abstract class VillagerDiscountMixin {
    @Redirect(
        method = "updateSpecialPrices",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/npc/villager/Villager;getPlayerReputation(Lnet/minecraft/world/entity/player/Player;)I"
        )
    )
    private int multiplayerVillagerDiscounts$useBestOnlineReputation(
        Villager villager,
        Player tradingPlayer
    ) {
        int tradingPlayerReputation = villager.getPlayerReputation(tradingPlayer);
        if (!(tradingPlayer.level() instanceof ServerLevel serverLevel)) {
            return tradingPlayerReputation;
        }

        // Only share positive reputation. If nobody online has positive
        // reputation, preserve the trading player's own value (even if negative).
        int bestPositiveReputation = 0;
        for (ServerPlayer onlinePlayer : serverLevel.getServer().getPlayerList().getPlayers()) {
            bestPositiveReputation = Math.max(
                bestPositiveReputation,
                villager.getPlayerReputation(onlinePlayer)
            );
        }

        return bestPositiveReputation > 0
            ? bestPositiveReputation
            : tradingPlayerReputation;
    }
}
