package com.malipathar.samfou.NagorikSheba;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.malipathar.samfou.R;
import com.squareup.picasso.Picasso;

public class ArthikProtistanProfile extends AppCompatActivity {

    public static String BankName= "";
    public static String Branch= "";
    public static String Address= "";
    public static String  AddressDes= "";
    public static String  Ph= "";
    public static String  Fax= "";
    public static String  FaxDes= "";
    public static String  Email= "";
    public static String  EmailDes= "";
    public static String  Routing= "";
    public static String  RoutingDes= "";
    public static String  SWIFT= "";
    public static String  SWIFTDesTv= "";
    public static String  BranchCode= "";
    public static String  BranchCodeDis= "";

    public static Bitmap ImageBitmap = null;

    Toolbar toolbar;

    TextView bankName,BranchName,addressTex,addressTexDes,faxTex,faxDesTv,emailTex,emailTexDes,
            routingNumberTex,routingNumberDes,SWIFTTex,SWIFTTexDes,BranchCodeTex,BranchCodeTexDes;
    ImageView bankImage,addressIcon,faxIcon,emailIcon,rotingIcon,SWIFTIcon,
            BranchCodeIcon;

    FloatingActionButton callFab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_arthik_protistan);

        toolbar = findViewById(R.id.toolbar);
        bankName = findViewById(R.id.bankName);
        BranchName = findViewById(R.id.BranchName);
        addressTex = findViewById(R.id.addressTex);
        addressTexDes = findViewById(R.id.addressTexDes);
        faxTex = findViewById(R.id.faxTex);
        faxDesTv = findViewById(R.id.faxDesTv);
        emailTex = findViewById(R.id.emailTex);
        emailTexDes = findViewById(R.id.emailTexDes);
        routingNumberTex = findViewById(R.id.routingNumberTex);
        routingNumberDes = findViewById(R.id.routingNumberDes);
        SWIFTTex = findViewById(R.id.SWIFTTex);
        SWIFTTexDes = findViewById(R.id.SWIFTTexDes);
        BranchCodeTex = findViewById(R.id.BranchCodeTex);
        BranchCodeTexDes = findViewById(R.id.BranchCodeTexDes);
        bankImage = findViewById(R.id.bankImage);
        addressIcon = findViewById(R.id.addressIcon);
        faxIcon = findViewById(R.id.faxIcon);
        emailIcon = findViewById(R.id.emailIcon);
        rotingIcon = findViewById(R.id.rotingIcon);
        SWIFTIcon = findViewById(R.id.SWIFTIcon);
        BranchCodeIcon = findViewById(R.id.BranchCodeIcon);
        callFab = findViewById(R.id.callFab);


        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });

        toolbar.setTitle(BankName);

        bankName.setText(BankName);
        BranchName.setText(Branch);
        addressTex.setText(Address);
        addressTexDes.setText(AddressDes);
        faxTex.setText(Fax);
        faxDesTv.setText(FaxDes);
        emailTex.setText(Email);
        emailTexDes.setText(EmailDes);
        routingNumberTex.setText(Routing);
        routingNumberDes.setText(RoutingDes);
        SWIFTTex.setText(SWIFT);
        SWIFTTexDes.setText(SWIFTDesTv);
        BranchCodeTex.setText(BranchCode);
        BranchCodeTexDes.setText(BranchCodeDis);


        callFab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:"+Ph));
                startActivity(intent);

            }
        });

        //String brnImg = "https://cdn-icons-png.flaticon.com/128/8705/8705838.png";
        String addressImg = "https://cdn-icons-png.flaticon.com/128/535/535188.png";
        String faxImg = "https://cdn-icons-png.flaticon.com/128/9318/9318652.png";
        String mailImg = "https://cdn-icons-png.flaticon.com/128/732/732200.png";
        String routingImg = "https://cdn-icons-png.flaticon.com/128/2280/2280797.png";
        String SWIFTImg = "https://cdn-icons-png.flaticon.com/128/17638/17638449.png";
        String BranchCodeImg = "https://cdn-icons-png.flaticon.com/128/7560/7560702.png";



        //Picasso.get().load(brnImg).placeholder(R.drawable.person).into(bankImage);
        Picasso.get().load(addressImg).placeholder(R.drawable.person).into(addressIcon);
        Picasso.get().load(faxImg).placeholder(R.drawable.person).into(faxIcon);
        Picasso.get().load(mailImg).placeholder(R.drawable.person).into(emailIcon);
        Picasso.get().load(routingImg).placeholder(R.drawable.person).into(rotingIcon);
        Picasso.get().load(SWIFTImg).placeholder(R.drawable.person).into(SWIFTIcon);
        Picasso.get().load(BranchCodeImg).placeholder(R.drawable.person).into(BranchCodeIcon);

        if (ImageBitmap!=null){
            bankImage.setImageBitmap(ImageBitmap);
        }


    }
}