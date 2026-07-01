package com.example.backtothework;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {
        ListView listView;
        MyAdapter myAdapter = new MyAdapter();
        HashMap<String, String > hashMap_one;
        ArrayList<HashMap<String , String >> arrayList = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });//

        listView = findViewById(R.id.listView);
        parsing_data();

        listView.setAdapter(myAdapter);


    } //last_bracket_start
    public class MyAdapter extends BaseAdapter{ //myAapter_start
        LayoutInflater layoutInflater;
        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return 0;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            layoutInflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View myView = layoutInflater.inflate(R.layout.layout,parent,false);
            LinearLayout linearlayout_layout = myView.findViewById(R.id.linearlayout_layout);
            ImageView image_layout = myView.findViewById(R.id.image_layout);
            TextView title_layout = myView.findViewById(R.id.title_layout);
            TextView description_layout = myView.findViewById(R.id.description_layout);

            HashMap<String, String> hashMap_two = arrayList.get(position);
            String title_connection = hashMap_two.get("TITLE_DATA");
            title_layout.setText(title_connection);
            String description_connection = hashMap_two.get("DESCRIPTION_DATA");
            description_layout.setText(description_connection);
            String image_connection = hashMap_two.get("IMAGE_DATA");
            Glide.with(MainActivity.this).load(image_connection).into(image_layout);

            linearlayout_layout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent myInt = new Intent(MainActivity.this, MainActivity2.class);
                    myInt.putExtra("IMAGE_URL", image_connection);
                    myInt.putExtra("TITLE", title_connection);
                    myInt.putExtra("DESCRIPTION", description_connection);  // Intent এ দাও

                    startActivity(myInt);
                }
            });
            return myView;
        }
    } //myAdapter_finished
    public void parsing_data(){
        RequestQueue queue = Volley.newRequestQueue(this);
        StringRequest stringRequest = new StringRequest(Request.Method.GET, "http://192.168.0.107/parseData.php",
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            // 💡 ১. পুরো রেসপন্সটি একটি JSONArray (যেহেতু শুরু হয়েছে '[' দিয়ে)
                            JSONArray jsonArray = new JSONArray(response);

                            // 💡 ২. লুপ চালিয়ে প্রতিটা অবজেক্ট বের করা
                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject jsonObject = jsonArray.getJSONObject(i);

                                // 💡 ৩. পিএইচপি ফাইলের কি (Key) অনুযায়ী ডাটা রিসিভ করা
                                String img = jsonObject.getString("IMG");
                                String ttl = jsonObject.getString("TTL");
                                String des = jsonObject.getString("DES");

                                // 💡 ৪. ডাটা ম্যাপে পুশ করে arrayList এ অ্যাড করা
                                hashMap_one = new HashMap<>();
                                hashMap_one.put("IMAGE_DATA", img);
                                hashMap_one.put("TITLE_DATA", ttl);
                                hashMap_one.put("DESCRIPTION_DATA", des);
                                arrayList.add(hashMap_one);
                            }

                            // 💡 ৫. ডাটা সফলভাবে যোগ হওয়ার পর অ্যাডাপ্টার রিফ্রেশ করা
                            myAdapter.notifyDataSetChanged();

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
            }
        });
        queue.add(stringRequest);
    }
} //last_bracket_finished