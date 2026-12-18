package itamio.betterleafdrops;

import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.GlobalLootModifierSerializer;
import net.minecraftforge.common.loot.LootModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

/**
 * 1.20.1 Forge adapter: a global loot modifier that post-processes every
 * generated loot list; the shared runtime filters it down to leaf blocks.
 */
public class LeafDropsModifier extends LootModifier {
    public static final DeferredRegister<GlobalLootModifierSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.LOOT_MODIFIER_SERIALIZERS, BetterLeafDropsMod.MODID);
    public static final RegistryObject<Serializer> SERIALIZER =
            SERIALIZERS.register("leaf_drops", Serializer::new);

    protected LeafDropsModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        List<ItemStack> changed = LeafDropsRuntime.transform(context, generatedLoot);
        return changed == generatedLoot ? generatedLoot : new ObjectArrayList<ItemStack>(changed);
    }

    public static class Serializer extends GlobalLootModifierSerializer<LeafDropsModifier> {
        @Override
        public LeafDropsModifier read(ResourceLocation location, JsonObject object, LootItemCondition[] conditions) {
            return new LeafDropsModifier(conditions);
        }

        @Override
        public JsonObject write(LeafDropsModifier instance) {
            return new JsonObject();
        }
    }
}
