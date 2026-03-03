package com.ga.unilever.rfidscanner.api;

public interface ApiUrl {

    String BASE_URL = "https://ga.griho.app/api/v1/";
    String AUTH = "Authorization";
    String BEARER = "Bearer ";
    String API_LOGIN = "authentication";
    String ANDROID = "android/";
    String API_LOGOUT = "logout";
    String API_GET_PLANT_LIST = ANDROID+"PaginatedPlanList";
    String API_GET_LOCATION_LIST = ANDROID+"PaginatedLocationList";
    String API_ASSET_RFID_LIST = ANDROID+"PaginatedAssetRfIDList";
    String API_UPDATE_RFID_NUMBER = ANDROID+"UpdateRFIDNumber";
    String API_TABLE_PLANTS = "TblPlants";
}
