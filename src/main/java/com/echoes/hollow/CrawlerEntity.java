package com.echoes.hollow;

import net.minecraft.entity.EntityType;
import net.minecraft.world.World;

public class CrawlerEntity extends HollowEntity {
    public CrawlerEntity(EntityType<? extends CrawlerEntity> type, World world) {
        super(type, world);
    }

    // Ползает по стенам
    @Override
    public boolean isClimbing() {
        return this.horizontalCollision;
    }
}
