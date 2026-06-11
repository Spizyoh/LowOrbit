package net.spizyoh.loworbit;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.blocks.BlockStateArgument;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.commands.arguments.coordinates.Vec3Argument;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.spizyoh.loworbit.Movement.MovingBlock;


public class ModCommands {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher,
                                CommandBuildContext buildContext) {

        dispatcher.register(
                Commands.literal("summonMovingBlock")
                        .then(Commands.argument("block", BlockStateArgument.block(buildContext))
                                .then(Commands.argument("pos", Vec3Argument.vec3())
                                        .executes(context -> {
                                            ServerLevel level = context.getSource().getLevel();
                                            BlockState state =
                                                    BlockStateArgument.getBlock(context,    "block").getState();


                                            Vec3 pos =
                                                    Vec3Argument.getVec3(context, "pos");
                                            MovingBlock blockey =
                                                    new MovingBlock(ModEntities.MOVING_BLOCK.get(), level);
                                            System.out.println("B4 setblockState");
                                            blockey.setBlockState(state);
                                            System.out.println("AFTER setblockState");
                                            blockey.moveTo(pos.x, pos.y, pos.z);
                                            level.addFreshEntity(blockey);

                                            return 1;
                                        })
                                )
                        )
        );
    }
}
