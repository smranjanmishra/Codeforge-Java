package com.Assignments.Week1.day3.task1;

public class MainEntry {
    public static void main(String[] args) {
        System.out.println("Hotel and Customer Interaction");
        Hotel hotel = new Hotel();
        Customer customer1 = new Customer("Alice", hotel);
        HotelService service = new HotelService(hotel);

        customer1.start();
        service.start();

        try {
            customer1.join();
            service.join();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
