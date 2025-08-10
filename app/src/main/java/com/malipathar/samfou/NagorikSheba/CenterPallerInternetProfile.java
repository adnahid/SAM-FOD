package com.malipathar.samfou.NagorikSheba;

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
import com.squareup.picasso.Picasso;

import de.hdodenhof.circleimageview.CircleImageView;

public class CenterPallerInternetProfile extends AppCompatActivity {

    public static String Name = "";
    public static String Title = "";
    public static String TextTv1 = "";
    public static String TextTv1des = "";
    public static String TextTv2 = "";
    public static String TextTv2des = "";
    public static String TextTv3 = "";
    public static String TextTv3des = "";
    public static String TextTv4 = "";
    public static String TextTv4des = "";
    public static String ph = "";

    public static String toolText = "";
    public static Bitmap ImageBitmap = null;

    CircleImageView profile_image,image1st,image2nd,image3rd,image4th;
    TextView nameTv,titleTv,text1st,text1stDes,text2nd,text2ndDes,text3rd,text3rdDes,text4th,text4thDes;
    FloatingActionButton phFab;
    Toolbar toolbar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_center_paller_internet_profile);
        toolbar = findViewById(R.id.toolbar);
        profile_image = findViewById(R.id.profile_image);
        image1st = findViewById(R.id.image1st);
        image2nd = findViewById(R.id.image2nd);
        image3rd = findViewById(R.id.image3rd);
        image4th = findViewById(R.id.image4th);
        nameTv = findViewById(R.id.nameTv);
        titleTv = findViewById(R.id.titleTv);
        text1st = findViewById(R.id.text1st);
        text1stDes = findViewById(R.id.text1stDes);
        text2nd = findViewById(R.id.text2nd);
        text2ndDes = findViewById(R.id.text2ndDes);
        text3rd = findViewById(R.id.text3rd);
        text3rdDes = findViewById(R.id.text3rdDes);
        text4th = findViewById(R.id.text4th);
        text4thDes = findViewById(R.id.text4thDes);
        phFab = findViewById(R.id.phFab);

        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });

        toolbar.setTitle(toolText);

        nameTv.setText(Name);
        titleTv.setText(Title);
        text1st.setText(TextTv1);
        text1stDes.setText(TextTv1des);
        text2nd.setText(TextTv2);
        text2ndDes.setText(TextTv2des);
        text3rd.setText(TextTv3);
        text3rdDes.setText(TextTv3des);
        text4th.setText(TextTv4);
        text4thDes.setText(TextTv4des);

        String image1 = "https://cdn-icons-png.flaticon.com/128/3177/3177440.png";
        String image2 = "https://cdn-icons-png.flaticon.com/128/3177/3177440.png";
        String image3 = "https://cdn-icons-png.flaticon.com/128/3177/3177440.png";
        String image4 = "https://cdn-icons-png.flaticon.com/128/3177/3177440.png";

        Picasso.get().load(image1).placeholder(R.drawable.person).into(image1st);
        Picasso.get().load(image2).placeholder(R.drawable.person).into(image2nd);
        Picasso.get().load(image3).placeholder(R.drawable.person).into(image3rd);
        Picasso.get().load(image4).placeholder(R.drawable.person).into(image4th);




        phFab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:"+ph));
                startActivity(intent);

            }
        });

        if (ImageBitmap!=null){
            profile_image.setImageBitmap(ImageBitmap);
        }




    }
}