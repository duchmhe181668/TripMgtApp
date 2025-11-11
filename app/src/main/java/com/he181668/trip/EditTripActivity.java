package com.he181668.trip;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.he181668.trip.db.TripDatabase;
import com.he181668.trip.model.Trip;

public class EditTripActivity extends AppCompatActivity {

    private EditText etTripNo, etTripName, etPrice;
    private Spinner spinnerType;
    private Button btnSave;
    private Toolbar toolbar;

    private TripDatabase tripDatabase;
    private Trip currentTrip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_trip);

        tripDatabase = TripDatabase.getInstance(this);

        // Ánh xạ view
        etTripNo = findViewById(R.id.etTripNo);
        etTripName = findViewById(R.id.etTripName);
        etPrice = findViewById(R.id.etPrice);
        spinnerType = findViewById(R.id.spinnerType);
        btnSave = findViewById(R.id.btnSave);
        toolbar = findViewById(R.id.toolbarEdit);

        // Setup Toolbar
        toolbar.setNavigationOnClickListener(v -> finish()); // Yêu cầu 3: nhấn back thì quay lại

        // Setup Spinner
        setupSpinner();

        // Lấy dữ liệu Trip từ Intent
        currentTrip = (Trip) getIntent().getSerializableExtra("TRIP_DATA");

        // Hiển thị dữ liệu lên form
        if (currentTrip != null) {
            populateData(currentTrip);
        }

        // Xử lý sự kiện click nút Save
        btnSave.setOnClickListener(v -> saveTrip());
    }

    private void setupSpinner() {
        // Yêu cầu h.4 và Screen Description: Type là Dropdown
        String[] types = {"Long", "Short", "Carpooling"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, types);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(adapter);
    }

    private void populateData(Trip trip) {
        etTripNo.setText(trip.getTripNo());
        etTripName.setText(trip.getTripName());
        etPrice.setText(String.valueOf(trip.getPrice()));

        // Chọn đúng giá trị cho Spinner
        ArrayAdapter<String> adapter = (ArrayAdapter<String>) spinnerType.getAdapter();
        int position = adapter.getPosition(trip.getType());
        spinnerType.setSelection(position);
    }

    private void saveTrip() {
        String tripNo = etTripNo.getText().toString().trim();
        String tripName = etTripName.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();
        String type = spinnerType.getSelectedItem().toString();

        // Yêu cầu 1: Validate dữ liệu
        if (!validateInput(tripNo, tripName, priceStr)) {
            return;
        }

        double price = Double.parseDouble(priceStr);

        // Cập nhật thông tin cho đối tượng trip hiện tại
        currentTrip.setTripNo(tripNo);
        currentTrip.setTripName(tripName);
        currentTrip.setPrice(price);
        currentTrip.setType(type);

        // Yêu cầu 1b: Lưu dữ liệu vào DB
        try {
            tripDatabase.tripDao().updateTrip(currentTrip);
            Toast.makeText(this, "Saved successfully!", Toast.LENGTH_SHORT).show();
            finish(); // Lưu xong thì quay về màn hình danh sách
        } catch (Exception e) {
            // Bắt lỗi nếu Trip_No mới bị trùng
            Toast.makeText(this, "Error: Trip No might already exist.", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean validateInput(String tripNo, String tripName, String priceStr) {
        // Validate Trip No
        if (tripNo.isEmpty() || !tripNo.startsWith("T") || tripNo.length() > 10) {
            etTripNo.setError("Trip No must start with T and has max 10 chars");
            return false;
        }

        // Validate Trip Name
        if (tripName.isEmpty()) {
            etTripName.setError("Trip Name is required");
            return false;
        }

        // Validate Price
        if (priceStr.isEmpty()) {
            etPrice.setError("Price is required");
            return false;
        }
        try {
            double price = Double.parseDouble(priceStr);
            if (price <= 0 || price >= 1000) {
                etPrice.setError("Price must be > 0 and < 1000");
                return false;
            }
        } catch (NumberFormatException e) {
            etPrice.setError("Invalid price format");
            return false;
        }

        return true;
    }
}
