package com.example.lab5_starter;

import org.junit.Before;
import org.junit.Test;

import java.util.NoSuchElementException;

import static org.junit.Assert.*;

public class CityListTest {

    private CityList cityList;

    @Before
    public void setUp() {
        cityList = new CityList();
    }

    @Test
    public void hasCity_returnsTrue_whenEquivalentCityExists() {
        cityList.addCity(new City("Lahore", "Punjab"));
        assertTrue(cityList.hasCity(new City("Lahore", "Punjab")));
    }

    @Test
    public void hasCity_returnsFalse_whenCityMissing() {
        assertFalse(cityList.hasCity(new City("Karachi", "Sindh")));
    }

    @Test
    public void delete_removesCity_whenPresent() {
        cityList.addCity(new City("Islamabad", "ICT"));
        assertEquals(1, cityList.countCities());

        cityList.delete(new City("Islamabad", "ICT"));

        assertEquals(0, cityList.countCities());
        assertFalse(cityList.hasCity(new City("Islamabad", "ICT")));
    }

    @Test(expected = NoSuchElementException.class)
    public void delete_throwsException_whenCityNotPresent() {
        cityList.delete(new City("Peshawar", "KPK"));
    }

    @Test
    public void countCities_returnsCorrectCount() {
        assertEquals(0, cityList.countCities());
        cityList.addCity(new City("Quetta", "Balochistan"));
        cityList.addCity(new City("Multan", "Punjab"));
        assertEquals(2, cityList.countCities());
    }
}