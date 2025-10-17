package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable{
    private String city;
    private String province;

    /**
     * Creates a new city with a city name and province name
     * @param city
     *  The name of the city
     * @param province
     *  The name of the province where the city is located
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Obtains the name of the city
     * @return
     * Returns the city in String form
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Obtains the name of the city's province
     * @return
     * Returns the province in String form
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares the name of this city and another City
     * @param o the City to be compared
     * @return
     *  Returns a negative int if this city's name comes before the other city
     *  Returns 0 if this city's name is the same as the other city
     *  Returns a positive int if this city's name comes after the other city
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    };

    /**
     * Compares the names of this city and another to see if they are equal
     * @param o
     *  The second city to compare with
     * @return
     *  Returns true if the second object is a city and has the same name, otherwise false.
     */
    @Override
    public boolean equals(Object o) {
        if (o instanceof City) {
            City city = (City) o;
            return this.city.equals(city.getCityName());
        }
        return false;
    }
}
