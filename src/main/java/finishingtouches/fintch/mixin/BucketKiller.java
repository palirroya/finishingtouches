package finishingtouches.fintch.mixin;

import finishingtouches.fintch.item.ModItems;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Objects;

@Mixin(BucketItem.class)
public abstract class BucketKiller extends Item {
    //kills normal lava buckets AND adds rose bucket functionality!
    //also adds rose buckets

    public BucketKiller(Settings settings) {
        super(settings);
    }

    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    private void lavaMelts(World world, PlayerEntity user, Hand hand, CallbackInfoReturnable<TypedActionResult<ItemStack>> cir) {
        ItemStack stack = user.getStackInHand(hand);
        BlockState state = null;
        BlockHitResult hit;
        BlockPos pos = null;

        //checks if a normal bucket is scooping lava to melt it and cancel the rest of the method
        if (!world.isClient && stack.getItem() == Items.BUCKET) {
            hit = BucketItem.raycast(world, user, RaycastContext.FluidHandling.SOURCE_ONLY);
            pos = hit.getBlockPos();
            state = world.getBlockState(pos);

            if (state != null) {
                if (state.getBlock() == Blocks.LAVA && state.getFluidState().isStill()) {
                    ItemStack meltedBucket = new ItemStack(ModItems.MELTED_BUCKET);
                    if(!user.getInventory().insertStack(meltedBucket)) {user.dropItem(meltedBucket, false);}
                    world.playSound(user, pos,  SoundEvents.BLOCK_FIRE_EXTINGUISH, SoundCategory.BLOCKS, 1.0F, 1.0F);
                    //cir.setReturnValue(TypedActionResult.success(meltedBucket));
                    cir.cancel();
                }
            }
        }
        /*checks if a rose bucket is scooping anything to give it the correct bucket counterpart
        else if (!world.isClient && stack.getItem() == ModItems.ROSE_BUCKET) {
            hit = BucketItem.raycast(world, user, RaycastContext.FluidHandling.SOURCE_ONLY);
            pos = hit.getBlockPos();
            state = world.getBlockState(pos);

            if (state != null) {
                if(state.getFluidState().isStill()) {
                    //checking for lava
                    if(Objects.equals(Registries.BLOCK.getId(state.getBlock()).getPath(), "minecraft:lava")) {
                        ItemStack rb = new ItemStack(ModItems.LAVA_ROSE_BUCKET);
                        if(!user.getInventory().insertStack(rb)) {user.dropItem(rb, false);}
                        cir.cancel();
                    } //checking for water
                    else if(Objects.equals(Registries.BLOCK.getId(state.getBlock()).getPath(), "minecraft:water")) {
                        ItemStack rb = new ItemStack(ModItems.WATER_ROSE_BUCKET);
                        if(!user.getInventory().insertStack(rb)) {user.dropItem(rb, false);}
                        cir.cancel();
                    } //checking for create:chocolate
                    /*else if(Objects.equals(Registries.BLOCK.getId(state.getBlock()).getPath(), "create:chocolate")) {
                        ItemStack rb = new ItemStack(ModItems.CHOCOLATE_ROSE_BUCKET);
                        if(!user.getInventory().insertStack(rb)) {user.dropItem(rb, false);}
                        cir.cancel();
                    }
                    else if(Objects.equals(Registries.BLOCK.getId(state.getBlock()).getPath(), "create:honey")) {
                        ItemStack rb = new ItemStack(ModItems.CHOCOLATE_ROSE_BUCKET);
                        if (!user.getInventory().insertStack(rb)) { user.dropItem(rb, false); }
                        cir.cancel();
                    }
                    else if(Objects.equals(Registries.BLOCK.getId(state.getBlock()).getPath(), "sliceanddice:fertilizer")) {
                        ItemStack rb = new ItemStack(ModItems.FERTILIZER_ROSE_BUCKET);
                        if (!user.getInventory().insertStack(rb)) { user.dropItem(rb, false); }
                        cir.cancel();
                    }
                }
            }
        }*/
    }

}