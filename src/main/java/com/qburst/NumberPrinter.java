package com.qburst;

class NumberPrinter {

    private int number = 1;
    private final int max = 10;

    public synchronized void printOdd() throws InterruptedException {

        while (number <= max) {

            while (number % 2 == 0 && number <= max) {
                wait();
            }

            if (number <= max) {
                System.out.println(
                        Thread.currentThread().getName()
                                + " -> " + number
                );

                number++;
                notifyAll();
            }
        }
    }

    public synchronized void printEven() throws InterruptedException {

        while (number <= max) {

            while (number % 2 != 0 && number <= max) {
                wait();
            }

            if (number <= max) {
                System.out.println(
                        Thread.currentThread().getName()
                                + " -> " + number
                );

                number++;
                notifyAll();
            }
        }
    }

    public static void main(String[] args) {

        NumberPrinter printer = new NumberPrinter();

        Thread oddThread = new Thread(
                () -> {
                    try {
                        printer.printOdd();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                },
                "Odd"
        );

        Thread evenThread = new Thread(
                () -> {
                    try {
                        printer.printEven();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                },
                "Even"
        );

        oddThread.start();
        evenThread.start();
    }
}
