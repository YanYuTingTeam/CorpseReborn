package org.golde.bukkit.corpsereborn.listeners;

import java.util.Collections;

import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PlayerDeathTest {

    @Test
    public void missingDamageEventIsNotBlocked() {
        assertFalse(PlayerDeath.isBlockedDamageCause(null, Collections.singleton(DamageCause.CUSTOM)));
    }

    @Test
    public void configuredDamageCauseIsBlocked() {
        EntityDamageEvent damage = new EntityDamageEvent(null, DamageCause.VOID, 1.0);
        assertTrue(PlayerDeath.isBlockedDamageCause(damage, Collections.singleton(DamageCause.VOID)));
    }

    @Test
    public void otherDamageCausesAreNotBlocked() {
        EntityDamageEvent damage = new EntityDamageEvent(null, DamageCause.FALL, 1.0);
        assertFalse(PlayerDeath.isBlockedDamageCause(damage, Collections.singleton(DamageCause.VOID)));
    }
}
