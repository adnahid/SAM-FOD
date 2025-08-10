package com.malipathar.samfou.ItemLayout;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.malipathar.samfou.R;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.HashMap;

import de.hdodenhof.circleimageview.CircleImageView;

public class AmbulanceActivity extends AppCompatActivity {

    RecyclerView ambulanceRecyclerView;
    Toolbar toolbar;
    ArrayList<HashMap<String,String>> arrayList = new ArrayList<>();
    HashMap<String,String> hashMap = new HashMap<>();
    String body="Assalamu alaikum ";
    public static String toolText = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ambulance);
        toolbar = findViewById(R.id.toolbar);
        ambulanceRecyclerView  = findViewById(R.id.ambulanceRecyclerView);



        toolbar.setTitle(toolText);

        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });


        DetailsTable();
        AmbulanceAdapter ambulanceAdapter = new AmbulanceAdapter();
        ambulanceRecyclerView.setAdapter(ambulanceAdapter);
        ambulanceRecyclerView.setLayoutManager(new LinearLayoutManager(AmbulanceActivity.this));

    }

    private class AmbulanceAdapter extends RecyclerView.Adapter{

        int Native = 0;
        int Read = 1;


        private class readHolder extends RecyclerView.ViewHolder{
            TextView ambName,ambNickName,ambTitle1,ambTitle2,ambTitle3,ambPlaceAddress;
            CircleImageView abmImage;
            CardView ambCardView,ambPh,ambMsg;

            public readHolder(@NonNull View itemView) {
                super(itemView);
                ambName = itemView.findViewById(R.id.ambName);
                ambNickName = itemView.findViewById(R.id.ambNickName);
                ambPh = itemView.findViewById(R.id.ambPh);
                ambMsg = itemView.findViewById(R.id.ambMsg);
                ambTitle1 = itemView.findViewById(R.id.ambTitle1);
                ambTitle2 = itemView.findViewById(R.id.ambTitle2);
                ambTitle3 = itemView.findViewById(R.id.ambTitle3);
                ambPlaceAddress = itemView.findViewById(R.id.ambPlaceAddress);
                abmImage = itemView.findViewById(R.id.abmImage);
                ambCardView = itemView.findViewById(R.id.ambCardView);



            }
        }



        @NonNull
        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater layoutInflater = getLayoutInflater();


            View view = layoutInflater.inflate(R.layout.ambu_item, parent, false);
            return new readHolder(view);

        }


        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

            //if (getItemViewType(position)==Read){
            readHolder readHolder = (readHolder) holder;
            hashMap = arrayList.get(position);
            //hashMap = finalArrayList.get(position);
            String name  = hashMap.get("name");
            String nicName = hashMap.get("nicName");
            String image  = hashMap.get("image");
            String phone = hashMap.get("phone");
            String title1  = hashMap.get("title1");
            String title2 = hashMap.get("title2");
            String title3  = hashMap.get("title3");
            String address = hashMap.get("address");



            readHolder.ambCardView.startAnimation(AnimationUtils.loadAnimation(readHolder.ambCardView.getContext(),R.anim.recycler_anim02));

            readHolder.ambName.setText(name);
            readHolder.ambNickName.setText(nicName);
            readHolder.ambTitle1.setText(title1);
            readHolder.ambTitle2.setText(title2);
            readHolder.ambTitle3.setText(title3);
            readHolder.ambPlaceAddress.setText(address);

            Picasso.get().load(image).placeholder(R.drawable.person).into(readHolder.abmImage);


            readHolder.ambPh.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(Intent.ACTION_DIAL);
                    intent.setData(Uri.parse("tel:"+phone));
                    startActivity(intent);

                }
            });


            readHolder.ambMsg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Uri uri = Uri.parse("smsto:" +phone);
                    Intent smsSIntent = new Intent(Intent.ACTION_SENDTO, uri);
                    smsSIntent.putExtra("sms_body", body);
                    try{
                        startActivity(smsSIntent);
                    } catch (Exception ex) {
                        Toast.makeText(AmbulanceActivity.this, "Your sms has failed...",
                                Toast.LENGTH_LONG).show();
                        ex.printStackTrace();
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
        hashMap.put("name","সালাউদ্দিন সিয়াম");
        hashMap.put("nicName"," প্রোপ্রাইটর");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        hashMap.put("phone"," 01810-306787,01616-481492");
        hashMap.put("title1","উপকূল এ্যাম্বুলেন্স সার্ভিস");
        hashMap.put("title2","স্বল্প সময়ে দেশের যেকোন প্রান্তে রোগী ও লাশ বহন করা হয়।");
        hashMap.put("title3","২৪ ঘন্টা অক্সিজেনের ব্যবস্থা রয়েছে।");
        hashMap.put("address","যোগাযোগ: লোহারপুল, কোম্পানীগঞ্জ, নোয়াখালী।");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("name","সালাউদ্দিন সিয়াম");
        hashMap.put("nicName"," প্রোপ্রাইটর");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        hashMap.put("phone"," 01810-306787,01616-481492");
        hashMap.put("title1","উপকূল এ্যাম্বুলেন্স সার্ভিস");
        hashMap.put("title2","স্বল্প সময়ে দেশের যেকোন প্রান্তে রোগী ও লাশ বহন করা হয়।");
        hashMap.put("title3","২৪ ঘন্টা অক্সিজেনের ব্যবস্থা রয়েছে।");
        hashMap.put("address","যোগাযোগ: লোহারপুল, কোম্পানীগঞ্জ, নোয়াখালী।");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("name","সালাউদ্দিন সিয়াম");
        hashMap.put("nicName"," প্রোপ্রাইটর");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        hashMap.put("phone"," 01810-306787,01616-481492");
        hashMap.put("title1","উপকূল এ্যাম্বুলেন্স সার্ভিস");
        hashMap.put("title2","স্বল্প সময়ে দেশের যেকোন প্রান্তে রোগী ও লাশ বহন করা হয়।");
        hashMap.put("title3","২৪ ঘন্টা অক্সিজেনের ব্যবস্থা রয়েছে।");
        hashMap.put("address","যোগাযোগ: লোহারপুল, কোম্পানীগঞ্জ, নোয়াখালী।");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("name","সালাউদ্দিন সিয়াম");
        hashMap.put("nicName"," প্রোপ্রাইটর");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        hashMap.put("phone"," 01810-306787,01616-481492");
        hashMap.put("title1","উপকূল এ্যাম্বুলেন্স সার্ভিস");
        hashMap.put("title2","স্বল্প সময়ে দেশের যেকোন প্রান্তে রোগী ও লাশ বহন করা হয়।");
        hashMap.put("title3","২৪ ঘন্টা অক্সিজেনের ব্যবস্থা রয়েছে।");
        hashMap.put("address","যোগাযোগ: লোহারপুল, কোম্পানীগঞ্জ, নোয়াখালী।");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("name","সালাউদ্দিন সিয়াম");
        hashMap.put("nicName"," প্রোপ্রাইটর");
        hashMap.put("image","https://cdn-icons-png.flaticon.com/128/16146/16146868.png");
        hashMap.put("phone"," 01810-306787,01616-481492");
        hashMap.put("title1","উপকূল এ্যাম্বুলেন্স সার্ভিস");
        hashMap.put("title2","স্বল্প সময়ে দেশের যেকোন প্রান্তে রোগী ও লাশ বহন করা হয়।");
        hashMap.put("title3","২৪ ঘন্টা অক্সিজেনের ব্যবস্থা রয়েছে।");
        hashMap.put("address","যোগাযোগ: লোহারপুল, কোম্পানীগঞ্জ, নোয়াখালী।");
        arrayList.add(hashMap);




    }
}