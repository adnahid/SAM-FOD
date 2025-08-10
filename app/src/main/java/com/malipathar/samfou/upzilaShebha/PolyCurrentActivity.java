package com.malipathar.samfou.upzilaShebha;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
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

import com.malipathar.samfou.ItemLayout.AmbulanceActivity;
import com.malipathar.samfou.R;
import com.malipathar.samfou.otherPackage.PDFViewActivity;
import com.malipathar.samfou.otherPackage.WebViewActivity;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.HashMap;

import de.hdodenhof.circleimageview.CircleImageView;

public class PolyCurrentActivity extends AppCompatActivity {

    public static String toolText = "";
    RecyclerView polyCurrentRecyclerView;
    Toolbar toolbar;
    ArrayList<HashMap<String,String>> arrayList = new ArrayList<>();
    HashMap<String,String> hashMap = new HashMap<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_poly_current);

        toolbar = findViewById(R.id.toolbar);
        polyCurrentRecyclerView = findViewById(R.id.polyCurrentRecyclerView);
        toolbar.setTitle(toolText);

        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });




        DetailsTable();
        PolyAdapter polyAdapter = new PolyAdapter();
        polyCurrentRecyclerView.setAdapter(polyAdapter);
        polyCurrentRecyclerView.setLayoutManager(new LinearLayoutManager(PolyCurrentActivity.this));


    }
    private class PolyAdapter extends RecyclerView.Adapter{

        int Native = 0;
        int Read = 1;


        private class readHolder extends RecyclerView.ViewHolder{
            TextView polySectorName,polyNumberText;
            CircleImageView polyItemImage;
            CardView polyCardView;

            public readHolder(@NonNull View itemView) {
                super(itemView);
                polySectorName = itemView.findViewById(R.id.polySectorName);
                polyNumberText = itemView.findViewById(R.id.polyNumberText);
                polyItemImage = itemView.findViewById(R.id.polyItemImage);
                polyCardView = itemView.findViewById(R.id.polyCardView);
            }
        }



        @NonNull
        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater layoutInflater = getLayoutInflater();


            View view = layoutInflater.inflate(R.layout.poly, parent, false);
            return new PolyAdapter.readHolder(view);

        }


        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

            //if (getItemViewType(position)==Read){
            PolyAdapter.readHolder readHolder = (PolyAdapter.readHolder) holder;
            hashMap = arrayList.get(position);
            //hashMap = finalArrayList.get(position);
            String sectorName  = hashMap.get("sectorName");
            String numberText = hashMap.get("numberText");
            String image  = hashMap.get("image");

            readHolder.polySectorName.setText(sectorName);
            readHolder.polyNumberText.setText(numberText);
            Picasso.get().load(image).placeholder(R.drawable.person).into(readHolder.polyItemImage);
            readHolder.polyCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.polyCardView.getContext(),R.anim.recycler_anim02));


            if (position == 0){

                readHolder.polyCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        WebViewActivity.ToolBarText = sectorName;
                        WebViewActivity.url = "http://www.rebpbs.com/";
                        Intent intent = new Intent(PolyCurrentActivity.this, WebViewActivity.class);
                        startActivity(intent);
                    }
                });

            } else if (position == 1) {
                readHolder.polyCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        WebViewActivity.ToolBarText = sectorName;
                        WebViewActivity.url = "https://drive.google.com/file/d/1U-hZP5f7JhgiydBdfK9WqrJU48-2q1Cr/view?usp=sharing";
                        Intent intent = new Intent(PolyCurrentActivity.this, WebViewActivity.class);
                        startActivity(intent);
                    }
                });
            }
            else if (position == 2) {
                readHolder.polyCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        WebViewActivity.ToolBarText = sectorName;
                        WebViewActivity.url = "https://drive.google.com/file/d/1U-hZP5f7JhgiydBdfK9WqrJU48-2q1Cr/view?usp=sharing";
                        Intent intent = new Intent(PolyCurrentActivity.this, WebViewActivity.class);
                        startActivity(intent);

                    }
                });
            }
            else if (position == 3) {
                readHolder.polyCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        WebViewActivity.ToolBarText = sectorName;
                        WebViewActivity.url = "http://industry.rebpbs.com/UI/App/frm_main_application.aspx";
                        Intent intent = new Intent(PolyCurrentActivity.this, WebViewActivity.class);
                        startActivity(intent);
                    }
                });



            }

            else if (position == 4) {

                readHolder.polyCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        WebViewActivity.ToolBarText = sectorName;
                        WebViewActivity.url = "http://www.rebpbs.com/UI/frm_feedback.aspx";
                        Intent intent = new Intent(PolyCurrentActivity.this, WebViewActivity.class);
                        startActivity(intent);

                    }
                });



            }
            else if (position == 5) {

                readHolder.polyCardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        WebViewActivity.ToolBarText = sectorName;
                        WebViewActivity.url = "http://industry.rebpbs.com/UI/frm_payment_gateway.aspx";
                        Intent intent = new Intent(PolyCurrentActivity.this, WebViewActivity.class);
                        startActivity(intent);
                    }
                });



            }



        }

        @Override
        public int getItemCount() {
            return arrayList.size();
            //return finalArrayList.size();
        }


    }

    public void DetailsTable(){

        arrayList = new ArrayList<>();
        hashMap = new HashMap<>();
        hashMap.put("sectorName","আবেদনের নিয়ম");
        hashMap.put("numberText","16163");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("sectorName","নতুন সংযোগের জন্য আবেদন");
        hashMap.put("numberText","16163");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("sectorName","শিল্প সংযোগ আবেদনের নিয়ম");
        hashMap.put("numberText","999");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("sectorName","শিল্প সংযোগের আবেদন");
        hashMap.put("numberText","999");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("sectorName","ফি পরিশোধ করণ");
        hashMap.put("numberText","333");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("sectorName","অভিযোগ কেন্দ্র");
        hashMap.put("numberText","333");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("sectorName","জোনাল অফিস");
        hashMap.put("numberText","999");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        arrayList.add(hashMap);





    }
}