package com.he181668.trip.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.he181668.trip.R;
import com.he181668.trip.model.Trip;
import java.util.ArrayList;
import java.util.List;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.TripViewHolder> {

    private List<Trip> tripList = new ArrayList<>();
    private OnItemClickListener listener;

    // Interface để xử lý sự kiện click
    public interface OnItemClickListener {
        void onEditClick(Trip trip);
        void onDeleteClick(Trip trip);
    }

    public TripAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Tạo view cho mỗi item từ file trip_item.xml
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.trip_item, parent, false);
        return new TripViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        // Lấy trip ở vị trí hiện tại
        Trip currentTrip = tripList.get(position);

        // Điền dữ liệu vào các view
        holder.tvTripIndex.setText(String.valueOf(position + 1));
        holder.tvTripNo.setText(currentTrip.getTripNo());
        holder.tvTripName.setText(currentTrip.getTripName());
        holder.tvTripType.setText(currentTrip.getType());
        holder.tvTripPrice.setText(String.valueOf(currentTrip.getPrice()));

        // Gán sự kiện click cho nút Edit và Delete
        holder.tvEdit.setOnClickListener(v -> listener.onEditClick(currentTrip));
        holder.tvDelete.setOnClickListener(v -> listener.onDeleteClick(currentTrip));
    }

    @Override
    public int getItemCount() {
        return tripList.size();
    }

    // Hàm để cập nhật danh sách trips cho adapter
    public void setTrips(List<Trip> trips) {
        this.tripList = trips;
        notifyDataSetChanged(); // Báo cho RecyclerView cập nhật lại giao diện
    }

    // Lớp ViewHolder để giữ các view của mỗi item
    static class TripViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvTripIndex, tvTripNo, tvTripName, tvTripType, tvTripPrice, tvDelete, tvEdit;

        public TripViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTripIndex = itemView.findViewById(R.id.tvTripIndex);
            tvTripNo = itemView.findViewById(R.id.tvTripNo);
            tvTripName = itemView.findViewById(R.id.tvTripName);
            tvTripType = itemView.findViewById(R.id.tvTripType);
            tvTripPrice = itemView.findViewById(R.id.tvTripPrice);
            tvDelete = itemView.findViewById(R.id.tvDelete);
            tvEdit = itemView.findViewById(R.id.tvEdit);
        }
    }
}
