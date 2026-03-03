package com.ga.unilever.rfidscanner.view;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.ga.unilever.common.CommonService;
import com.ga.unilever.rfidscanner.R;
import com.ga.unilever.rfidscanner.api.RetrofitClient;
import com.ga.unilever.rfidscanner.model.LoginBody;
import com.ga.unilever.rfidscanner.model.LoginResponse;
import com.ga.unilever.rfidscanner.model.UserProfile;
import com.google.gson.Gson;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

public class LoginActivity extends AppCompatActivity {

    Button btnLogin;
    EditText edtEmail, edtPass;
    String email , pass;
    UserProfile userProfile;
    CommonService commonService;
    //    ProgressBar progressDialog;
//    NetworkChangeListener networkChangeListener = new NetworkChangeListener();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        commonService = new CommonService(LoginActivity.this);

        btnLogin = findViewById(R.id.btn_login);
        edtEmail = findViewById(R.id.edt_email);
        edtPass = findViewById(R.id.edt_pass);
        getSupportActionBar().hide();

        email = "admin@unilever.com";
        pass = "@dmin123";

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


//                email = edtEmail.getText().toString();
//                pass = edtPass.getText().toString();

                if (email.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Email can't be empty.", Toast.LENGTH_SHORT).show();
                } else if (pass.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Password can't be empty.", Toast.LENGTH_SHORT).show();
                } else {
                    LoginBody lb = new LoginBody(email, pass);
                    RetrofitClient.getClient().getApiService().getLoginApi(lb)
                            .toObservable()
                            .subscribeOn(Schedulers.io())
                            .subscribe(new Observer<LoginResponse>() {
                                @Override
                                public void onSubscribe(Disposable d) {

                                }

                                @Override
                                public void onNext(LoginResponse loginResponse) {

                                    if (!loginResponse.isSuccess()) {
                                        new CommonService(LoginActivity.this).showToastFormBackgroud(loginResponse.getName());

                                    }else{
                                        userProfile = new UserProfile();
                                        userProfile.setName(loginResponse.getName());
                                        userProfile.setUserRole(loginResponse.getUserRole());
                                        userProfile.setEmail(loginResponse.getEmail());
                                        userProfile.setId(loginResponse.getId());
                                        Gson gson = new Gson();
                                        String userProfileData = gson.toJson(userProfile);

                                        commonService.storeToSharedPreferences("userProfile", userProfileData);
                                        commonService.storeToSharedPreferences("loginToken", loginResponse.getUserToken());
                                        startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                                    }


                                }

                                @Override
                                public void onError(Throwable e) {
                                    Log.e("TAG", e.toString());
                                }

                                @Override
                                public void onComplete() {

                                }
                            });
                }


            }
        });
    }
}