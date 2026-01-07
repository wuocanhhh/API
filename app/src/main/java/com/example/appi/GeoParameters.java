package com.example.appi;

public class GeoParameters {

    // Các thuộc tính của GeoParameters
    private String additionalProp1;  // Thuộc tính bổ sung 1
    private String additionalProp2;  // Thuộc tính bổ sung 2
    private String additionalProp3;  // Thuộc tính bổ sung 3

    // Constructor mặc định
    public GeoParameters() {
    }

    // Constructor với tham số
    public GeoParameters(String additionalProp1, String additionalProp2, String additionalProp3) {
        this.additionalProp1 = additionalProp1;
        this.additionalProp2 = additionalProp2;
        this.additionalProp3 = additionalProp3;
    }

    // Getter và Setter cho additionalProp1
    public String getAdditionalProp1() {
        return additionalProp1;
    }

    public void setAdditionalProp1(String additionalProp1) {
        this.additionalProp1 = additionalProp1;
    }

    // Getter và Setter cho additionalProp2
    public String getAdditionalProp2() {
        return additionalProp2;
    }

    public void setAdditionalProp2(String additionalProp2) {
        this.additionalProp2 = additionalProp2;
    }

    // Getter và Setter cho additionalProp3
    public String getAdditionalProp3() {
        return additionalProp3;
    }

    public void setAdditionalProp3(String additionalProp3) {
        this.additionalProp3 = additionalProp3;
    }

    // Phương thức toString() để in thông tin đối tượng
    public String toString() {
        return "GeoParameters{" +
                "additionalProp1='" + (additionalProp1 != null ? additionalProp1 : "N/A") + '\'' +
                ", additionalProp2='" + (additionalProp2 != null ? additionalProp2 : "N/A") + '\'' +
                ", additionalProp3='" + (additionalProp3 != null ? additionalProp3 : "N/A") + '\'' +
                '}';
    }
}