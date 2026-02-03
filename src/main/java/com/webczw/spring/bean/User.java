package com.webczw.spring.bean;

/**
 * 用户信息类，用于表示一个用户的基本信息及其关联的地址信息。
 */
public class User {
    /**
     * 用户姓名
     */
    private String name;

    /**
     * 用户年龄
     */
    private int age;

    /**
     * 用户关联的地址信息
     */
    private Address address;

    /**
     * 获取用户姓名
     * @return 用户姓名
     */
    public String getName() {
        return name;
    }

    /**
     * 设置用户姓名
     * @param name 用户姓名
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取用户年龄
     * @return 用户年龄
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置用户年龄
     * @param age 用户年龄
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * 获取用户关联的地址信息
     * @return 地址信息对象
     */
    public Address getAddress() {
        return address;
    }

    /**
     * 设置用户关联的地址信息
     * @param address 地址信息对象
     */
    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", address=" + address +
                '}';
    }
}
