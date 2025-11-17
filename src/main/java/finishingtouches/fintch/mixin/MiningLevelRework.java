package finishingtouches.fintch.mixin;


import finishingtouches.fintch.Finishingtouches;
import finishingtouches.fintch.util.ModTags;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.Item;
import net.minecraft.item.MiningToolItem;
import net.minecraft.item.ToolItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MiningToolItem.class)
public abstract class MiningLevelRework extends ToolItem {

    @Shadow
    @Final
    private TagKey<Block> effectiveBlocks;

    public MiningLevelRework(ToolMaterial material, Settings settings) {
        super(material, settings);
    }

    /**
     * @author alexn (roya)
     * @reason to update the pickaxe mining levels, so that copper and etc can have custom breakable blocks
     */
    @Inject(method = "isSuitableFor", at = @At("HEAD"), cancellable = true)
    public void onMine(BlockState state, CallbackInfoReturnable<Boolean> info) {
        int i = 0;
        Item thisTool = (Item) this;
        boolean canMine = true;

        /*current levels:
        wood: 0
        stone variants: 1
        copper: 2
        gold: 3
        iron/brass: 4
        rose: 5
        steel: 6
        diamond/netherite: 7
         */
        if(Registries.ITEM.getId(thisTool).getPath().contains("netherite")) i = 8;
        else if(Registries.ITEM.getId(thisTool).getPath().contains("diamond")) i = 7;
        else if(Registries.ITEM.getId(thisTool).getPath().contains("steel")) i = 6;
        else if(Registries.ITEM.getId(thisTool).getPath().contains("rose")) i = 5;
        else if(Registries.ITEM.getId(thisTool).getPath().contains("iron") ||
                (Registries.ITEM.getId(thisTool).getPath().contains("brass")) ||
                (Registries.ITEM.getId(thisTool).getPath().contains("bronze"))) i = 4;
        else if(Registries.ITEM.getId(thisTool).getPath().contains("gold")) i = 3;
        else if(Registries.ITEM.getId(thisTool).getPath().contains("copper")) i = 2;
        else if(Registries.ITEM.getId(thisTool).getPath().contains("stone") ||
                (Registries.ITEM.getId(thisTool).getPath().contains("deepslate")))  i = 1;

        if (i < 7 && state.isIn(ModTags.Blocks.NEEDS_MINING_LVL_7)) canMine = false;
        else if (i < 6 && state.isIn(ModTags.Blocks.NEEDS_MINING_LVL_6)) canMine = false;
        else if (i < 5 && state.isIn(ModTags.Blocks.NEEDS_MINING_LVL_5)) canMine = false;
        else if (i < 4 && state.isIn(ModTags.Blocks.NEEDS_MINING_LVL_4)) canMine = false;
        else if (i < 3 && state.isIn(ModTags.Blocks.NEEDS_MINING_LVL_3)) canMine = false;
        else if (i < 2 && state.isIn(ModTags.Blocks.NEEDS_MINING_LVL_2)) canMine = false;
        else if (i < 1 && state.isIn(ModTags.Blocks.NEEDS_MINING_LVL_1)) canMine = false;
        else if (!state.isIn(this.effectiveBlocks)) canMine = false;
        info.setReturnValue(canMine);
        info.cancel();
    }

}
