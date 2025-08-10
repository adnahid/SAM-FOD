package com.malipathar.samfou.NagorikSheba;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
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

import com.malipathar.samfou.R;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

import de.hdodenhof.circleimageview.CircleImageView;

public class TraningCenter extends AppCompatActivity {

    RecyclerView traningRecyclerView;
    Toolbar toolbar;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    HashMap<String, String> hashMap = new HashMap<>();
    String body = "hi there";
    public static String toolText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_traning_center);

        traningRecyclerView = findViewById(R.id.traningRecyclerView);
        toolbar = findViewById(R.id.toolbar);
        DetailsTable();

        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });

        toolbar.setTitle(toolText);


        TraningAdapter traningAdapter = new TraningAdapter();
        traningRecyclerView.setAdapter(traningAdapter);
        traningRecyclerView.setLayoutManager(new LinearLayoutManager(TraningCenter.this));



    }

    private class TraningAdapter extends RecyclerView.Adapter{

        int Native = 0;
        int Read = 1;


        private class readHolder extends RecyclerView.ViewHolder{
            TextView titleTv,nameTv;
            CircleImageView itemImage;
            CardView cardView;



            public readHolder(@NonNull View itemView) {
                super(itemView);

                titleTv = itemView.findViewById(R.id.titleTv);
                nameTv = itemView.findViewById(R.id.nameTv);
                itemImage = itemView.findViewById(R.id.itemImage);
                cardView = itemView.findViewById(R.id.cardView);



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


            View view = layoutInflater.inflate(R.layout.sebha_item, parent, false);
            return new readHolder(view);
//            if (viewType == Read) {
//                View view = layoutInflater.inflate(R.layout.ambulance_item, parent, false);
//                return new readHolder(view);
//
//            }

//            View view = layoutInflater.inflate(R.layout.native_item, parent, false);
//            return new nativeHolder(view);
        }


        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

            //if (getItemViewType(position)==Read){
            readHolder readHolder = (readHolder) holder;
            hashMap = arrayList.get(position);
            //hashMap = finalArrayList.get(position);
            String name  = hashMap.get("name");
            String tile = hashMap.get("title");
            String image  = hashMap.get("image");
            String phone  = hashMap.get("phone");
            String text1  = hashMap.get("textLine1st");
            String text1des = hashMap.get("textLine1stDes");
            String text2  = hashMap.get("textLine2nd");
            String text2des = hashMap.get("textLine2ndDes");
            String text3  = hashMap.get("textLine3rd");
            String text3des  = hashMap.get("textLine3rdDes");
            String text4  = hashMap.get("textLine4th");
            String text4des  = hashMap.get("textLine4thDes");



            readHolder.cardView.startAnimation(AnimationUtils.loadAnimation(readHolder.cardView.getContext(),R.anim.recycler_anim02));

            readHolder.titleTv.setText(tile);
            readHolder.nameTv.setText(name);

            Picasso.get().load(image).placeholder(R.drawable.person).into(readHolder.itemImage);

            readHolder.cardView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                }
            });

            readHolder.cardView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(TraningCenter.this,CenterPallerInternetProfile.class);

                    CenterPallerInternetProfile.Name = name;
                    CenterPallerInternetProfile.Title = tile;
                    CenterPallerInternetProfile.TextTv1 = text1;
                    CenterPallerInternetProfile.TextTv1des = text1des;
                    CenterPallerInternetProfile.TextTv2 = text2;
                    CenterPallerInternetProfile.TextTv2des = text2des;
                    CenterPallerInternetProfile.TextTv3 = text3;
                    CenterPallerInternetProfile.TextTv3des = text3des;
                    CenterPallerInternetProfile.TextTv4 = text4;
                    CenterPallerInternetProfile.TextTv4des = text4des;
                    CenterPallerInternetProfile.ph = phone;
                    CenterPallerInternetProfile.toolText = toolText;

                    Bitmap bitmap = ( (BitmapDrawable) readHolder.itemImage.getDrawable() ).getBitmap();
                    CenterPallerInternetProfile.ImageBitmap = bitmap;

                    startActivity(intent);
                }
            });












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


