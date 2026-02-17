package com.gildedrose

class GildedRose(var items: List<Item>) {

    fun updateQuality() {
        items = items.map { item -> UpdatableItem.from(item).update().item() }
    }

}

