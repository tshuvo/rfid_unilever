package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class PlantListResponse implements Serializable {
    @SerializedName("items")
    public ArrayList<PlantDataModel> items;

}
