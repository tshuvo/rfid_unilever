package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class AuditInternalDetailsModel implements Serializable {

    @SerializedName("pIaD")
    int pIaD;
    @SerializedName("pIaM")
    int pIaM;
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
    @SerializedName("pIaMNavigation")
    String pIaMNavigation;

    public AuditInternalDetailsModel() {
    }

    public AuditInternalDetailsModel(int pIaD, int pIaM, int pId, int aId, String assetSapId, String rfid, String location, String assetLocation,
                                     String assetDescription, String auditStartDate, String auditEndDate,
                                     String auditExistanceStatus, String auditStatus, String comments, String pIaMNavigation) {
        this.pIaD = pIaD;
        this.pIaM = pIaM;
        this.pId = pId;
        this.aId = aId;
        this.assetSapId = assetSapId;
        this.rfid = rfid;
        this.location = location;
        this.assetLocation = assetLocation;
        this.assetDescription = assetDescription;
        this.auditStartDate = auditStartDate;
        this.auditEndDate = auditEndDate;
        this.auditExistanceStatus = auditExistanceStatus;
        this.auditStatus = auditStatus;
        this.comments = comments;
        this.pIaMNavigation = pIaMNavigation;
    }

    public int getpIaD() {
        return pIaD;
    }

    public void setpIaD(int pIaD) {
        this.pIaD = pIaD;
    }

    public int getpIaM() {
        return pIaM;
    }

    public void setpIaM(int pIaM) {
        this.pIaM = pIaM;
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

    public String getpIaMNavigation() {
        return pIaMNavigation;
    }

    public void setpIaMNavigation(String pIaMNavigation) {
        this.pIaMNavigation = pIaMNavigation;
    }
}
