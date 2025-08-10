package com.malipathar.samfou.fragmentlayout;

import android.content.Intent;
import android.icu.text.CaseMap;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;

import com.malipathar.samfou.HospitalPackage.HospitalMenu;
import com.malipathar.samfou.ItemLayout.AmbulanceActivity;
import com.malipathar.samfou.ItemLayout.MsgHisAboutPage;
import com.malipathar.samfou.NagorikSheba.AdvocateActivity;
import com.malipathar.samfou.NagorikSheba.BankList;
import com.malipathar.samfou.NagorikSheba.KaziOffice;
import com.malipathar.samfou.NagorikSheba.RepoterPage;
import com.malipathar.samfou.NagorikSheba.SliPage;
import com.malipathar.samfou.NagorikSheba.TraningCenter;
import com.malipathar.samfou.NagorikSheba.WritterActivity;
import com.malipathar.samfou.R;
import com.malipathar.samfou.otherPackage.PDFViewActivity;
import com.malipathar.samfou.upzilaShebha.PoliceActivity;
import com.malipathar.samfou.upzilaShebha.PolyCurrentActivity;
import com.malipathar.samfou.upzilaShebha.UpOfficerList;
import com.malipathar.samfou.upzilaShebha.UpzilaDetailsProfile;
import com.malipathar.samfou.upzilaShebha.VathaList;


public class HomeFragment extends Fragment {
    CardView prisedentMsg,hospitalCard,ambulanceCardView,informationUpzilaCard,upPersonCard,tannaPoliceCardView,
            vathaCardView,postOfficeCardView,polyCurrentCardView,bankBimahCardView,kaziCard,repoterCard,lowerCard,
            writterCard,internetCard,fireServiceCard,jobs,traningCenter,simCard;
    RelativeLayout motherLayout;




    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Infmate the layout for this fragment
        View MView = inflater.inflate(R.layout.fragment_home, container, false);

        //RelativeLayout
        motherLayout = MView.findViewById(R.id.motherLayout);
        prisedentMsg = MView.findViewById(R.id.prisedentMsg);
        hospitalCard = MView.findViewById(R.id.hospitalCard);
        ambulanceCardView = MView.findViewById(R.id.ambulanceCardView);
        informationUpzilaCard = MView.findViewById(R.id.informationUpzilaCard);
        upPersonCard = MView.findViewById(R.id.upPersonCard);
        tannaPoliceCardView = MView.findViewById(R.id.tannaPoliceCardView);
        vathaCardView = MView.findViewById(R.id.vathaCardView);
        postOfficeCardView = MView.findViewById(R.id.postOfficeCardView);
        polyCurrentCardView = MView.findViewById(R.id.polyCurrentCardView);
        bankBimahCardView = MView.findViewById(R.id.bankBimahCardView);
        kaziCard = MView.findViewById(R.id.kaziCard);
        repoterCard = MView.findViewById(R.id.repoterCard);
        lowerCard = MView.findViewById(R.id.lowerCard);
        writterCard = MView.findViewById(R.id.writterCard);
        internetCard = MView.findViewById(R.id.internetCard);
        fireServiceCard = MView.findViewById(R.id.fireServiceCard);
        jobs = MView.findViewById(R.id.jobs);
        traningCenter = MView.findViewById(R.id.traningCenter);
        simCard = MView.findViewById(R.id.simCard);

        String detail = text();