//        @Override
//        public int getItemViewType(int position) {
//
//          //  hashMap = finalArrayList.get(position);
//            hashMap = arrayList.get(position);
//            String itemType = hashMap.get("itemType");
//            if (itemType.contains("read")) return Read;
//            else
//                return Native;
//
//        }

    }





    public void DetailsTable(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("name"," প্রোঃ খায়রুল বাসার।");
        hashMap.put("title"," টি.কে. ডিজিটাল সেন্টার");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        hashMap.put("phone"," 01810-306787");
        hashMap.put("textLine1st","বিশেষ সুবিধা");
        hashMap.put("textLine1stDes","দরিদ্র ও মেধাবীদের সর্বোচ্চ সুবিধা প্রদান করা হয়।");
        hashMap.put("textLine2nd","কোর্স");
        hashMap.put("textLine2ndDes","বিভিন্ন মেয়াদী কোর্স করানো হয়।");
        hashMap.put("textLine3rd","যা যা শেখানো হয়");
        hashMap.put("textLine3rdDes","-মাইক্রোসফট ওয়ার্ড, মাইক্রোসফট এক্সেল, ফটোশপ,অনলাইন ব্রাউজিং");
        hashMap.put("textLine4th","ঠিকানা");
        hashMap.put("textLine4thDes","চরএলাহী বাজার, কোম্পানীগঞ্জ,নোয়াখালী।");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("name"," প্রোঃ খায়রুল বাসার।");
        hashMap.put("title"," টি.কে. ডিজিটাল সেন্টার");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        hashMap.put("phone"," 01810-306787");
        hashMap.put("textLine1st","বিশেষ সুবিধা");
        hashMap.put("textLine1stDes","দরিদ্র ও মেধাবীদের সর্বোচ্চ সুবিধা প্রদান করা হয়।");
        hashMap.put("textLine2nd","কোর্স");
        hashMap.put("textLine2ndDes","বিভিন্ন মেয়াদী কোর্স করানো হয়।");
        hashMap.put("textLine3rd","যা যা শেখানো হয়");
        hashMap.put("textLine3rdDes","-মাইক্রোসফট ওয়ার্ড, মাইক্রোসফট এক্সেল, ফটোশপ,অনলাইন ব্রাউজিং");
        hashMap.put("textLine4th","ঠিকানা");
        hashMap.put("textLine4thDes","চরএলাহী বাজার, কোম্পানীগঞ্জ,নোয়াখালী।");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("name"," প্রোঃ খায়রুল বাসার।");
        hashMap.put("title"," টি.কে. ডিজিটাল সেন্টার");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        hashMap.put("phone"," 01810-306787");
        hashMap.put("textLine1st","বিশেষ সুবিধা");
        hashMap.put("textLine1stDes","দরিদ্র ও মেধাবীদের সর্বোচ্চ সুবিধা প্রদান করা হয়।");
        hashMap.put("textLine2nd","কোর্স");
        hashMap.put("textLine2ndDes","বিভিন্ন মেয়াদী কোর্স করানো হয়।");
        hashMap.put("textLine3rd","যা যা শেখানো হয়");
        hashMap.put("textLine3rdDes","-মাইক্রোসফট ওয়ার্ড, মাইক্রোসফট এক্সেল, ফটোশপ,অনলাইন ব্রাউজিং");
        hashMap.put("textLine4th","ঠিকানা");
        hashMap.put("textLine4thDes","চরএলাহী বাজার, কোম্পানীগঞ্জ,নোয়াখালী।");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("name"," প্রোঃ খায়রুল বাসার।");
        hashMap.put("title"," টি.কে. ডিজিটাল সেন্টার");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        hashMap.put("phone"," 01810-306787");
        hashMap.put("textLine1st","বিশেষ সুবিধা");
        hashMap.put("textLine1stDes","দরিদ্র ও মেধাবীদের সর্বোচ্চ সুবিধা প্রদান করা হয়।");
        hashMap.put("textLine2nd","কোর্স");
        hashMap.put("textLine2ndDes","বিভিন্ন মেয়াদী কোর্স করানো হয়।");
        hashMap.put("textLine3rd","যা যা শেখানো হয়");
        hashMap.put("textLine3rdDes","-মাইক্রোসফট ওয়ার্ড, মাইক্রোসফট এক্সেল, ফটোশপ,অনলাইন ব্রাউজিং");
        hashMap.put("textLine4th","ঠিকানা");
        hashMap.put("textLine4thDes","চরএলাহী বাজার, কোম্পানীগঞ্জ,নোয়াখালী।");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("name"," প্রোঃ খায়রুল বাসার।");
        hashMap.put("title"," টি.কে. ডিজিটাল সেন্টার");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        hashMap.put("phone"," 01810-306787");
        hashMap.put("textLine1st","বিশেষ সুবিধা");
        hashMap.put("textLine1stDes","দরিদ্র ও মেধাবীদের সর্বোচ্চ সুবিধা প্রদান করা হয়।");
        hashMap.put("textLine2nd","কোর্স");
        hashMap.put("textLine2ndDes","বিভিন্ন মেয়াদী কোর্স করানো হয়।");
        hashMap.put("textLine3rd","যা যা শেখানো হয়");
        hashMap.put("textLine3rdDes","-মাইক্রোসফট ওয়ার্ড, মাইক্রোসফট এক্সেল, ফটোশপ,অনলাইন ব্রাউজিং");
        hashMap.put("textLine4th","ঠিকানা");
        hashMap.put("textLine4thDes","চরএলাহী বাজার, কোম্পানীগঞ্জ,নোয়াখালী।");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("name"," প্রোঃ খায়রুল বাসার।");
        hashMap.put("title"," টি.কে. ডিজিটাল সেন্টার");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        hashMap.put("phone"," 01810-306787");
        hashMap.put("textLine1st","বিশেষ সুবিধা");
        hashMap.put("textLine1stDes","দরিদ্র ও মেধাবীদের সর্বোচ্চ সুবিধা প্রদান করা হয়।");
        hashMap.put("textLine2nd","কোর্স");
        hashMap.put("textLine2ndDes","বিভিন্ন মেয়াদী কোর্স করানো হয়।");
        hashMap.put("textLine3rd","যা যা শেখানো হয়");
        hashMap.put("textLine3rdDes","-মাইক্রোসফট ওয়ার্ড, মাইক্রোসফট এক্সেল, ফটোশপ,অনলাইন ব্রাউজিং");
        hashMap.put("textLine4th","ঠিকানা");
        hashMap.put("textLine4thDes","চরএলাহী বাজার, কোম্পানীগঞ্জ,নোয়াখালী।");
        arrayList.add(hashMap);




    }
}