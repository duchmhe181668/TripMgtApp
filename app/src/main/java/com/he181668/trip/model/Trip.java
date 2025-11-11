package com.he181668.trip.model;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import java.io.Serializable;

// Yêu cầu g): Tên bảng là TripData
// Yêu cầu h.3): Trip_No là unique
@Entity(tableName = "TripData", indices = {@Index(value = {"Trip_No"}, unique = true)})
public class Trip implements Serializable {

    // Yêu cầu h.1): Trip_ID là khóa chính, tự động tăng
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "Trip_ID")
    private int tripId;

    // Yêu cầu h.2): Tên chuyến đi
    @ColumnInfo(name = "Trip_Name")
    @NonNull
    private String tripName;

    // Yêu cầu h.3): Mã chuyến đi
    @ColumnInfo(name = "Trip_No")
    @NonNull
    private String tripNo;

    // Yêu cầu h.4): Loại
    @ColumnInfo(name = "Type")
    @NonNull
    private String type;

    // Yêu cầu h.5): Giá
    @ColumnInfo(name = "Price")
    private double price;

    public Trip() {
        // Bắt buộc phải có constructor rỗng cho Room
    }

    // Constructor để tạo đối tượng dễ dàng hơn
    public Trip(@NonNull String tripName, @NonNull String tripNo, @NonNull String type, double price) {
        this.tripName = tripName;
        this.tripNo = tripNo;
        this.type = type;
        this.price = price;
    }

    // --- Getters and Setters ---

    public int getTripId() {
        return tripId;
    }

    public void setTripId(int tripId) {
        this.tripId = tripId;
    }

    @NonNull
    public String getTripName() {
        return tripName;
    }

    public void setTripName(@NonNull String tripName) {
        this.tripName = tripName;
    }

    @NonNull
    public String getTripNo() {
        return tripNo;
    }

    public void setTripNo(@NonNull String tripNo) {
        this.tripNo = tripNo;
    }

    @NonNull
    public String getType() {
        return type;
    }

    public void setType(@NonNull String type) {
        this.type = type;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
