package com.ga.unilever.rfidscanner.controller;

import android.widget.Filter;

import com.ga.unilever.rfidscanner.model.AssetRfidModel;

import java.util.ArrayList;
import java.util.Locale;

public class AssetDataFilter extends Filter {
    private final ArrayList<AssetRfidModel> items;
    private final ArrayList<AssetRfidModel> filteredItems;
    private final AssetDataAdapter adapter;

    public AssetDataFilter(ArrayList<AssetRfidModel> items, AssetDataAdapter adapter) {
        this.items = items;
        this.filteredItems = new ArrayList<>(items.size());
        this.adapter = adapter;
    }



    @Override
    protected FilterResults performFiltering(CharSequence charSequence) {
        String filterString = charSequence.toString().toLowerCase(Locale.getDefault());

        filteredItems.clear();
        if (filterString.isEmpty()) {
            filteredItems.addAll(items);
        } else {
            for (AssetRfidModel item : items) {
                if (item.getFieldDetail().getAsset().toLowerCase(Locale.getDefault()).contains(filterString)) {
                    filteredItems.add(item);
                }
            }
        }

        FilterResults filterResults = new FilterResults();
        filterResults.values = filteredItems;
        filterResults.count = filteredItems.size();
        return filterResults;
    }

    @Override
    protected void publishResults(CharSequence charSequence, FilterResults filterResults) {
//        adapter.setFilter((ArrayList<AssetRfidModel>) filterResults.values);
//        adapter.notifyDataSetChanged();
    }
}
