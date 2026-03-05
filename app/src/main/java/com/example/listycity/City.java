package com.example.listycity;

/**
 * This class defines a City object.
 */
public class City implements Comparable {

    private String city;
    private String province;

    /**
     * Constructor for City
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Returns the province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Compare cities by name
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }


}