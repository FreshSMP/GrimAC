package ac.grim.grimac.utils.data;

import com.github.retrooper.packetevents.protocol.item.ItemStack;
import com.github.retrooper.packetevents.protocol.item.type.ItemType;
import com.github.retrooper.packetevents.protocol.item.type.ItemTypes;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * The memory has to answer as the copy of the stack it replaces did, for every pair of items.
 */
class HeldItemMemoryTest {

    private static final List<ItemType> TYPES = List.of(ItemTypes.AIR, ItemTypes.STONE, ItemTypes.DIAMOND_SWORD, ItemTypes.TOTEM_OF_UNDYING);

    @Test
    void answersAsACopyOfTheStackWould() {
        for (ItemType from : TYPES) for (ItemType to : TYPES) for (int data = 0; data < 16; data++) {
            ItemStack previous = stack(from, (data & 1) != 0, (data & 2) != 0, 0);
            ItemStack held = stack(to, (data & 4) != 0, false, data >> 3);

            HeldItemMemory memory = new HeldItemMemory();
            memory.remember(previous);

            assertEquals(asBefore(previous, held), memory.isDifferent(held), from.getName() + " to " + to.getName() + " " + data);
        }
    }

    @Test
    void startsEmptyHanded() {
        HeldItemMemory memory = new HeldItemMemory();
        assertEquals(asBefore(ItemStack.EMPTY, stack(ItemTypes.STONE, false, false, 0)), memory.isDifferent(stack(ItemTypes.STONE, false, false, 0)));
        assertEquals(false, memory.isDifferent(stack(ItemTypes.AIR, true, false, 0)));
    }

    private static boolean asBefore(ItemStack previous, ItemStack held) {
        return !(previous.isEmpty() && held.isEmpty() || previous.getType() == held.getType() && (previous.isDamageableItem() || previous.getLegacyData() == held.getLegacyData()));
    }

    private static ItemStack stack(ItemType type, boolean empty, boolean damageable, int legacyData) {
        ItemStack stack = mock(ItemStack.class);
        when(stack.getType()).thenReturn(type);
        when(stack.isEmpty()).thenReturn(empty);
        when(stack.isDamageableItem()).thenReturn(damageable);
        when(stack.getLegacyData()).thenReturn(legacyData);
        return stack;
    }
}
