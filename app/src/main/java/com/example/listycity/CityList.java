package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import kotlin.contracts.Returns;

/**
 * This is a class that keeps a list of City objects.
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist.
     * @param city
     *  This is a candidate city to add.
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities.
     * @return
     *  Return the sorted list.
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Checks if given city is found in the CityList
     * @param city
     *  The city to check if there is a match in the list
     * @return
     *  Returns True if a city is found, otherwise False
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes a city if in the list, otherwise throws an exception
     * @param city
     *  The city to remove from the list
     */
    public void delete(City city) {
        if (hasCity(city)) {
            cities.remove(city);
        }
        else {
            throw new IllegalArgumentException();
        }
    }

    /**
     * Returns how many cities are currently in the list.
     * @return
     *  Returns integer representing how many cities are in the list
     */
    public int countCities() {
        return cities.size();
    }
}
