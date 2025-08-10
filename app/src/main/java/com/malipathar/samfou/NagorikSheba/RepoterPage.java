package com.malipathar.samfou.NagorikSheba;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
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

import de.hdodenhof.circleimageview.CircleImageView;

public class RepoterPage extends AppCompatActivity {
    RecyclerView reporterRecyclerView;
    Toolbar toolbar;
    ArrayList<HashMap<String,String>> arrayList = new ArrayList<>();
    HashMap<String,String> hashMap = new HashMap<>();
    String body="hi there";
    public static String toolText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_repoter_page);
        toolbar = findViewById(R.id.toolbar);
        reporterRecyclerView = findViewById(R.id.reporterRecyclerView);
        DetailsTable();


        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });
        toolbar.setTitle(toolText);

        ReporterAdapter reporterAdapter = new ReporterAdapter();
        reporterRecyclerView.setAdapter(reporterAdapter);
        reporterRecyclerView.setLayoutManager(new LinearLayoutManager(RepoterPage.this));

    }

    private class ReporterAdapter extends RecyclerView.Adapter{

        int Native = 0;
        int Read = 1;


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
            String adName  = hashMap.get("adName");
            String adTitle = hashMap.get("adTitle");
            String adPhone  = hashMap.get("adPhone");
            String AdImage = hashMap.get("AdImage");
            String adGmail = hashMap.get("adGmail");
            String adChTex1st = hashMap.get("adChTex1st");
            String adChTex1stDes = hashMap.get("adChTex1stDes");
            String adChTex2nd = hashMap.get("adChTex2nd");
            String adChTex2ndDes = hashMap.get("adChTex2ndDes");
            String sectorName = hashMap.get("sectorName");


            readHolder.advocateCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.advocateCardView.getContext(),R.anim.recycler_anim04));
            Picasso.get().load(AdImage).placeholder(R.drawable.person).into(readHolder.advocateImage);



            readHolder.advocateName.setText(adName);
            readHolder.advocateDegree.setText(adTitle);
            readHolder.detailsBtn.setText(sectorName);

            Random rnd = new Random();
            int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
            readHolder.detailsBtn.setBackgroundColor(color);
            readHolder.detailsBtn.setText(sectorName);






            readHolder.advocateCardView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(RepoterPage.this, RepoterLowerWritterEtcProfile.class);

                    RepoterLowerWritterEtcProfile.AdName = adName;
                    RepoterLowerWritterEtcProfile.AdTitle = adTitle;
                    RepoterLowerWritterEtcProfile.AdGm = adGmail;
                    RepoterLowerWritterEtcProfile.AdPh = adPhone;
                    RepoterLowerWritterEtcProfile.AdCh01 = adChTex1st;
                    RepoterLowerWritterEtcProfile.AdCh01Des = adChTex1stDes;
                    RepoterLowerWritterEtcProfile.AdCh02 = adChTex2nd;
                    RepoterLowerWritterEtcProfile.AdCh02Des = adChTex2ndDes;
                    RepoterLowerWritterEtcProfile.Tooltv = sectorName;

                    Bitmap bitmap = ( (BitmapDrawable) readHolder.advocateImage.getDrawable() ).getBitmap();
                    RepoterLowerWritterEtcProfile.ImageBitmap = bitmap;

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
        hashMap.put("adName",    "মোঃ হেফজুল বাহার");
        hashMap.put("adTitle",   "এল.এল.বি (অনার্স), এল.এল.এম\n" + "এডভোকেট দেওয়ানী ও ফৌজদারী আদালত জজ কোর্ট, নোয়াখালী।");
        hashMap.put("adPhone",   "01815-156552");
        hashMap.put("AdImage",   "http://file-chittagong.portal.gov.bd/uploads/a490cfeb-992f-476d-9529-9d5ae5191e5f//640/5de/2bd/6405de2bd1438727275200.jpg");
        hashMap.put("adGmail",   "mhbahar6552@gmail.com");
        hashMap.put("adChTex1st","বসুরহাট চেম্বার।");
        hashMap.put("adChTex1stDes", "রৌশন আরা মার্কেট, কবিরহাট রোড, বসুরহাট, কোম্পানীগঞ্জ, নোয়াখালী।");
        hashMap.put("adChTex2nd",    "কোর্ট চেম্বার।");
        hashMap.put("adChTex2ndDes", "শাহাদাত এন্ড এসোসিয়েটস রুম নং-৯৮, জজ কোর্ট, নোয়াখালী।\n" + "নোয়াখালী");
        hashMap.put("sectorName", "সাংবাদিক");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("adName", "মোঃ হেফজুল বাহার");
        hashMap.put("adTitle", "এল.এল.বি (অনার্স), এল.এল.এম\n" +
                "এডভোকেট দেওয়ানী ও ফৌজদারী আদালত জজ কোর্ট, নোয়াখালী।");
        hashMap.put("adPhone", "01815-156552");
        hashMap.put("AdImage", "http://file-chittagong.portal.gov.bd/uploads/a490cfeb-992f-476d-9529-9d5ae5191e5f//640/5de/2bd/6405de2bd1438727275200.jpg");
        hashMap.put("adGmail", "mhbahar6552@gmail.com");
        hashMap.put("adChTex1st", "বসুরহাট চেম্বার।");
        hashMap.put("adChTex1stDes", "রৌশন আরা মার্কেট, কবিরহাট রোড, বসুরহাট, কোম্পানীগঞ্জ, নোয়াখালী।");
        hashMap.put("adChTex2nd", "কোর্ট চেম্বার।");
        hashMap.put("adChTex2ndDes", "শাহাদাত এন্ড এসোসিয়েটস রুম নং-৯৮, জজ কোর্ট, নোয়াখালী।\n" +
                "নোয়াখালী");
        hashMap.put("sectorName", "সাংবাদিক");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("adName", "মোঃ হেফজুল বাহার");
        hashMap.put("adTitle", "এল.এল.বি (অনার্স), এল.এল.এম\n" +
                "এডভোকেট দেওয়ানী ও ফৌজদারী আদালত জজ কোর্ট, নোয়াখালী।");
        hashMap.put("adPhone", "01815-156552");
        hashMap.put("AdImage", "http://file-chittagong.portal.gov.bd/uploads/a490cfeb-992f-476d-9529-9d5ae5191e5f//640/5de/2bd/6405de2bd1438727275200.jpg");
        hashMap.put("adGmail", "mhbahar6552@gmail.com");
        hashMap.put("adChTex1st", "বসুরহাট চেম্বার।");
        hashMap.put("adChTex1stDes", "রৌশন আরা মার্কেট, কবিরহাট রোড, বসুরহাট, কোম্পানীগঞ্জ, নোয়াখালী।");
        hashMap.put("adChTex2nd", "কোর্ট চেম্বার।");
        hashMap.put("adChTex2ndDes", "শাহাদাত এন্ড এসোসিয়েটস রুম নং-৯৮, জজ কোর্ট, নোয়াখালী।\n" +
                "নোয়াখালী");
        hashMap.put("sectorName", "সাংবাদিক");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("adName", "মোঃ হেফজুল বাহার");
        hashMap.put("adTitle", "এল.এল.বি (অনার্স), এল.এল.এম\n" +
                "এডভোকেট দেওয়ানী ও ফৌজদারী আদালত জজ কোর্ট, নোয়াখালী।");
        hashMap.put("adPhone", "01815-156552");
        hashMap.put("AdImage", "http://file-chittagong.portal.gov.bd/uploads/a490cfeb-992f-476d-9529-9d5ae5191e5f//640/5de/2bd/6405de2bd1438727275200.jpg");
        hashMap.put("adGmail", "mhbahar6552@gmail.com");
        hashMap.put("adChTex1st", "বসুরহাট চেম্বার।");
        hashMap.put("adChTex1stDes", "রৌশন আরা মার্কেট, কবিরহাট রোড, বসুরহাট, কোম্পানীগঞ্জ, নোয়াখালী।");
        hashMap.put("adChTex2nd", "কোর্ট চেম্বার।");
        hashMap.put("adChTex2ndDes", "শাহাদাত এন্ড এসোসিয়েটস রুম নং-৯৮, জজ কোর্ট, নোয়াখালী।\n" +
                "নোয়াখালী");
        hashMap.put("sectorName", "সাংবাদিক");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("adName", "মোঃ হেফজুল বাহার");
        hashMap.put("adTitle", "এল.এল.বি (অনার্স), এল.এল.এম\n" +
                "এডভোকেট দেওয়ানী ও ফৌজদারী আদালত জজ কোর্ট, নোয়াখালী।");
        hashMap.put("adPhone", "01815-156552");
        hashMap.put("AdImage", "http://file-chittagong.portal.gov.bd/uploads/a490cfeb-992f-476d-9529-9d5ae5191e5f//640/5de/2bd/6405de2bd1438727275200.jpg");
        hashMap.put("adGmail", "mhbahar6552@gmail.com");
        hashMap.put("adChTex1st", "বসুরহাট চেম্বার।");
        hashMap.put("adChTex1stDes", "রৌশন আরা মার্কেট, কবিরহাট রোড, বসুরহাট, কোম্পানীগঞ্জ, নোয়াখালী।");
        hashMap.put("adChTex2nd", "কোর্ট চেম্বার।");
        hashMap.put("adChTex2ndDes", "শাহাদাত এন্ড এসোসিয়েটস রুম নং-৯৮, জজ কোর্ট, নোয়াখালী।\n" +
                "নোয়াখালী");
        hashMap.put("sectorName", "সাংবাদিক");
        arrayList.add(hashMap);






    }
}