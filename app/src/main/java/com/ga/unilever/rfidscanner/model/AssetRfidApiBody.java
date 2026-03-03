package com.ga.unilever.rfidscanner.model;


import java.util.ArrayList;

public class AssetRfidApiBody {
    private int pageSize;
    private int pageNumber;
    private SearchTerm searchTerm;

    public AssetRfidApiBody(int pageSize, int pageNumber,SearchTerm searchTerm) {
        this.pageSize = pageSize;
        this.pageNumber = pageNumber;
        this.searchTerm = searchTerm;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
    }


    public SearchTerm getSearchTermAsset() {
        return searchTerm;
    }

    public void setSearchTermAsset(SearchTerm searchTerm) {
        this.searchTerm = searchTerm;
    }

    public static class SearchTerm {
        private String[] location;
        private String assetDescription;

        public SearchTerm(String[] location, String assetDescription) {
            this.location = location;
            this.assetDescription = assetDescription;
        }

        public String[] getLocation() {
            return location;
        }

        public void setLocation(String[] location) {
            this.location = location;
        }

        public String getAssetDescription() {
            return assetDescription;
        }

        public void setAssetDescription(String assetDescription) {
            this.assetDescription = assetDescription;
        }
    }
}
