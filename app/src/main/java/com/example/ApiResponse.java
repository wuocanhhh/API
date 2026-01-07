package com.example;

import com.example.appi.Thing;  // Đảm bảo rằng bạn có import đúng package của Thing

import java.util.List;

public class ApiResponse {

    // Biến lưu trữ danh sách các đối tượng Thing
    private List<Thing> things;

    // Getter và Setter
    public List<Thing> getThings() {
        return things;
    }

    public void setThings(List<Thing> things) {
        this.things = things;
    }
}
