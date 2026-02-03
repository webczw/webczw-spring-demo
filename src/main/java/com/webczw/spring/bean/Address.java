package com.webczw.spring.bean;

/**
 * 地址信息类，用于表示一个地址的详细信息。
 */
public class Address {
    /**
     * 城市名称
     */
    private String city;

    /**
     * 街道名称
     */
    private String street;

    /**
     * 邮政编码
     */
    private String zipCode;

    /**
     * 获取城市名称
     * @return 城市名称
     */
    public String getCity() {
        return city;
    }

    /**
     * 设置城市名称
     * @param city 城市名称
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * 获取街道名称
     * @return 街道名称
     */
    public String getStreet() {
        return street;
    }

    /**
     * 设置街道名称
     * @param street 街道名称
     */
    public void setStreet(String street) {
        this.street = street;
    }

    /**
     * 获取邮政编码
     * @return 邮政编码
     */
    public String getZipCode() {
        return zipCode;
    }

    /**
     * 设置邮政编码
     * @param zipCode 邮政编码
     */
    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    @Override
    public String toString() {
        return "Address{" +
                "city='" + city + '\'' +
                ", street='" + street + '\'' +
                ", zipCode='" + zipCode + '\'' +
                '}';
    }
}
