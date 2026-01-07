
package com.example.appi;
public class HistoricalStation {

    // Các thuộc tính của lớp HistoricalStation
    private int thingId;               // ID của Thing liên quan
    private int stationId;             // ID của trạm
    private String stationName;        // Tên của trạm
    private String installationDate;   // Ngày lắp đặt của trạm
    private boolean isActive;          // Trạng thái hoạt động của trạm (true: hoạt động, false: không hoạt động)

    // Constructor mặc định (có thể tạo nếu cần thiết)
    public HistoricalStation() {}

    // Getter và Setter cho thingId
    public int getThingId() {
        return thingId;
    }

    public void setThingId(int thingId) {
        this.thingId = thingId;
    }

    // Getter và Setter cho stationId
    public int getStationId() {
        return stationId;
    }

    public void setStationId(int stationId) {
        this.stationId = stationId;
    }

    // Getter và Setter cho stationName
    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    // Getter và Setter cho installationDate
    public String getInstallationDate() {
        return installationDate;
    }

    public void setInstallationDate(String installationDate) {
        this.installationDate = installationDate;
    }

    // Getter và Setter cho isActive
    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    // Phương thức toString() (nếu bạn muốn in thông tin đối tượng)
    @Override
    public String toString() {
        return "HistoricalStation{" +
                "thingId=" + thingId +
                ", stationId=" + stationId +
                ", stationName='" + stationName + '\'' +
                ", installationDate='" + installationDate + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}
