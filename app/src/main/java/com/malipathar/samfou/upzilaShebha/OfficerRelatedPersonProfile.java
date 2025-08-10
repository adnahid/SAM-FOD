package com.malipathar.samfou.upzilaShebha;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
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

import de.hdodenhof.circleimageview.CircleImageView;

public class OfficerRelatedPersonProfile extends AppCompatActivity {
    public static String UPGmail = "";
    public static String UPName = "";
    public static String UPLevel = "";
    public static String UPPhone = "";
    public static String UPJoinTimeTitle = "";
    public static String UPJoinTime = "";
    public static String UPBscBatch = "";
    public static String UPBscBatchNo = "";
    public static String toolText = "";
    public static Bitmap ImageBitmap = null;
    String body = "Assalamu alaikum";

    TextView upPersonName,upPersonTitle,textHeadLine1st,textHeadLine1stAns,textHeadLine2nd,textHeadLine2ndAns;
    CardView callCardUp,upMsg;
    CircleImageView upPersonImage;
    Toolbar toolbar;
    FloatingActionButton gmailFab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_officer_related_person_profile);

        toolbar = findViewById(R.id.toolbar);
        upPersonName = findViewById(R.id.upPersonName);
        upPersonTitle = findViewById(R.id.upPersonTitle);
        textHeadLine1st = findViewById(R.id.textHeadLine1st);
        textHeadLine1stAns = findViewById(R.id.textHeadLine1stAns);
        textHeadLine2nd = findViewById(R.id.textHeadLine2nd);
        textHeadLine2ndAns = findViewById(R.id.textHeadLine2ndAns);
        upPersonImage = findViewById(R.id.upPersonImage);
        callCardUp = findViewById(R.id.callCardUp);
        upMsg = findViewById(R.id.upMsg);
        gmailFab = findViewById(R.id.gmailFab);





        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });


        upPersonName.setText(UPName);
        upPersonTitle.setText(UPLevel);
        textHeadLine1st.setText(UPJoinTimeTitle);
        textHeadLine1stAns.setText(UPJoinTime);
        textHeadLine2nd.setText(UPBscBatchNo);
        textHeadLine2ndAns.setText(UPBscBatch);
        toolbar.setTitle(toolText);



        callCardUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:"+UPPhone));
                startActivity(intent);
            }
        });


        upMsg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri uri = Uri.parse("smsto:" +UPPhone);
                Intent smsSIntent = new Intent(Intent.ACTION_SENDTO, uri);
                smsSIntent.putExtra("sms_body", body);
                try{
                    startActivity(smsSIntent);
                } catch (Exception ex) {
                    Toast.makeText(OfficerRelatedPersonProfile.this, "Your sms has failed...",
                            Toast.LENGTH_LONG).show();
                    ex.printStackTrace();
                }

            }
        });



        gmailFab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("message/rfc822"); // Only email apps will handle this

                intent.putExtra(Intent.EXTRA_EMAIL, new String[]{""+UPGmail}); // ইমেইল ঠিকানা
                intent.putExtra(Intent.EXTRA_SUBJECT, "Subject of the email"); // বিষয়
                intent.putExtra(Intent.EXTRA_TEXT, "Text you want to share"); // বার্তা

                try {
                    startActivity(Intent.createChooser(intent, "Send email via"));
                } catch (android.content.ActivityNotFoundException ex) {
                    Toast.makeText(OfficerRelatedPersonProfile.this, "No email clients installed.", Toast.LENGTH_SHORT).show();
                }


            }
        });





        if (ImageBitmap!=null){
            upPersonImage.setImageBitmap(ImageBitmap);
        }

    }
}