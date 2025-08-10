package com.malipathar.samfou.HospitalPackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.malipathar.samfou.R;

import de.hdodenhof.circleimageview.CircleImageView;

public class DoctorProfile extends AppCompatActivity {

    public static String ToolText = "";
    public static String DCNAME = "";
    public static String DCTITLE = "";
    public static String DCSP = "";
    public static String DCED = "";
    public static String DCCHAMBER = "";
    public static String DCTIME = "";
    public static String DCNUMBRE = "";
    public static Bitmap ImageBitmap = null;
    CircleImageView dcImage;
    FloatingActionButton dcPhone;
    TextView dcName,dcTitle,dcSpacilist,dcChamber,dcEducation,dcTime;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_doctor_profile);
        dcImage = findViewById(R.id.dcImage);
        dcName = findViewById(R.id.dcName);
        dcTitle = findViewById(R.id.dcTitle);
        dcSpacilist = findViewById(R.id.dcSpacilist);
        dcChamber = findViewById(R.id.dcChamber);
        dcEducation = findViewById(R.id.dcEducation);
        dcTime = findViewById(R.id.dcTime);
        dcPhone = findViewById(R.id.dcPhone);
        toolbar = findViewById(R.id.toolbar);

        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });

        dcName.setText(DCNAME);
        dcTitle.setText(DCTITLE);
        dcSpacilist.setText(DCSP);
        dcChamber.setText(DCCHAMBER);
        dcTime.setText(DCTIME);
        dcEducation.setText(DCED);
        toolbar.setTitle(ToolText);

        dcPhone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:"+DCNUMBRE));
                startActivity(intent);
            }
        });

        if (ImageBitmap!=null){
            dcImage.setImageBitmap(ImageBitmap);
        }



    }
}