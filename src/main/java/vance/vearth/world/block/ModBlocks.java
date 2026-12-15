package vance.vearth.world.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import vance.vearth.resources.Identifier.ModBlockIds;
import vance.vearth.world.block.vearth.EchoFlowerBlock;
import vance.vearth.world.block.vearth.EndoseleneHyphaeBlock;
import vance.vearth.world.block.vearth.EndoseleneMyceliumBlock;
import vance.vearth.world.block.vearth.VearthPortalBlock;
import vance.vearth.resources.Identifier.ModBlockItemId;
import vance.vearth.resources.Identifier.ModBlockItemIds;
import vance.vearth.world.fluid.ModFluids;

import java.util.function.Function;

import static net.minecraft.world.level.block.Blocks.*;

public class ModBlocks {
    private static Block register(final ModBlockItemId id, final Function<BlockBehaviour.Properties, Block> factory, final BlockBehaviour.Properties properties) {
        return register(id.block(), factory, properties);
    }
    private static Block registerBlock(final ResourceKey<Block> id, final Function<BlockBehaviour.Properties, Block> factory, final BlockBehaviour.Properties properties) {
        return register(id, factory, properties);
    }

    public static Block register(final ResourceKey<Block> id, final Function<BlockBehaviour.Properties, Block> factory, final BlockBehaviour.Properties properties) {
        Block block = factory.apply(properties.setId(id));
        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static final Block REGOLITH = register(ModBlockItemIds.REGOLITH, (p) ->
            new SandBlock(new ColorRGBA(10000060), p), BlockBehaviour.Properties.of()
            .mapColor(MapColor.SAND)
            .instrument(NoteBlockInstrument.SNARE)
            .strength(0.5F)
            .sound(BlockSoundSets.SAND));

    public static final Block VEARTH_PORTAL = register(
            ModBlockItemIds.VEARTH_PORTAL,
            VearthPortalBlock::new,
            BlockBehaviour.Properties.of().noCollision().randomTicks().strength(-1.0F).sound(BlockSoundSets.GLASS).lightLevel(statex -> 11).pushReaction(PushReaction.IMMOVEABLE)
    );

    public static final Block OPEN_ECHOFLOWER = register(
            ModBlockItemIds.OPEN_ECHOFLOWER,
            p -> new EchoFlowerBlock(EchoFlowerBlock.Type.OPEN, p),
            BlockBehaviour.Properties.of()
                    .mapColor(CREAKING_HEART.defaultMapColor())
                    .noCollision()
                    .instabreak()
                    .sound(BlockSoundSets.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .randomTicks()
                    .pushReaction(PushReaction.POPPED)
    );
    public static final Block CLOSED_ECHOFLOWER = register(
            ModBlockItemIds.CLOSED_ECHOFLOWER,
            p -> new EchoFlowerBlock(EchoFlowerBlock.Type.CLOSED, p),
            BlockBehaviour.Properties.of()
                    .mapColor(PALE_OAK_LEAVES.defaultMapColor())
                    .noCollision()
                    .instabreak()
                    .sound(BlockSoundSets.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .randomTicks()
                    .pushReaction(PushReaction.POPPED)
    );
    public static final Block POTTED_OPEN_ECHOFLOWER = register(
            ModBlockItemIds.POTTED_OPEN_ECHOFLOWER, p -> new FlowerPotBlock(OPEN_EYEBLOSSOM, p), flowerPotProperties().randomTicks()
    );
    public static final Block POTTED_CLOSED_ECHOFLOWER = register(
            ModBlockItemIds.POTTED_CLOSED_ECHOFLOWER, p -> new FlowerPotBlock(CLOSED_EYEBLOSSOM, p), flowerPotProperties().randomTicks()
    );

    public static final Block ENDOSELENE_MYCELIUM = register(
            ModBlockItemIds.ENDOSELENE_MYCELIUM, EndoseleneMyceliumBlock::new, BlockBehaviour.Properties.of().strength(0.35F, 1.0F).sound(BlockSoundSets.SCULK)
    );

    public static final Block ENDOSELENE_HYPHAE = register(
            ModBlockItemIds.ENDOSELENE_HYPHAE,
            EndoseleneHyphaeBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .forceSolidOn()
                    .noCollision()
                    .strength(0.2F)
                    .sound(BlockSoundSets.SCULK_VEIN)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final Block LCL = registerBlock(ModBlockIds.LCL,
            (properties) -> new LiquidBlock(ModFluids.LCL, properties),
            BlockBehaviour.Properties.ofFullCopy(WATER)
    );

    public static void initialize() {}

}
