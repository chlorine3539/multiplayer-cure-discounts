package dev.chlorine3539.multiplayervillagerdiscounts.mixin;

import java.util.UUID;

import net.minecraft.world.entity.ai.gossip.GossipContainer;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Shares the strongest positive reputation recorded in this villager's
 * persistent gossip data. Player UUIDs remain available when their owners
 * are offline, so cure discounts do not depend on the curing player staying
 * connected.
 *
 * Vanilla still owns the gossip lifecycle: cure gossip remains permanent,
 * while other gossip types decay and are removed according to vanilla rules.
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
    private int multiplayerVillagerDiscounts$useBestRecordedReputation(
        Villager villager,
        Player tradingPlayer
    ) {
        GossipContainer gossips = villager.getGossips();
        int tradingPlayerReputation = gossips.getReputation(
            tradingPlayer.getUUID(),
            type -> type.weight > 0
        );

        int bestPositiveReputation = 0;
        for (UUID playerId : gossips.getGossipEntries().keySet()) {
            int reputation = gossips.getReputation(playerId, type -> type.weight > 0);
            bestPositiveReputation = Math.max(bestPositiveReputation, reputation);
        }

        // Keep the trading player's own negative reputation if the villager
        // has no positive reputation recorded for any player.
        return bestPositiveReputation > 0
            ? Math.max(tradingPlayerReputation, bestPositiveReputation)
            : tradingPlayerReputation;
    }
}
