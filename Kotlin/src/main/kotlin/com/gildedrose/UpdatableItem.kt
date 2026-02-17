package com.gildedrose

import kotlin.math.max
import kotlin.math.min

sealed interface UpdatableItem {
    fun update(): UpdatableItem
    fun item(): Item

    companion object {
        fun from(item: Item): UpdatableItem = when (item.name) {
            "Aged Brie" -> AgedBrie(item)
            "Sulfuras, Hand of Ragnaros" -> SulfurasItem(item)
            "Backstage passes to a TAFKAL80ETC concert" -> BackstagePass(item)
            "Conjured" -> Conjured(item)
            else -> Normal(item)
        }
    }
}

data class Normal(private val wrappedItem: Item) : UpdatableItem {
    override fun update(): UpdatableItem {
        val newSellIn = wrappedItem.sellIn - 1
        val newQuality = max(0, wrappedItem.quality - degradeAmount(newSellIn))

        return Normal(Item(wrappedItem.name, newSellIn, newQuality))
    }

    override fun item(): Item = wrappedItem

    companion object {
        fun degradeAmount(sellIn: Int): Int = if (sellIn < 0) 2 else 1
    }
}

data class AgedBrie(private val wrappedItem: Item) : UpdatableItem {
    override fun update(): UpdatableItem {
        val newSellIn = wrappedItem.sellIn - 1
        val increase = if (newSellIn < 0) 2 else 1
        val newQuality = min(50, wrappedItem.quality + increase)

        return AgedBrie(Item(wrappedItem.name, newSellIn, newQuality))
    }

    override fun item(): Item = wrappedItem
}

data class SulfurasItem(private val wrappedItem: Item) : UpdatableItem {
    override fun update(): UpdatableItem = this

    override fun item(): Item = wrappedItem
}

data class BackstagePass(private val wrappedItem: Item) : UpdatableItem {
    override fun update(): UpdatableItem {
        val newSellIn = wrappedItem.sellIn - 1

        if (newSellIn < 0) {
            return BackstagePass(Item(wrappedItem.name, newSellIn, 0))
        }

        val increase = when {
            newSellIn < 5 -> 3
            newSellIn < 10 -> 2
            else -> 1
        }

        val newQuality = min(50, wrappedItem.quality + increase)

        return BackstagePass(Item(wrappedItem.name, newSellIn, newQuality))
    }

    override fun item(): Item = wrappedItem
}

data class Conjured(private val wrappedItem: Item) : UpdatableItem {
    override fun update(): UpdatableItem {
        val newSellIn = wrappedItem.sellIn - 1
        val newQuality = max(0, wrappedItem.quality - degradeAmount(newSellIn))

        return Conjured(Item(wrappedItem.name, newSellIn, newQuality))
    }

    override fun item(): Item = wrappedItem

    companion object {
        private fun degradeAmount(sellIn: Int): Int = Normal.degradeAmount(sellIn) * 2
    }
}
