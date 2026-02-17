package com.gildedrose;

import com.tngtech.jgiven.Stage;
import com.tngtech.jgiven.annotation.ExpectedScenarioState;
import com.tngtech.jgiven.annotation.ProvidedScenarioState;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BDDStages {
    static class GivenStage extends Stage<GivenStage> {

        @ProvidedScenarioState
        Item[] items;

        @ProvidedScenarioState
        GildedRose app;

        GivenStage an_item(String name, int sellIn, int quality) {
            items = new Item[]{new Item(name, sellIn, quality)};
            app = new GildedRose(items);
            return self();
        }

        GivenStage multiple_items(Item... items) {
            this.items = items;
            this.app = new GildedRose(items);
            return self();
        }

        GivenStage a_conjured_item_with_sellIn_and_quality(int sellIn, int quality) {
            items = new Item[]{new Item("Conjured", sellIn, quality)};
            app = new GildedRose(items);
            return self();
        }
    }

    static class WhenStage extends Stage<WhenStage> {

        @ExpectedScenarioState
        GildedRose app;

        WhenStage days_pass(int days) {
            for (int i = 0; i < days; i++) {
                app.updateQuality();
            }
            return self();
        }
    }

    static class ThenStage extends Stage<ThenStage> {

        @ExpectedScenarioState
        GildedRose app;

        ThenStage quality_is(int expected) {
            assertEquals(expected, app.items[0].quality);
            return self();
        }

        ThenStage sellIn_is(int expected) {
            assertEquals(expected, app.items[0].sellIn);
            return self();
        }

        ThenStage item_at(int index) {
            current = app.items[index];
            return self();
        }

        private Item current;

        ThenStage has_quality(int expected) {
            assertEquals(expected, current.quality);
            return self();
        }

        ThenStage and_sellIn(int expected) {
            assertEquals(expected, current.sellIn);
            return self();
        }
    }
}


