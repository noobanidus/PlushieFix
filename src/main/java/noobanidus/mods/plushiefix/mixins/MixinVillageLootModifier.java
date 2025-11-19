package noobanidus.mods.plushiefix.mixins;

import com.nyfaria.perfectplushieapi.loot.VillageLootModifier;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraftforge.registries.ForgeRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(VillageLootModifier.class)
public class MixinVillageLootModifier {
  @Inject(method="doApply", at=@At(value="INVOKE", target="Lnet/minecraftforge/registries/IForgeRegistry;tags()Lnet/minecraftforge/registries/tags/ITagManager;"), cancellable = true, locals = LocalCapture.CAPTURE_FAILSOFT, remap=false)
  private void fixLootModifier(ObjectArrayList<ItemStack> generatedLoot, LootContext context, CallbackInfoReturnable<ObjectArrayList<ItemStack>> cir, net.minecraft.tags.TagEntry tagthing, TagKey<Item> itemTag) {
    ForgeRegistries.ITEMS.tags().getTag(itemTag).getRandomElement(context.getRandom()).ifPresent(item2 -> generatedLoot.add(new ItemStack(item2)));
    cir.setReturnValue(generatedLoot);
  }
}
