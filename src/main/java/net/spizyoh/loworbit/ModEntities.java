package net.spizyoh.loworbit;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.spizyoh.loworbit.Movement.MovingBlock;

public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, LowOrbit.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<MovingBlock>> MOVING_BLOCK =
            ENTITY_TYPES.register("moving_block", () ->
                    EntityType.Builder.<MovingBlock>of(MovingBlock::new, MobCategory.MISC)
                            .sized(0.98f, 0.98f)
                            .clientTrackingRange(10)
                            .updateInterval(20)
                            .build("moving_block")

            );

}
