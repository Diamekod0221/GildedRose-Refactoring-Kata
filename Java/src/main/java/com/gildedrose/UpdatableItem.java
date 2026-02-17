package com.gildedrose;

sealed interface UpdatableItem
    permits Normal, AgedBrie, SulfurasItem, BackstagePass {

    UpdatableItem update();

    Item item();

    static UpdatableItem from(Item item) {
        return switch (item.name) {
            case "Aged Brie" -> new AgedBrie(item);
            case "Sulfuras, Hand of Ragnaros" -> new SulfurasItem(item);
            case "Backstage passes to a TAFKAL80ETC concert" -> new BackstagePass(item);
            default -> new Normal(item);
        };
    }
}

record Normal(Item item) implements UpdatableItem {

    @Override
    public UpdatableItem update() {
        int newSellIn = item.sellIn - 1;
        int degrade = newSellIn < 0 ? 2 : 1;
        int newQuality = Math.max(0, item.quality - degrade);

        return new Normal(new Item(item.name, newSellIn, newQuality));
    }
}

record AgedBrie(Item item) implements UpdatableItem {

    @Override
    public UpdatableItem update() {
        int newSellIn = item.sellIn - 1;
        int increase = newSellIn < 0 ? 2 : 1;
        int newQuality = Math.min(50, item.quality + increase);

        return new AgedBrie(new Item(item.name, newSellIn, newQuality));
    }
}

record SulfurasItem(Item item) implements UpdatableItem {

    @Override
    public UpdatableItem update() {
        return this;
    }
}

record BackstagePass(Item item) implements UpdatableItem {

    @Override
    public UpdatableItem update() {
        int newSellIn = item.sellIn - 1;

        if (newSellIn < 0) {
            return new BackstagePass(new Item(item.name, newSellIn, 0));
        }

        int increase =
            (newSellIn < 5) ? 3 :
                (newSellIn < 10) ? 2 :
                    1;

        int newQuality = Math.min(50, item.quality + increase);

        return new BackstagePass(new Item(item.name, newSellIn, newQuality));
    }
}
