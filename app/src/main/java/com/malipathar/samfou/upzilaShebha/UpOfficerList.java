package com.malipathar.samfou.upzilaShebha;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ArrayAdapter;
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

import de.hdodenhof.circleimageview.CircleImageView;

public class UpOfficerList extends AppCompatActivity {

    ArrayList<HashMap<String,String>> arrayList = new ArrayList<>();
    HashMap<String,String> hashMap = new HashMap<>();

    RecyclerView upListRecyclerView;
    Toolbar toolbar;
    TextInputLayout textInputLayout;
    MaterialAutoCompleteTextView inputTV;
    public static String toolText = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_up_officer_list);
        toolbar = findViewById(R.id.toolbar);
        upListRecyclerView = findViewById(R.id.upListRecyclerView);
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


        String[] items = {"প্রাণিসম্পদ কর্মকর্তা", "কৃষি অফিসার", "মৎস্য কর্মকর্তা", "শিক্ষা অফিসার", "নির্বাচন অফিসার","খাদ্য নিয়ন্ত্রক প্রহরী","উপজেলা ভূমি অফিস","সাব-রেজিস্ট্রার"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, items);
        inputTV.setAdapter(adapter);



        inputTV.setOnItemClickListener((parent, view, position, id) -> {
            String selectedItem = adapter.getItem(position);
            if (position==0) {

                AminalOfficerTable();
                BookListAdapter bookListAdapter = new BookListAdapter();
                upListRecyclerView.setAdapter(bookListAdapter);
                upListRecyclerView.setLayoutManager(new LinearLayoutManager(UpOfficerList.this));
                Toast.makeText(UpOfficerList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            } else if (position==1) {

                FarmerOfficerTable();
                BookListAdapter bookListAdapter = new BookListAdapter();
                upListRecyclerView.setAdapter(bookListAdapter);
                upListRecyclerView.setLayoutManager(new LinearLayoutManager(UpOfficerList.this));
                Toast.makeText(UpOfficerList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            } else if (position == 2) {

                FishOfficerTable();
                BookListAdapter bookListAdapter = new BookListAdapter();
                upListRecyclerView.setAdapter(bookListAdapter);
                upListRecyclerView.setLayoutManager(new LinearLayoutManager(UpOfficerList.this));
                Toast.makeText(UpOfficerList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            }
            else if (position == 3){

                EducationalOfficerTable();
                BookListAdapter bookListAdapter = new BookListAdapter();
                upListRecyclerView.setAdapter(bookListAdapter);
                upListRecyclerView.setLayoutManager(new LinearLayoutManager(UpOfficerList.this));
                Toast.makeText(UpOfficerList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            } else if (position == 4){
                ElectionOfficerTable();
                BookListAdapter bookListAdapter = new BookListAdapter();
                upListRecyclerView.setAdapter(bookListAdapter);
                upListRecyclerView.setLayoutManager(new LinearLayoutManager(UpOfficerList.this));
                Toast.makeText(UpOfficerList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            }else if (position == 5){
                FoodOfficerTable();
                BookListAdapter bookListAdapter = new BookListAdapter();
                upListRecyclerView.setAdapter(bookListAdapter);
                upListRecyclerView.setLayoutManager(new LinearLayoutManager(UpOfficerList.this));
                Toast.makeText(UpOfficerList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            }else if (position == 6){
                VumiOfficeTable();
                BookListAdapter bookListAdapter = new BookListAdapter();
                upListRecyclerView.setAdapter(bookListAdapter);
                upListRecyclerView.setLayoutManager(new LinearLayoutManager(UpOfficerList.this));
                Toast.makeText(UpOfficerList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            }else if (position == 7){
                SubRegTable();
                BookListAdapter bookListAdapter = new BookListAdapter();
                upListRecyclerView.setAdapter(bookListAdapter);
                upListRecyclerView.setLayoutManager(new LinearLayoutManager(UpOfficerList.this));
                Toast.makeText(UpOfficerList.this, ""+selectedItem, Toast.LENGTH_SHORT).show();

            }

        });



    }

    private class BookListAdapter extends RecyclerView.Adapter{

        int Native = 0;
        int AminalOfficerTable = 1;
        int FarmerOfficerTable = 2;
        int FishOfficerTable = 3;
        int EducationalOfficerTable = 4;
        int ElectionOfficerTable = 5;
        int FoodOfficerTable = 6;
        int VumiOfficeTable = 7;
        int SubRegTable = 8;




        private class readHolder extends RecyclerView.ViewHolder{
            TextView upName,upBatchNo,upDegree,upGmail;
            CircleImageView uPImage;
            CardView upItemCard;

            public readHolder(@NonNull View itemView) {
                super(itemView);
                upName = itemView.findViewById(R.id.upName);
                upBatchNo = itemView.findViewById(R.id.upBatchNo);
                upDegree = itemView.findViewById(R.id.upDegree);
                uPImage = itemView.findViewById(R.id.uPImage);
                upItemCard = itemView.findViewById(R.id.upItemCard);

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


            View view = layoutInflater.inflate(R.layout.up_item, parent, false);
            return new readHolder(view);


        }


        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint("RecyclerView") int position) {


            if (getItemViewType(position)==AminalOfficerTable) {
                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);
                //hashMap = finalArrayList.get(position);

                String upName  = hashMap.get("upName");
                String upLevel = hashMap.get("upLevel");
                String upNumber  = hashMap.get("upNumber");
                String upImage = hashMap.get("upImage");
                String upGmail = hashMap.get("upGmail");
                String upTime = hashMap.get("upTime");
                String upBatch = hashMap.get("upBatch");
                String upTimeTitle = hashMap.get("upTimeTitle");
                String upBatchNo = hashMap.get("upBatchNo");
                String sectorName = hashMap.get("sectorName");

                readHolder.upItemCard.startAnimation(AnimationUtils.loadAnimation(readHolder.upItemCard.getContext(),R.anim.recycler_anim04));
                Picasso.get().load(upImage).placeholder(R.drawable.person).into(readHolder.uPImage);

                toolbar.setTitle(sectorName);
                readHolder.upName.setText(upName);
                readHolder.upBatchNo.setText(upBatch);
                readHolder.upDegree.setText(upLevel);


                readHolder.upItemCard.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(UpOfficerList.this, OfficerRelatedPersonProfile.class);

                        OfficerRelatedPersonProfile.UPGmail = upGmail;
                        OfficerRelatedPersonProfile.UPName = upName;
                        OfficerRelatedPersonProfile.UPLevel = upLevel;
                        OfficerRelatedPersonProfile.UPPhone = upNumber;
                        OfficerRelatedPersonProfile.UPJoinTimeTitle = upTimeTitle;
                        OfficerRelatedPersonProfile.UPJoinTime = upTime;
                        OfficerRelatedPersonProfile.UPBscBatch = upBatch;
                        OfficerRelatedPersonProfile.UPBscBatchNo = upBatchNo;
                        OfficerRelatedPersonProfile.toolText = sectorName;


                        Bitmap bitmap = ( (BitmapDrawable) readHolder.uPImage.getDrawable() ).getBitmap();
                        OfficerRelatedPersonProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });



            }

            else if (getItemViewType(position)==EducationalOfficerTable) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);
                String upName  = hashMap.get("upName");
                String upLevel = hashMap.get("upLevel");
                String upNumber  = hashMap.get("upNumber");
                String upImage = hashMap.get("upImage");
                String upGmail = hashMap.get("upGmail");
                String upTime = hashMap.get("upTime");
                String upBatch = hashMap.get("upBatch");
                String upTimeTitle = hashMap.get("upTimeTitle");
                String upBatchNo = hashMap.get("upBatchNo");
                String sectorName = hashMap.get("sectorName");

                readHolder.upItemCard.startAnimation(AnimationUtils.loadAnimation(readHolder.upItemCard.getContext(),R.anim.recycler_anim01));
                Picasso.get().load(upImage).placeholder(R.drawable.person).into(readHolder.uPImage);


                toolbar.setTitle(sectorName);
                readHolder.upName.setText(upName);
                readHolder.upBatchNo.setText(upTime);
                readHolder.upDegree.setText(upLevel);
                readHolder.upGmail.setText(upGmail);


                readHolder.upItemCard.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(UpOfficerList.this, OfficerRelatedPersonProfile.class);

                        OfficerRelatedPersonProfile.UPGmail = upGmail;
                        OfficerRelatedPersonProfile.UPName = upName;
                        OfficerRelatedPersonProfile.UPLevel = upLevel;
                        OfficerRelatedPersonProfile.UPPhone = upNumber;
                        OfficerRelatedPersonProfile.UPJoinTimeTitle = upTimeTitle;
                        OfficerRelatedPersonProfile.UPJoinTime = upTime;
                        OfficerRelatedPersonProfile.UPBscBatch = upBatch;
                        OfficerRelatedPersonProfile.UPBscBatchNo = upBatchNo;
                        OfficerRelatedPersonProfile.toolText = sectorName;

                        Bitmap bitmap = ( (BitmapDrawable) readHolder.uPImage.getDrawable() ).getBitmap();
                        OfficerRelatedPersonProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });



            }

            else if (getItemViewType(position)==ElectionOfficerTable) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);
                //hashMap = finalArrayList.get(position);
                String upName  = hashMap.get("upName");
                String upLevel = hashMap.get("upLevel");
                String upNumber  = hashMap.get("upNumber");
                String upImage = hashMap.get("upImage");
                String upGmail = hashMap.get("upGmail");
                String upTime = hashMap.get("upTime");
                String upBatch = hashMap.get("upBatch");
                String upTimeTitle = hashMap.get("upTimeTitle");
                String upBatchNo = hashMap.get("upBatchNo");
                String sectorName = hashMap.get("sectorName");

                toolbar.setTitle(sectorName);
                readHolder.upItemCard.startAnimation(AnimationUtils.loadAnimation(readHolder.upItemCard.getContext(),R.anim.recycler_anim04));
                Picasso.get().load(upImage).placeholder(R.drawable.person).into(readHolder.uPImage);



                readHolder.upName.setText(upName);
                readHolder.upBatchNo.setText(upTime);
                readHolder.upDegree.setText(upLevel);





                readHolder.upItemCard.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(UpOfficerList.this, OfficerRelatedPersonProfile.class);

                        OfficerRelatedPersonProfile.UPGmail = upGmail;
                        OfficerRelatedPersonProfile.UPName = upName;
                        OfficerRelatedPersonProfile.UPLevel = upLevel;
                        OfficerRelatedPersonProfile.UPPhone = upNumber;
                        OfficerRelatedPersonProfile.UPJoinTimeTitle = upTimeTitle;
                        OfficerRelatedPersonProfile.UPJoinTime = upTime;
                        OfficerRelatedPersonProfile.UPBscBatch = upBatch;
                        OfficerRelatedPersonProfile.UPBscBatchNo = upBatchNo;
                        OfficerRelatedPersonProfile.toolText = sectorName;

                        Bitmap bitmap = ( (BitmapDrawable) readHolder.uPImage.getDrawable() ).getBitmap();
                        OfficerRelatedPersonProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });


            }

            else if (getItemViewType(position)==FarmerOfficerTable) {


                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);
                //hashMap = finalArrayList.get(position);
                String upName = hashMap.get("upName");
                String upLevel = hashMap.get("upLevel");
                String upNumber = hashMap.get("upNumber");
                String upImage = hashMap.get("upImage");
                String upGmail = hashMap.get("upGmail");
                String upTime = hashMap.get("upTime");
                String upBatch = hashMap.get("upBatch");
                String upTimeTitle = hashMap.get("upTimeTitle");
                String upBatchNo = hashMap.get("upBatchNo");
                String sectorName = hashMap.get("sectorName");

                readHolder.upItemCard.startAnimation(AnimationUtils.loadAnimation(readHolder.upItemCard.getContext(), R.anim.recycler_anim03));
                Picasso.get().load(upImage).placeholder(R.drawable.person).into(readHolder.uPImage);


                toolbar.setTitle(sectorName);
                readHolder.upName.setText(upName);
                readHolder.upBatchNo.setText(upBatch);
                readHolder.upDegree.setText(upLevel);



                readHolder.upItemCard.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(UpOfficerList.this, OfficerRelatedPersonProfile.class);

                        OfficerRelatedPersonProfile.UPGmail = upGmail;
                        OfficerRelatedPersonProfile.UPName = upName;
                        OfficerRelatedPersonProfile.UPLevel = upLevel;
                        OfficerRelatedPersonProfile.UPPhone = upNumber;
                        OfficerRelatedPersonProfile.UPJoinTimeTitle = upTimeTitle;
                        OfficerRelatedPersonProfile.UPJoinTime = upTime;
                        OfficerRelatedPersonProfile.UPBscBatch = upBatch;
                        OfficerRelatedPersonProfile.UPBscBatchNo = upBatchNo;
                        OfficerRelatedPersonProfile.toolText = sectorName;

                        Bitmap bitmap = ((BitmapDrawable) readHolder.uPImage.getDrawable()).getBitmap();
                        OfficerRelatedPersonProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });

            }

            else if (getItemViewType(position)==FoodOfficerTable) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);
                //hashMap = finalArrayList.get(position);
                String upName  = hashMap.get("upName");
                String upLevel = hashMap.get("upLevel");
                String upNumber  = hashMap.get("upNumber");
                String upImage = hashMap.get("upImage");
                String upGmail = hashMap.get("upGmail");
                String upTime = hashMap.get("upTime");
                String upBatch = hashMap.get("upBatch");
                String upTimeTitle = hashMap.get("upTimeTitle");
                String upBatchNo = hashMap.get("upBatchNo");
                String sectorName = hashMap.get("sectorName");

                readHolder.upItemCard.startAnimation(AnimationUtils.loadAnimation(readHolder.upItemCard.getContext(),R.anim.recycler_anim02));
                Picasso.get().load(upImage).placeholder(R.drawable.person).into(readHolder.uPImage);

                toolbar.setTitle(sectorName);
                readHolder.upName.setText(upName);
                readHolder.upBatchNo.setText(upTime);
                readHolder.upDegree.setText(upLevel);




                readHolder.upItemCard.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(UpOfficerList.this, OfficerRelatedPersonProfile.class);

                        OfficerRelatedPersonProfile.UPGmail = upGmail;
                        OfficerRelatedPersonProfile.UPName = upName;
                        OfficerRelatedPersonProfile.UPLevel = upLevel;
                        OfficerRelatedPersonProfile.UPPhone = upNumber;
                        OfficerRelatedPersonProfile.UPJoinTimeTitle = upTimeTitle;
                        OfficerRelatedPersonProfile.UPJoinTime = upTime;
                        OfficerRelatedPersonProfile.UPBscBatch = upBatch;
                        OfficerRelatedPersonProfile.UPBscBatchNo = upBatchNo;
                        OfficerRelatedPersonProfile.toolText = sectorName;

                        Bitmap bitmap = ( (BitmapDrawable) readHolder.uPImage.getDrawable() ).getBitmap();
                        OfficerRelatedPersonProfile.ImageBitmap = bitmap;


                        startActivity(intent);
                    }
                });

            }

            else if (getItemViewType(position)==FishOfficerTable) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);
                //hashMap = finalArrayList.get(position);
                String upName  = hashMap.get("upName");
                String upLevel = hashMap.get("upLevel");
                String upNumber  = hashMap.get("upNumber");
                String upImage = hashMap.get("upImage");
                String upGmail = hashMap.get("upGmail");
                String upTime = hashMap.get("upTime");
                String upBatch = hashMap.get("upBatch");
                String upTimeTitle = hashMap.get("upTimeTitle");
                String upBatchNo = hashMap.get("upBatchNo");
                String sectorName = hashMap.get("sectorName");

                readHolder.upItemCard.startAnimation(AnimationUtils.loadAnimation(readHolder.upItemCard.getContext(),R.anim.recycler_anim02));
                Picasso.get().load(upImage).placeholder(R.drawable.person).into(readHolder.uPImage);



                toolbar.setTitle(sectorName);
                readHolder.upName.setText(upName);
                readHolder.upBatchNo.setText(upBatch);
                readHolder.upDegree.setText(upLevel);





                readHolder.upItemCard.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(UpOfficerList.this, OfficerRelatedPersonProfile.class);

                        OfficerRelatedPersonProfile.UPGmail = upGmail;
                        OfficerRelatedPersonProfile.UPName = upName;
                        OfficerRelatedPersonProfile.UPLevel = upLevel;
                        OfficerRelatedPersonProfile.UPPhone = upNumber;
                        OfficerRelatedPersonProfile.UPJoinTimeTitle = upTimeTitle;
                        OfficerRelatedPersonProfile.UPJoinTime = upTime;
                        OfficerRelatedPersonProfile.UPBscBatch = upBatch;
                        OfficerRelatedPersonProfile.UPBscBatchNo = upBatchNo;
                        OfficerRelatedPersonProfile.toolText = sectorName;

                        Bitmap bitmap = ( (BitmapDrawable) readHolder.uPImage.getDrawable() ).getBitmap();
                        OfficerRelatedPersonProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });



            }

            else if (getItemViewType(position)==VumiOfficeTable) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);
                //hashMap = finalArrayList.get(position);
                String upName = hashMap.get("upName");
                String upLevel = hashMap.get("upLevel");
                String upNumber = hashMap.get("upNumber");
                String upImage = hashMap.get("upImage");
                String upGmail = hashMap.get("upGmail");
                String upTime = hashMap.get("upTime");
                String upBatch = hashMap.get("upBatch");
                String upTimeTitle = hashMap.get("upTimeTitle");
                String upBatchNo = hashMap.get("upBatchNo");
                String sectorName = hashMap.get("sectorName");

                readHolder.upItemCard.startAnimation(AnimationUtils.loadAnimation(readHolder.upItemCard.getContext(), R.anim.recycler_anim02));
                Picasso.get().load(upImage).placeholder(R.drawable.person).into(readHolder.uPImage);


                toolbar.setTitle(sectorName);
                readHolder.upName.setText(upName);
                readHolder.upBatchNo.setText(upBatch);
                readHolder.upDegree.setText(upLevel);



                readHolder.upItemCard.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(UpOfficerList.this, OfficerRelatedPersonProfile.class);

                        OfficerRelatedPersonProfile.UPGmail = upGmail;
                        OfficerRelatedPersonProfile.UPName = upName;
                        OfficerRelatedPersonProfile.UPLevel = upLevel;
                        OfficerRelatedPersonProfile.UPPhone = upNumber;
                        OfficerRelatedPersonProfile.UPJoinTimeTitle = upTimeTitle;
                        OfficerRelatedPersonProfile.UPJoinTime = upTime;
                        OfficerRelatedPersonProfile.UPBscBatch = upBatch;
                        OfficerRelatedPersonProfile.UPBscBatchNo = upBatchNo;
                        OfficerRelatedPersonProfile.toolText = sectorName;

                        Bitmap bitmap = ((BitmapDrawable) readHolder.uPImage.getDrawable()).getBitmap();
                        OfficerRelatedPersonProfile.ImageBitmap = bitmap;

                        startActivity(intent);
                    }
                });

            }

            else if (getItemViewType(position)==SubRegTable) {

                readHolder readHolder = (readHolder) holder;
                hashMap = arrayList.get(position);
                //hashMap = finalArrayList.get(position);
                String upName = hashMap.get("upName");
                String upLevel = hashMap.get("upLevel");
                String upNumber = hashMap.get("upNumber");
                String upImage = hashMap.get("upImage");
                String upGmail = hashMap.get("upGmail");
                String upTime = hashMap.get("upTime");
                String upBatch = hashMap.get("upBatch");
                String upTimeTitle = hashMap.get("upTimeTitle");
                String upBatchNo = hashMap.get("upBatchNo");
                String sectorName = hashMap.get("sectorName");

                readHolder.upItemCard.startAnimation(AnimationUtils.loadAnimation(readHolder.upItemCard.getContext(), R.anim.recycler_anim02));
                Picasso.get().load(upImage).placeholder(R.drawable.person).into(readHolder.uPImage);


                toolbar.setTitle(sectorName);
                readHolder.upName.setText(upName);
                readHolder.upBatchNo.setText(upBatch);
                readHolder.upDegree.setText(upLevel);



                readHolder.upItemCard.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(UpOfficerList.this, OfficerRelatedPersonProfile.class);

                        OfficerRelatedPersonProfile.UPGmail = upGmail;
                        OfficerRelatedPersonProfile.UPName = upName;
                        OfficerRelatedPersonProfile.UPLevel = upLevel;
                        OfficerRelatedPersonProfile.UPPhone = upNumber;
                        OfficerRelatedPersonProfile.UPJoinTimeTitle = upTimeTitle;
                        OfficerRelatedPersonProfile.UPJoinTime = upTime;
                        OfficerRelatedPersonProfile.UPBscBatch = upBatch;
                        OfficerRelatedPersonProfile.UPBscBatchNo = upBatchNo;
                        OfficerRelatedPersonProfile.toolText = sectorName;

                        Bitmap bitmap = ((BitmapDrawable) readHolder.uPImage.getDrawable()).getBitmap();
                        OfficerRelatedPersonProfile.ImageBitmap = bitmap;

                        startActivity(intent);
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
            if (itemType.contains("AminalOfficerTable")){
                return AminalOfficerTable;

            } else if (itemType.contains("FarmerOfficerTable")) {
                return FarmerOfficerTable;

            } else if (itemType.contains("FishOfficerTable")) {
                return FishOfficerTable;

            } else if (itemType.contains("EducationalOfficerTable")) {
                return EducationalOfficerTable;

            } else if (itemType.contains("ElectionOfficerTable")) {
                return ElectionOfficerTable;

            } else if (itemType.contains("FoodOfficerTable")) {
                return FoodOfficerTable;

            }else if (itemType.contains("VumiOfficeTable")) {
                return VumiOfficeTable;

            }

            return SubRegTable;

        }

    }
