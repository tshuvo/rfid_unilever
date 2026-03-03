package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class AssetDetailsModel {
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
    @SerializedName("quantity")
    int quantity;
    @SerializedName("baseUnitMeasure")
    String baseUnitMeasure;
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
    @SerializedName("aIdDetail")
    String aIdDetail;
    @SerializedName("serialNoNavigation")
    String serialNoNavigation;
    @SerializedName("tblAssetMasters")
    ArrayList<AssetMasterModel> tblAssetMasters;
    @SerializedName("tblAuditExternal100Masters")
    ArrayList<AuditExternal100MasterModel> tblAuditExternal100Masters;
    @SerializedName("tblAuditExternal3YMasters")
    ArrayList<AuditExternal3YMasterModel> tblAuditExternal3YMasters;
    @SerializedName("tblAuditInternalMasters")
    ArrayList<AuditInternalMasterModel> tblAuditInternalMasters;
    @SerializedName("tblCheckByDeptMasters")
    ArrayList<CheckByDeptMasterModel> tblCheckByDeptMasters;



    public AssetDetailsModel() {
    }

    public AssetDetailsModel(int aID, int aClass, String assetClass, String assetSapId, int serialNo, String assetDescription, String costCtr,
                             String ccDescription, String department, String capDate, int quantity, String baseUnitMeasure, String bUn, String plnt,
                             String location, String assetLocation, String ev2, String evaluationGraph2, int useYear, int usePerMonth, String oDeptStart,
                             int inventoryNo, String invDate, String room, String company, String assetStatus, String assetExistingStatus, String rfid,
                             String aIdDetail, String serialNoNavigation, ArrayList<AssetMasterModel> tblAssetMasters,
                             ArrayList<AuditExternal100MasterModel> tblAuditExternal100Masters, ArrayList<AuditExternal3YMasterModel> tblAuditExternal3YMasters,
                             ArrayList<AuditInternalMasterModel> tblAuditInternalMasters, ArrayList<CheckByDeptMasterModel> tblCheckByDeptMasters) {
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
        this.quantity = quantity;
        this.baseUnitMeasure = baseUnitMeasure;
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
        this.aIdDetail = aIdDetail;
        this.serialNoNavigation = serialNoNavigation;
        this.tblAssetMasters = tblAssetMasters;
        this.tblAuditExternal100Masters = tblAuditExternal100Masters;
        this.tblAuditExternal3YMasters = tblAuditExternal3YMasters;
        this.tblAuditInternalMasters = tblAuditInternalMasters;
        this.tblCheckByDeptMasters = tblCheckByDeptMasters;
    }

    public int getaID() {
        return aID;
    }

    public void setaID(int aID) {
        this.aID = aID;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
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

    public String getaIdDetail() {
        return aIdDetail;
    }

    public void setaIdDetail(String aIdDetail) {
        this.aIdDetail = aIdDetail;
    }

    public String getSerialNoNavigation() {
        return serialNoNavigation;
    }

    public void setSerialNoNavigation(String serialNoNavigation) {
        this.serialNoNavigation = serialNoNavigation;
    }

    public ArrayList<AssetMasterModel> getTblAssetMasters() {
        return tblAssetMasters;
    }

    public void setTblAssetMasters(ArrayList<AssetMasterModel> tblAssetMasters) {
        this.tblAssetMasters = tblAssetMasters;
    }

    public ArrayList<AuditExternal100MasterModel> getTblAuditExternal100Masters() {
        return tblAuditExternal100Masters;
    }

    public void setTblAuditExternal100Masters(ArrayList<AuditExternal100MasterModel> tblAuditExternal100Masters) {
        this.tblAuditExternal100Masters = tblAuditExternal100Masters;
    }

    public ArrayList<AuditExternal3YMasterModel> getTblAuditExternal3YMasters() {
        return tblAuditExternal3YMasters;
    }

    public void setTblAuditExternal3YMasters(ArrayList<AuditExternal3YMasterModel> tblAuditExternal3YMasters) {
        this.tblAuditExternal3YMasters = tblAuditExternal3YMasters;
    }

    public ArrayList<AuditInternalMasterModel> getTblAuditInternalMasters() {
        return tblAuditInternalMasters;
    }

    public void setTblAuditInternalMasters(ArrayList<AuditInternalMasterModel> tblAuditInternalMasters) {
        this.tblAuditInternalMasters = tblAuditInternalMasters;
    }

    public ArrayList<CheckByDeptMasterModel> getTblCheckByDeptMasters() {
        return tblCheckByDeptMasters;
    }

    public void setTblCheckByDeptMasters(ArrayList<CheckByDeptMasterModel> tblCheckByDeptMasters) {
        this.tblCheckByDeptMasters = tblCheckByDeptMasters;
    }
}
