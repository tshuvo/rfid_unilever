package com.ga.unilever.rfidscanner.view;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.ga.unilever.rfidscanner.R;

public class AuditActivity extends AppCompatActivity {

    TextView txtExternalAudit, txtInternalAudit, txtExternal100, txtCheckByDept;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_audit);

        getSupportActionBar().hide();
        txtExternalAudit = findViewById(R.id.txt_audit_external_audit);
        txtInternalAudit = findViewById(R.id.txt_audit_internal_audit);
        txtExternal100 = findViewById(R.id.txt_audit_external_audit_100);
        txtCheckByDept = findViewById(R.id.txt_audit_check_by_dept);

        txtExternalAudit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(AuditActivity.this, AuditListActivity.class));
            }
        });

    }
}