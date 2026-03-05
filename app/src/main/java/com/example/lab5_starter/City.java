package com.example.lab5_starter;

import java.io.Serializable;
import java.util.Objects;

public class City implements Serializable {
    private String name;
    private String province;
    public City() {}
    public City(String name, String province)
    {
        this.name =name;
        this.province= province;
    }
    public String getProvince()
    {
        return province;
    }
    public void setProvince(String province)
    {
        this.province= province;
    }
    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name =name;
    }
    @Override
    public boolean equals(Object o)
    {
        if (this == o)
        {
            return true;
        }
        if (!(o instanceof City))
        {
            return false;
        }
        City city =(City) o;
        return Objects.equals(name, city.name) &&Objects.equals(province, city.province);
    }
    @Override
    public int hashCode() {
        return Objects.hash(name, province);
    }
}