package com.malipathar.samfou.HospitalPackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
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

import de.hdodenhof.circleimageview.CircleImageView;

public class Hospital01 extends AppCompatActivity {

    RecyclerView hospital1RecyclerView;
    Toolbar toolbar;
    ArrayList<HashMap<String,String>> arrayList = new ArrayList<>();
    HashMap<String,String> hashMap = new HashMap<>();
    public static String toolText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hospital01);

        hospital1RecyclerView  = findViewById(R.id.hospital1RecyclerView);
        toolbar = findViewById(R.id.toolbar);

        toolbar.setTitle(toolText);
        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });

        DetailsTable();
        Hospital1Adapter hospital1Adapter = new Hospital1Adapter();
        hospital1RecyclerView.setAdapter(hospital1Adapter);
        hospital1RecyclerView.setLayoutManager(new LinearLayoutManager(Hospital01.this));

    }

    private class Hospital1Adapter extends RecyclerView.Adapter{
        private class readHolder extends RecyclerView.ViewHolder{
            TextView dcName,dcSpcialist,dcDegree,hospitalName;
            CircleImageView dcImage;
            CardView dcCardView;



            public readHolder(@NonNull View itemView) {
                super(itemView);
                dcName = itemView.findViewById(R.id.dcName);
                dcSpcialist = itemView.findViewById(R.id.dcSpcialist);
                dcDegree = itemView.findViewById(R.id.dcDegree);
                dcImage = itemView.findViewById(R.id.dcImage);
                dcCardView = itemView.findViewById(R.id.dcCardView);

            }
        }


        @NonNull
        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater layoutInflater = getLayoutInflater();
            View view = layoutInflater.inflate(R.layout.dc_item, parent, false);
            return new readHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            readHolder readHolder = (readHolder) holder;
            hashMap = arrayList.get(position);
            String dName = hashMap.get("name");
            String dcSp  = hashMap.get("dcSp");
            String dcTime = hashMap.get("dcTime");
            String dcImage = hashMap.get("dcImage");
            String dcNumber = hashMap.get("dcNumber");
            String dcTitle = hashMap.get("dcTitle");
            String dcEducation = hashMap.get("dcEducation");
            String dcChamber = hashMap.get("dcChamber");


            toolbar.setTitle(dcChamber);
            Picasso.get().load(dcImage).placeholder(R.drawable.person).into(readHolder.dcImage);
            readHolder.dcCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.dcCardView.getContext(),R.anim.recycler_anim03));


            readHolder.dcName.setText(dName);
            readHolder.dcSpcialist.setText(dcSp);
            readHolder.dcDegree.setText(dcEducation);




            readHolder.dcCardView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(Hospital01.this, DoctorProfile.class);

                    DoctorProfile.DCNAME = dName;
                    DoctorProfile.DCTITLE = dcTitle;
                    DoctorProfile.DCNUMBRE = dcNumber;
                    DoctorProfile.DCSP = dcSp;
                    DoctorProfile.DCED = dcEducation;
                    DoctorProfile.DCCHAMBER = dcChamber;
                    DoctorProfile.DCTIME = dcTime;
                    DoctorProfile.ToolText = dcChamber;
                    Bitmap bitmap = ( (BitmapDrawable) readHolder.dcImage.getDrawable() ).getBitmap();
                    DoctorProfile.ImageBitmap = bitmap;

                    startActivity(intent);

                }
            });

        }

        @Override
        public int getItemCount() {
            return arrayList.size();
        }




    }


    public void DetailsTable(){

        arrayList = new ArrayList<>();
        hashMap = new HashMap<>();
        hashMap.put("name",         "সহঃ অধ্যাপক ডাঃ শ্যামল চন্দ্র বণিক");
        hashMap.put("dcTitle",      "এমবিবিএস (ঢাকা); এফসিজিপি (মেডিসিন) এফসিপিএস");
        hashMap.put("dcImage",      "https://cdn-icons-png.flaticon.com/128/921/921059.png");
        hashMap.put("dcNumber",     "01834565606");
        hashMap.put("dcSp",         "মেডিসিন, বাত-ব্যথা, ডায়াবেটিস ও অ্যাজমা রোগ বিশেষজ্ঞ");
        hashMap.put("dcEducation",  "এমবিবিএস (ঢাকা); এফসিজিপি (মেডিসিন) এফসিপিএস; মেডিসিন এম.ফিল (বিএসএমএমইউ); \n" + "সিসিডি (ডায়াবেটিস) বারডেম সিসিসিডি (ন্যাশনাল হার্ট ফাউন্ডেশন)|");
        hashMap.put("dcChamber",    "বসুরহাট সিটি হসপিটালেন সরকারি হাসপাতালের দক্ষিনে, বসুরহাট, কোম্পানীগঞ্জ, নোয়াখালী। ");
        hashMap.put("hospitalName", "বসুরহাট সিটি হসপিটাল");
        hashMap.put("dcTime",       "প্রতি শুক্রবার সকাল ১০টা-দুপুর ২টা");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("name",        "ডাঃ মোঃ ফজলুল হক বাকের (অপু)");
        hashMap.put("dcTitle",     "এম.বি.বি.এস (ঢাকা); বি.সি,এস (স্বাস্থ্য) সি.সি.ডি");
        hashMap.put("dcImage",     "https://cdn-icons-png.flaticon.com/128/2785/2785482.png");
        hashMap.put("dcNumber",    "০১৮৩৪৫৬৫৬০৬,০১৮১৫৬৫৭৫৫৫");
        hashMap.put("dcSp",        "মেডিসিন, বাত-ব্যাথা, চর্ম ও যৌন রোগে অভিজ্ঞ");
        hashMap.put("dcEducation", "এম.বি.বি.এস (ঢাকা); বি.সি,এস (স্বাস্থ্য) সি.সি.ডি; এম.ইউ.ডি (ঢাকা)\t\n" + "ডিপ্লোমা ইন আল্ট্রাসনোগ্রাফী\n");
        hashMap.put("dcChamber",   "বসুরহাট সিটি হসপিটালেন " + "সরকারি হাসপাতালের দক্ষিনে, বসুরহাট, কোম্পানীগঞ্জ, নোয়াখালী।");
        hashMap.put("hospitalName","বসুরহাট সিটি হসপিটাল");
        hashMap.put("dcTime",      "রোগী দেখার সময়: প্রতিদিন");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name",         "ডাঃ সা-আদ জামান");
        hashMap.put("dcTitle",      "এমবিবিএস, বিসিএস (স্বাস্থ্য)");
        hashMap.put("dcImage",      "https://cdn-icons-png.flaticon.com/128/921/921059.png");
        hashMap.put("dcNumber",     "০১৮৩৪৫৬৫৬০৬, ০১৮১৫৬৫৭৫৫৫");
        hashMap.put("dcSp",         "নাক, কান, গলা রোগ বিশেষজ্ঞ ও হেডনেক সার্জন");
        hashMap.put("dcEducation",  "এমবিবিএস, বিসিএস (স্বাস্থ্য), এম এস (নাক, কান, গলা) বঙ্গবন্ধু শেখ মুজিব মেডিকেল বিশ্ববিদ্যালয়।এফসিপিএস (নাক, কান, গলা-এফপি) ফেলোশিপ ইন এন্ডোস্কোপিক সাইনাস সার্জারি বার্জারি (কলকাতা, মুম্বাই-ভারত) এন্ড স্লিপ সার্জারি (কালকাতা) এফআইসিএস (ইউ এস এ) এফসিজিপি, ডিপ্লোমা ইন এ্যাজমা, সিসিডি, ইডিসি (ডায়াবেটিস) কুমিল্লা মেডিকেল কলেজ হাসপাতাল। ");
        hashMap.put("dcChamber",    "বসুরহাট সিটি হসপিটাল সরকারি হাসপাতালের দক্ষিনে, বসুরহাট, কোম্পানীগঞ্জ, নোয়াখালী। ");
        hashMap.put("hospitalName", "বসুরহাট সিটি হসপিটাল");
        hashMap.put("dcTime",       "প্রতি বুধবার বিকেল ৩টা-৭ টা");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("name",         "ডাঃ শেখ আরিফুর রহমান (বিপুল)");
        hashMap.put("dcImage",      "https://cdn-icons-png.flaticon.com/128/2785/2785482.png");
        hashMap.put("dcNumber",     "০১৮৩৪৫৬৫৬০৬, ০১৮১৫৬৫৭৫৫৫");
        hashMap.put("dcSp",         "এমবিবিএস বিসিএস (স্বাস্থ্য) ডিডিভি (বি এস এম এম ইউ)");
        hashMap.put("dcTitle",      "চর্ম, যৌন, এলার্জি ও কুষ্ঠরোগ বিশেষজ্ঞ");
        hashMap.put("dcEducation",  "এমবিবিএস বিসিএস (স্বাস্থ্য) ডিডিভি (বি এস এম এম ইউ) এম ডি (চর্ম ও যৌন) ডার্মাটোসার্জারি উচ্চতর প্রশিক্ষণ প্রাপ্ত (Thailand) চর্ম ও যৌন রোগ বিশেষজ্ঞ ও ডার্মাটোসার্জন শহীদ সোহরাওয়ার্দী মেডিকেল কলেজ ও হাসপাতাল।");
        hashMap.put("dcChamber",    "বসুরহাট সিটি হসপিটাল " + "সরকারি হাসপাতালের দক্ষিনে, বসুরহাট, কোম্পানীগঞ্জ, নোয়াখালী। ");
        hashMap.put("hospitalName", "বসুরহাট সিটি হসপিটাল");
        hashMap.put("dcTime",       "প্রতি শুক্রবার বিকাল ৩টা-বিকাল ৫টা");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("name",         "ওয়ালী উল্যাহ নোমান");
        hashMap.put("dcTitle",      "এমবিবিএস; সিসিডি (বারডেম)");
        hashMap.put("dcImage",      "https://cdn-icons-png.flaticon.com/128/2785/2785482.png");
        hashMap.put("dcNumber",     "০১৮৩৪৫৬৫৬০৬, ০১৮১৫৬৫৭৫৫৫");
        hashMap.put("dcSp",         "মেডিসিন, ডায়াবেটিস, বাত-ব্যাথা, প্যারালাইসিস ও স্ট্রোক চিকিৎসক বিশেষজ্ঞ");
        hashMap.put("dcEducation",  "এমবিবিএস; সিসিডি (বারডেম) এম এস (নিউরোসার্জারী-রেসিডেন্ট ন্যাশনাল ইনস্টিটিউট অব নিউরোসাইন্স এন্ড হসপিটাল, ঢাকা। \n");
        hashMap.put("dcChamber",    "বসুরহাট সিটি হসপিটাল সরকারি হাসপাতালের দক্ষিনে, বসুরহাট, কোম্পানীগঞ্জ, নোয়াখালী।");
        hashMap.put("hospitalName", "বসুরহাট সিটি হসপিটাল");
        hashMap.put("dcTime",       "প্রতিদিন সকাল ৯টা থেকে রাত ৯টা");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("name",         "ডাঃ মোঃ ইমরান হোসাইন (সামি)");
        hashMap.put("dcTitle",      "এমবিবিএস (ঢাকা) বিসিএস (স্বাস্থ্য)");
        hashMap.put("dcImage",      "https://cdn-icons-png.flaticon.com/128/2785/2785482.png");
        hashMap.put("dcNumber",     "০১৮৩৪৫৬৫৬০৬, ০১৮১৫৬৫৭৫৫৫");
        hashMap.put("dcSp",         "মেডিসিন, গ্যাষ্ট্রিক, পেটের সমস্যা, অগ্ন্যাশয় পরিপাকতন্ত্র ও লিভার রোগ বিশেষজ্ঞ");
        hashMap.put("dcEducation",  "এমবিবিএস (ঢাকা) বিসিএস (স্বাস্থ্য) এমডি (গ্যাস্ট্রোএন্টারোলজি) (বিএসএমএমইউ) এমএসিপি (আমেরিকা)\n" + "পরিপাকতন্ত্র ও লিভার বিভাগ স্যার সলিমুল্লাহ মেডিকেল কলেজ মিটফোর্ড হাসপাতাল, ঢাকা। ");
        hashMap.put("dcChamber",    "বসুরহাট সিটি হসপিটাল সরকারি হাসপাতালের দক্ষিনে, বসুরহাট, কোম্পানীগঞ্জ, নোয়াখালী। ");
        hashMap.put("hospitalName", "বসুরহাট সিটি হসপিটাল");
        hashMap.put("dcTime",       "প্রতি শুক্রবার  বিকাল ৫ টা থেকে রাত ৯টা");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("name",         "ডাঃ সামিয়া কামাল");
        hashMap.put("dcTitle",      "এমবিবিএস, পিজিটি (গাইনী এন্ড অবস্) সিএমইউ (আল্ট্রা)");
        hashMap.put("dcImage",      "https://cdn-icons-png.flaticon.com/128/2785/2785482.png");
        hashMap.put("dcNumber",     "০১৮৩৪৫৬৫৬০৬, ০১৮১৫৬৫৭৫৫৫");
        hashMap.put("dcSp",         "গাইনী, প্রসূতি স্ত্রীরোগ, সনোলজিষ্ট ও সার্জন");
        hashMap.put("dcEducation",  "এমবিবিএস, পিজিটি (গাইনী এন্ড অবস্) সিএমইউ (আল্ট্রা) প্রাক্তন অনারারী মেডিকেল অফিসার  মেডিকেল কলেজ হাসপাতাল প্রাক্তন সহকারী রেজিষ্ট্রার চট্টগ্রাম চট্টগ্রাম মা-শিশু জেনারেল হাসপাতাল ও মেডিকেল কলেজ সহকারী সার্জন কোম্পানীগঞ্জ উপজেলা মেডিকেল স্বাস্থ্য কমপ্লেক্স |");
        hashMap.put("dcChamber",    "বসুরহাট সিটি হসপিটাল সরকারি হাসপাতালের দক্ষিনে, বসুরহাট, কোম্পানীগঞ্জ, নোয়াখালী। ");
        hashMap.put("hospitalName", "বসুরহাট সিটি হসপিটাল");
        hashMap.put("dcTime",       "রোগী দেখার সময়: প্রতিদিন");
        arrayList.add(hashMap);



        hashMap = new HashMap<>();
        hashMap.put("name",         "ডাঃ আব্দুর রকিব");
        hashMap.put("dcTitle",      "এমবিবিএস (ঢাকা মেডিকেল কলেজ) বিসিএস (স্বাস্থ্য)");
        hashMap.put("dcImage",      "https://cdn-icons-png.flaticon.com/128/2785/2785482.png");
        hashMap.put("dcNumber",     "০১৮৩৪৫৬৫৬০৬, ০১৮১৫৬৫৭৫৫৫");
        hashMap.put("dcSp",         "মেডিসিন, বাত-ব্যাথা, এলার্জি ডায়াবেটিস অভিজ্ঞ");
        hashMap.put("dcEducation",  "এমবিবিএস (ঢাকা মেডিকেল কলেজ) বিসিএস (স্বাস্থ্য) সি সি ডি (বারডেম) এমডি (অন কোর্স) রেডিওলজি এন্ড ইমেজিং বি.এম.ডি.সি রেজিঃ- A-90843 মেডিকেল অফিসার উপজেলা স্বাস্থ্য কমপ্লেক্স, কোম্পানীগঞ্জ, নোয়াখালী। ");
        hashMap.put("dcChamber",    "বসুরহাট সিটি হসপিটাল সরকারি হাসপাতালের দক্ষিনে, বসুরহাট, কোম্পানীগঞ্জ, নোয়াখালী। ");
        hashMap.put("hospitalName", "বসুরহাট সিটি হসপিটাল");
        hashMap.put("dcTime",       "রোগী দেখার সময়: প্রতিদিন সার্বক্ষণিক (অফিস সময় ব্যাতিত)");
        arrayList.add(hashMap);


    }
}