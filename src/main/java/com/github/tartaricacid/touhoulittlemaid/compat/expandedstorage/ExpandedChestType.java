package com.github.tartaricacid.touhoulittlemaid.compat.expandedstorage;

import com.github.tartaricacid.touhoulittlemaid.api.bauble.IChestType;
import com.github.tartaricacid.touhoulittlemaid.inventory.chest.ChestManager;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;

public final class ExpandedChestType implements IChestType {
    private static final String EXPANDED_CHEST_ID = "expandedstorage";

    private static boolean isTransferStorage(BlockEntity chest) {
        if (chest == null || chest.getLevel() == null) {
            return false;
        }
        return ItemStorage.SIDED.find(chest.getLevel(), chest.getBlockPos(), chest.getBlockState(), chest, null) != null;
    }

    public static void register(ChestManager manager) {
        if (FabricLoader.getInstance().isModLoaded(EXPANDED_CHEST_ID)) {
            manager.add(new ExpandedChestType());
        }
    }

    @Override
    public boolean isChest(BlockEntity chest) {
        if (!FabricLoader.getInstance().isModLoaded(EXPANDED_CHEST_ID)) {
            return false;
        }
        return isTransferStorage(chest);
    }

    @Override
    public boolean canOpenByPlayer(BlockEntity chest, Player player) {
        if (!FabricLoader.getInstance().isModLoaded(EXPANDED_CHEST_ID)) {
            return false;
        }
        return isTransferStorage(chest);
    }

    @Override
    public int getOpenCount(BlockGetter level, BlockPos pos, BlockEntity chest) {
        if (!FabricLoader.getInstance().isModLoaded(EXPANDED_CHEST_ID) || !isTransferStorage(chest)) {
            return DENY_COUNT;
        }
        return ALLOW_COUNT;
    }
}