        //ImageUrl
        String varthaUrl = "https://cdn-icons-png.flaticon.com/128/15879/15879869.png";
        String mapUrl = "https://cdn-icons-png.flaticon.com/128/475/475489.png";
        String upzilaDetailsUrl = "https://cdn-icons-png.flaticon.com/128/9485/9485469.png";
        String kaziOfficeUrl = "https://cdn-icons-png.flaticon.com/128/13794/13794831.png";
        String animationUrl = "https://cdn-icons-png.flaticon.com/128/3900/3900208.png";
        String farmerUrl = "https://cdn-icons-png.flaticon.com/128/2870/2870898.png";
        String foodUrl = "https://cdn-icons-png.flaticon.com/128/8441/8441671.png";
        String subRegUrl = "https://cdn-icons-png.flaticon.com/128/15836/15836711.png";
        String eleUrl = "https://cdn-icons-png.flaticon.com/128/273/273803.png";
        String fishUrl = "https://cdn-icons-png.flaticon.com/128/10649/10649497.png";
        String vumiUrl = "https://cdn-icons-png.flaticon.com/128/10838/10838144.png";
        String policeUrl = "https://cdn-icons-png.flaticon.com/128/1022/1022382.png";
        String jobUrl = "https://cdn-icons-png.flaticon.com/128/1503/1503438.png";
        String fightUrl = "https://cdn-icons-png.flaticon.com/128/16453/16453941.png";
        String postUrl = "https://cdn-icons-png.flaticon.com/128/6829/6829986.png";
        String pastPersonUrl = "https://cdn-icons-png.flaticon.com/128/1800/1800170.png";
        String vathaUrl = "https://cdn-icons-png.flaticon.com/128/2388/2388982.png";
        String polyUrl = "https://t4.ftcdn.net/jpg/08/75/50/59/240_F_875505924_HZUlVQu8yeXJySS9KDU6K3Qh5ELKs2VS.jpg";
        String fireUrl = "https://cdn-icons-png.flaticon.com/128/14040/14040690.png";
        String advocateUrl = "https://cdn-icons-png.flaticon.com/128/2710/2710029.png";
        String writerUrl = "https://cdn-icons-png.flaticon.com/128/1995/1995627.png";
        String hosUrl = "https://cdn-icons-png.flaticon.com/128/4320/4320371.png";
        String donnerUrl = "https://cdn-icons-png.flaticon.com/128/1883/1883495.png";
        String aumUrl = "https://cdn-icons-png.flaticon.com/128/2955/2955666.png";



//        Picasso.get().load(varthaUrl).placeholder(R.drawable.person).into(vathaImage);
//        Picasso.get().load(mapUrl).placeholder(R.drawable.person).into(mapImage);
//        Picasso.get().load(upzilaDetailsUrl).placeholder(R.drawable.person).into(upDetailsImage);
//        Picasso.get().load(policeUrl).placeholder(R.drawable.person).into(policeImage);
//        Picasso.get().load(jobUrl).placeholder(R.drawable.person).into(jobImage);
//        Picasso.get().load(postUrl).placeholder(R.drawable.person).into(postOfficeImage);
//        Picasso.get().load(vathaUrl).placeholder(R.drawable.person).into(vathaImage);
//        Picasso.get().load(polyUrl).placeholder(R.drawable.person).into(polyImage);
//        Picasso.get().load(fireUrl).placeholder(R.drawable.person).into(fierServiceImage);
//        Picasso.get().load(advocateUrl).placeholder(R.drawable.person).into(lowerImage);
//        Picasso.get().load(writerUrl).placeholder(R.drawable.person).into(writerImage);
//        Picasso.get().load(hosUrl).placeholder(R.drawable.person).into(hospitalImage);
//        Picasso.get().load(aumUrl).placeholder(R.drawable.person).into(ambulanceImage);




        //OnClickListener ======================================================= OnClickListener

