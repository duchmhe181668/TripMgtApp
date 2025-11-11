package com.he181668.trip.db;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.he181668.trip.dao.TripDao;
import com.he181668.trip.model.Trip;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Khai báo database với entity là Trip và version là 1
@Database(entities = {Trip.class}, version = 1, exportSchema = false)
public abstract class TripDatabase extends RoomDatabase {

    // Tên database file theo yêu cầu g)
    private static final String DATABASE_NAME = "TripDatabase";
    private static TripDatabase instance;

    // ExecutorService để chạy các tác vụ database trên một luồng riêng
    private static final ExecutorService databaseWriteExecutor = Executors.newSingleThreadExecutor();

    // Cung cấp DAO cho các lớp khác
    public abstract TripDao tripDao();

    // Singleton Pattern để đảm bảo chỉ có một instance của DB
    public static synchronized TripDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(), TripDatabase.class, DATABASE_NAME)
                    .addCallback(roomCallback) // Thêm callback để chèn dữ liệu ban đầu
                    .allowMainThreadQueries() // Cho phép chạy query trên luồng chính (chỉ dùng cho PE)
                    .build();
        }
        return instance;
    }

    // Callback để thực hiện hành động khi database được tạo
    private static final RoomDatabase.Callback roomCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            // Chạy việc chèn dữ liệu trên một luồng khác
            databaseWriteExecutor.execute(() -> {
                TripDao dao = instance.tripDao();
                // Yêu cầu 0: Nếu DB rỗng, chèn 10 bản ghi
                if (dao.getTripCount() == 0) {
                    dao.insertInitialData();
                }
            });
        }
    };
}
