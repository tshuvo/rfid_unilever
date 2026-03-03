package com.ga.unilever.rfidscanner.view;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.ga.unilever.common.CommonService;
import com.ga.unilever.common.LoadingDialog;
import com.ga.unilever.rfidscanner.R;
import com.ga.unilever.rfidscanner.api.RetrofitClient;
import com.ga.unilever.rfidscanner.controller.MultiLocationAdapter;
import com.ga.unilever.rfidscanner.controller.PlantDataAdapter;
import com.ga.unilever.rfidscanner.model.LocationApiBody;
import com.ga.unilever.rfidscanner.model.LocationListResponse;
import com.ga.unilever.rfidscanner.model.MultiSelectLocationDataModel;
import com.ga.unilever.rfidscanner.model.PlantApiBody;
import com.ga.unilever.rfidscanner.model.PlantDataModel;
import com.ga.unilever.rfidscanner.model.PlantListResponse;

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
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

public class CreateAuditActivity extends AppCompatActivity {

    TextView txtSelectPlant, txtSelectLocation;
    ArrayList<PlantDataModel> plantData;
    ArrayList<MultiSelectLocationDataModel> locationData;
    LoadingDialog progressBar;
    String token;
    CommonService commonService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_audit);

        txtSelectLocation = findViewById(R.id.txt_create_audit_select_location );
        txtSelectPlant = findViewById(R.id.txt_create_audit_select_plant );
        commonService = new CommonService(CreateAuditActivity.this);
        token = commonService.getSharedPreferencesValues("loginToken");

        progressBar = new LoadingDialog(CreateAuditActivity.this, false, new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialogInterface) {
                progressBar.cancel();
            }
        });


        txtSelectPlant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        txtSelectLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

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

    private void showPlantDialog(){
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

    private void showDialogForLocation() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.searching_dialog_layout, null);
        builder.setView(dialogView);

        MultiLocationAdapter adapter = new MultiLocationAdapter(this,locationData);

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
                locationData.get(i).toggleChecked();
                adapter.notifyDataSetChanged();
            }
        });

        Button selectButton = dialogView.findViewById(R.id.btn_select);
        selectButton.setVisibility(View.VISIBLE);
        selectButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                StringBuilder selectedLocations = new StringBuilder();
                for (MultiSelectLocationDataModel data : locationData) {
                    if (data.isChecked()) {
                        selectedLocations.append(data.getText()).append(", ");
                    }
                }
                if (selectedLocations.length() > 0) {
                    selectedLocations.setLength(selectedLocations.length() - 2);
                }
                txtSelectLocation.setText(selectedLocations.toString());
                dialog.dismiss();
            }
        });

        Button cancelButton = dialogView.findViewById(R.id.btn_cancel);
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });

        adapter.notifyDataSetChanged();
    }

}