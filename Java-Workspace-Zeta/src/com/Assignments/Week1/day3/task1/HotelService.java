package com.Assignments.Week1.day3.task1;

public class HotelService extends Thread {
    private Hotel hotel;

    public HotelService(Hotel hotel) {
        this.hotel = hotel;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            hotel.roomService();
        }
    }
}
