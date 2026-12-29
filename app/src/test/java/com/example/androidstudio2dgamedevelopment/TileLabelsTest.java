package com.example.androidstudio2dgamedevelopment;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TileLabelsTest {

    @Test
    public void usesNumbersAndPrefixesUpToTheLastPrefix() {
        assertEquals("", TileLabels.forValue(-1));
        assertEquals("", TileLabels.forValue(GameBoardArray.JOKER_VALUE));
        assertEquals("1", TileLabels.forValue(0));
        assertEquals("512", TileLabels.forValue(9));
        assertEquals("1k", TileLabels.forValue(10));
        assertEquals("512Q", TileLabels.forValue(109));
    }

    @Test
    public void countsWithLettersBeyondTheLastPrefix() {
        assertEquals("AA", TileLabels.forValue(110));
        assertEquals("AB", TileLabels.forValue(111));
        assertEquals("AZ", TileLabels.forValue(135));
        assertEquals("BA", TileLabels.forValue(136));
        assertEquals("ZZ", TileLabels.forValue(785));
        assertEquals("AAA", TileLabels.forValue(786));
    }
}
