package com.ga.unilever.rfidscanner.model;

public class PlantApiBody {

    private int pageSize;
    private int pageNumber;
    private SearchTerm searchTerm;

    public PlantApiBody(int pageSize, int pageNumber, SearchTerm searchTerm) {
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

    public SearchTerm getSearchTerm() {
        return searchTerm;
    }

    public void setSearchTerm(SearchTerm searchTerm) {
        this.searchTerm = searchTerm;
    }

    public static class SearchTerm {
        private String planName;

        public SearchTerm(String planName) {
            this.planName = planName;
        }

        public String getPlanName() {
            return planName;
        }

        public void setPlanName(String planName) {
            this.planName = planName;
        }
    }
}
