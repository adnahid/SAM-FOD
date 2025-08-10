package com.malipathar.samfou.HospitalPackage;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.malipathar.samfou.ItemLayout.MsgHisAboutPage;
import com.malipathar.samfou.R;
import com.squareup.picasso.Picasso;

public class HospitalMenu extends AppCompatActivity {

    CardView dcItem,upziDcItem;
    ImageView dcImage,upzilaDoctorImage;
    Toolbar toolbar;
    public static String toolText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hospital_menu);

        toolbar = findViewById(R.id.toolbar);
        dcItem = findViewById(R.id.dcItem);
        upziDcItem = findViewById(R.id.upziDcItem);
        dcImage = findViewById(R.id.dcImage);
        upzilaDoctorImage = findViewById(R.id.upzilaDoctorImage);

        toolbar.setTitle(toolText);
        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });


        String dcSearchImageUrl = "https://cdn-icons-png.flaticon.com/128/17774/17774692.png";
        String upzilaDoctorImageUrl = "https://cdn-icons-png.flaticon.com/128/2785/2785544.png";


        Picasso.get().load(dcSearchImageUrl).placeholder(R.drawable.person).into(dcImage);
        Picasso.get().load(upzilaDoctorImageUrl).placeholder(R.drawable.person).into(upzilaDoctorImage);







        dcItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(HospitalMenu.this, HospitalList.class);
                Hospital01.toolText = "Hospital Name";
                startActivity(intent);

            }
        });


        upziDcItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HospitalMenu.this, MsgHisAboutPage.class);
                startActivity(intent);

            }
        });




    }
}