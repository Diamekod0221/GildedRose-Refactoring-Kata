package com.gildedrose;

import java.util.Arrays;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality(){
         items = Arrays.stream(items).map(item -> UpdatableItem.from(item).update()).map(UpdatableItem::item).toArray(Item[]::new);
    }
}
