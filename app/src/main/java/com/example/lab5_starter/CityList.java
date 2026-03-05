package com.example.lab5_starter;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class CityList {

    private final ArrayList<City> cities = new ArrayList<>();

    public void addCity(City city) {
        if (city == null) throw new IllegalArgumentException("city cannot be null");
        cities.add(city);
    }

    public boolean hasCity(City city) {
        if (city == null) throw new IllegalArgumentException("city cannot be null");
        return cities.contains(city);
    }
    public void delete(City city) {
        if (city == null) throw new IllegalArgumentException("city cannot be null");
        boolean removed = cities.remove(city);
        if (!removed) throw new NoSuchElementException("City not found");
    }
    public int countCities() {
        return cities.size();
    }
}