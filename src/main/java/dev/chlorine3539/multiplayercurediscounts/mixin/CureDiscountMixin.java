package dev.chlorine3539.multiplayercurediscounts.mixin;

import java.util.UUID;

import net.minecraft.world.entity.ai.gossip.GossipContainer;
import net.minecraft.world.entity.ai.gossip.GossipType;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Shares only the cure-related MAJOR_POSITIVE gossip for this villager.
 * Gossip is saved by player UUID, so the discount remains available while
 * the player who cured the villager is offline and after server restarts.
 */
@Mixin(Villager.class)
public abstract class CureDiscountMixin {
    @Redirect(
        method = "updateSpecialPrices",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/npc/villager/Villager;getPlayerReputation(Lnet/minecraft/world/entity/player/Player;)I"
        )
    )
    private int multiplayerCureDiscounts$useBestCureReputation(
        Villager villager,
        Player tradingPlayer
    ) {
        GossipContainer gossips = villager.getGossips();

        // Keep this player's normal weighted reputation except for their own
        // cure gossip; then apply the strongest recorded cure reputation.
        int personalReputation = gossips.getReputation(
            tradingPlayer.getUUID(),
            type -> type != GossipType.MAJOR_POSITIVE
        );

        int bestCureReputation = 0;
        for (UUID playerId : gossips.getGossipEntries().keySet()) {
            int cureReputation = gossips.getReputation(
                playerId,
                type -> type == GossipType.MAJOR_POSITIVE
            );
            bestCureReputation = Math.max(bestCureReputation, cureReputation);
        }

        return personalReputation + bestCureReputation;
    }
}