//    private void finalArrayListTable(){
//
//        finalArrayList = new ArrayList<>();
//
//        for ( int x=0; x<arrayList.size(); x++){
//
//            if ( x>1 && x%30==0){
//                hashMap = new HashMap<>();
//                hashMap.put("itemType","NativeAd");
//                finalArrayList.add(hashMap);
//            }
//
//            hashMap = arrayList.get(x);
//            finalArrayList.add(hashMap);
//        }
//
//    }

    public void AminalOfficerTable(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("itemType", "AminalOfficerTable");
        hashMap.put("upName", "ডাঃ তাসলীমা ফেরদৌসী");
        hashMap.put("upLevel", "উপজেলা প্রাণিসম্পদ কর্মকর্তা");
        hashMap.put("upNumber", "০১৭১৮৪৫৮৪৪৬");
        hashMap.put("upImage", "https://i.postimg.cc/Vs2s0CbG/Animal-Resource-1.jpg");
        hashMap.put("upGmail", "linahasan01718@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০১ ফেব্রুয়ারী ২০২২");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "ব্যাচ (বিসিএস) : ৩১");
        hashMap.put("sectorName", "উপজেলা প্রাণিসম্পদ");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "AminalOfficerTable");
        hashMap.put("upName", "ডা: মো: নুরুল কাওছার খান");
        hashMap.put("upLevel", "ভেটেরিনারি সার্জন");
        hashMap.put("upNumber", "০১৩২৪২৯০৯১২");
        hashMap.put("upImage", "https://i.postimg.cc/MpmzL33N/Animal-Resource-2.jpg");
        hashMap.put("upGmail", "nurulkawsar7@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১১ ডিসেম্বর ২০২২");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "ব্যাচ (বিসিএস) : ৪০");
        hashMap.put("sectorName", "উপজেলা প্রাণিসম্পদ");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "AminalOfficerTable");
        hashMap.put("upName", "ডাঃ আসাদুজ্জামান সওকী");
        hashMap.put("upLevel", "প্রাণিসম্পদ সম্প্রসারণ কর্মকর্তা");
        hashMap.put("upNumber", "০১৮৯১৯৯৬৮৪৫");
        hashMap.put("upImage", "https://i.postimg.cc/PqfdnbBx/Animal-Resource-3.jpg");
        hashMap.put("upGmail", "sowky2585@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা প্রাণিসম্পদ");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "AminalOfficerTable");
        hashMap.put("upName", "মুহাম্মদ আলমগীর");
        hashMap.put("upLevel", "উপসহকারী প্রাণিসম্পদ কর্মকর্তা (প্রাণিস্বাস্থ্য)");
        hashMap.put("upNumber", "০১৮৭৯৩৭২০৮");
        hashMap.put("upImage", "https://i.postimg.cc/02gxy1Lh/Animal-Resource-4.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১৭ ডিসেম্বর ২০১২");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা প্রাণিসম্পদ");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "AminalOfficerTable");
        hashMap.put("upName", "মো: নিজাম উদ্দিন");
        hashMap.put("upLevel", "উপ-সহকারী প্রাণিসম্পদ কর্মকর্তা ( কৃত্রিম প্রজনন)");
        hashMap.put("upNumber", "০১৮১৯১৯৮০৮৮");
        hashMap.put("upImage", "https://i.postimg.cc/QxpDBnDC/Animal-Resource-5.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১৩ এপ্রিল ২০১৭");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা প্রাণিসম্পদ");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "AminalOfficerTable");
        hashMap.put("upName", "বাপ্পি সাহা");
        hashMap.put("upLevel", "ভেটেরিনারি ফিল্ড এসিস্ট্যান্ট");
        hashMap.put("upNumber", "০১৯১৩২৯০০৪৭");
        hashMap.put("upImage", "https://i.postimg.cc/y8jzjgkz/Animal-Resource-6.jpg");
        hashMap.put("upGmail", "bappisahacvc@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৮ আগষ্ট ২০২২");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা প্রাণিসম্পদ");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "AminalOfficerTable");
        hashMap.put("upName", "মাহবুবা খাতুন");
        hashMap.put("upLevel", "ভেটেরিনারি ফিল্ড এসিস্ট্যান্ট");
        hashMap.put("upNumber", "০১৬৩৯১৭০৮৮০");
        hashMap.put("upImage", "https://i.postimg.cc/cHgydFTs/Animal-Resource-7.jpg");
        hashMap.put("upGmail", "mahbubak643@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৯ আগষ্ট ২০২২");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা প্রাণিসম্পদ");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("itemType", "AminalOfficerTable");
        hashMap.put("upName", "নয়ন মজুমদার");
        hashMap.put("upLevel", "ভেটেরিনারি ফিল্ড এসিস্ট্যান্ট");
        hashMap.put("upNumber", "০১৭৯০৩৪১৫৩৪");
        hashMap.put("upImage", "https://i.postimg.cc/qRPfq2Z2/Animal-Resource-8.jpg");
        hashMap.put("upGmail", "nayanmozumder1994@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১১ অক্টোবর ২০২২");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা প্রাণিসম্পদ");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "AminalOfficerTable");
        hashMap.put("upName", "মো: শিহাব মুবিন");
        hashMap.put("upLevel", "অফিস সহায়ক");
        hashMap.put("upNumber", "০১৮২৯৭৭৭১৯৭");
        hashMap.put("upImage", "https://i.postimg.cc/bYncMFsg/Animal-Resource-9.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১৯ অক্টোবর ২০২০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা প্রাণিসম্পদ");
        arrayList.add(hashMap);





    }

    public void FarmerOfficerTable(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "মোঃ বেলাল হোসেন");
        hashMap.put("upLevel", "উপজেলা কৃষি অফিসার");
        hashMap.put("upNumber", "০১৭৩১২৯১৪৩৮");
        hashMap.put("upImage", "https://i.postimg.cc/7ZCJhfX9/kisi-1.png");
        hashMap.put("upGmail", "belaltara.bd@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১০ ফেব্রুয়ারী ২০২০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "ব্যাচ (বিসিএস) : ৩৪");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "মো: জাহাঙ্গীর আলম");
        hashMap.put("upLevel", "কৃষি সম্প্রসারণ অফিসার");
        hashMap.put("upNumber", "০১৮৩৩৭৪৬২৮৯");
        hashMap.put("upImage", "https://i.postimg.cc/g0VJLRhV/kisi-2.jpg");
        hashMap.put("upGmail", "jahangiralam0493@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৯ এপ্রিল ২০২৪");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "ব্যাচ (বিসিএস) : ৪১");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "মোঃ নুরুল আলম ভূঁইয়া");
        hashMap.put("upLevel", "সহকারী কৃষি সম্প্রসারণ কর্মকর্তা");
        hashMap.put("upNumber", "০১৮১৭৫০৭৮৯০");
        hashMap.put("upImage", "https://i.postimg.cc/V64kD8D5/kisi-3.jpg");
        hashMap.put("upGmail", "nurulalambhuiyan473@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১০ ফেব্রুয়ারী ২০২০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "আকরাম উদ্দিন");
        hashMap.put("upLevel", "উপ-সহকারী উদ্ভিদ সংরক্ষণ কর্মকর্তা");
        hashMap.put("upNumber", "০১৭১৬৬১৩২১৬");
        hashMap.put("upImage", "https://i.postimg.cc/qq5MHGfT/kisi-4.png");
        hashMap.put("upGmail", "akramuddindidar73@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২০ ফেব্রুয়ারী ২০২০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "মো: সাইফ উল্যাহ");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৮১৯০৮৯৯১৩");
        hashMap.put("upImage", "https://i.postimg.cc/TP62xwsp/kisi-5.jpg");
        hashMap.put("upGmail", "abc@ymail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১৪ সেপ্টেম্বর ২০০৫");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "হাসান মোঃ মোরশেদ");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৯৩৮৮১৯৫৯৮");
        hashMap.put("upImage", "https://i.postimg.cc/V67zXFkC/kisi-6.png");
        hashMap.put("upGmail", "hmmorshed20@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১৫ ফেব্রুয়ারী ২০১৬");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "মোঃ আজিজুল হক");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৮১৪২৫৭৯৭৮");
        hashMap.put("upImage", "https://i.postimg.cc/90KVnFTX/kisi-7.png");
        hashMap.put("upGmail", "azizulhoquedae@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১৬ সেপ্টেম্বর ২০১৮");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "কনক চন্দ্র মজুমদার");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৭১১৭১০৯৩৩");
        hashMap.put("upImage", "https://i.postimg.cc/RZr41h4X/kisi-8.jpg");
        hashMap.put("upGmail", "hhkan@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৪ মার্চ ২০০৮");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "মো:বোরহান উদ্দিন");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৮২০০১৮৪৯৮");
        hashMap.put("upImage", "https://i.postimg.cc/g2vdgp0d/kisi-9.jpg");
        hashMap.put("upGmail", "cc@ymail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২০ জুন ২০১০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "শেখ রৌশন আরা");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৬৮৩২৮২৬৮৭");
        hashMap.put("upImage", "https://i.postimg.cc/MTr8nK90/kisi-10.jpg");
        hashMap.put("upGmail", "hhnu@ymail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২০ জুন ২০১০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "রিয়েল মজুমদার");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৮৪২৫৪৬২৮৩");
        hashMap.put("upImage", "https://i.postimg.cc/XqG6dSPR/kisi-11.png");
        hashMap.put("upGmail", "majumderreal@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৬ এপ্রিল ২০১৭");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "মোঃ মাহবুবুর রহমান");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৬৪২৭৪৭২৭৪");
        hashMap.put("upImage", "https://i.postimg.cc/Mpb2yYsp/kisi-12.png");
        hashMap.put("upGmail", "mahbuburrahmanraja7@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৭ অক্টোবর ২০১৫");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "বিধান চন্দ্র শীল");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৮১৪৮২৯০০০");
        hashMap.put("upImage", "https://i.postimg.cc/ydxMCC7D/kisi-13.jpg");
        hashMap.put("upGmail", "senbidhan999@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৬ এপ্রিল ২০২০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "মোঃ তাজউদ্দিন সম্রাট");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৮২২২৮৩৭৫৬");
        hashMap.put("upImage", "https://i.postimg.cc/ydGwVpNv/kisi-14.png");
        hashMap.put("upGmail", "somratn89@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৬ এপ্রিল ২০১৭");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "মোঃ এয়াছিন আলী");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৮৪৩৯৭১২৪৯");
        hashMap.put("upImage", "https://i.postimg.cc/ncqcPBd6/kisi-15.jpg");
        hashMap.put("upGmail", "yeasin.arafad1249@gmail,com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৬ সেপ্টেম্বর ২০২১");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "মোঃ ফরহাদ আলী");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৮২৩১৬৬০৪৩");
        hashMap.put("upImage", "https://i.postimg.cc/C53KFTSs/kisi-17.jpg");
        hashMap.put("upGmail", "mdforhadctg6043@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৬ সেপ্টেম্বর ২০২১");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "সামসুল হুদা");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৮২৫৭৪৪৫৭৬");
        hashMap.put("upImage", "https://i.postimg.cc/wTNvwvQf/kisi-18.jpg");
        hashMap.put("upGmail", "saao2042017@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "শোভন চৌধুরী");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৮৪০২৫০৭৪৪");
        hashMap.put("upImage", "https://i.postimg.cc/tTfq5QZG/kisi-19.jpg");
        hashMap.put("upGmail", "chyshovon9393@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৬ সেপ্টেম্বর ২০২১");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FarmerOfficerTable");
        hashMap.put("upName", "মোঃ জাফর");
        hashMap.put("upLevel", "উপ-সহকারী কৃষি কর্মকর্তা");
        hashMap.put("upNumber", "০১৭৫২১২৮৭০৯");
        hashMap.put("upImage", "https://i.postimg.cc/V5PzxqW7/kisi-21.jpg");
        hashMap.put("upGmail", "mdjafor0097@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৬ সেপ্টেম্বর ২০২১");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা কৃষি অফিসার");
        arrayList.add(hashMap);




    }

    public void FishOfficerTable(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FishOfficerTable");
        hashMap.put("upName", "মোঃ আশরাফুল ইসলাম সরকার");
        hashMap.put("upLevel", "উপজেলা মৎস্য কর্মকর্তা");
        hashMap.put("upNumber", "০১৭৬৯-৪৫৯৩১২");
        hashMap.put("upImage", "https://i.postimg.cc/J0xQvLJt/Fish-1.jpg");
        hashMap.put("upGmail", "ashrafulislamdof@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০৯ অক্টোবর ২০২৩");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "ব্যাচ (বিসিএস) : ৪০");
        hashMap.put("sectorName", "উপজেলা মৎস্য কর্মকর্তা");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FishOfficerTable");
        hashMap.put("upName", "মো: মনিরুল হক");
        hashMap.put("upLevel", "ক্ষেত্র সহকারী");
        hashMap.put("upNumber", "০১৫৩৫৭৬৫৫৮৬");
        hashMap.put("upImage", "https://cdn-icons-png.flaticon.com/128/6171/6171579.png");
        hashMap.put("upGmail", "hmonirul2022@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১০ মার্চ ২০১৯");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা মৎস্য কর্মকর্তা");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FishOfficerTable");
        hashMap.put("upName", "জাহাঙ্গীর আলম");
        hashMap.put("upLevel", "অফিস সহকারী কাম কম্পিউটার অপারেটর");
        hashMap.put("upNumber", "০১৭২১৭৩১৭৫৯");
        hashMap.put("upImage", "https://i.postimg.cc/TPbJGmmz/Fish-3.png");
        hashMap.put("upGmail", "jahangiralam75alvi@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০৪ জানুয়ারি ২০২১");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা মৎস্য কর্মকর্তা");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FishOfficerTable");
        hashMap.put("upName", "শুভ রায়");
        hashMap.put("upLevel", "ক্ষেত্র সহকারী");
        hashMap.put("upNumber", "০১৬৮৫৬৮৬১৪৮");
        hashMap.put("upImage", "https://i.postimg.cc/VvfqjVTw/Fish-4.jpg");
        hashMap.put("upGmail", "shuvoroys1998@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১১ মে ২০২২");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা মৎস্য কর্মকর্তা");
        arrayList.add(hashMap);




    }

    public void EducationalOfficerTable(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("itemType", "EducationalOfficerTable");
        hashMap.put("upName", "মোঃ জয়নাল আবেদিন");
        hashMap.put("upLevel", "উপজেলা শিক্ষা অফিসার");
        hashMap.put("upNumber", "০১৭১২৪৮৫০৭৯");
        hashMap.put("upImage", "https://i.postimg.cc/D07kWv8x/ed1.png");
        hashMap.put("upGmail", "ueocompanigonj@yahoo.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৮ ফেব্রুয়ারী ২০২১");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা শিক্ষা অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "EducationalOfficerTable");
        hashMap.put("upName", "এ বি এম নুরেজ্জমান");
        hashMap.put("upLevel", "সহকারী উপজেলা শিক্ষা অফিসার");
        hashMap.put("upNumber", "০১৭১৯২১০৪৫৭");
        hashMap.put("upImage", "https://i.postimg.cc/50Xc4ZCr/Edu-2.png");
        hashMap.put("upGmail", "abmnurejjaman@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১৬ আগষ্ট ২০২০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা শিক্ষা অফিসার");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "EducationalOfficerTable");
        hashMap.put("upName", "মোহাম্মদ আবদুল মোতালেব");
        hashMap.put("upLevel", "সহকারি উপজেলা শিক্ষা অফিসার");
        hashMap.put("upNumber", "০১৮৪৬৯০৩১২৬");
        hashMap.put("upImage", "https://i.postimg.cc/52ySRbdD/Edu-3.png");
        hashMap.put("upGmail", "m.a.motaleb81@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৩ এপ্রিল ২০১৭");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা শিক্ষা অফিসার");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "EducationalOfficerTable");
        hashMap.put("upName", "মোঃ লুৎফুল হায়দার");
        hashMap.put("upLevel", "অফিস সহায়ক");
        hashMap.put("upNumber", "০১৮২১০৪৪৯১১");
        hashMap.put("upImage", "https://i.postimg.cc/X7HwFmGL/Edu-4.png");
        hashMap.put("upGmail", "ueocompanigonj@yahoo.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১২ ফেব্রুয়ারী ২০০৯");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা শিক্ষা অফিসার");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "EducationalOfficerTable");
        hashMap.put("upName", "জনি আইচ");
        hashMap.put("upLevel", "হিসাব সহকারি");
        hashMap.put("upNumber", "০১৮২১৬৫১২৪০");
        hashMap.put("upImage", "https://i.postimg.cc/Y9vS5Dqr/Edu-5.jpg");
        hashMap.put("upGmail", "joneaich@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২২ মে ২০১২");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা শিক্ষা অফিসার");
        arrayList.add(hashMap);

    }

    public void ElectionOfficerTable(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("itemType", "ElectionOfficerTable");
        hashMap.put("upName", "সাইয়েদ মোঃ আনোয়ার খালেদ");
        hashMap.put("upLevel", "উপজেলা নির্বাচন অফিসার");
        hashMap.put("upNumber", "+৮৮০১৫৫০-০৪২১২৯, +৮৮০২৩৩৪৪৯৪৫৩২");
        hashMap.put("upImage", "https://i.postimg.cc/Y9w7cqdb/election-1.jpg");
        hashMap.put("upGmail", "ecscompaniganj24@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১৩ আগষ্ট ২০২৩");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা নির্বাচন অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "ElectionOfficerTable");
        hashMap.put("upName", "খন্দকার ইমাম উদ্দিন");
        hashMap.put("upLevel", "অফিস সহকারী কাম কম্পিউটার অপারেটর");
        hashMap.put("upNumber", "০১৮৫৬৪০৭৮৪৭");
        hashMap.put("upImage", "https://i.postimg.cc/RV0BxYT5/election-2.jpg");
        hashMap.put("upGmail", "rubel.bdnk@gmaill.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০৩ ডিসেম্বর ২০২৩");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা নির্বাচন অফিসার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "ElectionOfficerTable");
        hashMap.put("upName", "মোঃ আবদুল খালেক");
        hashMap.put("upLevel", "অফিস সহায়ক");
        hashMap.put("upNumber", "০১৮৪০২০১৪৮৫");
        hashMap.put("upImage", "https://i.postimg.cc/sgQCvZ8T/Election-3.jpg");
        hashMap.put("upGmail", "ecscompaniganj24@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২০ জুন ২০০৬");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা নির্বাচন অফিসার");
        arrayList.add(hashMap);



    }

    public void FoodOfficerTable(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FoodOfficerTable");
        hashMap.put("upName", "অরবিন্দু ভৌমিক");
        hashMap.put("upLevel", "উপজেলা খাদ্য নিয়ন্ত্রক প্রহরী");
        hashMap.put("upNumber", "০১৮৫১৬৪৯২৮১");
        hashMap.put("upImage", "https://i.postimg.cc/LXdRYkrm/khaddo-1.png");
        hashMap.put("upGmail", "ucf.compa.noa456@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২২ জানুয়ারি ২০১৩");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা খাদ্য");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FoodOfficerTable");
        hashMap.put("upName", "মো:আবদুল্লাহ আল মামুন");
        hashMap.put("upLevel", "নিরাপত্তা প্রহরী");
        hashMap.put("upNumber", "০৩২২৩-৫৬৩৬০");
        hashMap.put("upImage", "https://i.postimg.cc/ZYxZndjh/khaddo-2.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা খাদ্য");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FoodOfficerTable");
        hashMap.put("upName", "শাহাদাত হোসেন পারভেজ");
        hashMap.put("upLevel", "সাইলো অপারেটিভ");
        hashMap.put("upNumber", "০৩২২৩-৫৬৩৬০");
        hashMap.put("upImage", "https://i.postimg.cc/CLvgHpWP/khaddo-3.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০১ জানুয়ারি ১৯৭০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা খাদ্য");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FoodOfficerTable");
        hashMap.put("upName", "মো:ওবায়দুল হক");
        hashMap.put("upLevel", "নিরাপত্তা প্রহরী");
        hashMap.put("upNumber", "০৩২২৩-৫৬৩৬০");
        hashMap.put("upImage", "https://i.postimg.cc/B6G9QSK6/khadddo-4.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০১ জানুয়ারি ১৯৭০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা খাদ্য");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FoodOfficerTable");
        hashMap.put("upName", "মো: আলমগীর হোসেন");
        hashMap.put("upLevel", "নিরাপত্তা প্রহরী");
        hashMap.put("upNumber", "০৩২২৩-৫৬৩৬০");
        hashMap.put("upImage", "https://i.postimg.cc/50qcXhBm/khaddo-5.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০১ জানুয়ারি ১৯৭০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা খাদ্য");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FoodOfficerTable");
        hashMap.put("upName", "মুহাম্মদ জহিরুল ইসলাম");
        hashMap.put("upLevel", "সহকারী উপখাদ্য পরিদর্শক");
        hashMap.put("upNumber", "০১৬২২১৬৫১২৮");
        hashMap.put("upImage", "https://i.postimg.cc/J01fZpKC/khaddo-6.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০১ জানুয়ারি ১৯৭০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা খাদ্য");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FoodOfficerTable");
        hashMap.put("upName", "উত্তম কুমার চক্রবর্ত্তী");
        hashMap.put("upLevel", "খাদ্য পরিদর্শক ভারপ্রাত্ত কর্মকর্তা ");
        hashMap.put("upNumber", "০১৬২২১৬৫১২৮");
        hashMap.put("upImage", "https://i.postimg.cc/m2rxr6tQ/khaddo-7.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০১ জানুয়ারি ১৯৭০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা খাদ্য");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "FoodOfficerTable");
        hashMap.put("upName", "আনিছুর রহমান");
        hashMap.put("upLevel", "খাদ্য পরিদর্শক");
        hashMap.put("upNumber", "০১৬২২১৬৫১২৮");
        hashMap.put("upImage", "https://i.postimg.cc/nh6N0FTk/khaddo-8.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০১ জানুয়ারি ১৯৭০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা খাদ্য");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FoodOfficerTable");
        hashMap.put("upName", "নাহিদা সুলতানা");
        hashMap.put("upLevel", "নিরাপত্তা প্রহরী");
        hashMap.put("upNumber", "০১৬২২১৬৫১২৮");
        hashMap.put("upImage", "https://i.postimg.cc/JnQgrb86/khaddo-9.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০১ জানুয়ারি ১৯৭০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা খাদ্য");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FoodOfficerTable");
        hashMap.put("upName", "মো: আবদুর রহিম");
        hashMap.put("upLevel", "নিরাপত্তা প্রহরী");
        hashMap.put("upNumber", "০১৬২২১৬৫১২৮");
        hashMap.put("upImage", "https://i.postimg.cc/mZ8qKN8h/khaddo-10.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০১ জানুয়ারি ১৯৭০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা খাদ্য");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FoodOfficerTable");
        hashMap.put("upName", "পলাশ চন্দ্র মজুমদার");
        hashMap.put("upLevel", "নিরাপত্তা প্রহরী");
        hashMap.put("upNumber", "০১৬২২১৬৫১২৮");
        hashMap.put("upImage", "https://i.postimg.cc/FHJBdtmJ/khaddo11.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০১ জানুয়ারি ১৯৭০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা খাদ্য");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "FoodOfficerTable");
        hashMap.put("upName", "মো: আবু জাফর");
        hashMap.put("upLevel", "নিরাপত্তা প্রহরী");
        hashMap.put("upNumber", "০১৬২২১৬৫১২৮");
        hashMap.put("upImage", "https://i.postimg.cc/ZRJ7MCNr/khaddo-12.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা খাদ্য");
        arrayList.add(hashMap);



    }

    public void VumiOfficeTable(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "মোঃ হাবেল উদ্দিন");
        hashMap.put("upLevel", "সহকারী কমিশনার (ভূমি)");
        hashMap.put("upNumber", "০১৭০৫৪০১১১৫");
        hashMap.put("upImage", "https://i.postimg.cc/NMQjNqxK/comissonar-1.jpg");
        hashMap.put("upGmail", "acl.cmp2021@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৩ মে ২০২৪");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "ব্যাচ (বিসিএস) : ৩৮");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "এ.এইচ.এম. মোস্তফা কামাল");
        hashMap.put("upLevel", "সার্ভেয়ার ( উপজেলা ভূমি অফিস )");
        hashMap.put("upNumber", "০১৮৫০০১০১০২, ০১৮৫০০১০১০২");
        hashMap.put("upImage", "https://i.postimg.cc/xjx1PZNd/comissonar-2.jpg");
        hashMap.put("upGmail", "kmostafa2023@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০১ জুন ২০২০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "মোঃ নিজাম উদ্দিন");
        hashMap.put("upLevel", "নাজির কাম-ক্যাশিয়ার ( উপজেলা ভূমি অফিস )");
        hashMap.put("upNumber", "০১৮৬০৪১৫৯৬৯, ০১৮৬০৪১৫৯৬৯");
        hashMap.put("upImage", "https://i.postimg.cc/Pr0fg84s/comissonar-3.jpg");
        hashMap.put("upGmail", "nejamkpm@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১২ সেপ্টেম্বর ২০২২");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "আবুল বাসার");
        hashMap.put("upLevel", "সার্টিফিকেট সহকারী ( উপজেলা ভূমি অফিস )");
        hashMap.put("upNumber", "০১৮২৩৯৭৭৮৬০");
        hashMap.put("upImage", "https://i.postimg.cc/hG1SQZqc/comissonar-4.jpg");
        hashMap.put("upGmail", "abulbasarjuel@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১২ সেপ্টেম্বর ২০২২");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "মোহাম্মদ জামিল হোসেন");
        hashMap.put("upLevel", "ক্রেডিট চেকিং-কাম সায়রাত সহকারী ( উপজেলা ভূমি অফিস )");
        hashMap.put("upNumber", "০১৭১৯৪১৫৬৮২");
        hashMap.put("upImage", "https://i.postimg.cc/nrCZ5H9h/comissonar-5.jpg");
        hashMap.put("upGmail", "jamil.hossen56@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১২ সেপ্টেম্বর ২০২২");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "মোঃ হাবিবুর রহমান");
        hashMap.put("upLevel", "সার্টিফিকেট পেশকার ( উপজেলা ভূমি অফিস )");
        hashMap.put("upNumber", "০১৮১৮০৭০৬০৩");
        hashMap.put("upImage", "https://i.postimg.cc/HncDzBFJ/6.jpg");
        hashMap.put("upGmail", "habibfaruk03@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১২ সেপ্টেম্বর ২০২২");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "মোঃ সাইফুল ইসলাম");
        hashMap.put("upLevel", "ইউনিয়ন ভূমি সহকারী কর্মকর্তা ");
        hashMap.put("upNumber", "০১৮১৮৭৬২৩৯০");
        hashMap.put("upImage", "https://i.postimg.cc/52qcsHKm/commissonasr-7.jpg");
        hashMap.put("upGmail", "mdsaiful762390@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২২ মার্চ ২০১৯");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "মোঃ কামাল উদ্দিন");
        hashMap.put("upLevel", "ইউনিয়ন ভূমি সহকারী কর্মকর্তা ");
        hashMap.put("upNumber", "০১৮১৮৭৪০২৬৯");
        hashMap.put("upImage", "https://i.postimg.cc/Jn097prT/comissonar-8.jpg");
        hashMap.put("upGmail", "kamalland1271@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০১ অক্টোবর ২০২০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "হাফেজ আহাম্মদ");
        hashMap.put("upLevel", "ইউনিয়ন ভূমি সহকারী কর্মকর্তা (চরফকিরা ইউনিয়ন ভূমি অফিস)");
        hashMap.put("upNumber", "০১৭৭০৩৭০৭৬৫");
        hashMap.put("upImage", "https://i.postimg.cc/fknFKZxF/comissonar-9.jpg");
        hashMap.put("upGmail", "hafezahamed765@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০৯ সেপ্টেম্বর ২০১৯");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "হাসান ফারুক");
        hashMap.put("upLevel", "ইউনিয়ন ভূমি সহকারী কর্মকর্তা (বামনী ইউনিয়ন ভূমি অফিস)");
        hashMap.put("upNumber", "০১৭১২১২৯৭৯৭");
        hashMap.put("upImage", "https://i.postimg.cc/Vk1ssP3D/comissonar-10.jpg");
        hashMap.put("upGmail", "ulaohasanfaruk@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০৯ সেপ্টেম্বর ২০১৯");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "মোঃ জয়নাল আবদীন");
        hashMap.put("upLevel", "ইউনিয়ন ভূমি সহকারী কর্মকর্তা (মুসাপুর ইউনিয়ন ভূমি অফিস)");
        hashMap.put("upNumber", "০১৮১৪০৭৩৮১২");
        hashMap.put("upImage", "https://i.postimg.cc/DZWnpvXy/comissonar-11.jpg");
        hashMap.put("upGmail", "UlaoJoynalabdin@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০৯ সেপ্টেম্বর ২০২০");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "কামরুল ইসলাম");
        hashMap.put("upLevel", "ইউনিয়ন ভূমি উপ-সহকারী কর্মকর্তা (চরফকিরা ইউনিয়ন ভূমি অফিস)");
        hashMap.put("upNumber", "০১৮১৩১২৩৩৪৫");
        hashMap.put("upImage", "https://i.postimg.cc/g2S999dw/comissonar-12.png");
        hashMap.put("upGmail", "kamrul25@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "লিখি মজুমদার");
        hashMap.put("upLevel", "ইউনিয়ন ভূমি উপ-সহকারী কর্মকর্তা (বামনী ইউনিয়ন ভূমি অফিস)");
        hashMap.put("upNumber", "০১৮১৬১৫৯৮৫৪");
        hashMap.put("upImage", "https://i.postimg.cc/3NC6nVnx/comissonar-13.png");
        hashMap.put("upGmail", "likhi452@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "মোঃ সাহাদাত হোসেন");
        hashMap.put("upLevel", "ইউনিয়ন ভূমি উপ-সহকারী কর্মকর্তা ( বসুরহাট পৌর ভূমি অফিস)");
        hashMap.put("upNumber", "০১৬৭৬৮৪৯৫২৯");
        hashMap.put("upImage", "https://i.postimg.cc/DZGRb8Gs/comissonar-14.jpg");
        hashMap.put("upGmail", "sahadath.ulsao@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২০ জুলাই ২০১৮");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "গিয়াস উদ্দিন");
        hashMap.put("upLevel", "ইউনিয়ন ভূমি উপ-সহকারী কর্মকর্তা (মুসাপুর ইউনিয়ন ভূমি অফিস)");
        hashMap.put("upNumber", "০১৮১১৮৪৩১৮৩");
        hashMap.put("upImage", "https://i.postimg.cc/rFj3W6Dh/comissonar-154.png");
        hashMap.put("upGmail", "mojibulao@yahoo.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "০৫ এপ্রিল ২০১৫");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);




        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "মোঃ নজরুল ইসলাম");
        hashMap.put("upLevel", "জারী কারক (উপজেলা ভূমি অফিস)");
        hashMap.put("upNumber", "০১৮২৪৮২০২০৯");
        hashMap.put("upImage", "https://i.postimg.cc/4xF0LzbV/comissonar-16.jpg");
        hashMap.put("upGmail", "inazrul4499@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৭ নভেম্বর ২০২২");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "মোঃ আমির হোসেন");
        hashMap.put("upLevel", "অফিস সহায়ক ( উপজেলা ভূমি অফিস )");
        hashMap.put("upNumber", "০১৯৩৯৪০২৭১৪");
        hashMap.put("upImage", "https://i.postimg.cc/4xnL9Ykd/comissonar-17.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১৫ নভেম্বর ২০২৩");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "মোঃ আবদুস শহীদ");
        hashMap.put("upLevel", "অফিস সহায়ক ( উপজেলা ভূমি অফিস )");
        hashMap.put("upNumber", "০১৮১৬০৪৫০৬৬");
        hashMap.put("upImage", "https://i.postimg.cc/Sx5Z7mkG/comissonar-18.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১৫ নভেম্বর ২০১৯");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName",  "মোঃ মহিউদ্দিন");
        hashMap.put("upLevel", "অফিস সহায়ক ( পৌর ভূমি অফিস )");
        hashMap.put("upNumber", "০১৭২৯৬৬৭৮৩৯");
        hashMap.put("upImage", "https://i.postimg.cc/0NwVVhN1/comissonar-19.jpg");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২২ মার্চ ২০১৯");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "মো: আবদুল মালেক খাঁন");
        hashMap.put("upLevel", "অফিস সহায়ক ( পৌর ভূমি অফিস )");
        hashMap.put("upNumber", "০১৮১৫৬৫১৭৬৯");
        hashMap.put("upImage", "https://i.postimg.cc/Y9BbZ84G/comissonar-20.png");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("itemType", "VumiOfficeTable");
        hashMap.put("upName", "মো: নুর নবী");
        hashMap.put("upLevel", "অফিস সহায়ক ( চর কাঁকড়া ইউনিয়ন ভূমি অফিস )");
        hashMap.put("upNumber", "০১৮১৩৩৮১৫৪০");
        hashMap.put("upImage", "এই মর্মে জানা যায়নি");
        hashMap.put("upGmail", "https://i.postimg.cc/28STs15w/comissonar-21.png");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা ভূমি অফিস");
        arrayList.add(hashMap);





    }

    public void SubRegTable(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("itemType", "SubRegTable");
        hashMap.put("upName", "রাজীব মজুমদার");
        hashMap.put("upLevel", "সাব-রেজিস্ট্রার");
        hashMap.put("upImage", "https://cdn-icons-png.flaticon.com/128/17701/17701311.png");
        hashMap.put("upNumber", "০১৯২২৪৫৩৮৬৫");
        hashMap.put("upGmail", "srtahirpur@yahoo.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২২ মার্চ ২০১৯");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "রেজিস্ট্রার");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "SubRegTable");
        hashMap.put("upName", "মোঃকামাল উদ্দিন");
        hashMap.put("upLevel", "মোহরার (টি.সি.)");
        hashMap.put("upNumber", "০১৭১৮-২৩৪২৫৭");
        hashMap.put("upImage", "https://i.postimg.cc/c4QP67Hx/resister-1.png");
        hashMap.put("upGmail", "kamaluddin234257@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১৫ ডিসেম্বর ২০১৯");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "রেজিস্ট্রার");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("itemType", "SubRegTable");
        hashMap.put("upName", "সমীরন চক্রবর্তী");
        hashMap.put("upLevel", "মোহরার (২)");
        hashMap.put("upNumber", "০১৭১৮-২১০৯৬৬");
        hashMap.put("upImage", "https://i.postimg.cc/k5hpLfjc/resister-3.png");
        hashMap.put("upGmail", "samironsharma@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "১৮ সেপ্টেম্বর ২০১৯");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "রেজিস্ট্রার");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("itemType", "SubRegTable");
        hashMap.put("upName", "মোঃহাবিবুল্লাহ");
        hashMap.put("upLevel", "অফিস সহকারী");
        hashMap.put("upNumber", "০১৮১৫-৭১৭১৯৮");
        hashMap.put("upImage", "https://i.postimg.cc/3JHcMyZP/resister-4.png");
        hashMap.put("upGmail", "habibullah717198@gmail.com");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৪ ফেব্রুয়ারী ২০১৯");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "রেজিস্ট্রার");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("itemType", "SubRegTable");
        hashMap.put("upName", "আকলিমা আক্তার");
        hashMap.put("upLevel", "অফিস সহায়ক");
        hashMap.put("upImage", "https://cdn-icons-png.flaticon.com/128/17701/17701311.png");
        hashMap.put("upNumber", "০১৬৮৬-৯৬৫০০৭");
        hashMap.put("upGmail", "এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle", "যোগদানের তারিখ");
        hashMap.put("upTime", "২৪ ফেব্রুয়ারী ২০১৯");
        hashMap.put("upBatchNo", "ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "রেজিস্ট্রার");
        arrayList.add(hashMap);





    }

    public void NativeAdd(){
        Toast.makeText(this, "Showing Native Add", Toast.LENGTH_SHORT).show();
    }
}