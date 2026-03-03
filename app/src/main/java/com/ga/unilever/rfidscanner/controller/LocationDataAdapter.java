package com.ga.unilever.rfidscanner.controller;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import com.ga.unilever.rfidscanner.R;
import com.ga.unilever.rfidscanner.model.PlantDataModel;

import java.util.ArrayList;

public class LocationDataAdapter extends BaseAdapter implements Filterable {

    private ArrayList<PlantDataModel> locationDataList;
    private ArrayList<PlantDataModel> filteredDataList;
    private LayoutInflater inflater;
    private LocationDataFilter locationDataFilter;

    public LocationDataAdapter(Context context, ArrayList<PlantDataModel> plantDataList) {
        this.locationDataList = plantDataList;
        this.filteredDataList = new ArrayList<>(plantDataList);
        this.inflater = LayoutInflater.from(context);
        this.locationDataFilter = new LocationDataFilter();
    }

    @Override
    public int getCount() {
        return filteredDataList.size();
    }

    @Override
    public Object getItem(int position) {
        return filteredDataList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.plant_data_item, parent, false);
        }

        TextView textView = convertView.findViewById(R.id.txt_plant_name);
        textView.setText(filteredDataList.get(position).getText());

        return convertView;
    }

    @Override
    public Filter getFilter() {
        return locationDataFilter;
    }

    private class LocationDataFilter extends Filter {

        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            FilterResults results = new FilterResults();

            if (constraint == null || constraint.length() == 0) {
                // No filter applied, return the full list
                results.values = locationDataList;
                results.count = locationDataList.size();
            } else {
                // Perform filtering operation
                ArrayList<PlantDataModel> filteredList = new ArrayList<>();

                for (PlantDataModel data : locationDataList) {
                    if (data.getText().toLowerCase().contains(constraint.toString().toLowerCase())) {
                        filteredList.add(data);
                    }
                }

                results.values = filteredList;
                results.count = filteredList.size();
            }

            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            filteredDataList = (ArrayList<PlantDataModel>) results.values;
            notifyDataSetChanged();
        }
    }
}
