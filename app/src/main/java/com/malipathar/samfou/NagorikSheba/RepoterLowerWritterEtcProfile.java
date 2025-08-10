package com.malipathar.samfou.NagorikSheba;

import android.content.Intent;
import android.graphics.Bitmap;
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
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.malipathar.samfou.R;
import com.malipathar.samfou.upzilaShebha.OfficerRelatedPersonProfile;

public class RepoterLowerWritterEtcProfile extends AppCompatActivity {

    public static String AdName = "";
    public static String AdTitle = "";
    public static String AdCh01 = "";
    public static String AdCh01Des = "";
    public static String AdCh02 = "";
    public static String AdCh02Des = "";
    public static String AdPh = "";
    public static String AdGm = "";
    public static String Tooltv = "";

    public static Bitmap ImageBitmap = null;

    String body = "Hi there";
    ImageView imageNagorikProfile;
    TextView nameTex,TitleTex,textLine1st,textLine1stDes,textLine2nd,textLine2ndDes;
    CardView phoneCard,msgCard;

    FloatingActionButton gmFab;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       // EdgeToEdge.enable(this);
        setContentView(R.layout.activity_repoter_lower_writter_etc_profile);
        imageNagorikProfile = findViewById(R.id.imageNagorikProfile);
        nameTex = findViewById(R.id.nameTex);
        TitleTex = findViewById(R.id.TitleTex);
        textLine1st = findViewById(R.id.textLine1st);
        textLine1stDes = findViewById(R.id.textLine1stDes);
        textLine2nd = findViewById(R.id.textLine2nd);
        textLine2ndDes = findViewById(R.id.textLine2ndDes);
        phoneCard = findViewById(R.id.phoneCard);
        msgCard = findViewById(R.id.msgCard);
        gmFab = findViewById(R.id.gmFab);
        toolbar = findViewById(R.id.toolbar);

        nameTex.setText(AdName);
        TitleTex.setText(AdTitle);
        textLine1st.setText(AdCh01);
        textLine1stDes.setText(AdCh01Des);
        textLine2nd.setText(AdCh02);
        textLine2ndDes.setText(AdCh02Des);
        toolbar.setTitle(Tooltv);

        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });




        gmFab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("message/rfc822"); // Only email apps will handle this

                intent.putExtra(Intent.EXTRA_EMAIL, new String[]{""+AdGm}); // ইমেইল ঠিকানা
                intent.putExtra(Intent.EXTRA_SUBJECT, "Subject of the email"); // বিষয়
                intent.putExtra(Intent.EXTRA_TEXT, "Text you want to share"); // বার্তা

                try {
                    startActivity(Intent.createChooser(intent, "Send email via"));
                } catch (android.content.ActivityNotFoundException ex) {
                    Toast.makeText(RepoterLowerWritterEtcProfile.this, "No email clients installed.", Toast.LENGTH_SHORT).show();
                }


            }
        });


        msgCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri uri = Uri.parse("smsto:" +AdPh);
                Intent smsSIntent = new Intent(Intent.ACTION_SENDTO, uri);
                smsSIntent.putExtra("sms_body", body);
                try{
                    startActivity(smsSIntent);
                } catch (Exception ex) {
                    Toast.makeText(RepoterLowerWritterEtcProfile.this, "Your sms has failed...",
                            Toast.LENGTH_LONG).show();
                    ex.printStackTrace();
                }

            }
        });


        if (ImageBitmap!=null){
            imageNagorikProfile.setImageBitmap(ImageBitmap);
        }

    }
}