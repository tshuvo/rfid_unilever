package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class PlantsResponseModel implements Serializable {
    @SerializedName("pId")
    int pID;
    @SerializedName("plnt")
    String plnt;
    @SerializedName("plant")
    String plant;
    @SerializedName("location")
    String location;
    @SerializedName("assetLocation")
    String assetLocation;
    @SerializedName("tblAssetMasters")
    ArrayList<AssetMasterModel> tblAssetMasters;

    public PlantsResponseModel(int pID, String plnt, String plant, String location, String assetLocation, ArrayList<AssetMasterModel> tblAssetMasters) {
        this.pID = pID;
        this.plnt = plnt;
        this.plant = plant;
        this.location = location;
        this.assetLocation = assetLocation;
        this.tblAssetMasters = tblAssetMasters;
    }

    public PlantsResponseModel() {
    }

    public int getpID() {
        return pID;
    }

    public void setpID(int pID) {
        this.pID = pID;
    }

    public String getPlnt() {
        return plnt;
    }

    public void setPlnt(String plnt) {
        this.plnt = plnt;
    }

    public String getPlant() {
        return plant;
    }

    public void setPlant(String plant) {
        this.plant = plant;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getAssetLocation() {
        return assetLocation;
    }

    public void setAssetLocation(String assetLocation) {
        this.assetLocation = assetLocation;
    }

    public ArrayList<AssetMasterModel> getTblAssetMasters() {
        return tblAssetMasters;
    }

    public void setTblAssetMasters(ArrayList<AssetMasterModel> tblAssetMasters) {
        this.tblAssetMasters = tblAssetMasters;
    }
}
