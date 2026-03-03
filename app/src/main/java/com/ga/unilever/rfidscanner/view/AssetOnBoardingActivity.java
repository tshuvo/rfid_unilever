package com.ga.unilever.rfidscanner.view;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import com.ga.unilever.common.CommonService;
import com.ga.unilever.common.LoadingDialog;
import com.ga.unilever.rfidscanner.R;
import com.ga.unilever.rfidscanner.api.RetrofitClient;
import com.ga.unilever.rfidscanner.controller.AssetDataAdapter;
import com.ga.unilever.rfidscanner.controller.LocationDataAdapter;
import com.ga.unilever.rfidscanner.controller.PlantDataAdapter;
import com.ga.unilever.rfidscanner.model.AssetRfidApiBody;
import com.ga.unilever.rfidscanner.model.AssetRfidListResponse;
import com.ga.unilever.rfidscanner.model.AssetRfidModel;
import com.ga.unilever.rfidscanner.model.LocationApiBody;
import com.ga.unilever.rfidscanner.model.LocationListResponse;
import com.ga.unilever.rfidscanner.model.PlantApiBody;
import com.ga.unilever.rfidscanner.model.PlantDataModel;
import com.ga.unilever.rfidscanner.model.PlantListResponse;
import com.google.gson.Gson;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

public class AssetOnBoardingActivity extends AppCompatActivity {

    TextView txtSelectPlant, txtSelectLocation;
    SearchView edtSearch;
    ImageView btnSearch;
    CommonService commonService;
    ArrayList<PlantDataModel> plantData;
    ArrayList<PlantDataModel> locationData;
    ArrayList<AssetRfidModel> assetData;
    LinearLayout llAssetList, llAssetSearch;
    RecyclerView assetRecyclerView;
    AssetDataAdapter ada;
    LoadingDialog progressBar;
    String token;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_on_boarding);

        llAssetList = findViewById(R.id.ll_asset_list);
        llAssetSearch = findViewById(R.id.ll_search);
        txtSelectLocation = findViewById(R.id.txt_select_location);
        txtSelectPlant = findViewById(R.id.txt_select_plant);
        assetRecyclerView = findViewById(R.id.asset_recyler_view);
//        btnSearch = findViewById(R.id.btn_search);
        edtSearch = findViewById(R.id.edt_search_asset);
        getSupportActionBar().hide();
        edtSearch.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String s) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String s) {
                filter(s);
                return false;
            }
        });
//        btnSearch.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                String searchData = edtSearch.getText().toString();
//                if (searchData.isEmpty()){
//                    Toast.makeText(AssetOnBoardingActivity.this, "Write something to search!", Toast.LENGTH_SHORT).show();
//                    return;
//                }
//
//
//            }
//        });

        assetRecyclerView.setHasFixedSize(true);
        assetRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        commonService = new CommonService(AssetOnBoardingActivity.this);
        token = commonService.getSharedPreferencesValues("loginToken");
        Log.e("token: ", token);
        progressBar = new LoadingDialog(AssetOnBoardingActivity.this, false, new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialogInterface) {
                progressBar.cancel();
            }
        });

        getPlantData();
