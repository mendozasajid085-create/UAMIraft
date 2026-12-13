package mx.uami.antojitos.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Comida picante: al terminar de comerla quita medio corazón (1 punto de vida). */
public class PicanteItem extends Item {
	private static final float DANO = 1.0F;

	public PicanteItem(Properties properties) {
		super(properties);
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
		ItemStack result = super.finishUsingItem(stack, level, entity);
		if (level instanceof ServerLevel serverLevel) {
			// Daño mágico: ignora la armadura.
			entity.hurtServer(serverLevel, serverLevel.damageSources().magic(), DANO);
		}
		return result;
	}
}
