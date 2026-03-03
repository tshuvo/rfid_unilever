package com.ga.unilever.rfidscanner.controller;

import static android.content.Context.AUDIO_SERVICE;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.AsyncTask;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.recyclerview.widget.RecyclerView;

import com.ga.unilever.common.CommonService;
import com.ga.unilever.rfidscanner.R;
import com.ga.unilever.rfidscanner.api.RetrofitClient;
import com.ga.unilever.rfidscanner.model.AssetRfidListResponse;
import com.ga.unilever.rfidscanner.model.AssetRfidModel;
import com.ga.unilever.rfidscanner.model.FieldDetailModel;
import com.ga.unilever.rfidscanner.model.LocationApiBody;
import com.ga.unilever.rfidscanner.model.UpdateRfidBody;
import com.ga.unilever.rfidscanner.model.UpdateRfidResponse;
import com.ga.unilever.rfidscanner.view.AssetOnBoardingActivity;
import com.ga.unilever.rfidscanner.view.HomeActivity;
import com.rscja.deviceapi.RFIDWithUHFUART;
import com.rscja.deviceapi.entity.UHFTAGInfo;

import java.util.ArrayList;
import java.util.HashMap;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

public class AssetDataAdapter extends RecyclerView.Adapter<AssetDataAdapter.CustomViewHolder> {
    public RFIDWithUHFUART mReader;
    public UHFTAGInfo uhftagInfo = new UHFTAGInfo();
    HashMap<Integer, Integer> soundMap = new HashMap<Integer, Integer>();
    private AudioManager am;
    private SoundPool soundPool;
    private float volumnRatio;
    protected ActionBar mActionBar;
    private ArrayList<AssetRfidModel> itemList;
    private Context mContext;
    CommonService commonService;
    String token;

    public AssetDataAdapter(ArrayList<AssetRfidModel> itemList, Context mContext) {
        this.itemList = itemList;
        this.mContext = mContext;
        initSound();
        initUHF();

        commonService = new CommonService(mContext);
        token = commonService.getSharedPreferencesValues("loginToken");
    }

