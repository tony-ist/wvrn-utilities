package tony.wvrnutilities.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.Container;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import tony.wvrnutilities.WvrnUtilitiesConfig;

/**
 * Empties a container a player breaks right before the block is removed, so its items are not spilled. Only reached
 * once every check and cancellable event of the break has passed. Shulker boxes are left alone: they keep their items
 * in the dropped box rather than spilling them.
 */
@Mixin(ServerPlayerGameMode.class)
public class ServerPlayerGameModeMixin {
	@Shadow
	protected ServerLevel level;

	@Inject(method = "destroyBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;removeBlock(Lnet/minecraft/core/BlockPos;Z)Z"))
	private void wvrnutilities$clearContainer(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
		if (!WvrnUtilitiesConfig.get().disableContainerDrops()) {
			return;
		}
		BlockEntity blockEntity = level.getBlockEntity(pos);
		if (blockEntity instanceof Container container && !(blockEntity instanceof ShulkerBoxBlockEntity)) {
			container.clearContent();
		}
	}
}
