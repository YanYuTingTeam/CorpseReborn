package org.golde.bukkit.corpsereborn.nms;

import java.util.Collections;

import net.minecraft.server.v1_12_R1.DispenserRegistry;
import net.minecraft.server.v1_12_R1.Item;
import net.minecraft.server.v1_12_R1.Items;
import org.bukkit.Color;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemFactory;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

public class CorpseArmorDisplayTest {
    @BeforeClass
    public static void bootstrapItems() {
        DispenserRegistry.c();
    }

    @Test
    public void dyedLeatherOnlyLosesItsDyeInTheEquipmentCopy() {
        for (Item item : new Item[] {Items.LEATHER_HELMET, Items.LEATHER_CHESTPLATE,
                Items.LEATHER_LEGGINGS, Items.LEATHER_BOOTS}) {
            ItemStack loot = armor(item);
            LeatherArmorMeta dyed = (LeatherArmorMeta) loot.getItemMeta();
            dyed.setColor(Color.BLUE);
            dyed.setDisplayName("Team armor");
            dyed.setLore(Collections.singletonList("Keep this lore"));
            loot.setItemMeta(dyed);
            loot.setDurability((short) 3);

            ItemStack display = NmsBase.armorForDisplay(loot);

            assertNotSame(loot, display);
            assertEquals(loot.getType(), display.getType());
            assertEquals(loot.getDurability(), display.getDurability());
            // Check the same Bukkit-to-NMS conversion the equipment packets use.
            LeatherArmorMeta sent = (LeatherArmorMeta) CraftItemStack.asCraftMirror(
                    CraftItemStack.asNMSCopy(display)).getItemMeta();
            assertEquals(CraftItemFactory.instance().getDefaultLeatherColor(), sent.getColor());
            assertEquals(dyed.getDisplayName(), sent.getDisplayName());
            assertEquals(dyed.getLore(), sent.getLore());
            assertEquals(Color.BLUE, ((LeatherArmorMeta) loot.getItemMeta()).getColor());
        }
    }

    @Test
    public void undyedLeatherNonLeatherArmorAndEmptySlotsAreUnchanged() {
        ItemStack undyed = armor(Items.LEATHER_HELMET);
        ItemStack iron = armor(Items.IRON_HELMET);
        ItemMeta namedIron = iron.getItemMeta();
        namedIron.setDisplayName("Iron helmet");
        iron.setItemMeta(namedIron);

        assertSame(undyed, NmsBase.armorForDisplay(undyed));
        assertSame(iron, NmsBase.armorForDisplay(iron));
        assertNull(NmsBase.armorForDisplay(null));
    }

    private static ItemStack armor(Item item) {
        return CraftItemStack.asCraftMirror(new net.minecraft.server.v1_12_R1.ItemStack(item));
    }
}
