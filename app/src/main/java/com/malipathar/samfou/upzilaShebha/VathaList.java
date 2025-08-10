package com.malipathar.samfou.upzilaShebha;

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
import com.malipathar.samfou.otherPackage.PDFViewActivity;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

import de.hdodenhof.circleimageview.CircleImageView;

public class VathaList extends AppCompatActivity {

    public static String toolText = "";
    ArrayList<HashMap<String,String>> arrayList = new ArrayList<>();
    HashMap<String,String> hashMap = new HashMap<>();

    RecyclerView VathaRecyclerView;
    Toolbar toolbar;
    TextInputLayout textInputLayoutVatha;
    MaterialAutoCompleteTextView vathaInputTV;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vatha_list);
        toolbar = findViewById(R.id.toolbar);
        VathaRecyclerView = findViewById(R.id.VathaRecyclerView);
        textInputLayoutVatha = findViewById(R.id.textInputLayoutVatha);
        vathaInputTV = findViewById(R.id.vathaInputTV);

        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });
        toolbar.setTitle(toolText);


        String[] items = {"ইউনিয়ন 1", "ইউনিয়ন 2", "ইউনিয়ন 3", "ইউনিয়ন 4", "ইউনিয়ন 5","ইউনিয়ন 6"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        vathaInputTV.setAdapter(adapter);

        vathaInputTV.setOnItemClickListener((parent, view, position, id) -> {
            String selectedItem = adapter.getItem(position);
            if (position==0) {

                DetailsTable1();
                VathaAapter vathaAapter = new VathaAapter ();
                VathaRecyclerView.setAdapter(vathaAapter);
                VathaRecyclerView.setLayoutManager(new LinearLayoutManager(VathaList.this));
                Toast.makeText(VathaList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            } else if (position==1) {

                DetailsTable2();
                VathaAapter vathaAapter = new VathaAapter ();
                VathaRecyclerView.setAdapter(vathaAapter);
                VathaRecyclerView.setLayoutManager(new LinearLayoutManager(VathaList.this));
                Toast.makeText(VathaList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();


            } else if (position == 2) {

                DetailsTable3();
                VathaAapter vathaAapter = new VathaAapter ();
                VathaRecyclerView.setAdapter(vathaAapter);
                VathaRecyclerView.setLayoutManager(new LinearLayoutManager(VathaList.this));
                Toast.makeText(VathaList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            }
            else if (position == 3){

                DetailsTable4();
                VathaAapter vathaAapter = new VathaAapter ();
                VathaRecyclerView.setAdapter(vathaAapter);
                VathaRecyclerView.setLayoutManager(new LinearLayoutManager(VathaList.this));
                Toast.makeText(VathaList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();


            }


        });


    }

    private class VathaAapter extends RecyclerView.Adapter{

        int Native = 0;
        int  DetailsTable1 = 1;
        int DetailsTable2 = 2;
        int DetailsTable3 = 3;
        int DetailsTable4 = 4;
        int DetailsTable5 = 5;
        int DetailsTable6 = 6;





        private class readHolder extends RecyclerView.ViewHolder{
            Button vathaName;

            public readHolder(@NonNull View itemView) {
                super(itemView);
                vathaName = itemView.findViewById(R.id.vathaName);


            }
        }



        @NonNull
        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater layoutInflater = getLayoutInflater();


            View view = layoutInflater.inflate(R.layout.vatha_item, parent, false);
            return new VathaAapter.readHolder(view);


        }


        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint("RecyclerView") int position) {


            if (getItemViewType(position)==DetailsTable1) {

                VathaAapter.readHolder readHolder = (VathaAapter.readHolder) holder;
                hashMap = arrayList.get(position);
                String dName = hashMap.get("name");

                //Picasso.get().load(dcImage).placeholder(R.drawable.doctor).into(readHolder.dcImage);
                readHolder.vathaName.startAnimation(AnimationUtils.loadAnimation(readHolder.vathaName.getContext(),R.anim.recycler_anim03));
                readHolder.vathaName.setText(dName);


                Random rnd = new Random();
                int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
                readHolder.vathaName.setBackgroundColor(color);

                readHolder.vathaName.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (position==0){
                            //PdfViewer.assetsName = "companyganj.pdf";

                            PDFViewActivity.ToolText = dName;
                            PDFViewActivity.pdfUrl = "https://drive.google.com/file/d/1fRo0QiWhxxPZoXioopv8e1C7w1jOGmvN/view?usp=sharing";
                            Intent intent = new Intent(VathaList.this, PDFViewActivity.class);
                            startActivity(intent);
                            Toast.makeText(VathaList.this, ""+dName, Toast.LENGTH_SHORT).show();

                        }
                        else if (position==1) {

                            PDFViewActivity.ToolText = dName;
                            PDFViewActivity.pdfUrl = "https://drive.google.com/file/d/1oLVt4H3SOl1oAkwoXPmJRm8g11Q9sT44/view?usp=sharing";
                            Intent intent = new Intent(VathaList.this, PDFViewActivity.class);
                            startActivity(intent);
                            Toast.makeText(VathaList.this, ""+dName, Toast.LENGTH_SHORT).show();
                        }
                        else if (position==2) {
                            PDFViewActivity.ToolText = dName;
                            PDFViewActivity.pdfUrl = "https://drive.google.com/file/d/1jaaLD56a8NREnrA3njwjo1VhVPrZRYsA/view?usp=sharing";
                            Intent intent = new Intent(VathaList.this, PDFViewActivity.class);
                            startActivity(intent);
                            Toast.makeText(VathaList.this, ""+dName, Toast.LENGTH_SHORT).show();

                        }

                    }
                });





            }

            else if (getItemViewType(position)==DetailsTable2) {

                VathaAapter.readHolder readHolder = (VathaAapter.readHolder) holder;
                hashMap = arrayList.get(position);
                String dName = hashMap.get("name");

                //Picasso.get().load(dcImage).placeholder(R.drawable.doctor).into(readHolder.dcImage);
                readHolder.vathaName.startAnimation(AnimationUtils.loadAnimation(readHolder.vathaName.getContext(),R.anim.recycler_anim03));
                readHolder.vathaName.setText(dName);


                Random rnd = new Random();
                int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
                readHolder.vathaName.setBackgroundColor(color);

                readHolder.vathaName.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (position==0){
                            //PdfViewer.assetsName = "companyganj.pdf";

                            PDFViewActivity.ToolText = dName;
                            PDFViewActivity.pdfUrl = "https://drive.google.com/file/d/1fRo0QiWhxxPZoXioopv8e1C7w1jOGmvN/view?usp=sharing";
                            Intent intent = new Intent(VathaList.this, PDFViewActivity.class);
                            startActivity(intent);
                            Toast.makeText(VathaList.this, ""+dName, Toast.LENGTH_SHORT).show();

                        }
                        else if (position==1) {

                            PDFViewActivity.ToolText = dName;
                            PDFViewActivity.pdfUrl = "https://drive.google.com/file/d/1oLVt4H3SOl1oAkwoXPmJRm8g11Q9sT44/view?usp=sharing";
                            Intent intent = new Intent(VathaList.this, PDFViewActivity.class);
                            startActivity(intent);
                            Toast.makeText(VathaList.this, ""+dName, Toast.LENGTH_SHORT).show();
                        }
                        else if (position==2) {
                            PDFViewActivity.ToolText = dName;
                            PDFViewActivity.pdfUrl = "https://drive.google.com/file/d/1jaaLD56a8NREnrA3njwjo1VhVPrZRYsA/view?usp=sharing";
                            Intent intent = new Intent(VathaList.this, PDFViewActivity.class);
                            startActivity(intent);
                            Toast.makeText(VathaList.this, ""+dName, Toast.LENGTH_SHORT).show();

                        }

                    }
                });




            }





