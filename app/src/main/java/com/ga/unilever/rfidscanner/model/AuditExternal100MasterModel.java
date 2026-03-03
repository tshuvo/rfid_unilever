package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class AuditExternal100MasterModel implements Serializable {
    @SerializedName("pEa100M")
    int pEa100M;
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
    @SerializedName("tblAuditExternal100Details")
    ArrayList<AuditExternal100DetailsModel> tblAuditExternal100Details;

    public AuditExternal100MasterModel() {
    }

    public AuditExternal100MasterModel(int pEa100M, int pID, int aID, String assetSapId, String rfID, String location, String assetLocation,
                                       String assetDescription, String auditorName, String auditStartDate, String auditEndDate, String auditExistanceStatus,
                                       String auditStatus, String comments, String assetSap, ArrayList<AuditExternal100DetailsModel> tblAuditExternal100Details) {
        this.pEa100M = pEa100M;
        this.pID = pID;
        this.aID = aID;
        this.assetSapId = assetSapId;
        this.rfID = rfID;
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
        this.tblAuditExternal100Details = tblAuditExternal100Details;
    }

    public int getpEa100M() {
        return pEa100M;
    }

    public void setpEa100M(int pEa100M) {
        this.pEa100M = pEa100M;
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

    public ArrayList<AuditExternal100DetailsModel> getTblAuditExternal100Details() {
        return tblAuditExternal100Details;
    }

    public void setTblAuditExternal100Details(ArrayList<AuditExternal100DetailsModel> tblAuditExternal100Details) {
        this.tblAuditExternal100Details = tblAuditExternal100Details;
    }
}
