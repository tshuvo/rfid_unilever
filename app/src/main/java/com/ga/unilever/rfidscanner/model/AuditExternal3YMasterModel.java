package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class AuditExternal3YMasterModel implements Serializable {
    @SerializedName("pEa3yM")
    int pEa3yM;
    @SerializedName("pId")
    int pId;
    @SerializedName("aId")
    int aId;
    @SerializedName("assetSapId")
    String assetSapId;
    @SerializedName("rfid")
    String rfid;
    @SerializedName("location")
    String location;
    @SerializedName("assetLocation")
    String assetLocation;
    @SerializedName("assetDescription")
    String assetDescription;
    @SerializedName("auditorName")
    String auditorName;
    @SerializedName("auditStartDate")
    String auditStartDate;
    @SerializedName("auditEndDate")
    String auditEndDate;
    @SerializedName("auditExistanceStatus")
    String auditExistanceStatus;
    @SerializedName("auditStatus")
    String auditStatus;
    @SerializedName("comment")
    String comments;
    @SerializedName("assetSap")
    String assetSap;
    @SerializedName("tblAuditExternal3YDetails")
    ArrayList<AuditExternal3YDetailsModel> tblAuditExternal3YDetails;

    public AuditExternal3YMasterModel() {
    }

    public AuditExternal3YMasterModel(int pEa3yM, int pId, int aId, String assetSapId, String rfid, String location, String assetLocation,
                                      String assetDescription, String auditorName, String auditStartDate, String auditEndDate, String auditExistanceStatus,
                                      String auditStatus, String comments, String assetSap, ArrayList<AuditExternal3YDetailsModel> tblAuditExternal3YDetails) {
        this.pEa3yM = pEa3yM;
        this.pId = pId;
        this.aId = aId;
        this.assetSapId = assetSapId;
        this.rfid = rfid;
        this.location = location;
        this.assetLocation = assetLocation;
        this.assetDescription = assetDescription;
        this.auditorName = auditorName;
        this.auditStartDate = auditStartDate;
        this.auditEndDate = auditEndDate;
        this.auditExistanceStatus = auditExistanceStatus;
        this.auditStatus = auditStatus;
        this.comments = comments;
        this.assetSap = assetSap;
        this.tblAuditExternal3YDetails = tblAuditExternal3YDetails;
    }

    public int getpEa3yM() {
        return pEa3yM;
    }

    public void setpEa3yM(int pEa3yM) {
        this.pEa3yM = pEa3yM;
    }

    public int getpId() {
        return pId;
    }

    public void setpId(int pId) {
        this.pId = pId;
    }

    public int getaId() {
        return aId;
    }

    public void setaId(int aId) {
        this.aId = aId;
    }

    public String getAssetSapId() {
        return assetSapId;
    }

    public void setAssetSapId(String assetSapId) {
        this.assetSapId = assetSapId;
    }

    public String getRfid() {
        return rfid;
    }

    public void setRfid(String rfid) {
        this.rfid = rfid;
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

    public String getAuditorName() {
        return auditorName;
    }

    public void setAuditorName(String auditorName) {
        this.auditorName = auditorName;
    }

    public String getAuditStartDate() {
        return auditStartDate;
    }

    public void setAuditStartDate(String auditStartDate) {
        this.auditStartDate = auditStartDate;
    }

    public String getAuditEndDate() {
        return auditEndDate;
    }

    public void setAuditEndDate(String auditEndDate) {
        this.auditEndDate = auditEndDate;
    }

    public String getAuditExistanceStatus() {
        return auditExistanceStatus;
    }

    public void setAuditExistanceStatus(String auditExistanceStatus) {
        this.auditExistanceStatus = auditExistanceStatus;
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

    public ArrayList<AuditExternal3YDetailsModel> getTblAuditExternal3YDetails() {
        return tblAuditExternal3YDetails;
    }

    public void setTblAuditExternal3YDetails(ArrayList<AuditExternal3YDetailsModel> tblAuditExternal3YDetails) {
        this.tblAuditExternal3YDetails = tblAuditExternal3YDetails;
    }
}
