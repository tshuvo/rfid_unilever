package com.ga.unilever.rfidscanner.view;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.ga.unilever.rfidscanner.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class AuditListActivity extends AppCompatActivity {

    FloatingActionButton fab ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_audit_list);

        fab = findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(AuditListActivity.this, CreateAuditActivity.class));
            }
        });
    }
}