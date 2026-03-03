package com.ga.unilever.rfidscanner.controller;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.TextView;

import com.ga.unilever.rfidscanner.R;
import com.ga.unilever.rfidscanner.model.MultiSelectLocationDataModel;

import java.util.ArrayList;

public class MultiLocationAdapter extends ArrayAdapter<MultiSelectLocationDataModel> {

    private ArrayList<MultiSelectLocationDataModel> locationDataList;
    private LayoutInflater inflater;

    public MultiLocationAdapter(Context context, ArrayList<MultiSelectLocationDataModel> locationDataList) {
        super(context, R.layout.item_multi_location, locationDataList);
        this.locationDataList = locationDataList;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_multi_location, null);
            holder = new ViewHolder();
            holder.textView = convertView.findViewById(R.id.txt_item_multi_location);
            holder.checkBox = convertView.findViewById(R.id.check_box);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.textView.setText(locationDataList.get(position).getText());
        holder.checkBox.setChecked(locationDataList.get(position).isChecked());

        holder.checkBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CheckBox cb = (CheckBox) v;
                MultiSelectLocationDataModel locationData = (MultiSelectLocationDataModel) cb.getTag();
                locationData.setChecked(cb.isChecked());
            }
        });

        holder.checkBox.setTag(locationDataList.get(position));

        return convertView;
    }

    private static class ViewHolder {
        TextView textView;
        CheckBox checkBox;
    }
}
