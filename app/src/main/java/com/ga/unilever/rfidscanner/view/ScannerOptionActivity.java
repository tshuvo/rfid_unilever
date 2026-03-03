package com.ga.unilever.rfidscanner.view;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.ga.unilever.rfidscanner.R;

public class ScannerOptionActivity extends AppCompatActivity {

    TextView txtAssetOnBoarding, txtAudit, txtCheckByDept;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scanner);

        getSupportActionBar().hide();
        txtAssetOnBoarding = findViewById(R.id.txt_asset_on_boarding);
        txtAudit = findViewById(R.id.txt_audit);
        txtCheckByDept = findViewById(R.id.txt_chcek_by_dept);
        txtAssetOnBoarding.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ScannerOptionActivity.this, AssetOnBoardingActivity.class));
            }
        });
        txtAudit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ScannerOptionActivity.this, AuditActivity.class));
            }
        });
    }
}