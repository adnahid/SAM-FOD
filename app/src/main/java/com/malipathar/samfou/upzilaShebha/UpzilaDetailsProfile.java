package com.malipathar.samfou.upzilaShebha;

import android.os.Bundle;
import android.text.ClipboardManager;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.malipathar.samfou.R;
import com.squareup.picasso.Picasso;

public class UpzilaDetailsProfile extends AppCompatActivity {
    public static String DetailsTv  = "";
    public static String toolText = "";
    public static String UpImageUrl = "";
    Toolbar toolbar;
    TextView detailsTex;
    FloatingActionButton copyBtn;
    ImageView upDetailsImage;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_upzila_details_profile);
        toolbar = findViewById(R.id.toolbar);
        detailsTex = findViewById(R.id.detailsTex);
        copyBtn = findViewById(R.id.copyBtn);
        upDetailsImage = findViewById(R.id.upDetailsImage);

        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });

        toolbar.setTitle(toolText);
        detailsTex.setText(DetailsTv);
        Picasso.get().load(UpImageUrl).placeholder(R.color.white).into(upDetailsImage);


        copyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                ClipboardManager _clipboard = (ClipboardManager) getSystemService(UpzilaDetailsProfile.CLIPBOARD_SERVICE);
                _clipboard.setText(DetailsTv);

                Toast.makeText(UpzilaDetailsProfile.this, "কপি", Toast.LENGTH_SHORT).show();

            }
        });



    }
}