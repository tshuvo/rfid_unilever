package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class CheckByDeptMasterModel implements Serializable {

    @SerializedName("pCbdM")
    int PCBDM;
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
    @SerializedName("auditorName")
    String authorName;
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
    @SerializedName("assetSap")
    String assetSap;
    @SerializedName("tblCheckByDeptDetails")
    ArrayList<CheckByDeptDetailsModel> tblCheckByDeptDetails;

    public CheckByDeptMasterModel() {
    }

    public CheckByDeptMasterModel(int PCBDM, int PID, int AID, String assetSapId, String rfID, String location,
                                  String assetLocation, String assetDescription, String authorName, String startDate, String endDate, String auditExitingStatus, String auditStatus,
                                  String comments, String assetSap, ArrayList<CheckByDeptDetailsModel> tblCheckByDeptDetails) {
        this.PCBDM = PCBDM;
        this.PID = PID;
        this.AID = AID;
        this.assetSapId = assetSapId;
        this.rfID = rfID;
        this.location = location;
        this.assetLocation = assetLocation;
        this.assetDescription = assetDescription;
        this.authorName = authorName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.auditExitingStatus = auditExitingStatus;
        this.auditStatus = auditStatus;
        this.comments = comments;
        this.assetSap = assetSap;
        this.tblCheckByDeptDetails = tblCheckByDeptDetails;
    }

    public int getPCBDM() {
        return PCBDM;
    }

    public void setPCBDM(int PCBDM) {
        this.PCBDM = PCBDM;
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

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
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

    public String getAssetSap() {
        return assetSap;
    }

    public void setAssetSap(String assetSap) {
        this.assetSap = assetSap;
    }

    public ArrayList<CheckByDeptDetailsModel> getTblCheckByDeptDetails() {
        return tblCheckByDeptDetails;
    }

    public void setTblCheckByDeptDetails(ArrayList<CheckByDeptDetailsModel> tblCheckByDeptDetails) {
        this.tblCheckByDeptDetails = tblCheckByDeptDetails;
    }
}