    @NonNull
    @Override
    public CustomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_asset_list, parent, false);
        return new CustomViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull CustomViewHolder holder, int position) {
        AssetRfidModel item = itemList.get(position);
        holder.sapIdTextView.setText(item.getAssetSapId());
        FieldDetailModel fdm = item.getFieldDetail();
        holder.snTextView.setText(fdm.getSn());
        holder.assetNameTextView.setText(fdm.getAsset());
        holder.assetLocTextView.setText(fdm.getAssetDescription());
        if (item.getRfidNumber().isEmpty()){
            holder.rfidTagTextView.setText("Scan");
            holder.rfidTagTextView.setTextSize(25);
            holder.rfidTagTextView.setTextColor(Color.BLUE);
            holder.rfidTagTextView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Toast.makeText(view.getContext(), "scan ok!", Toast.LENGTH_SHORT).show();
                    uhftagInfo = mReader.inventorySingleTag();
                    if (uhftagInfo != null) {
                        String tid = uhftagInfo.getTid();
                        String epc = uhftagInfo.getEPC();

                        String user = uhftagInfo.getUser();
                        playSound(1);
                        holder.rfidTagTextView.setText(epc);
                        long id = Long.parseLong(item.getId());
                        long fieldDetailId = Long.parseLong(item.getFieldDetailId());
                        rfIdFoundDialog(id, fieldDetailId, epc, item.getReason(), item.getStatus(), item.getComment());

                        Toast.makeText(mContext, "found : "+ epc, Toast.LENGTH_SHORT).show();
                    }else{
                        playSound(2);
                        Toast.makeText(mContext, "Not found!!", Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }else {
            holder.rfidTagTextView.setText(item.getRfidNumber());
        }

    }

    public void filterList(ArrayList<AssetRfidModel> filterList){
        itemList = filterList;
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public void setFilter(ArrayList<AssetRfidModel> values) {
    }

    public class CustomViewHolder extends RecyclerView.ViewHolder {
        public TextView sapIdTextView, snTextView, assetNameTextView, assetLocTextView, rfidTagTextView;

        public CustomViewHolder(View view) {
            super(view);
            sapIdTextView = view.findViewById(R.id.sap_id_text_view);
            snTextView = view.findViewById(R.id.sn_text_view);
            assetNameTextView = view.findViewById(R.id.asset_name_text_view);
            assetLocTextView = view.findViewById(R.id.asset_loc_text_view);
            rfidTagTextView = view.findViewById(R.id.rfid_tag_text_view);
        }
    }

//    public void setFilter(Filter filter) {
//        this.filter = filter;
//    }

    public void playSound(int id) {
        float audioMaxVolume = am.getStreamMaxVolume(AudioManager.STREAM_MUSIC); // 返回当前AudioManager对象的最大音量值
        float audioCurrentVolume = am.getStreamVolume(AudioManager.STREAM_MUSIC);// 返回当前AudioManager对象的音量值
        volumnRatio = audioCurrentVolume / audioMaxVolume;
        try {
            soundPool.play(soundMap.get(id), volumnRatio, // 左声道音量
                    volumnRatio, // 右声道音量
                    1, // 优先级，0为最低
                    0, // 循环次数，0不循环，-1永远循环
                    1 // 回放速度 ，该值在0.5-2.0之间，1为正常速度
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void initUHF() {

//        mActionBar = mContext.getSupportActionBar();
//        mActionBar.setDisplayShowTitleEnabled(true);
//        mActionBar.setDisplayShowHomeEnabled(true);
//        mActionBar.setDisplayHomeAsUpEnabled(true);
//        mActionBar.setNavigationMode(ActionBar.NAVIGATION_MODE_TABS);
        try {
            mReader = RFIDWithUHFUART.getInstance();
        } catch (Exception ex) {

//            toastMessage(ex.getMessage());
            return;
        }

        if (mReader != null) {
            new InitTask().execute();
        }
    }

    public class InitTask extends AsyncTask<String, Integer, Boolean> {
        ProgressDialog mypDialog;

        @Override
        protected Boolean doInBackground(String... params) {
            // TODO Auto-generated method stub

            return mReader.init();
        }

        @Override
        protected void onPostExecute(Boolean result) {
            super.onPostExecute(result);
            mypDialog.cancel();
            if (!result) {
                Toast.makeText(mContext, "init fail", Toast.LENGTH_SHORT).show();
            }
        }

        @Override
        protected void onPreExecute() {
            // TODO Auto-generated method stub
            super.onPreExecute();
            mypDialog = new ProgressDialog(mContext);
            mypDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
            mypDialog.setMessage("wait for configuring device.");
            mypDialog.setCanceledOnTouchOutside(false);
            mypDialog.show();
        }
    }


    private void initSound() {
        soundPool = new SoundPool(10, AudioManager.STREAM_MUSIC, 5);
        soundMap.put(1, soundPool.load(mContext, R.raw.barcodebeep, 1));
        soundMap.put(2, soundPool.load(mContext, R.raw.serror, 1));
        am = (AudioManager) mContext.getSystemService(AUDIO_SERVICE);// 实例化AudioManager对象
    }

    private void releaseSoundPool() {
        if(soundPool != null) {
            soundPool.release();
            soundPool = null;
        }
    }

    @Override
    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        releaseSoundPool();
    }

    private void updateRfidNumber(long id, long fieldDetailId, String rfidNumber, String reason,
                                  String status, String comments){
        UpdateRfidBody urb = new UpdateRfidBody(id, fieldDetailId, rfidNumber, reason, status, comments);
        RetrofitClient.getClient().getApiService().updateRfid(token, urb)
                .toObservable()
                .subscribeOn(Schedulers.io())
                .subscribe(new Observer<UpdateRfidResponse>() {
                    @Override
                    public void onSubscribe(Disposable d) {

                    }

                    @Override
                    public void onNext(UpdateRfidResponse updateRfidResponse) {
                        if (updateRfidResponse.isSuccess()){
                            Toast.makeText(mContext, updateRfidResponse.getMessage(), Toast.LENGTH_SHORT).show();
                        }else{
                            Toast.makeText(mContext, "Sorry! RFID sycn failed!", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onError(Throwable e) {
                        Log.e("TAG", e.toString());
//                        mContext.runOnUiThread(new Runnable() {
//                            @Override
//                            public void run() {
//                                progressBar.hide();
//                            }
//                        });
                    }

                    @Override
                    public void onComplete() {
//
//                        runOnUiThread(new Runnable() {
//                            @Override
//                            public void run() {
//                                progressBar.hide();
//                            }
//                        });

                    }
                });

    }

    private void rfIdFoundDialog(long id, long fieldDetailId, String rfidNumber, String reason,
                                 String status, String comments){
        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
        builder.setTitle("Are you Sure?");
        builder.setMessage("Is this the RFID you want to TAG?");
        builder.setCancelable(false);
        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                updateRfidNumber(id, fieldDetailId, rfidNumber,reason,status,comments);
            }
        });

        builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                Toast.makeText(mContext, "Scan again!", Toast.LENGTH_SHORT).show();
                dialogInterface.cancel();
            }
        });

        AlertDialog ad = builder.create();
        ad.show();
    }
}