        prisedentMsg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), MsgHisAboutPage.class);
                MsgHisAboutPage.Ph = "01678478335";
                MsgHisAboutPage.Gm = "mdkarim@gmail.com";
                MsgHisAboutPage.DetailsTex ="বাংলাদেশ একটি ছোট দেশ হলেও এর প্রাকৃতিক সৌন্দর্য, সাংস্কৃতিক ঐতিহ্য ও বৈচিত্র্যের জন্য বিশেষভাবে পরিচিত। দেশটি দক্ষিণ এশিয়ায় অবস্থিত এবং এর পূর্ব, পশ্চিম, ও উত্তরে ভারত এবং দক্ষিণ-পূর্বে মায়ানমার দ্বারা বেষ্টিত। দক্ষিণে বঙ্গোপসাগরের বিশাল সমুদ্রতট দেশের প্রাকৃতিক সৌন্দর্যকে আরো বাড়িয়ে দিয়েছে।";
                MsgHisAboutPage.EndTex = "কোম্পানীগঞ্জ, নোয়াখালী। \n কোম্পানীগঞ্জ, নোয়াখালী।";
                MsgHisAboutPage.ImageUrl = "https://cdn-icons-png.flaticon.com/128/15879/15879869.png";
                MsgHisAboutPage.ToolbarText = "মহোদয়ের বার্তা";
                startActivity(intent);

            }
        });


        hospitalCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), HospitalMenu.class);
                HospitalMenu.toolText = "Hospital";
                startActivity(intent);

            }
        });

        ambulanceCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), AmbulanceActivity.class);
                AmbulanceActivity.toolText= "Ambulance Activity";
                startActivity(intent);

            }
        });


        //UpzilaShebhaOnClickListener===========================================================================

        informationUpzilaCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), UpzilaDetailsProfile.class);

                UpzilaDetailsProfile.UpImageUrl = "https://cdn-icons-png.flaticon.com/128/15879/15879869.png";
                UpzilaDetailsProfile.toolText = "Upzila History";
                UpzilaDetailsProfile.DetailsTv = detail;
                startActivity(intent);

            }
        });

        upPersonCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), UpOfficerList.class);
                UpOfficerList.toolText = "Upzila Officer";
                startActivity(intent);
            }
        });

        tannaPoliceCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), PoliceActivity.class);
                PoliceActivity.PoliceToolText = "Upzila Officer";
                startActivity(intent);
            }
        });

        vathaCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), VathaList.class);
                VathaList.toolText = "Vatha Talika";
                startActivity(intent);
            }
        });


        postOfficeCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), PDFViewActivity.class);
                PDFViewActivity.ToolText = "পোস্ট অফিস সমূহ";
                PDFViewActivity.pdfUrl = "https://drive.google.com/file/d/1ZDav267ydhifRZELhuAoI-vpV4rX2UcF/view?usp=sharing";
                startActivity(intent);
            }
        });


        polyCurrentCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), PolyCurrentActivity.class);
                PolyCurrentActivity.toolText = "PolyCurrent";
                startActivity(intent);
            }
        });


        //Nagorikka Shebha ===========================================================================================

        bankBimahCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDialogBox();

            }
        });




        kaziCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getActivity(), KaziOffice.class);
                KaziOffice.toolText = "Kazi Office";
                startActivity(intent);

            }
        });


        repoterCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getActivity(), RepoterPage.class);
                RepoterPage.toolText = "Repoter Office";
                startActivity(intent);

            }
        });


        lowerCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getActivity(), AdvocateActivity.class);
                AdvocateActivity.toolText = "Advocate Office";
                startActivity(intent);

            }
        });


        writterCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getActivity(), WritterActivity.class);
                WritterActivity.toolText = "Writter Office";
                startActivity(intent);

            }
        });


        traningCenter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getActivity(), TraningCenter.class);
                TraningCenter.toolText = "Trannig Center";
                startActivity(intent);

            }
        });
















        return MView;




    }

    private String text(){
        String detailsTv = "কোম্পানীগঞ্জ উপজেলা বাংলাদেশের \n" +
                "নোয়াখালী জেলার অন্তর্গত একটি প্রশাসনিক এলাকা।\n" +
                "\n" +
                "## অবস্থান ও আয়তন\n" +
                "কোম্পানীগঞ্জ নোয়াখালী জেলার দক্ষিণাঞ্চলে অবস্থিত একটি উপজেলা। এ উপজেলার উত্তরে সেনবাগ উপজেলা ও ফেনী জেলার দাগনভূঞা উপজেলা, দক্ষিণে নোয়াখালী সদর উপজেলা, সুবর্ণচর উপজেলা ও চট্টগ্রাম জেলার সন্দ্বীপ উপজেলা, পূর্বে ফেনী জেলার সোনাগাজী উপজেলা ও চট্টগ্রাম জেলার মীরসরাই উপজেলা ও সন্দ্বীপ উপজেলা, পশ্চিমে নোয়াখালী সদর উপজেলা ও কবিরহাট উপজেলা।\n" +
                "\n" +
                "##প্রশাসনিক এলাকা\n" +
                "কোম্পানীগঞ্জ উপজেলায় বর্তমানে ১টি পৌরসভা ও ৮টি ইউনিয়ন রয়েছে। সম্পূর্ণ উপজেলার প্রশাসনিক কার্যক্রম কোম্পানীগঞ্জ  থানার আওতাধীন।\n" +
                "বসুরহাট পৌরসভা \n" +
                "বাংলাদেশের নোয়াখালী জেলার অন্তর্গত একটি পৌরসভা। জেলা শহর মাইজদী থেকে এটি ২৫ কিলোমিটার দূরে অবস্থিত\n" +
                "আয়তন\n" +
                "বসুরহাট পৌরসভার আয়তন ৬.৫০ বর্গ কিলোমিটার।\n" +
                "জনসংখ্যা\n" +
                "২০১১ সালের আদমশুমারি অনুযায়ী বসুরহাট পৌরসভার জনসংখ্যা ২৯,৮৭৭ জন।\n" +
                "অবস্থান ও সীমানা\n" +
                "কোম্পানীগঞ্জ উপজেলার উত্তরাংশে বসুরহাট পৌরসভার অবস্থান। এ পৌরসভার উত্তরে ও পশ্চিমে সিরাজপুর ইউনিয়ন, দক্ষিণে চর কাঁকড়া ইউনিয়ন, পূর্বে চর হাজারী ইউনিয়ন এবং উত্তর-পূর্বে চর পার্বতী ইউনিয়ন অবস্থিত।\n" +
                "ইতিহাস\n" +
                "বর্তমান সিরাজপুর ইউনিয়নের যুগিদিয়ায় সুলতানী আমলে সমুদ্র বন্দর ছিল বলে ধারণা করা হয় । একই স্থানে পরে নবাবদের আমলে ফরাসিদের কুঠি ছিল । নাম থেকেই বোঝা যায় যে, উপজেলার বেশির ভাগ এলাকা পূর্বে চরাঞ্চল ছিল । মেঘনার মোহনায় সমুদ্র আর বামনী নদীর ভাঙ্গাগড়ায় কোম্পানীগঞ্জ ও সন্দ্বীপ উপজেলার মানচিত্র কয়েক বছর আগেও পরিবর্তিত হয়েছে । ব্রিটিশ আমলে এই এলাকায় বামনী থানা ছিল (রামপুর ইউনিয়নে)। বামনী ও মুছাপুর নামে সন্দ্বীপেও গ্রাম আছে, সন্দ্বীপ থেকেই নদী ভাঙ্গার কারণে এই দুই এলাকার মানুষ এসেছেন বলে জানা যায়। কোম্পানীগঞ্জ ও সন্দ্বীপের এই দুই অঞ্চলে এমনকি বিংশ শতকের ষাটের দশক পর্যন্তও ঘনিষ্ঠ যোগাযোগ ছিল । সন্দ্বীপের মুছাপুরে জন্ম নেয়া কমরেড মুজফ্ফর আহমদ বামনী মাদ্রাসায় কিছুদিন পড়ালেখা করেছেন । বামনী তথা রামপুর এবং মুছাপুরে এখনো সন্দ্বীপের স্থানীয় অধিবাসী এবং জনৈক বামনীর (ব্রাহ্মণ নারীর) বংশধর হওয়ার দাবিদার গোষ্ঠীর শ্রেণীগত দ্বন্দ্ব্ব বিষয়ক কিংবদন্তি শোনা যায় । এই উত্তরাধিকারের প্রভাবে এখনো ওই এলাকায় সোন্দোবি বা সন্দ্বীপীদের সাংস্কৃতিকভাবে আলাদা ভাবা হয় । অবশিষ্ট ইউনিয়নগুলো ভাঙ্গাগড়ার নানা ধাপে চরাঞ্চল থেকে ধীরে ধীরে মূল ভূমিতে পরিণত হয় । তাই রামপুর, মুছাপুর ও সিরাজপুরের মত একশত বছরের বেশি পুরনো ইতিহাস পাওয়া এই ইউনিয়নগুলোর ক্ষেত্রে দুস্কর । ১৯৭১ সালে কোম্পানীগঞ্জে হানাদার বাহিনী প্রবেশ করতে না পারলেও রাজাকার বাহিনীর সঙ্গে মুক্তিযোদ্ধাদের তুমুল লড়াই হয় । বামনীর মৌলভী মিন্নাত আলীর বেশ কয়েকজন নাতির নেতৃত্বে সারা উপজেলায় রাজাকার বাহিনী গঠিত হয় । এদের আরেক ভাই রাফিউদ্দিন ছিলেন আলবদর বাহিনীর কেন্দ্রীয় নেতা। এই বাহিনীর বিরুদ্ধে মুক্তিবাহিনীর কোম্পানীগঞ্জ কমান্ড যুদ্ধ করে । সাথে ছিল বি এল এফ । পার্শবর্তী চাপরাশীর হাটে ঘাঁটি করে মুক্তিযোদ্ধারা চরফকিরা ইউনিয়ন মুক্ত করতে গেলে শহীদ আব্দুর রব, রাজাকারদের অতর্কিত আক্রমণে শহীদ সালেহ আহমেদ সহ কয়েকজন, শেষের দিকে বামনী মুক্ত করতে গিয়ে শহীদ অহিদুর রহমান অদুদ এবং আরও অনেকে এই উপজেলার যুদ্ধে শহীদ হন।\n" +
                "জনসংখ্যার উপাত্ত\n" +
                "শিক্ষা\n" +
                "এখানকার শিক্ষা প্রতিষ্টানগুলোর মধ্যে রয়েছে ৫টি কলেজ, ৭টি উচ্চ বিদ্যালয়, ৯টি মাদ্রাসা ও অসংখ্য প্রথমিক বিদ্যালয় রয়েছে যাদের মধ্যে প্রধান শিক্ষা প্রতিষ্ঠানগুলো হলো: সরকারি মুজিব কলেজ, বসুরহাট, এ এইচ সি সরকারি উচ্চ বিদ্যালয়, মাকসুদাহ সরকারি বালিকা উচ্চ বিদ্যালয়, বামনী ডিগ্রি কলেজ, বামনী উচ্চ বিদ্যালয়, চৌধুরী হাট কলেজ, কবি জসিমউদ্দিন উচ্চ বিদ্যালয়, জেতুন নাহার কাদের মহিলা কলেজ প্রভৃতি। এছাড়া নাজিরহাট এ মালেক সরকারি প্রাথমিক বিদ্যালয় ও পেশকার হাট উচ্চ বিদ্যালয়, চরকাঁকড়া একাডেমী উচ্চ বিদ্যালয় নামে নামকরা বিদ্যাপিঠের অবস্থান রয়েছে\n" +
                "\n" +
                "অর্থনীতি\n" +
                "ব্যবসা\n" +
                "কোম্পানীগঞ্জ বর্তমানে ব্যবসার জন্য অনুকূল স্থান হিসেবে বিবেচ্য। এই অঞ্চলের ব্যবসার মূল কেন্দ্র হচ্ছে বসুরহাট শহর। এখানে প্রায় সব ধরনের প্রতিষ্ঠান গড়ে উঠেছে। কম্পিউটার বণিজ্য, ব্যাংকিং, বিমা, আবাসন খাত দ্রুত বর্ধনশীল। এই এলাকার মানুষগণ অর্থনৈতিকভাবে অনেক সচ্ছল। তাই এটি বিনিয়োগের জন্য আকর্ষনীয়।\n" +
                "ব্যাংকিং\n" +
                "এখানে ইসলামী ব্যাংক, ডাচ-বাংলা ব্যাংক সহ ২২টির মত ব্যাংক আছে। দেশের শীর্ষস্থানীয় অনেক বিমা প্রতিষ্ঠান আছে। বিনিয়োগকারিরা এখানে বিনয়োগের উৎসাহ পাচ্ছেন।\n" +
                "উল্লেখযোগ্য ব্যক্তিত্ব\n" +
                "•\tমৌলভী আমিন উল্লাহ্ খান বাহাদুর সাহেব - তৎকালীন অবিভক্ত বাংলার এমএলএ;\n" +
                "•\tমওদুদ আহমেদ - সাবেক উপরাষ্ট্রপতি ও প্রধানমন্ত্রী;\n" +
                "•\tওবায়দুল কাদের (রাজনীতিবিদ) - যোগাযোগ মন্ত্রী;\n" +
                "•\tআবু নাছের মোহাম্মদ আব্দুজ জাহের - ইসলামী ব্যাংকের কয়েকবারের চেয়ারম্যান\n" +
                "আবু নাচের চৌধুর, সাবেক এম পি\n" +
                "\n" +
                "তথ্যসূত্র\n" +
                "উইকিপিডিয়ায়\n" +
                "এটি একটি উন্মুক্ত বিশ্বকোষ,\n";
        return detailsTv;
    }



    public void ShowDialogBox(){
        final AlertDialog.Builder alert = new AlertDialog.Builder(getContext());
        View mView = getLayoutInflater().inflate(R.layout.bank_dialog_item, null);
        alert.setView(mView);

        final AlertDialog alertDialog = alert.create();
        alertDialog.setCancelable(false);

        mView.findViewById(R.id.sliBtn).setOnClickListener(v -> {
            Toast.makeText(getContext(),"SLI", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(getActivity(), SliPage.class);
            startActivity(intent);
            alertDialog.dismiss();
        });

        mView.findViewById(R.id.bankBtn).setOnClickListener(v -> {
            Toast.makeText(getContext(),"Bank", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(getActivity(), BankList.class);
            BankList.toolText = "Bank List";
            startActivity(intent);
            alertDialog.dismiss();
        });

        mView.findViewById(R.id.backGround).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // here I want to dismiss it after SetBackground() method
                alertDialog.dismiss();

            }
        });

//        motherLayout.setOnClickListener(v -> {
//            alertDialog.dismiss();
//        });



        alertDialog.show();
    }
}