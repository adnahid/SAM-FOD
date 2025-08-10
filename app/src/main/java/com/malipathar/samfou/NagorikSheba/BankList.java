package com.malipathar.samfou.NagorikSheba;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputLayout;
import com.malipathar.samfou.R;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

import de.hdodenhof.circleimageview.CircleImageView;

public class BankList extends AppCompatActivity {

    RecyclerView bankRecyclerView;
    Toolbar toolbar;
    ArrayList<HashMap<String,String>> arrayList = new ArrayList<>();
    HashMap<String,String> hashMap = new HashMap<>();
    String imageUrl = "https://cdn-icons-png.flaticon.com/128/929/929539.png";
    TextInputLayout textInputLayout;
    MaterialAutoCompleteTextView inputTV;
    public static String toolText = "";



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bank_list);
        toolbar = findViewById(R.id.toolbar);
        bankRecyclerView = findViewById(R.id.bankRecyclerView);
        textInputLayout = findViewById(R.id.textInputLayout);
        inputTV = findViewById(R.id.inputTV);


        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });
        toolbar.setTitle(toolText);

        String[] items = {"অগ্রণী ব্যাংক", "সোনালী ব্যাংক", "জনতা ব্যাংক", "ইসলামী ব্যাংক",
                "পূবালী ব্যাংক","রূপালী ব্যাংক","বাংলাদেশ কৃষি ব্যাংক","আল-আরাফাহ ইসলামী ব্যাংক","ডাচ-বাংলা ব্যাংক"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, items);
        inputTV.setAdapter(adapter);



        inputTV.setOnItemClickListener((parent, view, position, id) -> {
            String selectedItem = adapter.getItem(position);
            if (position==0) {

                AgraniBankTable();
                BankListAdapter bankListAdapter = new BankListAdapter();
                bankRecyclerView.setAdapter(bankListAdapter);
                bankRecyclerView.setLayoutManager(new LinearLayoutManager(BankList.this));
                Toast.makeText(BankList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();


            } else if (position==1) {

                SonaliBank();
                BankListAdapter bankListAdapter = new BankListAdapter();
                bankRecyclerView.setAdapter(bankListAdapter);
                bankRecyclerView.setLayoutManager(new LinearLayoutManager(BankList.this));
                Toast.makeText(BankList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            } else if (position == 2) {

                JanataBank();
                BankListAdapter bankListAdapter = new BankListAdapter();
                bankRecyclerView.setAdapter(bankListAdapter);
                bankRecyclerView.setLayoutManager(new LinearLayoutManager(BankList.this));
                Toast.makeText(BankList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            }else if (position == 3){

                IslamiBank();
                BankListAdapter bankListAdapter = new BankListAdapter();
                bankRecyclerView.setAdapter(bankListAdapter);
                bankRecyclerView.setLayoutManager(new LinearLayoutManager(BankList.this));
                Toast.makeText(BankList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            } else if (position == 4){

                PubaliBank();
                BankListAdapter bankListAdapter = new BankListAdapter();
                bankRecyclerView.setAdapter(bankListAdapter);
                bankRecyclerView.setLayoutManager(new LinearLayoutManager(BankList.this));
                Toast.makeText(BankList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            } else if (position == 5){

                RupaliBank();
                BankListAdapter bankListAdapter = new BankListAdapter();
                bankRecyclerView.setAdapter(bankListAdapter);
                bankRecyclerView.setLayoutManager(new LinearLayoutManager(BankList.this));
                Toast.makeText(BankList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            } else if (position == 6){

                BangladeshKrishiBank();
                BankListAdapter bankListAdapter = new BankListAdapter();
                bankRecyclerView.setAdapter(bankListAdapter);
                bankRecyclerView.setLayoutManager(new LinearLayoutManager(BankList.this));
                Toast.makeText(BankList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            } else if (position == 7){

                AlArafahIslamiBank();
                BankListAdapter bankListAdapter = new BankListAdapter();
                bankRecyclerView.setAdapter(bankListAdapter);
                bankRecyclerView.setLayoutManager(new LinearLayoutManager(BankList.this));
                Toast.makeText(BankList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            } else if (position == 8){

                DutchBanglaBank();
                BankListAdapter bankListAdapter = new BankListAdapter();
                bankRecyclerView.setAdapter(bankListAdapter);
                bankRecyclerView.setLayoutManager(new LinearLayoutManager(BankList.this));
                Toast.makeText(BankList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            }
        });






    }


    private class BankListAdapter extends RecyclerView.Adapter{


        int AgraniBankTable = 0;
        int SonaliBank = 1;
        int JanataBank = 2;
        int IslamiBank = 3;
        int PubaliBank = 4;
        int RupaliBank = 5;
        int BangladeshKrishiBank = 6;
        int AlArafahIslamiBank = 7;
        int DutchBanglaBank = 8;

        int NativeAdd = 9;




        private class readHolder extends RecyclerView.ViewHolder{
            TextView advocateName,advocateDegree;
            CircleImageView advocateImage;
            CardView advocateCardView;
            Button detailsBtn;

            public readHolder(@NonNull View itemView) {
                super(itemView);
                advocateName = itemView.findViewById(R.id.advocateName);
                advocateDegree = itemView.findViewById(R.id.advocateDegree);
                advocateImage = itemView.findViewById(R.id.advocateImage);
                advocateCardView = itemView.findViewById(R.id.advocateCardView);
                detailsBtn = itemView.findViewById(R.id.detailsBtn);


            }
        }

//        private class nativeHolder extends RecyclerView.ViewHolder{
//            TemplateView my_template;
//
//            public nativeHolder(@NonNull View itemView) {
//                super(itemView);
//                my_template = itemView.findViewById(R.id.my_template);
//            }
//        }

        @NonNull
        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater layoutInflater = getLayoutInflater();


            View view = layoutInflater.inflate(R.layout.ad_item, parent, false);
            return new readHolder(view);

//            if (viewType == Probidan2010CST) {
//                View view = layoutInflater.inflate(R.layout.book_sub_item, parent, false);
//                return new readHolder(view);
//
//            } else if (viewType == Probidan2016CST) {
//
//                View view = layoutInflater.inflate(R.layout.book_sub_item, parent, false);
//                return new readHolder(view);
//
//            } else if (viewType == Probidan2010TCT) {
//
//                View view = layoutInflater.inflate(R.layout.book_sub_item, parent, false);
//                return new readHolder(view);
//
//            }
//            View view = layoutInflater.inflate(R.layout.book_sub_item, parent, false);
//            return new readHolder(view);

//            View view = layoutInflater.inflate(R.layout.native_item, parent, false);
//            return new nativeHolder(view);
        }


        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint("RecyclerView") int position) {


            if (getItemViewType(position) == AgraniBankTable) {
                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);
                //hashMap = finalArrayList.get(position);

                String BankName  = hashMap.get("BankName");
                String BranchName = hashMap.get("BranchName");
                String Address = hashMap.get("Address");
                String AddressTv  = hashMap.get("AddressTv");
                String BankImage = hashMap.get("BankImage");
                String Fax = hashMap.get("Fax");
                String FaxDes = hashMap.get("FaxDes");
                String ph = hashMap.get("ph");
                String SWIFTCode = hashMap.get("SWIFTCode");
                String SWIFTCodeDes = hashMap.get("SWIFTCodeDes");
                String RoutingNumber = hashMap.get("RoutingNumber");
                String RoutingNumberDes = hashMap.get("RoutingNumberDes");
                String Email = hashMap.get("Email");
                String EmailDes = hashMap.get("EmailDes");
                String BranchCode = hashMap.get("BranchCode");
                String BranchCodeDes = hashMap.get("BranchCodeDes");

                readHolder.advocateCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.advocateCardView.getContext(),R.anim.recycler_anim04));
                Picasso.get().load(BankImage).placeholder(R.drawable.person).into(readHolder.advocateImage);

                Random rnd = new Random();
                int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
                readHolder.detailsBtn.setBackgroundColor(color);


                //toolbar.setTitle(sectorName);
                readHolder.detailsBtn.setText(BankName);
                readHolder.advocateName.setText(BranchName);
                readHolder.advocateDegree.setText(Address);


                readHolder.advocateCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent = new Intent(BankList.this, ArthikProtistanProfile.class);
                        ArthikProtistanProfile.BankName = BankName;
                        ArthikProtistanProfile.Branch = BranchName;
                        ArthikProtistanProfile.Address = Address;
                        ArthikProtistanProfile.AddressDes = AddressTv;
                        ArthikProtistanProfile.Ph =ph;
                        ArthikProtistanProfile.Fax = Fax;
                        ArthikProtistanProfile.FaxDes = FaxDes;
                        ArthikProtistanProfile.Email = Email;
                        ArthikProtistanProfile.EmailDes = EmailDes;
                        ArthikProtistanProfile.Routing = RoutingNumber;
                        ArthikProtistanProfile.RoutingDes = RoutingNumberDes;
                        ArthikProtistanProfile.SWIFT = SWIFTCode;
                        ArthikProtistanProfile.SWIFTDesTv = SWIFTCodeDes;
                        ArthikProtistanProfile.BranchCode = BranchCode;
                        ArthikProtistanProfile.BranchCodeDis = BranchCodeDes;


                        Bitmap bitmap = ( (BitmapDrawable) readHolder.advocateImage.getDrawable() ).getBitmap();
                        ArthikProtistanProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });



            }

            else if (getItemViewType(position)==SonaliBank) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);

                String BankName  = hashMap.get("BankName");
                String BranchName = hashMap.get("BranchName");
                String Address = hashMap.get("Address");
                String AddressTv  = hashMap.get("AddressTv");
                String BankImage = hashMap.get("BankImage");
                String Fax = hashMap.get("Fax");
                String FaxDes = hashMap.get("FaxDes");
                String ph = hashMap.get("ph");
                String SWIFTCode = hashMap.get("SWIFTCode");
                String SWIFTCodeDes = hashMap.get("SWIFTCodeDes");
                String RoutingNumber = hashMap.get("RoutingNumber");
                String RoutingNumberDes = hashMap.get("RoutingNumberDes");
                String Email = hashMap.get("Email");
                String EmailDes = hashMap.get("EmailDes");
                String BranchCode = hashMap.get("BranchCode");
                String BranchCodeDes = hashMap.get("BranchCodeDes");


                readHolder.advocateCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.advocateCardView.getContext(),R.anim.recycler_anim04));
                Picasso.get().load(BankImage).placeholder(R.drawable.person).into(readHolder.advocateImage);

                Random rnd = new Random();
                int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
                readHolder.detailsBtn.setBackgroundColor(color);


                //toolbar.setTitle(sectorName);
                readHolder.detailsBtn.setText(BankName);
                readHolder.advocateName.setText(BranchName);
                readHolder.advocateDegree.setText(Address);


                readHolder.advocateCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent = new Intent(BankList.this, ArthikProtistanProfile.class);
                        ArthikProtistanProfile.BankName = BankName;
                        ArthikProtistanProfile.Branch = BranchName;
                        ArthikProtistanProfile.Address = Address;
                        ArthikProtistanProfile.AddressDes = AddressTv;
                        ArthikProtistanProfile.Ph =ph;
                        ArthikProtistanProfile.Fax = Fax;
                        ArthikProtistanProfile.FaxDes = FaxDes;
                        ArthikProtistanProfile.Email = Email;
                        ArthikProtistanProfile.EmailDes = EmailDes;
                        ArthikProtistanProfile.Routing = RoutingNumber;
                        ArthikProtistanProfile.RoutingDes = RoutingNumberDes;
                        ArthikProtistanProfile.SWIFT = SWIFTCode;
                        ArthikProtistanProfile.SWIFTDesTv = SWIFTCodeDes;
                        ArthikProtistanProfile.BranchCode = BranchCode;
                        ArthikProtistanProfile.BranchCodeDis = BranchCodeDes;


                        Bitmap bitmap = ( (BitmapDrawable) readHolder.advocateImage.getDrawable() ).getBitmap();
                        ArthikProtistanProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });




            }
            else if (getItemViewType(position)== JanataBank) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);

                String BankName  = hashMap.get("BankName");
                String BranchName = hashMap.get("BranchName");
                String Address = hashMap.get("Address");
                String AddressTv  = hashMap.get("AddressTv");
                String BankImage = hashMap.get("BankImage");
                String Fax = hashMap.get("Fax");
                String FaxDes = hashMap.get("FaxDes");
                String ph = hashMap.get("ph");
                String SWIFTCode = hashMap.get("SWIFTCode");
                String SWIFTCodeDes = hashMap.get("SWIFTCodeDes");
                String RoutingNumber = hashMap.get("RoutingNumber");
                String RoutingNumberDes = hashMap.get("RoutingNumberDes");
                String Email = hashMap.get("Email");
                String EmailDes = hashMap.get("EmailDes");
                String BranchCode = hashMap.get("BranchCode");
                String BranchCodeDes = hashMap.get("BranchCodeDes");


                readHolder.advocateCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.advocateCardView.getContext(),R.anim.recycler_anim04));
                Picasso.get().load(BankImage).placeholder(R.drawable.person).into(readHolder.advocateImage);

                Random rnd = new Random();
                int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
                readHolder.detailsBtn.setBackgroundColor(color);


                //toolbar.setTitle(sectorName);
                readHolder.detailsBtn.setText(BankName);
                readHolder.advocateName.setText(BranchName);
                readHolder.advocateDegree.setText(Address);


                readHolder.advocateCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent = new Intent(BankList.this, ArthikProtistanProfile.class);
                        ArthikProtistanProfile.BankName = BankName;
                        ArthikProtistanProfile.Branch = BranchName;
                        ArthikProtistanProfile.Address = Address;
                        ArthikProtistanProfile.AddressDes = AddressTv;
                        ArthikProtistanProfile.Ph =ph;
                        ArthikProtistanProfile.Fax = Fax;
                        ArthikProtistanProfile.FaxDes = FaxDes;
                        ArthikProtistanProfile.Email = Email;
                        ArthikProtistanProfile.EmailDes = EmailDes;
                        ArthikProtistanProfile.Routing = RoutingNumber;
                        ArthikProtistanProfile.RoutingDes = RoutingNumberDes;
                        ArthikProtistanProfile.SWIFT = SWIFTCode;
                        ArthikProtistanProfile.SWIFTDesTv = SWIFTCodeDes;
                        ArthikProtistanProfile.BranchCode = BranchCode;
                        ArthikProtistanProfile.BranchCodeDis = BranchCodeDes;


                        Bitmap bitmap = ( (BitmapDrawable) readHolder.advocateImage.getDrawable() ).getBitmap();
                        ArthikProtistanProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });




            }
            else if (getItemViewType(position)== IslamiBank) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);

                String BankName  = hashMap.get("BankName");
                String BranchName = hashMap.get("BranchName");
                String Address = hashMap.get("Address");
                String AddressTv  = hashMap.get("AddressTv");
                String BankImage = hashMap.get("BankImage");
                String Fax = hashMap.get("Fax");
                String FaxDes = hashMap.get("FaxDes");
                String ph = hashMap.get("ph");
                String SWIFTCode = hashMap.get("SWIFTCode");
                String SWIFTCodeDes = hashMap.get("SWIFTCodeDes");
                String RoutingNumber = hashMap.get("RoutingNumber");
                String RoutingNumberDes = hashMap.get("RoutingNumberDes");
                String Email = hashMap.get("Email");
                String EmailDes = hashMap.get("EmailDes");
                String BranchCode = hashMap.get("BranchCode");
                String BranchCodeDes = hashMap.get("BranchCodeDes");


                readHolder.advocateCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.advocateCardView.getContext(),R.anim.recycler_anim04));
                Picasso.get().load(BankImage).placeholder(R.drawable.person).into(readHolder.advocateImage);

                Random rnd = new Random();
                int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
                readHolder.detailsBtn.setBackgroundColor(color);


                //toolbar.setTitle(sectorName);
                readHolder.detailsBtn.setText(BankName);
                readHolder.advocateName.setText(BranchName);
                readHolder.advocateDegree.setText(Address);


                readHolder.advocateCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent = new Intent(BankList.this, ArthikProtistanProfile.class);
                        ArthikProtistanProfile.BankName = BankName;
                        ArthikProtistanProfile.Branch = BranchName;
                        ArthikProtistanProfile.Address = Address;
                        ArthikProtistanProfile.AddressDes = AddressTv;
                        ArthikProtistanProfile.Ph =ph;
                        ArthikProtistanProfile.Fax = Fax;
                        ArthikProtistanProfile.FaxDes = FaxDes;
                        ArthikProtistanProfile.Email = Email;
                        ArthikProtistanProfile.EmailDes = EmailDes;
                        ArthikProtistanProfile.Routing = RoutingNumber;
                        ArthikProtistanProfile.RoutingDes = RoutingNumberDes;
                        ArthikProtistanProfile.SWIFT = SWIFTCode;
                        ArthikProtistanProfile.SWIFTDesTv = SWIFTCodeDes;
                        ArthikProtistanProfile.BranchCode = BranchCode;
                        ArthikProtistanProfile.BranchCodeDis = BranchCodeDes;


                        Bitmap bitmap = ( (BitmapDrawable) readHolder.advocateImage.getDrawable() ).getBitmap();
                        ArthikProtistanProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });




            }
            else if (getItemViewType(position)== PubaliBank) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);

                String BankName  = hashMap.get("BankName");
                String BranchName = hashMap.get("BranchName");
                String Address = hashMap.get("Address");
                String AddressTv  = hashMap.get("AddressTv");
                String BankImage = hashMap.get("BankImage");
                String Fax = hashMap.get("Fax");
                String FaxDes = hashMap.get("FaxDes");
                String ph = hashMap.get("ph");
                String SWIFTCode = hashMap.get("SWIFTCode");
                String SWIFTCodeDes = hashMap.get("SWIFTCodeDes");
                String RoutingNumber = hashMap.get("RoutingNumber");
                String RoutingNumberDes = hashMap.get("RoutingNumberDes");
                String Email = hashMap.get("Email");
                String EmailDes = hashMap.get("EmailDes");
                String BranchCode = hashMap.get("BranchCode");
                String BranchCodeDes = hashMap.get("BranchCodeDes");


                readHolder.advocateCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.advocateCardView.getContext(),R.anim.recycler_anim04));
                Picasso.get().load(BankImage).placeholder(R.drawable.person).into(readHolder.advocateImage);

                Random rnd = new Random();
                int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
                readHolder.detailsBtn.setBackgroundColor(color);


                //toolbar.setTitle(sectorName);
                readHolder.detailsBtn.setText(BankName);
                readHolder.advocateName.setText(BranchName);
                readHolder.advocateDegree.setText(Address);


                readHolder.advocateCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent = new Intent(BankList.this, ArthikProtistanProfile.class);
                        ArthikProtistanProfile.BankName = BankName;
                        ArthikProtistanProfile.Branch = BranchName;
                        ArthikProtistanProfile.Address = Address;
                        ArthikProtistanProfile.AddressDes = AddressTv;
                        ArthikProtistanProfile.Ph =ph;
                        ArthikProtistanProfile.Fax = Fax;
                        ArthikProtistanProfile.FaxDes = FaxDes;
                        ArthikProtistanProfile.Email = Email;
                        ArthikProtistanProfile.EmailDes = EmailDes;
                        ArthikProtistanProfile.Routing = RoutingNumber;
                        ArthikProtistanProfile.RoutingDes = RoutingNumberDes;
                        ArthikProtistanProfile.SWIFT = SWIFTCode;
                        ArthikProtistanProfile.SWIFTDesTv = SWIFTCodeDes;
                        ArthikProtistanProfile.BranchCode = BranchCode;
                        ArthikProtistanProfile.BranchCodeDis = BranchCodeDes;


                        Bitmap bitmap = ( (BitmapDrawable) readHolder.advocateImage.getDrawable() ).getBitmap();
                        ArthikProtistanProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });




            }
            else if (getItemViewType(position)== RupaliBank) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);

                String BankName  = hashMap.get("BankName");
                String BranchName = hashMap.get("BranchName");
                String Address = hashMap.get("Address");
                String AddressTv  = hashMap.get("AddressTv");
                String BankImage = hashMap.get("BankImage");
                String Fax = hashMap.get("Fax");
                String FaxDes = hashMap.get("FaxDes");
                String ph = hashMap.get("ph");
                String SWIFTCode = hashMap.get("SWIFTCode");
                String SWIFTCodeDes = hashMap.get("SWIFTCodeDes");
                String RoutingNumber = hashMap.get("RoutingNumber");
                String RoutingNumberDes = hashMap.get("RoutingNumberDes");
                String Email = hashMap.get("Email");
                String EmailDes = hashMap.get("EmailDes");
                String BranchCode = hashMap.get("BranchCode");
                String BranchCodeDes = hashMap.get("BranchCodeDes");


                readHolder.advocateCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.advocateCardView.getContext(),R.anim.recycler_anim04));
                Picasso.get().load(BankImage).placeholder(R.drawable.person).into(readHolder.advocateImage);

                Random rnd = new Random();
                int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
                readHolder.detailsBtn.setBackgroundColor(color);


                //toolbar.setTitle(sectorName);
                readHolder.detailsBtn.setText(BankName);
                readHolder.advocateName.setText(BranchName);
                readHolder.advocateDegree.setText(Address);


                readHolder.advocateCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent = new Intent(BankList.this, ArthikProtistanProfile.class);
                        ArthikProtistanProfile.BankName = BankName;
                        ArthikProtistanProfile.Branch = BranchName;
                        ArthikProtistanProfile.Address = Address;
                        ArthikProtistanProfile.AddressDes = AddressTv;
                        ArthikProtistanProfile.Ph =ph;
                        ArthikProtistanProfile.Fax = Fax;
                        ArthikProtistanProfile.FaxDes = FaxDes;
                        ArthikProtistanProfile.Email = Email;
                        ArthikProtistanProfile.EmailDes = EmailDes;
                        ArthikProtistanProfile.Routing = RoutingNumber;
                        ArthikProtistanProfile.RoutingDes = RoutingNumberDes;
                        ArthikProtistanProfile.SWIFT = SWIFTCode;
                        ArthikProtistanProfile.SWIFTDesTv = SWIFTCodeDes;
                        ArthikProtistanProfile.BranchCode = BranchCode;
                        ArthikProtistanProfile.BranchCodeDis = BranchCodeDes;


                        Bitmap bitmap = ( (BitmapDrawable) readHolder.advocateImage.getDrawable() ).getBitmap();
                        ArthikProtistanProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });




            }
            else if (getItemViewType(position)== BangladeshKrishiBank) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);

                String BankName  = hashMap.get("BankName");
                String BranchName = hashMap.get("BranchName");
                String Address = hashMap.get("Address");
                String AddressTv  = hashMap.get("AddressTv");
                String BankImage = hashMap.get("BankImage");
                String Fax = hashMap.get("Fax");
                String FaxDes = hashMap.get("FaxDes");
                String ph = hashMap.get("ph");
                String SWIFTCode = hashMap.get("SWIFTCode");
                String SWIFTCodeDes = hashMap.get("SWIFTCodeDes");
                String RoutingNumber = hashMap.get("RoutingNumber");
                String RoutingNumberDes = hashMap.get("RoutingNumberDes");
                String Email = hashMap.get("Email");
                String EmailDes = hashMap.get("EmailDes");
                String BranchCode = hashMap.get("BranchCode");
                String BranchCodeDes = hashMap.get("BranchCodeDes");


                readHolder.advocateCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.advocateCardView.getContext(),R.anim.recycler_anim04));
                Picasso.get().load(BankImage).placeholder(R.drawable.person).into(readHolder.advocateImage);

                Random rnd = new Random();
                int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
                readHolder.detailsBtn.setBackgroundColor(color);


                //toolbar.setTitle(sectorName);
                readHolder.detailsBtn.setText(BankName);
                readHolder.advocateName.setText(BranchName);
                readHolder.advocateDegree.setText(Address);


                readHolder.advocateCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent = new Intent(BankList.this, ArthikProtistanProfile.class);
                        ArthikProtistanProfile.BankName = BankName;
                        ArthikProtistanProfile.Branch = BranchName;
                        ArthikProtistanProfile.Address = Address;
                        ArthikProtistanProfile.AddressDes = AddressTv;
                        ArthikProtistanProfile.Ph =ph;
                        ArthikProtistanProfile.Fax = Fax;
                        ArthikProtistanProfile.FaxDes = FaxDes;
                        ArthikProtistanProfile.Email = Email;
                        ArthikProtistanProfile.EmailDes = EmailDes;
                        ArthikProtistanProfile.Routing = RoutingNumber;
                        ArthikProtistanProfile.RoutingDes = RoutingNumberDes;
                        ArthikProtistanProfile.SWIFT = SWIFTCode;
                        ArthikProtistanProfile.SWIFTDesTv = SWIFTCodeDes;
                        ArthikProtistanProfile.BranchCode = BranchCode;
                        ArthikProtistanProfile.BranchCodeDis = BranchCodeDes;


                        Bitmap bitmap = ( (BitmapDrawable) readHolder.advocateImage.getDrawable() ).getBitmap();
                        ArthikProtistanProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });



            }
            else if (getItemViewType(position)== AlArafahIslamiBank) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);

                String BankName  = hashMap.get("BankName");
                String BranchName = hashMap.get("BranchName");
                String Address = hashMap.get("Address");
                String AddressTv  = hashMap.get("AddressTv");
                String BankImage = hashMap.get("BankImage");
                String Fax = hashMap.get("Fax");
                String FaxDes = hashMap.get("FaxDes");
                String ph = hashMap.get("ph");
                String SWIFTCode = hashMap.get("SWIFTCode");
                String SWIFTCodeDes = hashMap.get("SWIFTCodeDes");
                String RoutingNumber = hashMap.get("RoutingNumber");
                String RoutingNumberDes = hashMap.get("RoutingNumberDes");
                String Email = hashMap.get("Email");
                String EmailDes = hashMap.get("EmailDes");
                String BranchCode = hashMap.get("BranchCode");
                String BranchCodeDes = hashMap.get("BranchCodeDes");


                readHolder.advocateCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.advocateCardView.getContext(),R.anim.recycler_anim04));
                Picasso.get().load(BankImage).placeholder(R.drawable.person).into(readHolder.advocateImage);

                Random rnd = new Random();
                int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
                readHolder.detailsBtn.setBackgroundColor(color);


                //toolbar.setTitle(sectorName);
                readHolder.detailsBtn.setText(BankName);
                readHolder.advocateName.setText(BranchName);
                readHolder.advocateDegree.setText(Address);


                readHolder.advocateCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent = new Intent(BankList.this, ArthikProtistanProfile.class);
                        ArthikProtistanProfile.BankName = BankName;
                        ArthikProtistanProfile.Branch = BranchName;
                        ArthikProtistanProfile.Address = Address;
                        ArthikProtistanProfile.AddressDes = AddressTv;
                        ArthikProtistanProfile.Ph =ph;
                        ArthikProtistanProfile.Fax = Fax;
                        ArthikProtistanProfile.FaxDes = FaxDes;
                        ArthikProtistanProfile.Email = Email;
                        ArthikProtistanProfile.EmailDes = EmailDes;
                        ArthikProtistanProfile.Routing = RoutingNumber;
                        ArthikProtistanProfile.RoutingDes = RoutingNumberDes;
                        ArthikProtistanProfile.SWIFT = SWIFTCode;
                        ArthikProtistanProfile.SWIFTDesTv = SWIFTCodeDes;
                        ArthikProtistanProfile.BranchCode = BranchCode;
                        ArthikProtistanProfile.BranchCodeDis = BranchCodeDes;


                        Bitmap bitmap = ( (BitmapDrawable) readHolder.advocateImage.getDrawable() ).getBitmap();
                        ArthikProtistanProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });




            }
            else if (getItemViewType(position)== DutchBanglaBank) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);

                String BankName  = hashMap.get("BankName");
                String BranchName = hashMap.get("BranchName");
                String Address = hashMap.get("Address");
                String AddressTv  = hashMap.get("AddressTv");
                String BankImage = hashMap.get("BankImage");
                String Fax = hashMap.get("Fax");
                String FaxDes = hashMap.get("FaxDes");
                String ph = hashMap.get("ph");
                String SWIFTCode = hashMap.get("SWIFTCode");
                String SWIFTCodeDes = hashMap.get("SWIFTCodeDes");
                String RoutingNumber = hashMap.get("RoutingNumber");
                String RoutingNumberDes = hashMap.get("RoutingNumberDes");
                String Email = hashMap.get("Email");
                String EmailDes = hashMap.get("EmailDes");
                String BranchCode = hashMap.get("BranchCode");
                String BranchCodeDes = hashMap.get("BranchCodeDes");


                readHolder.advocateCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.advocateCardView.getContext(),R.anim.recycler_anim04));
                Picasso.get().load(BankImage).placeholder(R.drawable.person).into(readHolder.advocateImage);

                Random rnd = new Random();
                int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
                readHolder.detailsBtn.setBackgroundColor(color);


                //toolbar.setTitle(sectorName);
                readHolder.detailsBtn.setText(BankName);
                readHolder.advocateName.setText(BranchName);
                readHolder.advocateDegree.setText(Address);


                readHolder.advocateCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent = new Intent(BankList.this, ArthikProtistanProfile.class);
                        ArthikProtistanProfile.BankName = BankName;
                        ArthikProtistanProfile.Branch = BranchName;
                        ArthikProtistanProfile.Address = Address;
                        ArthikProtistanProfile.AddressDes = AddressTv;
                        ArthikProtistanProfile.Ph =ph;
                        ArthikProtistanProfile.Fax = Fax;
                        ArthikProtistanProfile.FaxDes = FaxDes;
                        ArthikProtistanProfile.Email = Email;
                        ArthikProtistanProfile.EmailDes = EmailDes;
                        ArthikProtistanProfile.Routing = RoutingNumber;
                        ArthikProtistanProfile.RoutingDes = RoutingNumberDes;
                        ArthikProtistanProfile.SWIFT = SWIFTCode;
                        ArthikProtistanProfile.SWIFTDesTv = SWIFTCodeDes;
                        ArthikProtistanProfile.BranchCode = BranchCode;
                        ArthikProtistanProfile.BranchCodeDis = BranchCodeDes;


                        Bitmap bitmap = ( (BitmapDrawable) readHolder.advocateImage.getDrawable() ).getBitmap();
                        ArthikProtistanProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });




            }



