package com.gildedrose

import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.shouldBe

class GildedRoseTest : BehaviorSpec({

    given("a normal item") {
        `when`("before sell date") {
            val items = listOf(Item("Normal Item", 10, 20))
            val app = GildedRose(items)
            app.updateQuality()

            then("quality should decrease by 1") {
                app.items[0].quality shouldBe 19
                app.items[0].sellIn shouldBe 9
            }
        }

        `when`("on sell date") {
            val items = listOf(Item("Normal Item", 0, 20))
            val app = GildedRose(items)
            app.updateQuality()

            then("quality should decrease by 2") {
                app.items[0].quality shouldBe 18
                app.items[0].sellIn shouldBe -1
            }
        }

        `when`("quality is already 0") {
            val items = listOf(Item("Normal Item", 5, 0))
            val app = GildedRose(items)
            app.updateQuality()

            then("quality should never go negative") {
                app.items[0].quality shouldBe 0
            }
        }

        `when`("over 10 days pass") {
            val items = listOf(Item("Normal Item", 5, 10))
            val app = GildedRose(items)
            repeat(10) { app.updateQuality() }

            then("quality should degrade to 0") {
                app.items[0].quality shouldBe 0
                app.items[0].sellIn shouldBe -5
            }
        }
    }

    given("aged brie") {
        `when`("before sell date") {
            val items = listOf(Item("Aged Brie", 10, 20))
            val app = GildedRose(items)
            app.updateQuality()

            then("quality should increase by 1") {
                app.items[0].quality shouldBe 21
                app.items[0].sellIn shouldBe 9
            }
        }

        `when`("quality is at 49") {
            val items = listOf(Item("Aged Brie", 5, 49))
            val app = GildedRose(items)
            app.updateQuality()

            then("quality should cap at 50") {
                app.items[0].quality shouldBe 50
            }
        }

        `when`("over 10 days pass") {
            val items = listOf(Item("Aged Brie", 5, 10))
            val app = GildedRose(items)
            repeat(10) { app.updateQuality() }

            then("quality should continue increasing") {
                app.items[0].quality shouldBe 25
                app.items[0].sellIn shouldBe -5
            }
        }
    }

    given("sulfuras") {
        `when`("a day passes") {
            val items = listOf(Item("Sulfuras, Hand of Ragnaros", 10, 80))
            val app = GildedRose(items)
            app.updateQuality()

            then("quality and sellIn should never change") {
                app.items[0].quality shouldBe 80
                app.items[0].sellIn shouldBe 10
            }
        }
    }

    given("backstage passes") {
        `when`("more than 10 days before concert") {
            val items = listOf(Item("Backstage passes to a TAFKAL80ETC concert", 11, 20))
            val app = GildedRose(items)
            app.updateQuality()

            then("quality should increase by 1") {
                app.items[0].quality shouldBe 21
                app.items[0].sellIn shouldBe 10
            }
        }

        `when`("between 6 and 10 days before concert") {
            val items = listOf(Item("Backstage passes to a TAFKAL80ETC concert", 7, 20))
            val app = GildedRose(items)
            app.updateQuality()

            then("quality should increase by 2") {
                app.items[0].quality shouldBe 22
                app.items[0].sellIn shouldBe 6
            }
        }

        `when`("5 or less days before concert") {
            val items = listOf(Item("Backstage passes to a TAFKAL80ETC concert", 5, 20))
            val app = GildedRose(items)
            app.updateQuality()

            then("quality should increase by 3") {
                app.items[0].quality shouldBe 23
                app.items[0].sellIn shouldBe 4
            }
        }

        `when`("after the concert") {
            val items = listOf(Item("Backstage passes to a TAFKAL80ETC concert", 0, 20))
            val app = GildedRose(items)
            app.updateQuality()

            then("quality should drop to 0") {
                app.items[0].quality shouldBe 0
                app.items[0].sellIn shouldBe -1
            }
        }

        `when`("quality is at 49") {
            val items = listOf(Item("Backstage passes to a TAFKAL80ETC concert", 5, 49))
            val app = GildedRose(items)
            app.updateQuality()

            then("quality should cap at 50") {
                app.items[0].quality shouldBe 50
            }
        }

        `when`("full lifecycle from 15 days") {
            val items = listOf(Item("Backstage passes to a TAFKAL80ETC concert", 15, 20))
            val app = GildedRose(items)
            repeat(16) { app.updateQuality() }

            then("quality should end at 0 after concert") {
                app.items[0].quality shouldBe 0
                app.items[0].sellIn shouldBe -1
            }
        }
    }

    given("conjured items") {
        `when`("before sell date") {
            val items = listOf(Item("Conjured", 10, 20))
            val app = GildedRose(items)
            app.updateQuality()

            then("quality should decrease by 2") {
                app.items[0].sellIn shouldBe 9
                app.items[0].quality shouldBe 18
            }
        }

        `when`("on sell date") {
            val items = listOf(Item("Conjured", 0, 20))
            val app = GildedRose(items)
            app.updateQuality()

            then("quality should decrease by 4") {
                app.items[0].sellIn shouldBe -1
                app.items[0].quality shouldBe 16
            }
        }

        `when`("quality is at 1") {
            val items = listOf(Item("Conjured", 5, 1))
            val app = GildedRose(items)
            repeat(3) { app.updateQuality() }

            then("quality should never go negative") {
                app.items[0].quality shouldBe 0
            }
        }

        `when`("5 days pass") {
            val items = listOf(Item("Conjured", 10, 20))
            val app = GildedRose(items)
            repeat(5) { app.updateQuality() }

            then("quality should degrade twice as fast as normal") {
                app.items[0].quality shouldBe 10
                app.items[0].sellIn shouldBe 5
            }
        }
    }

    given("multiple items") {
        `when`("updating all items") {
            val items = listOf(
                Item("Normal Item", 5, 10),
                Item("Aged Brie", 5, 10),
                Item("Sulfuras, Hand of Ragnaros", 5, 80),
                Item("Backstage passes to a TAFKAL80ETC concert", 5, 10)
            )
            val app = GildedRose(items)
            app.updateQuality()

            then("each item should update independently") {
                app.items[0].quality shouldBe 9
                app.items[0].sellIn shouldBe 4

                app.items[1].quality shouldBe 11
                app.items[1].sellIn shouldBe 4

                app.items[2].quality shouldBe 80
                app.items[2].sellIn shouldBe 5

                app.items[3].quality shouldBe 13
                app.items[3].sellIn shouldBe 4
            }
        }
    }
})
