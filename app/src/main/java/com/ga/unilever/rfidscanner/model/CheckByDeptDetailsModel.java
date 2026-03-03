package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class CheckByDeptDetailsModel implements Serializable {

    @SerializedName("pCheckByDeptD")
    int pCheckByDeptD;
    @SerializedName("pCheckByDeptM")
    int pCheckByDeptM;
    @SerializedName("pIaM")
    int pIaM;
    @SerializedName("pId")
    int PID;
    @SerializedName("aId")
    int AID;
    @SerializedName("assetSapId")
    String assetSapId;
    @SerializedName("rfid")
    String rfID;
    @SerializedName("location")
    String location;
    @SerializedName("assetLocation")
    String assetLocation;
    @SerializedName("assetDescription")
    String assetDescription;
    @SerializedName("auditStartDate")
    String startDate;
    @SerializedName("auditEndDate")
    String endDate;
    @SerializedName("auditExistanceStatus")
    String auditExitingStatus;
    @SerializedName("auditStatus")
    String auditStatus;
    @SerializedName("comment")
    String comments;
    @SerializedName("pCheckByDeptMNavigation")
    String pCheckByDeptMNavigation;

    public CheckByDeptDetailsModel() {
    }

    public CheckByDeptDetailsModel(int pCheckByDeptD, int pCheckByDeptM, int pIaM, int PID, int AID, String assetSapId, String rfID,
                                   String location, String assetLocation, String assetDescription,
                                   String startDate, String endDate, String auditExitingStatus, String auditStatus, String comments,
                                   String pCheckByDeptMNavigation) {
        this.pCheckByDeptD = pCheckByDeptD;
        this.pCheckByDeptM = pCheckByDeptM;
        this.pIaM = pIaM;
        this.PID = PID;
        this.AID = AID;
        this.assetSapId = assetSapId;
        this.rfID = rfID;
        this.location = location;
        this.assetLocation = assetLocation;
        this.assetDescription = assetDescription;
        this.startDate = startDate;
        this.endDate = endDate;
        this.auditExitingStatus = auditExitingStatus;
        this.auditStatus = auditStatus;
        this.comments = comments;
        this.pCheckByDeptMNavigation = pCheckByDeptMNavigation;
    }

    public int getpCheckByDeptD() {
        return pCheckByDeptD;
    }

    public void setpCheckByDeptD(int pCheckByDeptD) {
        this.pCheckByDeptD = pCheckByDeptD;
    }

    public int getpCheckByDeptM() {
        return pCheckByDeptM;
    }

    public void setpCheckByDeptM(int pCheckByDeptM) {
        this.pCheckByDeptM = pCheckByDeptM;
    }

    public int getpIaM() {
        return pIaM;
    }

    public void setpIaM(int pIaM) {
        this.pIaM = pIaM;
    }

    public int getPID() {
        return PID;
    }

    public void setPID(int PID) {
        this.PID = PID;
    }

    public int getAID() {
        return AID;
    }

    public void setAID(int AID) {
        this.AID = AID;
    }

    public String getAssetSapId() {
        return assetSapId;
    }

    public void setAssetSapId(String assetSapId) {
        this.assetSapId = assetSapId;
    }

    public String getRfID() {
        return rfID;
    }

    public void setRfID(String rfID) {
        this.rfID = rfID;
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

    public String getAssetDescription() {
        return assetDescription;
    }

    public void setAssetDescription(String assetDescription) {
        this.assetDescription = assetDescription;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getAuditExitingStatus() {
        return auditExitingStatus;
    }

    public void setAuditExitingStatus(String auditExitingStatus) {
        this.auditExitingStatus = auditExitingStatus;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getpCheckByDeptMNavigation() {
        return pCheckByDeptMNavigation;
    }

    public void setpCheckByDeptMNavigation(String pCheckByDeptMNavigation) {
        this.pCheckByDeptMNavigation = pCheckByDeptMNavigation;
    }
}
