package com.example.myapplication;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable {
    private String city;
    private String province;
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name.
     * @return The name of the city.
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Gets the province name.
     * @return The name of the province.
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares the city to another city.
     * @param o The city to compare with.
     * @return The comparison.
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }
}
