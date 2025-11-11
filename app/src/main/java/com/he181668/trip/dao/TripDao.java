package com.he181668.trip.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.he181668.trip.model.Trip;
import java.util.List;

@Dao
public interface TripDao {

    // Yêu cầu 3: Sắp xếp tăng dần theo giá
    @Query("SELECT * FROM TripData ORDER BY Price ASC")
    List<Trip> getAllTrips();

    // Thêm một trip, nếu trùng Trip_No thì sẽ báo lỗi (do đã khai báo unique trong Trip.java)
    @Insert(onConflict = OnConflictStrategy.ABORT)
    void insertTrip(Trip trip);

    // Cập nhật trip
    @Update
    void updateTrip(Trip trip);

    // Xóa trip
    @Delete
    void deleteTrip(Trip trip);

    // Dùng để kiểm tra xem DB có rỗng không
    @Query("SELECT COUNT(*) FROM TripData")
    int getTripCount();

    // Yêu cầu i) và yêu cầu 0: Chèn 10 bản ghi mặc định
    // Dữ liệu này được lấy ví dụ theo màn hình Trip List
    @Query("INSERT INTO TripData (Trip_No, Trip_Name, Type, Price) VALUES " +
            "('T2020202', 'Hàng Bãi đến Nghệ An', 'Long', 123)," +
            "('T2020203', 'Phố Huế đến Hạ Long', 'Long', 300)," +
            "('T3030303', 'Nội Bài - Cầu Thăng Long', 'Short', 400)," +
            "('T4040404', 'Hà Nội - Sapa', 'Long', 550)," +
            "('T5050505', 'Đà Nẵng - Hội An', 'Short', 150)," +
            "('T6060606', 'Sài Gòn - Vũng Tàu', 'Carpooling', 200)," +
            "('T7070707', 'Hà Giang Loop', 'Long', 950)," +
            "('T8080808', 'Cần Thơ - Chợ Nổi', 'Short', 80)," +
            "('T9090909', 'Phú Quốc Discovery', 'Long', 850)," +
            "('T1010101', 'City Tour Hà Nội', 'Carpooling', 50)")
    void insertInitialData();
}