//        Log.e("plantData: ", plantData.size() + "");
        txtSelectPlant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDialog();
            }
        });

        txtSelectLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDialogForLocation();
            }
        });
    }

    private void filter(String text) {
        // creating a new array list to filter our data.
        ArrayList<AssetRfidModel> filteredlist = new ArrayList<AssetRfidModel>();

        // running a for loop to compare elements.
        for (AssetRfidModel item : assetData) {
            // checking if the entered string matched with any item of our recycler view.
            if (item.getFieldDetail().getAssetDescription().toLowerCase().contains(text.toLowerCase())) {
                // if the item is matched we are
                // adding it to our filtered list.
                filteredlist.add(item);
            }
        }
        ada.filterList(filteredlist);
//        if (filteredlist.isEmpty()) {
//            // if no item is added in filtered list we are
//            // displaying a toast message as no data found.
//            Toast.makeText(this, "No Data Found..", Toast.LENGTH_SHORT).show();
//        } else {
//            // at last we are passing that filtered
//            // list to our adapter class.
//            ada.filterList(filteredlist);
//        }
    }


    /*private void showDialog() {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        AlertDialog dialog = builder.create();

        View dialogView = LayoutInflater.from(this).inflate(R.layout.searching_dialog_layout, null);
        builder.setView(dialogView);

        ArrayList<String> dataList = new ArrayList<>(plantData.size());
        for (PlantDataModel pdm : plantData) {
            dataList.add(pdm.getText());
        }
//        dataList.add("Item 1");
//        dataList.add("Item 2");
//        dataList.add("Item 3");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);

        ListView listView = dialogView.findViewById(R.id.list_view);
        listView.setAdapter(adapter);


        EditText searchBox = dialogView.findViewById(R.id.search_box);
        searchBox.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

// set the positive and negative buttons for the dialog
//        builder.setPositiveButton("OK", (dialog, which) -> {
//            // handle OK button click
//        });
//        builder.setNegativeButton("Cancel", (dialog, which) -> {
//            // handle Cancel button click
//        });

// show the dialog
//        builder.create();
//        builder.show();

        dialog.show();

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                txtSelectPlant.setText(dataList.get(i));


                dialog.dismiss();
            }
        });


    }*/
    private void showDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.searching_dialog_layout, null);
        builder.setView(dialogView);

        PlantDataAdapter adapter = new PlantDataAdapter(this,plantData);

        ListView listView = dialogView.findViewById(R.id.list_view);
        listView.setAdapter(adapter);

        EditText searchBox = dialogView.findViewById(R.id.search_box);
        searchBox.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        AlertDialog dialog = builder.create();

        dialog.show();

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String selectedPlantName = plantData.get(i).getText();
                txtSelectPlant.setText(selectedPlantName);
                getLocationData(selectedPlantName);
                dialog.dismiss();
            }
        });
    }

    private void showDialogForLocation() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.searching_dialog_layout, null);
        builder.setView(dialogView);

        LocationDataAdapter adapter = new LocationDataAdapter(this,locationData);

        ListView listView = dialogView.findViewById(R.id.list_view);
        listView.setAdapter(adapter);

        EditText searchBox = dialogView.findViewById(R.id.search_box);
        searchBox.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        AlertDialog dialog = builder.create();

        dialog.show();

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String selectedLocationName = locationData.get(i).getText();
                txtSelectLocation.setText(selectedLocationName);
                getAssetRfidList(locationData.get(i).getValue());
                dialog.dismiss();
            }
        });
    }

    private void getPlantData() {
        PlantApiBody.SearchTerm st = new PlantApiBody.SearchTerm("");
        PlantApiBody pab = new PlantApiBody(1500, 1, st);
        RetrofitClient.getClient().getApiService().getPlantData(token, pab)
                .toObservable()
                .subscribeOn(Schedulers.io())
                .subscribe(new Observer<PlantListResponse>() {
                    @Override
                    public void onSubscribe(Disposable d) {

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                progressBar.show();
                            }
                        });

                    }

                    @Override
                    public void onNext(PlantListResponse plantListResponse) {

                        if (plantListResponse.items.size() > 0) {
                            plantData = plantListResponse.items;

                        } else {

                        }
                    }

                    @Override
                    public void onError(Throwable e) {
                        Log.e("TAG", e.toString());
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                progressBar.hide();
                            }
                        });
                    }

                    @Override
                    public void onComplete() {

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                progressBar.hide();
                            }
                        });

                    }
                });
    }

    private void getLocationData(String plantName){
        progressBar.show();
        LocationApiBody.SearchTermLocation stl = new LocationApiBody.SearchTermLocation();
        stl.setLocationName("");
        stl.setPlanName(plantName);
        LocationApiBody lab = new LocationApiBody(1500, 1, stl);
        RetrofitClient.getClient().getApiService().getLocationData(token, lab)
                .toObservable()
                .subscribeOn(Schedulers.io())
                .subscribe(new Observer<LocationListResponse>() {
                    @Override
                    public void onSubscribe(Disposable d) {

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {

                            }
                        });

                    }

                    @Override
                    public void onNext(LocationListResponse locationListResponse) {

                        if (locationListResponse.items.size() > 0) {
                            locationData = locationListResponse.items;

                        } else {

                        }
                    }

                    @Override
                    public void onError(Throwable e) {
                        Log.e("TAG", e.toString());
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                progressBar.hide();
                            }
                        });
                    }

                    @Override
                    public void onComplete() {

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                progressBar.hide();
                            }
                        });

                    }
                });
    }

    private void getAssetRfidList(String locationName){
        progressBar.show();
        String[] locationArray = new String[]{locationName};

        AssetRfidApiBody.SearchTerm sta = new AssetRfidApiBody.SearchTerm(locationArray, "");

        AssetRfidApiBody arab = new AssetRfidApiBody(1500, 1, sta);

//
//        String jsonInString = new Gson().toJson(arab);
//        try {
//            JSONObject mJSONObject = new JSONObject(jsonInString);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }

        RetrofitClient.getClient().getApiService().getAssetRfidList(token, arab)
                .toObservable()
                .subscribeOn(Schedulers.io())
                .subscribe(new Observer<AssetRfidListResponse>() {
                    @Override
                    public void onSubscribe(Disposable d) {



                    }

                    @Override
                    public void onNext(AssetRfidListResponse assetRfidListResponse) {

                        if (assetRfidListResponse.items.size() > 0) {
//                            locationData = locationListResponse.items;
                            assetData = assetRfidListResponse.items;

                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    llAssetList.setVisibility(View.VISIBLE);
                                    llAssetSearch.setVisibility(View.VISIBLE);

                                    ada = new AssetDataAdapter(assetData, AssetOnBoardingActivity.this);
                                    assetRecyclerView.setAdapter(ada);
                                }
                            });
                        } else {

                        }
                    }

                    @Override
                    public void onError(Throwable e) {
                        Log.e("TAG", e.toString());
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                progressBar.hide();
                            }
                        });
                    }

                    @Override
                    public void onComplete() {

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                progressBar.hide();
                            }
                        });

                    }
                });
    }

}
