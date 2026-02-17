package com.gildedrose;

import com.tngtech.jgiven.junit5.ScenarioTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Conjured Item Specification")
class ConjuredItemTest extends
    ScenarioTest<BDDStages.GivenStage,
        BDDStages.WhenStage,
        BDDStages.ThenStage> {

    @Test
    void it_decreases_quality_by_2_before_sell_date() {
        given().a_conjured_item_with_sellIn_and_quality(10, 20);
        when().days_pass(1);
        then().sellIn_is(9).and().quality_is(18);
    }

    @Test
    void it_decreases_quality_by_4_on_sell_date() {
        given().a_conjured_item_with_sellIn_and_quality(0, 20);
        when().days_pass(1);
        then().sellIn_is(-1).and().quality_is(16);
    }

    @Test
    void it_never_goes_negative() {
        given().a_conjured_item_with_sellIn_and_quality(5, 1);
        when().days_pass(3);
        then().quality_is(0);
    }

    @Test
    void it_degrades_twice_as_fast_over_multiple_days() {
        given().a_conjured_item_with_sellIn_and_quality(10, 20);
        when().days_pass(5);
        then().quality_is(10)
            .and().sellIn_is(5);
    }
}
