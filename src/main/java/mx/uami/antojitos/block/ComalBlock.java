package mx.uami.antojitos.block;

import mx.uami.antojitos.registry.ModFoods;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Comal: al usar masa sobre él entrega una tortilla, solo si tiene calor debajo
 * (fuego, fogata encendida o lava).
 */
public class ComalBlock extends Block {
	private static final VoxelShape FORMA = Block.box(1, 0, 1, 15, 2, 15);

	public ComalBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return FORMA;
	}

	/** ¿Hay calor justo debajo del comal? */
	public static boolean tieneFuegoDebajo(Level level, BlockPos pos) {
		BlockPos abajo = pos.below();
		BlockState state = level.getBlockState(abajo);
		return state.is(BlockTags.FIRE)
				|| CampfireBlock.isLitCampfire(state)
				|| level.getFluidState(abajo).is(FluidTags.LAVA);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
			Player player, InteractionHand hand, BlockHitResult hit) {
		if (!stack.is(ModFoods.MASA)) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}

		if (!tieneFuegoDebajo(level, pos)) {
			if (!level.isClientSide()) {
				player.sendOverlayMessage(Component.translatable("block.antojitosuami.comal.frio"));
			}
			return InteractionResult.FAIL;
		}

		if (level instanceof ServerLevel serverLevel) {
			if (!player.hasInfiniteMaterials()) {
				stack.shrink(1);
			}
			// Si no cabe en el inventario, la suelta al suelo.
			player.getInventory().placeItemBackInInventory(new ItemStack(ModFoods.TORTILLA), Prediction.SERVER_ONLY);
			serverLevel.playSound(null, pos, SoundEvents.CAMPFIRE_CRACKLE, SoundSource.BLOCKS, 1.0F, 1.2F);
			serverLevel.sendParticles(ParticleTypes.SMOKE,
					pos.getX() + 0.5, pos.getY() + 0.2, pos.getZ() + 0.5, 6, 0.25, 0.05, 0.25, 0.01);
		}
		return InteractionResult.SUCCESS;
	}
}
