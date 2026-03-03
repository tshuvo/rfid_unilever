package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class LocationListResponse implements Serializable {
    @SerializedName("items")
    public ArrayList<PlantDataModel> items;

    @SerializedName("totalCount")
    public String totalCount;


}
