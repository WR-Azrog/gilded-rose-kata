package com.gildedrose;

import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @Test
    void foo() {
        //PLEASE PUT C8 FRONT OF ITEM CONJURED TO BE TRAITED AS EXPECTED
        Item[] items = new Item[] { new Item("Bannane", 2, 2) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals("Bannane", app.items[0].name);
        System.out.println(app);
        System.out.println(app.items[0].quality);
    }
}
