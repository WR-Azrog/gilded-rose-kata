package com.gildedrose;

import org.junit.jupiter.api.Test;

import javax.swing.*;

import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @Test
    void foo() {
        //PLEASE PUT C8 FRONT OF ITEM CONJURED TO BE TRAITED AS EXPECTED
        Item[] items = new Item[] { new Item("C8_Bannane", 2, 14) };
        GildedRose app = new GildedRose(items);
        Integer currentQuality = app.items[0].quality;
        app.updateQuality();
        assertEquals("C8_Bannane", app.items[0].name);
        System.out.println(app);
        System.out.println(
            "La qualitée de votre "
                + app.items[0].name
                + " est passé de "
                + currentQuality
                + " à -> "
                + app.items[0].quality);
    }
}
