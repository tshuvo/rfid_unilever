package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class AuditExternal100DetailsModel implements Serializable {
    @SerializedName("pEa100D")
    int pEa100D;
    @SerializedName("pEa100M")
    int pEa100M;
    @SerializedName("pIaM")
    int pIaM;
    @SerializedName("pId")
    int pID;
    @SerializedName("aId")
    int aID;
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
    String auditStartDate;
    @SerializedName("auditEndDate")
    String auditEndDate;
    @SerializedName("auditExistanceStatus")
    String auditExistanceStatus;
    @SerializedName("auditStatus")
    String auditStatus;
    @SerializedName("comment")
    String comments;
    @SerializedName("pEa100MNavigation")
    String pEa100MNavigation;

    public AuditExternal100DetailsModel() {
    }

    public AuditExternal100DetailsModel(int pEa100D, int pEa100M, int pIaM, int pID, int aID, String assetSapId, String rfID, String location, String assetLocation, String assetDescription,
                                        String auditStartDate, String auditEndDate, String auditExistanceStatus, String auditStatus, String comments, String pEa100MNavigation) {
        this.pEa100D = pEa100D;
        this.pEa100M = pEa100M;
        this.pIaM = pIaM;
        this.pID = pID;
        this.aID = aID;
        this.assetSapId = assetSapId;
        this.rfID = rfID;
        this.location = location;
        this.assetLocation = assetLocation;
        this.assetDescription = assetDescription;
        this.auditStartDate = auditStartDate;
        this.auditEndDate = auditEndDate;
        this.auditExistanceStatus = auditExistanceStatus;
        this.auditStatus = auditStatus;
        this.comments = comments;
        this.pEa100MNavigation = pEa100MNavigation;
    }

    public int getpEa100D() {
        return pEa100D;
    }

    public void setpEa100D(int pEa100D) {
        this.pEa100D = pEa100D;
    }

    public int getpEa100M() {
        return pEa100M;
    }

    public void setpEa100M(int pEa100M) {
        this.pEa100M = pEa100M;
    }

    public int getpIaM() {
        return pIaM;
    }

    public void setpIaM(int pIaM) {
        this.pIaM = pIaM;
    }

    public int getpID() {
        return pID;
    }

    public void setpID(int pID) {
        this.pID = pID;
    }

    public int getaID() {
        return aID;
    }

    public void setaID(int aID) {
        this.aID = aID;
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

    public String getpEa100MNavigation() {
        return pEa100MNavigation;
    }

    public void setpEa100MNavigation(String pEa100MNavigation) {
        this.pEa100MNavigation = pEa100MNavigation;
    }
}