//            Random rnd = new Random();
//            int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
//            readHolder.semesterCardView.setBackgroundColor(color);



//            readHolder.AmbmeassageImage.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
////                        Intent intent = new Intent(Intent.ACTION_SEND);
////                        intent = Intent.createChooser(intent,"sms:"+phoneNumber);
////                        startActivity(intent);
//
//                    Uri uri = Uri.parse("smsto:" + phoneNumber);
//
//                    Intent smsSIntent = new Intent(Intent.ACTION_SENDTO, uri);
//                    // add the message at the sms_body extra field
//                    smsSIntent.putExtra("sms_body", body);
//                    try{
//                        startActivity(smsSIntent);
//                    } catch (Exception ex) {
//                        Toast.makeText(AmbulanceList.this, "Your sms has failed...",
//                                Toast.LENGTH_LONG).show();
//                        ex.printStackTrace();
//                    }
//
//
//                }
//            });




            //}

//            else {
//                nativeHolder nativeHolder = (nativeHolder) holder;
//
//                AdLoader adLoader = new AdLoader.Builder(SadActivity.this, "ca-app-pub-8411075266548653/2415594861")
//                        .forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
//                            @Override
//                            public void onNativeAdLoaded(NativeAd nativeAd) {
//                                nativeHolder.my_template.setNativeAd(nativeAd);
//                            }
//                        })
//                        .build();
//
//                adLoader.loadAd(new AdRequest.Builder().build());
//            }

        }

        @Override
        public int getItemCount() {
            return arrayList.size();
            //return finalArrayList.size();
        }




        @Override
        public int getItemViewType(int position) {

            //  hashMap = finalArrayList.get(position);
            hashMap = arrayList.get(position);
            String itemType = hashMap.get("itemType");
            if (itemType.contains("AgraniBankTable")){
                return AgraniBankTable;

            } else if (itemType.contains("SonaliBank")) {
                return SonaliBank;

            } else if (itemType.contains("JanataBank")) {
                return JanataBank;

            } else if (itemType.contains("IslamiBank")) {
                return IslamiBank;
            } else if (itemType.contains("PubaliBank")) {
                return PubaliBank;

            } else if (itemType.contains("RupaliBank")) {
                return RupaliBank;

            } else if (itemType.contains("BangladeshKrishiBank")) {
                return BangladeshKrishiBank;

            } else if (itemType.contains("AlArafahIslamiBank")) {
                return AlArafahIslamiBank;

            } else if (itemType.contains("DutchBanglaBank")) {
                return DutchBanglaBank;

            }
            return NativeAdd;

        }

    }




    public void NativeAdd(){
        Toast.makeText(this, "Showing Native Add", Toast.LENGTH_SHORT).show();
    }

    public void AgraniBankTable(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("itemType",     "AgraniBankTable");
        hashMap.put("BankName",     "Agrani Bank PLC");
        hashMap.put("BranchName",   "Bashurhat Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Basurhat, Companiganj, Noakhali");
        hashMap.put("BankImage",    "https://i.pinimg.com/736x/24/54/8b/24548b3d47c4156b0fe420e51441345b.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "This is not known");
        hashMap.put("ph",           "01713253382, 03223-56409");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "AGBKBDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "010750258");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "br3823@bangla.net");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "3823");
        arrayList.add(hashMap);


    }

    public void SonaliBank(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("itemType",     "SonaliBank");
        hashMap.put("BankName",     "Sonali Bank PLC");
        hashMap.put("BranchName",   "Bashurhat Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Basurhat, Companiganj, Noakhali");
        hashMap.put("BankImage",    "https://i.postimg.cc/yxHygXXh/sonali-1.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "This is not known");
        hashMap.put("ph",           "16639, +880 96 10016639");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "BSONBDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "200750255");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "This is not known");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "025");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType",     "SonaliBank");
        hashMap.put("BankName",     "Sonali Bank PLC");
        hashMap.put("BranchName",   "Chaprashirhat Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Chaprashirhat Bazar, Kabirhat, Noakhali");
        hashMap.put("BankImage",    "https://i.postimg.cc/yxHygXXh/sonali-1.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "This is not known");
        hashMap.put("ph",           "16639, +880 96 10016639");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "BSONBDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "200750439");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "This is not known");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "043");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType",     "SonaliBank");
        hashMap.put("BankName",     "Sonali Bank PLC");
        hashMap.put("BranchName",   " Chowdhuryhat Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Chowdhury Hat, Companiganj, Noakhali");
        hashMap.put("BankImage",    "https://i.postimg.cc/yxHygXXh/sonali-1.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "This is not known");
        hashMap.put("ph",           "16639, +880 96 10016639");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "BSONBDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "200750705");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "This is not known");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "070");
        arrayList.add(hashMap);




    }
    public void JanataBank(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("itemType",     "JanataBank");
        hashMap.put("BankName",     "Janata Bank Limited");
        hashMap.put("BranchName",   "Basurhat Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "P. O.- Bashurhat, Companygonj, Noakhali");
        hashMap.put("BankImage",    "https://i.postimg.cc/P50MmjdQ/janata-bank-logo.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "03223 56010");
        hashMap.put("ph",           "+88-02-334494519");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "JANBBDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "135750254");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "jb0862@janatabank-bd.com");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "0862");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType",     "JanataBank");
        hashMap.put("BankName",     "Janata Bank Limited");
        hashMap.put("BranchName",   "Peskerhat Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "PO- Peskerhat, PS- Companygonj, Dist- Noakhali-3850");
        hashMap.put("BankImage",    "https://i.postimg.cc/P50MmjdQ/janata-bank-logo.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "03223 56010");
        hashMap.put("ph",           "+88-01713107100");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "JANBBDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "135751811");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "jb0862@janatabank-bd.com");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "0671");
        arrayList.add(hashMap);

    }

    public void IslamiBank(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("itemType",     "IslamiBank");
        hashMap.put("BankName",     "Islami Bank Bangladesh PLC");
        hashMap.put("BranchName",   "Basurhat Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Jahanara Super Market, Uttar Bazar, Main Raod, Basurhat, Companiganj, Noakhali");
        hashMap.put("BankImage",    "https://i.postimg.cc/BbFLtJbq/Documents-Required-for-Opening-Islami-Bank-Bangladesh-Limited-IBBL-Account.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "880 3223 56058");
        hashMap.put("ph",           "16259, +880 2 8331090");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "IBBLBDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "This is not known");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "bashurhat@islamibankbd.com");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "This is not known");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType",     "IslamiBank");
        hashMap.put("BankName",     "Islami Bank Bangladesh PLC");
        hashMap.put("BranchName",   "Bangla Bazar Sub-Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Bangla Bazar Sub-Branch, Nizam Mizi Bhabon");
        hashMap.put("BankImage",    "https://i.postimg.cc/BbFLtJbq/Documents-Required-for-Opening-Islami-Bank-Bangladesh-Limited-IBBL-Account.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "This is not known");
        hashMap.put("ph",           "01817140357");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "IBBLBDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "125510196");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "banglabazar335101@islamibankbd.com");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "This is not known");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType",     "IslamiBank");
        hashMap.put("BankName",     "Islami Bank Bangladesh PLC");
        hashMap.put("BranchName",   "Chaprashirhat SME Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Chaprashirhat New Market, Chaprashirhat, Thana- Kabirhat, Noakhali");
        hashMap.put("BankImage",    "https://i.postimg.cc/BbFLtJbq/Documents-Required-for-Opening-Islami-Bank-Bangladesh-Limited-IBBL-Account.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "This is not known");
        hashMap.put("ph",           ", 01730-097283, 01998-707015");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "IBBLBDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "125750448");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "chaprashirhat@islamibankbd.com");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "This is not known");
        arrayList.add(hashMap);




    }

    public void PubaliBank(){

        arrayList = new ArrayList<>();
        hashMap = new HashMap<>();
        hashMap.put("itemType",     "PubaliBank");
        hashMap.put("BankName",     "Pubali Bank PLC");
        hashMap.put("BranchName",   "Bhuiyarhat Sub Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Sheikh Al-Hossainia Complex, Dag No. 346, Khatian No. 430, Dayaramdi, Bhuiyarhat, Kabirhat, Noakhali");
        hashMap.put("BankImage",    "https://i.postimg.cc/8zNZYwL2/pubali-bank-ltd.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "This is not known");
        hashMap.put("ph",           "+880 17 30318059");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "PUBABDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "175750256");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "bashurhat@islamibankbd.com");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "3019");
        arrayList.add(hashMap);


    }

    public void RupaliBank(){

        arrayList = new ArrayList<>();
        hashMap = new HashMap<>();
        hashMap.put("itemType",     "RupaliBank");
        hashMap.put("BankName",     "Rupali Bank PLC");
        hashMap.put("BranchName",   "Basurhat Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Basurhat, Companiganj, Noakhali");
        hashMap.put("BankImage",    "https://i.postimg.cc/8zNZYwL2/pubali-bank-ltd.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "This is not known");
        hashMap.put("ph",           "16495, +880 96 14016495");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "RUPBBDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "This is not known");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "This is not known");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "2527");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType",     "RupaliBank");
        hashMap.put("BankName",     "Rupali Bank PLC");
        hashMap.put("BranchName",   "Talmohammad Hat Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Tal Mohammad Hat, Companiganj, Noakhali");
        hashMap.put("BankImage",    "https://i.postimg.cc/8zNZYwL2/pubali-bank-ltd.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "This is not known");
        hashMap.put("ph",           "16495, +880 96 14016495");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "RUPBBDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "185752381");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "This is not known");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "2519");
        arrayList.add(hashMap);


    }

    public void  BangladeshKrishiBank(){

        arrayList = new ArrayList<>();
        hashMap = new HashMap<>();
        hashMap.put("itemType",     "BangladeshKrishiBank");
        hashMap.put("BankName",     "Bangladesh Krishi Bank");
        hashMap.put("BranchName",   "Basurhat Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Basurhat, Companiganj, Noakhali");
        hashMap.put("BankImage",    "https://i.pinimg.com/736x/24/54/8b/24548b3d47c4156b0fe420e51441345b.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "This is not known");
        hashMap.put("ph",           "8801730708778");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "BKBABDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "035750259");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "mgrbashurhat@krishibank.org.bd");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "2607");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType",     "BangladeshKrishiBank");
        hashMap.put("BankName",     "Bangladesh Krishi Bank");
        hashMap.put("BranchName",   "Char Fakira Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Mouza: Charkali Taltala Shorok, Union: Charfakira, Upazilla: Companigonj, Noakhali");
        hashMap.put("BankImage",    "https://i.pinimg.com/736x/24/54/8b/24548b3d47c4156b0fe420e51441345b.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "This is not known");
        hashMap.put("ph",           "8801730708780");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "BKBABDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "035750462");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "mgrcharfakira@krishibank.org.bd");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "2620");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType",     "BangladeshKrishiBank");
        hashMap.put("BankName",     "Bangladesh Krishi Bank");
        hashMap.put("BranchName",   "Kutuber Hat Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Mouza : Debisingpur, Union/Ward: Upazilla/Thana: Senbagh, Noakhali");
        hashMap.put("BankImage",    "https://i.pinimg.com/736x/24/54/8b/24548b3d47c4156b0fe420e51441345b.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "This is not known");
        hashMap.put("ph",           "8801730708788");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "BKBABDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "035751511");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "mgrcharfakira@krishibank.org.bd");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "2613");
        arrayList.add(hashMap);

    }

    public void AlArafahIslamiBank(){

        arrayList = new ArrayList<>();
        hashMap = new HashMap<>();
        hashMap.put("itemType",     "AlArafahIslamiBank");
        hashMap.put("BankName",     "Al-Arafah Islami Bank PLC");
        hashMap.put("BranchName",   "Bashurhat SME Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "34 Main Road, Bashurhat, Companiganj, Noakhali");
        hashMap.put("BankImage",    "https://i.postimg.cc/mZ6RBzmp/al-arafah-islami-bank-limited-2.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "This is not known");
        hashMap.put("ph",           "0322 356070, 018 11448041");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "ALARBDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "015750266");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "info@aibl.com.bd");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "This is not known");
        arrayList.add(hashMap);


    }

    public void DutchBanglaBank(){

        arrayList = new ArrayList<>();
        hashMap = new HashMap<>();
        hashMap.put("itemType",     "DutchBanglaBank");
        hashMap.put("BankName",     "Dutch-Bangla Bank PLC");
        hashMap.put("BranchName",   "Basurhat Branch");
        hashMap.put("AddressTv",    "Address");
        hashMap.put("Address",      "Tanha Bhaban, College Road, Bashurhat, Companiganj, Noakhali");
        hashMap.put("BankImage",    "https://i.postimg.cc/sg3RJYxX/dutch-bangla-bank-logo.jpg");
        hashMap.put("Fax",          "Fax");
        hashMap.put("FaxDes",       "03223 56010");
        hashMap.put("ph",           "16216, +880 96 66716216");
        hashMap.put("SWIFTCode",    "SWIFTCode");
        hashMap.put("SWIFTCodeDes",     "DBBLBDDH");
        hashMap.put("RoutingNumber",    "RoutingNumber");
        hashMap.put("RoutingNumberDes", "090750252");
        hashMap.put("Email",            "Email");
        hashMap.put("EmailDes",         "deder.rubel@dutchbanglabank.com");
        hashMap.put("BranchCode",       "BranchCode");
        hashMap.put("BranchCodeDes",    "166");
        arrayList.add(hashMap);

    }



}