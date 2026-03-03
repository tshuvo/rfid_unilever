package com.ga.unilever.rfidscanner.model;

public class LocationApiBody {

    private int pageSize;
    private int pageNumber;
    private SearchTermLocation searchTerm;

    public LocationApiBody(int pageSize, int pageNumber, SearchTermLocation searchTerm) {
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

    public SearchTermLocation getSearchTerm() {
        return searchTerm;
    }

    public void setSearchTerm(SearchTermLocation searchTerm) {
        this.searchTerm = searchTerm;
    }

    public static class SearchTermLocation {

        private String locationName;
        private String plantName;

        public SearchTermLocation(String locationName, String planName) {
            this.locationName = locationName;
            this.plantName = planName;
        }

        public SearchTermLocation() {
        }

        public String getLocationName() {
            return locationName;
        }

        public void setLocationName(String locationName) {
            this.locationName = locationName;
        }

        public String getPlanName() {
            return plantName;
        }

        public void setPlanName(String planName) {
            this.plantName = planName;
        }
    }
}

