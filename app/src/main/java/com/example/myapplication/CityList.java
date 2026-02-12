package com.example.myapplication;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     *      This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     *      Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Checks if the city list contains the city.
     * @param city The city to check if the list contains it.
     * @return True if it contains the list, otherwise false.
     */
    public boolean hasCity(City city) {
        return this.cities.contains(city);
    }

    /**
     * Removes a city from the list.
     * @param city The city to remove.
     */
    public void deleteCity(City city) {
        if (!this.cities.contains(city)) {
            throw new IllegalArgumentException("City not present in the list!");
        }

        this.cities.remove(city);
    }

    /**
     * Determines the number of cities in the list.
     * @return The number of cities in the list.
     */
    public int countCities() {
        return this.cities.size();
    }
}
