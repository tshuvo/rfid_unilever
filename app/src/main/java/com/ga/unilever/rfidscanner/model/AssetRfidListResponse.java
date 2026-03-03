package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class AssetRfidListResponse implements Serializable {

    @SerializedName("items")
    public ArrayList<AssetRfidModel> items;

    @SerializedName("totalCount")
    public String totalCount;

}
