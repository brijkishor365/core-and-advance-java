package com.qburst.employee;

import java.io.*;
import java.util.concurrent.atomic.AtomicInteger;

public class User implements Serializable {

    volatile int count;
    AtomicInteger atomicIntegerCount = new AtomicInteger(10);

    int salary = 1000;

    private String username;
    private transient String password = "DefaultPass";

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    synchronized void increamentUserSalary(int amount) {
        salary = salary + amount;
    }

    public void showUser() {
        synchronized (this) {
            salary = salary + 3000;
        }

        System.out.println("THis User salary increase 3000: and final salary is: " + salary);
    }
}

class UserTest {

    public static void main(String[] args) throws Exception {

        // 1. Create object
        User user = new User();

        System.out.println("Atomic Integer current value get: " + user.atomicIntegerCount.get());
        user.count++;
        user.atomicIntegerCount.incrementAndGet();
        user.atomicIntegerCount.incrementAndGet();


        System.out.println("volatile count: " + user.count);

        System.out.println("Atomic Integer Ingrement: " + user.atomicIntegerCount);
        user.setUsername("Brij");
        user.setPassword("234");

        System.out.println("Before serialization:");
        System.out.println("Username: " + user.getUsername());
        System.out.println("Password: " + user.getPassword());


        // 2. Serialize object
        ObjectOutputStream oos =
                new ObjectOutputStream(
                        new FileOutputStream("user.ser"));

        oos.writeObject(user);
        oos.close();


        // 3. Deserialize object
        ObjectInputStream ois =
                new ObjectInputStream(
                        new FileInputStream("user.ser"));

        User newUser = (User) ois.readObject();
        ois.close();


        // 4. Check values after deserialization
        System.out.println("\nAfter deserialization:");
        System.out.println("Username: " + newUser.getUsername());
        System.out.println("Password: " + newUser.getPassword());

        user.increamentUserSalary(200);
        System.out.println("Synchronized: " + user.salary);

        user.showUser();

    }
}