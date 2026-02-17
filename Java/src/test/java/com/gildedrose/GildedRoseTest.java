package com.gildedrose;

import com.tngtech.jgiven.junit5.ScenarioTest;
import org.junit.jupiter.api.Test;

class GildedRoseTest extends
    ScenarioTest<BDDStages.GivenStage,
        BDDStages.WhenStage,
        BDDStages.ThenStage> {


    @Test
    void normal_item_before_sell_date() {
        given().an_item("Normal Item", 10, 20);
        when().days_pass(1);
        then().quality_is(19).and().sellIn_is(9);
    }

    @Test
    void normal_item_on_sell_date() {
        given().an_item("Normal Item", 0, 20);
        when().days_pass(1);
        then().quality_is(18).and().sellIn_is(-1);
    }

    @Test
    void normal_item_never_negative() {
        given().an_item("Normal Item", 5, 0);
        when().days_pass(1);
        then().quality_is(0);
    }


    @Test
    void aged_brie_increases_before_sell_date() {
        given().an_item("Aged Brie", 10, 20);
        when().days_pass(1);
        then().quality_is(21).and().sellIn_is(9);
    }

    @Test
    void aged_brie_caps_at_50() {
        given().an_item("Aged Brie", 5, 49);
        when().days_pass(1);
        then().quality_is(50);
    }


    @Test
    void sulfuras_never_changes() {
        given().an_item("Sulfuras, Hand of Ragnaros", 10, 80);
        when().days_pass(1);
        then().quality_is(80).and().sellIn_is(10);
    }


    @Test
    void backstage_more_than_10_days() {
        given().an_item("Backstage passes to a TAFKAL80ETC concert", 11, 20);
        when().days_pass(1);
        then().quality_is(21).and().sellIn_is(10);
    }

    @Test
    void backstage_between_6_and_10_days() {
        given().an_item("Backstage passes to a TAFKAL80ETC concert", 7, 20);
        when().days_pass(1);
        then().quality_is(22).and().sellIn_is(6);
    }

    @Test
    void backstage_5_or_less_days() {
        given().an_item("Backstage passes to a TAFKAL80ETC concert", 5, 20);
        when().days_pass(1);
        then().quality_is(23).and().sellIn_is(4);
    }

    @Test
    void backstage_after_concert() {
        given().an_item("Backstage passes to a TAFKAL80ETC concert", 0, 20);
        when().days_pass(1);
        then().quality_is(0).and().sellIn_is(-1);
    }

    @Test
    void backstage_caps_at_50() {
        given().an_item("Backstage passes to a TAFKAL80ETC concert", 5, 49);
        when().days_pass(1);
        then().quality_is(50);
    }

    @Test
    void multiple_items_update_independently() {
        given().multiple_items(
            new Item("Normal Item", 5, 10),
            new Item("Aged Brie", 5, 10),
            new Item("Sulfuras, Hand of Ragnaros", 5, 80),
            new Item("Backstage passes to a TAFKAL80ETC concert", 5, 10)
        );
        when().days_pass(1);
        then().item_at(0).has_quality(9).and_sellIn(4)
            .item_at(1).has_quality(11).and_sellIn(4)
            .item_at(2).has_quality(80).and_sellIn(5)
            .item_at(3).has_quality(13).and_sellIn(4);
    }


    @Test
    void normal_item_over_10_days() {
        given().an_item("Normal Item", 5, 10);
        when().days_pass(10);
        then().quality_is(0).and().sellIn_is(-5);
    }

    @Test
    void aged_brie_over_10_days() {
        given().an_item("Aged Brie", 5, 10);
        when().days_pass(10);
        then().quality_is(25).and().sellIn_is(-5);
    }

    @Test
    void backstage_full_lifecycle() {
        given().an_item("Backstage passes to a TAFKAL80ETC concert", 15, 20);
        when().days_pass(16);
        then().quality_is(0).and().sellIn_is(-1);
    }


    @Test
    void conjured_decreases_quality_by_2_before_sell_date() {
        given().a_conjured_item_with_sellIn_and_quality(10, 20);
        when().days_pass(1);
        then().sellIn_is(9).and().quality_is(18);
    }

    @Test
    void conjured_decreases_quality_by_4_on_sell_date() {
        given().a_conjured_item_with_sellIn_and_quality(0, 20);
        when().days_pass(1);
        then().sellIn_is(-1).and().quality_is(16);
    }

    @Test
    void conjured_never_goes_negative() {
        given().a_conjured_item_with_sellIn_and_quality(5, 1);
        when().days_pass(3);
        then().quality_is(0);
    }

    @Test
    void conjured_degrades_twice_as_fast_over_multiple_days() {
        given().a_conjured_item_with_sellIn_and_quality(10, 20);
        when().days_pass(5);
        then().quality_is(10)
            .and().sellIn_is(5);
    }
}
