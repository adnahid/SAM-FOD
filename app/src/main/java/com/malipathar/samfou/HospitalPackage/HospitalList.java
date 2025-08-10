package com.malipathar.samfou.HospitalPackage;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.malipathar.samfou.R;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.HashMap;

public class HospitalList extends AppCompatActivity {
    public static String toolText = "";
    RecyclerView hospitalNameRecyclerView;

    Toolbar toolbar;

    ArrayList<HashMap<String,String>> arrayList = new ArrayList<>();
    HashMap<String,String> hashMap = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hospital_list);
        hospitalNameRecyclerView = findViewById(R.id.hospitalNameRecyclerView);
        toolbar = findViewById(R.id.toolbar);


        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });


        DetailsTable();
        HospitalGirdAdapter hospitalGirdAdapter  = new HospitalGirdAdapter();
        hospitalNameRecyclerView.setAdapter(hospitalGirdAdapter);
        hospitalNameRecyclerView.setLayoutManager(new GridLayoutManager(HospitalList.this,2));


    }
    private class HospitalGirdAdapter extends RecyclerView.Adapter{

        int Native = 0;
        int Read = 1;


        private class readHolder extends RecyclerView.ViewHolder{
            TextView dcHosNameTextTv;
            ImageView hosListImage;
            CardView dcNameCard;


            public readHolder(@NonNull View itemView) {
                super(itemView);
                dcNameCard = itemView.findViewById(R.id.dcNameCard);
                hosListImage = itemView.findViewById(R.id.hosListImage);
                dcHosNameTextTv = itemView.findViewById(R.id.dcHosNameTextTv);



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

            View view = layoutInflater.inflate(R.layout.hospital_name_item, parent, false);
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
            String hsName  = hashMap.get("hsName");
            String hsImage = hashMap.get("hsImage");



            readHolder.dcNameCard.startAnimation(AnimationUtils.loadAnimation(readHolder.dcNameCard.getContext(),R.anim.recycler_anim02));
            Picasso.get().load(hsImage).placeholder(R.drawable.person).into(readHolder.hosListImage);
            readHolder.dcHosNameTextTv.setText(hsName);


            readHolder.dcNameCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (position==0){
                        Toast.makeText(HospitalList.this, ""+hsName, Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(HospitalList.this, Hospital01.class);
                        startActivity(intent);
                    }
                    else if (position==1) {
                        Toast.makeText(HospitalList.this, ""+hsName, Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(HospitalList.this, Hospital01.class);
                        startActivity(intent);
                    }
                    else if (position==2) {
                        Toast.makeText(HospitalList.this, ""+hsName, Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(HospitalList.this, Hospital01.class);
                        startActivity(intent);
                    }
                    else if (position ==3) {
                        Toast.makeText(HospitalList.this, ""+hsName, Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(HospitalList.this, Hospital01.class);
                        startActivity(intent);

                    }


                }
            });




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
        hashMap.put("hsName","হসপিটাল 1");
        hashMap.put("hsImage","https://cdn-icons-png.flaticon.com/128/11404/11404937.png");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("hsName","হসপিটাল 2");
        hashMap.put("hsImage","https://cdn-icons-png.flaticon.com/128/11404/11404937.png");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("hsName","হসপিটাল 3");
        hashMap.put("hsImage","https://cdn-icons-png.flaticon.com/128/11404/11404937.png");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("hsName","হসপিটাল 4");
        hashMap.put("hsImage","https://cdn-icons-png.flaticon.com/128/11404/11404937.png");
        arrayList.add(hashMap);



    }
}