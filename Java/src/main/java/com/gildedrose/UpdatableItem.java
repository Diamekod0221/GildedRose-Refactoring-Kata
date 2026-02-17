package com.gildedrose;

sealed interface UpdatableItem
    permits AgedBrie, BackstagePass, Conjured, Normal, SulfurasItem {

    UpdatableItem update();

    Item item();

    static UpdatableItem from(Item item) {
        return switch (item.name) {
            case "Aged Brie" -> new AgedBrie(item);
            case "Sulfuras, Hand of Ragnaros" -> new SulfurasItem(item);
            case "Backstage passes to a TAFKAL80ETC concert" -> new BackstagePass(item);
            case "Conjured" -> new Conjured(item);
            default -> new Normal(item);
        };
    }
}

record Normal(Item item) implements UpdatableItem {

    @Override
    public UpdatableItem update() {
        int newSellIn = item.sellIn - 1;
        int newQuality = Math.max(0, item.quality - degradeAmount(newSellIn));

        return new Normal(new Item(item.name, newSellIn, newQuality));
    }

    public static int degradeAmount(int sellIn){
        return sellIn < 0 ? 2 : 1;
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

record Conjured(Item item) implements UpdatableItem {

    @Override
    public UpdatableItem update() {
        int newSellIn = item.sellIn - 1;
        int newQuality = Math.max(0, item.quality - degradeAmount(newSellIn));

        return new Conjured(new Item(item.name, newSellIn, newQuality));
    }

    private static int degradeAmount(int sellIn) {
        return Normal.degradeAmount(sellIn)*2;
    }
}
