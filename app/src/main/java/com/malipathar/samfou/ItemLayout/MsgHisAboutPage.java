package com.malipathar.samfou.ItemLayout;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.malipathar.samfou.R;
import com.squareup.picasso.Picasso;

public class MsgHisAboutPage extends AppCompatActivity {

    public static String ToolbarText  = "";
    public static String DetailsTex  = "";
    public static String EndTex  = "";

    public static String ImageUrl = "";

    public static String Ph = "";
    public static String Gm = "";

    ImageView presonImage;
    TextView detailsTextTv,endTextTv;
    CardView phoneBtn,msgBtn;
    Toolbar toolbar;
    String body = "Assalamu alaikum";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_msg_his_about_page);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        presonImage = findViewById(R.id.presonImage);
        detailsTextTv = findViewById(R.id.detailsTextTv);
        endTextTv = findViewById(R.id.endTextTv);
        phoneBtn = findViewById(R.id.phoneBtn);
        msgBtn = findViewById(R.id.msgBtn);
        toolbar = findViewById(R.id.toolbar);

        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });

        toolbar.setTitle(ToolbarText);

        detailsTextTv.setText(DetailsTex);
        endTextTv.setText(EndTex);
        Picasso.get().load(ImageUrl).placeholder(R.drawable.person).into(presonImage);


        phoneBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:"+Ph));
                startActivity(intent);

            }
        });


        msgBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri uri = Uri.parse("smsto:" +Ph);
                Intent smsSIntent = new Intent(Intent.ACTION_SENDTO, uri);
                smsSIntent.putExtra("sms_body", body);
                try{
                    startActivity(smsSIntent);
                } catch (Exception ex) {
                    Toast.makeText(MsgHisAboutPage.this, "Your sms has failed...",
                            Toast.LENGTH_LONG).show();
                    ex.printStackTrace();
                }

            }
        });



    }
}