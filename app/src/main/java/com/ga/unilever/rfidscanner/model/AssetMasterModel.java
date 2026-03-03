package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class AssetMasterModel implements Serializable {
    @SerializedName("aId")
    int aID;
    @SerializedName("class")
    int aClass;
    @SerializedName("assetClass")
    String assetClass;
    @SerializedName("assetSapId")
    String assetSapId;
    @SerializedName("serialNo")
    int serialNo;
    @SerializedName("assetDescription")
    String assetDescription;
    @SerializedName("costCtr")
    String costCtr;
    @SerializedName("ccDescription")
    String ccDescription;
    @SerializedName("department")
    String department;
    @SerializedName("capDate")
    String capDate;
    @SerializedName("baseUnitMeasure")
    String baseUnitMeasure;
    @SerializedName("quantity")
    int quantity;
    @SerializedName("bUn")
    String bUn;
    @SerializedName("plnt")
    String plnt;
    @SerializedName("location")
    String location;
    @SerializedName("assetLocation")
    String assetLocation;
    @SerializedName("ev2")
    String ev2;
    @SerializedName("evaluationGraph2")
    String evaluationGraph2;
    @SerializedName("useYear")
    int useYear;
    @SerializedName("usePerMonth")
    int usePerMonth;
    @SerializedName("oDeptStart")
    String oDeptStart;
    @SerializedName("inventoryNo")
    int inventoryNo;
    @SerializedName("invDate")
    String invDate;
    @SerializedName("room")
    String room;
    @SerializedName("company")
    String company;
    @SerializedName("assetStatus")
    String assetStatus;
    @SerializedName("assetExistingStatus")
    String assetExistingStatus;
    @SerializedName("rfid")
    String rfid;
    @SerializedName("assetSap")
    String assetSap;
    @SerializedName("plntNavigation")
    String plntNavigation;
    @SerializedName("tblAssetDetails")
    ArrayList<AssetDetailsModel> tblAssetDetails;

    public AssetMasterModel() {
    }

    public AssetMasterModel(int aID, int aClass, String assetClass, String assetSapId, int serialNo, String assetDescription, String costCtr,
                            String ccDescription, String department, String capDate, String baseUnitMeasure, int quantity, String bUn, String plnt,
                            String location, String assetLocation, String ev2, String evaluationGraph2, int useYear, int usePerMonth, String oDeptStart,
                            int inventoryNo, String invDate, String room, String company, String assetStatus,
                            String assetExistingStatus, String rfid, String assetSap, String plntNavigation, ArrayList<AssetDetailsModel> tblAssetDetails) {
        this.aID = aID;
        this.aClass = aClass;
        this.assetClass = assetClass;
        this.assetSapId = assetSapId;
        this.serialNo = serialNo;
        this.assetDescription = assetDescription;
        this.costCtr = costCtr;
        this.ccDescription = ccDescription;
        this.department = department;
        this.capDate = capDate;
        this.baseUnitMeasure = baseUnitMeasure;
        this.quantity = quantity;
        this.bUn = bUn;
        this.plnt = plnt;
        this.location = location;
        this.assetLocation = assetLocation;
        this.ev2 = ev2;
        this.evaluationGraph2 = evaluationGraph2;
        this.useYear = useYear;
        this.usePerMonth = usePerMonth;
        this.oDeptStart = oDeptStart;
        this.inventoryNo = inventoryNo;
        this.invDate = invDate;
        this.room = room;
        this.company = company;
        this.assetStatus = assetStatus;
        this.assetExistingStatus = assetExistingStatus;
        this.rfid = rfid;
        this.assetSap = assetSap;
        this.plntNavigation = plntNavigation;
        this.tblAssetDetails = tblAssetDetails;
    }

    public int getaID() {
        return aID;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setaID(int aID) {
        this.aID = aID;
    }

    public int getaClass() {
        return aClass;
    }

    public void setaClass(int aClass) {
        this.aClass = aClass;
    }

    public String getAssetClass() {
        return assetClass;
    }

    public void setAssetClass(String assetClass) {
        this.assetClass = assetClass;
    }

    public String getAssetSapId() {
        return assetSapId;
    }

    public void setAssetSapId(String assetSapId) {
        this.assetSapId = assetSapId;
    }

    public int getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    public String getAssetDescription() {
        return assetDescription;
    }

    public void setAssetDescription(String assetDescription) {
        this.assetDescription = assetDescription;
    }

    public String getCostCtr() {
        return costCtr;
    }

    public void setCostCtr(String costCtr) {
        this.costCtr = costCtr;
    }

    public String getCcDescription() {
        return ccDescription;
    }

    public void setCcDescription(String ccDescription) {
        this.ccDescription = ccDescription;
    }

    public String getCapDate() {
        return capDate;
    }

    public void setCapDate(String capDate) {
        this.capDate = capDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getBaseUnitMeasure() {
        return baseUnitMeasure;
    }

    public void setBaseUnitMeasure(String baseUnitMeasure) {
        this.baseUnitMeasure = baseUnitMeasure;
    }

    public String getbUn() {
        return bUn;
    }

    public void setbUn(String bUn) {
        this.bUn = bUn;
    }

    public String getPlnt() {
        return plnt;
    }

    public void setPlnt(String plnt) {
        this.plnt = plnt;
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

    public String getEv2() {
        return ev2;
    }

    public void setEv2(String ev2) {
        this.ev2 = ev2;
    }

    public String getEvaluationGraph2() {
        return evaluationGraph2;
    }

    public void setEvaluationGraph2(String evaluationGraph2) {
        this.evaluationGraph2 = evaluationGraph2;
    }

    public int getUseYear() {
        return useYear;
    }

    public void setUseYear(int useYear) {
        this.useYear = useYear;
    }

    public int getUsePerMonth() {
        return usePerMonth;
    }

    public void setUsePerMonth(int usePerMonth) {
        this.usePerMonth = usePerMonth;
    }

    public String getoDeptStart() {
        return oDeptStart;
    }

    public void setoDeptStart(String oDeptStart) {
        this.oDeptStart = oDeptStart;
    }

    public int getInventoryNo() {
        return inventoryNo;
    }

    public void setInventoryNo(int inventoryNo) {
        this.inventoryNo = inventoryNo;
    }

    public String getInvDate() {
        return invDate;
    }

    public void setInvDate(String invDate) {
        this.invDate = invDate;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getAssetStatus() {
        return assetStatus;
    }

    public void setAssetStatus(String assetStatus) {
        this.assetStatus = assetStatus;
    }

    public String getAssetExistingStatus() {
        return assetExistingStatus;
    }

    public void setAssetExistingStatus(String assetExistingStatus) {
        this.assetExistingStatus = assetExistingStatus;
    }

    public String getRfid() {
        return rfid;
    }

    public void setRfid(String rfid) {
        this.rfid = rfid;
    }

    public String getAssetSap() {
        return assetSap;
    }

    public void setAssetSap(String assetSap) {
        this.assetSap = assetSap;
    }

    public String getPlntNavigation() {
        return plntNavigation;
    }

    public void setPlntNavigation(String plntNavigation) {
        this.plntNavigation = plntNavigation;
    }

    public ArrayList<AssetDetailsModel> getTblAssetDetails() {
        return tblAssetDetails;
    }

    public void setTblAssetDetails(ArrayList<AssetDetailsModel> tblAssetDetails) {
        this.tblAssetDetails = tblAssetDetails;
    }
}
