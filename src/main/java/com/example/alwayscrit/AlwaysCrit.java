package com.example.alwayscrit;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class AlwaysCrit implements ModInitializer {
    private static final Identifier ID = Identifier.fromNamespaceAndPath("alwayscrit", "crit");

    @Override
    public void onInitialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                AttributeInstance damage = player.getAttribute(Attributes.ATTACK_DAMAGE);
                if (damage == null) continue;
                if (player.getMainHandItem().isDamageableItem()) {
                    // +50% damage, the same boost as a jumping critical hit
                    damage.addOrUpdateTransientModifier(new AttributeModifier(
                        ID, 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
                } else {
                    damage.removeModifier(ID);
                }
            }
        });
    }
}
