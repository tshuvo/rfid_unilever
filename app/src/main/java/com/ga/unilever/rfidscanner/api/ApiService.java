package com.ga.unilever.rfidscanner.api;

import static com.ga.unilever.rfidscanner.api.ApiUrl.API_ASSET_RFID_LIST;
import static com.ga.unilever.rfidscanner.api.ApiUrl.API_GET_LOCATION_LIST;
import static com.ga.unilever.rfidscanner.api.ApiUrl.API_GET_PLANT_LIST;
import static com.ga.unilever.rfidscanner.api.ApiUrl.API_LOGIN;
import static com.ga.unilever.rfidscanner.api.ApiUrl.API_TABLE_PLANTS;
import static com.ga.unilever.rfidscanner.api.ApiUrl.API_UPDATE_RFID_NUMBER;
import static com.ga.unilever.rfidscanner.api.ApiUrl.AUTH;

import com.ga.unilever.rfidscanner.model.AssetRfidApiBody;
import com.ga.unilever.rfidscanner.model.AssetRfidListResponse;
import com.ga.unilever.rfidscanner.model.BaseResponse;
import com.ga.unilever.rfidscanner.model.LocationApiBody;
import com.ga.unilever.rfidscanner.model.LocationListResponse;
import com.ga.unilever.rfidscanner.model.LoginBody;
import com.ga.unilever.rfidscanner.model.LoginResponse;
import com.ga.unilever.rfidscanner.model.PlantApiBody;
import com.ga.unilever.rfidscanner.model.PlantListResponse;
import com.ga.unilever.rfidscanner.model.PlantsResponseModel;
import com.ga.unilever.rfidscanner.model.UpdateRfidBody;
import com.ga.unilever.rfidscanner.model.UpdateRfidResponse;

import java.util.List;

import io.reactivex.Flowable;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {
    @Headers("Content-Type: application/json")
    @POST(API_LOGIN)
    Flowable<LoginResponse> getLoginApi(@Body LoginBody body);
//
    @Headers("Content-Type: application/json")
    @POST(API_GET_PLANT_LIST)
    Flowable<PlantListResponse> getPlantData(@Header(AUTH) String token, @Body PlantApiBody body);

    @Headers("Content-Type: application/json")
    @POST(API_GET_LOCATION_LIST)
    Flowable<LocationListResponse> getLocationData(@Header(AUTH) String token, @Body LocationApiBody body);

    @Headers("Content-Type: application/json")
    @POST(API_ASSET_RFID_LIST)
    Flowable<AssetRfidListResponse> getAssetRfidList(@Header(AUTH) String token, @Body AssetRfidApiBody body);

    @Headers("Content-Type: application/json")
    @PUT(API_UPDATE_RFID_NUMBER)
    Flowable<UpdateRfidResponse> updateRfid(@Header(AUTH) String token, @Body UpdateRfidBody body);

    @Headers("Content-Type: application/json")
    @GET(API_TABLE_PLANTS)
    Flowable<List<PlantsResponseModel>> getPlantTable();
//
//
//    @Headers("Content-Type: application/json")
//    @POST(API_MANUAL_INSPECTION + "{qr_data}")
//    Flowable<BaseResponse> saveSingleQuestion(@Header(AUTH) String token, @Body QuestionSaveBodyModel body, @Path("qr_data") String qr_data);
//
//    @Headers("Content-Type: application/json")
//    @POST(API_MANUAL_INSPECTION_SAVE_ALL + "{qr_data}")
//    Flowable<BaseResponse> saveAllQuestion(@Header(AUTH) String token, @Path("qr_data") String qr_data);
}