//            Random rnd = new Random();
//            int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
//            readHolder.semesterCardView.setBackgroundColor(color);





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
            if (itemType.contains("DetailsTable1")){
                return DetailsTable1;

            } else if (itemType.contains("DetailsTable2")) {
                return DetailsTable2;

            } else if (itemType.contains("DetailsTable3")) {
                return DetailsTable3;

            }

            return DetailsTable4;

        }

    }


    public void DetailsTable1(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("name","প্রতিবন্ধী ভাতাভোগীদের তালিকা");
        hashMap.put("itemType","DetailsTable1");

        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","প্রবাসীদের তালিকা");
        hashMap.put("itemType","DetailsTable1");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","বয়স্ক ভাতা");
        hashMap.put("itemType","DetailsTable1");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","বিধবা ভাতা");
        hashMap.put("itemType","DetailsTable1");
        arrayList.add(hashMap);




    }

    public void DetailsTable2(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("name","প্রতিবন্ধী ভাতাভোগীদের তালিকা");
        hashMap.put("itemType","DetailsTable2");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","প্রবাসীদের তালিকা");
        hashMap.put("itemType","DetailsTable2");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","বয়স্ক ভাতা");
        hashMap.put("itemType","DetailsTable2");
        arrayList.add(hashMap);



    }

    public void DetailsTable3(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("name","প্রতিবন্ধী ভাতাভোগীদের তালিকা");
        hashMap.put("itemType","DetailsTable3");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","প্রবাসীদের তালিকা");
        hashMap.put("itemType","DetailsTable3");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","বয়স্ক ভাতা");
        hashMap.put("itemType","DetailsTable3");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","বিধবা ভাতা");
        hashMap.put("itemType","DetailsTable3");
        arrayList.add(hashMap);




    }

    public void DetailsTable4(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("name","প্রতিবন্ধী ভাতাভোগীদের তালিকা");
        hashMap.put("itemType","DetailsTable4");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","প্রবাসীদের তালিকা");
        hashMap.put("itemType","DetailsTable4");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","বয়স্ক ভাতা");
        hashMap.put("itemType","DetailsTable4");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","বিধবা ভাতা");
        hashMap.put("itemType","DetailsTable4");
        arrayList.add(hashMap);




    }


}