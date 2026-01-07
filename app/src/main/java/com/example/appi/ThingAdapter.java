package com.example.appi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ThingAdapter extends RecyclerView.Adapter<ThingAdapter.ThingViewHolder> {

    private List<Thing> thingList;

    // Constructor
    public ThingAdapter(List<Thing> thingList) {
        this.thingList = thingList;
    }

    @Override
    public ThingViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_thing, parent, false);
        return new ThingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ThingViewHolder holder, int position) {
        Thing thing = thingList.get(position);

        holder.thingName.setText(thing.getNameThing());

        // Hiển thị các thông số địa lý
        String geoParametersText = "Additional Prop 1: " + thing.getGeoParameters().getAdditionalProp1() + "\n" +
                "Additional Prop 2: " + thing.getGeoParameters().getAdditionalProp2() + "\n" +
                "Additional Prop 3: " + thing.getGeoParameters().getAdditionalProp3();
        holder.geoParameters.setText(geoParametersText);

        // Hiển thị thông tin về các HistoricalStation
        StringBuilder historicalStationsText = new StringBuilder("Historical Stations:\n");
        if (thing.getHistoricalStations() != null) {
            for (HistoricalStation station : thing.getHistoricalStations()) {
                historicalStationsText.append("Station Name: ").append(station.getStationName()).append("\n")
                        .append("Installation Date: ").append(station.getInstallationDate()).append("\n")
                        .append("Is Active: ").append(station.isActive() ? "Yes" : "No").append("\n\n");
            }
        } else {
            historicalStationsText.append("No historical stations available.");
        }

        holder.historicalStations.setText(historicalStationsText.toString());
    }

    @Override
    public int getItemCount() {
        return thingList.size();
    }

    // ViewHolder để ánh xạ các view trong item layout
    public static class ThingViewHolder extends RecyclerView.ViewHolder {
        TextView thingName, geoParameters, historicalStations;

        public ThingViewHolder(View itemView) {
            super(itemView);
            thingName = itemView.findViewById(R.id.thingName);
            geoParameters = itemView.findViewById(R.id.geoParameters);
            historicalStations = itemView.findViewById(R.id.historicalStations);
        }
    }
}
