package com.qburst.multithreading;

public class MainThreadClass {
    public static void main(String[] args) {
        System.out.println("=============== Thread class ===============");
        ThreadClassA threadClassA = new ThreadClassA();
        ThreadClassB threadClassB = new ThreadClassB();

        System.out.println(threadClassA.getPriority());

        threadClassB.setPriority(Thread.MAX_PRIORITY-2);

        threadClassA.start();
        threadClassB.start();

        System.out.println("=============== Using Runnable Interface===============");

        Runnable runnableC = new ThreadClassC();
        Runnable runnableD = new ThreadClassD();

        Thread threadClassC = new Thread(runnableC);
        Thread threadClassD = new Thread(runnableD);

        threadClassD.setPriority(Thread.MAX_PRIORITY-3);

        threadClassC.start();
        threadClassD.start();
    }
}
