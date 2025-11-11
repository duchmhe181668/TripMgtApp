package com.he181668.trip;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.he181668.trip.adapter.TripAdapter;
import com.he181668.trip.db.TripDatabase;
import com.he181668.trip.model.Trip;
import java.util.List;

public class MainActivity extends AppCompatActivity implements TripAdapter.OnItemClickListener {

    private RecyclerView recyclerView;
    private TripAdapter tripAdapter;
    private TripDatabase tripDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Khởi tạo database
        tripDatabase = TripDatabase.getInstance(this);

        // Khởi tạo RecyclerView và Adapter
        recyclerView = findViewById(R.id.recyclerView);
        tripAdapter = new TripAdapter(this); // `this` vì MainActivity đã implement OnItemClickListener

        // Thiết lập RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(tripAdapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Tải lại dữ liệu mỗi khi màn hình này được quay lại
        // để đảm bảo danh sách luôn được cập nhật sau khi sửa
        loadTrips();
    }

    private void loadTrips() {
        // Lấy dữ liệu từ database và cập nhật cho adapter
        List<Trip> tripList = tripDatabase.tripDao().getAllTrips();
        tripAdapter.setTrips(tripList);
    }

    // Yêu cầu 2: Xử lý khi người dùng click "Edit"
    @Override
    public void onEditClick(Trip trip) {
        Intent intent = new Intent(MainActivity.this, EditTripActivity.class);
        intent.putExtra("TRIP_DATA", trip); // Gửi đối tượng trip qua màn hình Edit
        startActivity(intent);
    }

    // Yêu cầu 4: Xử lý khi người dùng click "Delete"
    @Override
    public void onDeleteClick(final Trip trip) {
        // Hiển thị hộp thoại xác nhận
        new AlertDialog.Builder(this)
                .setTitle("Confirmation")
                .setMessage("Are you sure you want to delete?")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // Yêu cầu 4.1: Xóa trong DB và cập nhật lại danh sách
                        tripDatabase.tripDao().deleteTrip(trip);
                        loadTrips(); // Tải lại danh sách sau khi xóa
                        Toast.makeText(MainActivity.this, "Deleted successfully!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("No", null) // Yêu cầu 4.2: Nhấn "No" thì không làm gì
                .show();
    }
}
