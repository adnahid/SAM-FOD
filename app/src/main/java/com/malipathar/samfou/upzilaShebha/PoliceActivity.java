package com.malipathar.samfou.upzilaShebha;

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

public class PoliceActivity extends AppCompatActivity {
    public static String PoliceToolText = "";
    RecyclerView thanaPoliceRecyclerView;
    Toolbar toolbar;
    ArrayList<HashMap<String,String>> arrayList = new ArrayList<>();
    HashMap<String,String> hashMap = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_police);
        toolbar  = findViewById(R.id.toolbar);
        thanaPoliceRecyclerView = findViewById(R.id.thanaPoliceRecyclerView);
        DetailsTable();

        toolbar.setTitle(PoliceToolText);
        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });




        PoliceAdapter policeAdapter = new PoliceAdapter();
        thanaPoliceRecyclerView.setAdapter(policeAdapter);
        thanaPoliceRecyclerView.setLayoutManager(new LinearLayoutManager(PoliceActivity.this));

    }

    private class PoliceAdapter extends RecyclerView.Adapter{

        int Native = 0;
        int Read = 1;


        private class readHolder extends RecyclerView.ViewHolder{
            TextView policeName,positionTxt;
            ImageView policeImage;
            CardView policeCardView;
            Button phDail;

            public readHolder(@NonNull View itemView) {
                super(itemView);
                policeName = itemView.findViewById(R.id.policeName);
                positionTxt = itemView.findViewById(R.id.positionTxt);
                policeImage = itemView.findViewById(R.id.policeImage);
                phDail = itemView.findViewById(R.id.phDail);
                policeCardView = itemView.findViewById(R.id.policeCardView);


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

            View view = layoutInflater.inflate(R.layout.police_item, parent, false);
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
            String degisnation = hashMap.get("degisnation");
            String phone  = hashMap.get("phone");
            String image = hashMap.get("image");
            String email = hashMap.get("email");
            String upTimeTitle = hashMap.get("upTimeTitle");
            String upTime = hashMap.get("upTime");
            String upBatchNo = hashMap.get("upBatchNo");
            String upBatch = hashMap.get("upBatch");
            String sectorName = hashMap.get("sectorName");




            Random rnd = new Random();
            int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
            readHolder.phDail.setBackgroundColor(color);

            readHolder.policeCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.policeCardView.getContext(),R.anim.recycler_anim02));
            Picasso.get().load(image).placeholder(R.drawable.person).into(readHolder.policeImage);


            toolbar.setTitle(sectorName);
            readHolder.policeName.setText(name);
            readHolder.positionTxt.setText(degisnation);



            readHolder.policeCardView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(PoliceActivity.this, OfficerRelatedPersonProfile.class);
                    OfficerRelatedPersonProfile.UPGmail = email;
                    OfficerRelatedPersonProfile.UPName = name;
                    OfficerRelatedPersonProfile.UPLevel = degisnation;
                    OfficerRelatedPersonProfile.UPPhone = phone;
                    OfficerRelatedPersonProfile.UPJoinTimeTitle = upTimeTitle;
                    OfficerRelatedPersonProfile.UPJoinTime = upTime;
                    OfficerRelatedPersonProfile.UPBscBatch = upBatch;
                    OfficerRelatedPersonProfile.UPBscBatchNo = upBatchNo;
                    OfficerRelatedPersonProfile.toolText = sectorName;

                    Bitmap bitmap = ( (BitmapDrawable) readHolder.policeImage.getDrawable() ).getBitmap();
                    OfficerRelatedPersonProfile.ImageBitmap = bitmap;

                    startActivity(intent);
                }
            });



            readHolder.phDail.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(Intent.ACTION_DIAL);
                    intent.setData(Uri.parse("tel:"+phone));
                    startActivity(intent);
                }
            });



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
        hashMap.put("name","মোহাম্মদ সাদিকুর রহমান");
        hashMap.put("degisnation","অফিসার ইনচার্জ");
        hashMap.put("phone", "০১৩২০১১১০৮৫");
        hashMap.put("image","https://i.postimg.cc/tCw1wFHb/police-1.jpg");
        hashMap.put("email","companiganjps@gmail.com");
        hashMap.put("upTimeTitle","যোগদানের তারিখ");
        hashMap.put("upTime", "০৯ আগষ্ট ২০২২");
        hashMap.put("upBatchNo","ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা পুলিশ কর্মকর্তাবৃন্দ");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("name","মোঃ শফিকুল ইসলাম রাজা");
        hashMap.put("degisnation","সাব-ইন্সপেক্টর");
        hashMap.put("phone", "+৮৮০ ১৭১৪-৪৭৮৮৫৮,+৮৮০ ১৭১৪-৪৭৮৮৫৮");
        hashMap.put("email","এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle","যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo","ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা পুলিশ কর্মকর্তাবৃন্দ");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","এস.এম মিজানুর রহমান");
        hashMap.put("degisnation","পুলিশ পরিদর্শক (তদন্ত)");
        hashMap.put("phone", "০১৩২০১১১০৮৬,০১৩২০১১১০৮৬");
        hashMap.put("image","https://i.postimg.cc/x87CrVh5/police-3.jpg");
        hashMap.put("email","companiganjps@gmail.com");
        hashMap.put("upTimeTitle","যোগদানের তারিখ");
        hashMap.put("upTime", "২৯ নভেম্বর ২০২১");
        hashMap.put("upBatchNo","ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা পুলিশ কর্মকর্তাবৃন্দ");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("name","পুষ্প বরন চাকমা");
        hashMap.put("degisnation","সাব-ইন্সপেক্টর");
        hashMap.put("phone", "০১৭০৭-০৭৪৪০৪,০১৭০৭-০৭৪৪০৪");
        hashMap.put("image","https://i.postimg.cc/HsqxBHQs/police-4.jpg");
        hashMap.put("email","baranchakmabaran@gmail.com");
        hashMap.put("upTimeTitle","যোগদানের তারিখ");
        hashMap.put("upTime", "১১ মার্চ ২০২১");
        hashMap.put("upBatchNo","ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা পুলিশ কর্মকর্তাবৃন্দ");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("name","ফেরদৌসী বেগম");
        hashMap.put("degisnation","সাব-ইন্সপেক্টর");
        hashMap.put("phone", "০১৭১৬-১২৯১৬২");
        hashMap.put("image","https://i.postimg.cc/pTLXpdtk/police-5.jpg");
        hashMap.put("email","companiganjps@gmail.com");
        hashMap.put("upTimeTitle","যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo","ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা পুলিশ কর্মকর্তাবৃন্দ");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("name","মোঃ সোহেল মাহমুদ");
        hashMap.put("degisnation","সাব-ইন্সপেক্টর");
        hashMap.put("phone", "+৮৮০ ১৮২৭-৫৬৭৩৭০,+৮৮০ ১৮২৭-৫৬৭৩৭০");
        hashMap.put("email","companiganjps@gmail.com");
        hashMap.put("upTimeTitle","যোগদানের তারিখ");
        hashMap.put("upTime", " ০১ ডিসেম্বর ২০২১");
        hashMap.put("upBatchNo","ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা পুলিশ কর্মকর্তাবৃন্দ");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","মোঃ মিদন মিয়া");
        hashMap.put("degisnation","সাব-ইন্সপেক্টর");
        hashMap.put("phone", "+৮৮০ ১৮৬৮-১৮০৩৫২");
        hashMap.put("image","https://i.postimg.cc/MHc6mrHQ/police-7.jpg");
        hashMap.put("email","companiganjps@gmail.com");
        hashMap.put("upTimeTitle","যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo","ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা পুলিশ কর্মকর্তাবৃন্দ");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","মোঃ আব্দুল মোমেন");
        hashMap.put("degisnation","সাব-ইন্সপেক্টর");
        hashMap.put("phone", "+৮৮০ ১৭১৫-৭৫৫৯৮২");
        hashMap.put("email","এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle","যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo","ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা পুলিশ কর্মকর্তাবৃন্দ");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","সাইফুর রহমান খাঁন");
        hashMap.put("degisnation","সাব-ইন্সপেক্টর");
        hashMap.put("phone", "+৮৮০ ১৭৬৭-৯৪৮১৩৩");
        hashMap.put("image","https://i.postimg.cc/66S5pwbL/police-9.jpg");
        hashMap.put("email","companiganjps@gmail.com");
        hashMap.put("upTimeTitle","যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo","ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা পুলিশ কর্মকর্তাবৃন্দ");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","এম. আশরাফুল ইসলাম");
        hashMap.put("degisnation","সাব-ইন্সপেক্টর");
        hashMap.put("phone", "+৮৮০ ১৭২৫-৭৪৭৪৩৬");
        hashMap.put("image","https://i.postimg.cc/sDhfB8tF/police-10.jpg");
        hashMap.put("email"," companiganjps@gmail.com");
        hashMap.put("upTimeTitle","যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo","ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা পুলিশ কর্মকর্তাবৃন্দ");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name","মোঃ বিল্লাল হোসেন");
        hashMap.put("degisnation","সাব-ইন্সপেক্টর");
        hashMap.put("phone", "+৮৮০ ১৯২৫-৬৯৩৩০৫");
        hashMap.put("image","https://i.postimg.cc/kgNnsSJf/police-11.jpg");
        hashMap.put("email","companiganjps@gmail.com");
        hashMap.put("upTimeTitle","যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo","ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা পুলিশ কর্মকর্তাবৃন্দ");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("name","মোঃ রতন মিয়া");
        hashMap.put("degisnation","সাব-ইন্সপেক্টর");
        hashMap.put("phone", "+৮৮০ ১৭১৬-৩০৮৭৫৭");
        hashMap.put("image","https://i.postimg.cc/DfW4gxt6/police-12.jpg");
        hashMap.put("email","এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle","যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo","ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা পুলিশ কর্মকর্তাবৃন্দ");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("name","মোঃ মাহফুজুর রহমান");
        hashMap.put("degisnation","সাব-ইন্সপেক্টর");
        hashMap.put("phone", "+৮৮০ ১৭২২-৭৬৯৪৬৭");
        hashMap.put("image","https://i.postimg.cc/MKVMkvZj/police-13.jpg");
        hashMap.put("email","এই মর্মে জানা যায়নি");
        hashMap.put("upTimeTitle","যোগদানের তারিখ");
        hashMap.put("upTime", "এই মর্মে জানা যায়নি");
        hashMap.put("upBatchNo","ব্যাচ (বিসিএস)");
        hashMap.put("upBatch", "এই মর্মে জানা যায়নি");
        hashMap.put("sectorName", "উপজেলা পুলিশ কর্মকর্তাবৃন্দ");
        arrayList.add(hashMap);













    }
}