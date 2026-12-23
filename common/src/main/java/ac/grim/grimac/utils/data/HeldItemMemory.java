package ac.grim.grimac.utils.data;

import com.github.retrooper.packetevents.protocol.item.ItemStack;
import com.github.retrooper.packetevents.protocol.item.type.ItemType;
import org.jetbrains.annotations.NotNull;

/**
 * What a held item looked like when it was last remembered. Only what decides whether the client counts a new item as a
 * different one is kept, so remembering an item every tick needs no copy of its stack.
 */
public class HeldItemMemory {
    private boolean empty;
    private ItemType type;
    private boolean damageable;
    private int legacyData;

    public HeldItemMemory() {
        remember(ItemStack.EMPTY);
    }

    public void remember(@NotNull ItemStack held) {
        empty = held.isEmpty();
        type = held.getType();
        damageable = held.isDamageableItem();
        legacyData = held.getLegacyData();
    }

    public boolean isDifferent(@NotNull ItemStack held) {
        return !(empty && held.isEmpty() || type == held.getType() && (damageable || legacyData == held.getLegacyData()));
    }
}
