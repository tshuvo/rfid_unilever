package com.ga.unilever.rfidscanner.api;

import static kotlinx.coroutines.flow.FlowKt.cache;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    private static RetrofitClient instance = null;

    private RetrofitClient() {

    }

    public static RetrofitClient getClient() {
        if (instance == null) {
            instance = new RetrofitClient();
        }
        return instance;
    }

    public ApiService getApiService() {
        return retrofit().create(ApiService.class);
    }

    //-------------------- FOR ERROR PARSE ONLY --------------------
    public static Retrofit getRetrofit() {
        return retrofit();
    }

    private static Retrofit retrofit() {
        return new Retrofit
                .Builder()
                .baseUrl(ApiUrl.BASE_URL)
                .client(okHttpClient())
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }

    private static OkHttpClient okHttpClient() {
        // Context context = Apps.getAppsContext();
        return new OkHttpClient
                .Builder()
                .callTimeout(40, TimeUnit.SECONDS)
                .connectTimeout(40, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                // .cache(cache(context))
                // .addInterceptor(httpLoggingInterceptor())   //--- used if network off OR on
                // .addNetworkInterceptor(networkInterceptor())   //--- only used when network is on
                // .addInterceptor(offlineInterceptor(context))
                .build();
    }
}
