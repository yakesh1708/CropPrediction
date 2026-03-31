package com.prop.cropprediction;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;

public class AdminViewLand1 extends Activity {

	String recvname="",recvname1="",recvname2="";
	String mobile="";
String sendername="";
	Connection conn;
	EditText edmessage;
	String complaint,area,landmark,description,date1,status,diet1,diet2,diag,dept,mobile1, mobile2, mobile3;
	Button sendmsg;
	ImageButton template;
	TextView t1,t2,t3,t4,t5,t6,t7,t8,t9;
	String s1,s2,s3,s4,s5,s6,s7,s8,username,facility;
	Button b1,b2,b3 ;
	HashMap<String,String> usersList1 = null;
	ArrayList<HashMap<String,String>> usersList2 = new ArrayList<HashMap<String,String>>();
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.adminview_landreport);
		
		
		SharedPreferences preferences1=getSharedPreferences("username", Context.MODE_PRIVATE);
		username=preferences1.getString("username",null);


		
		Intent intent=getIntent();
		s1=intent.getStringExtra("soiltype");
		
		s2=intent.getStringExtra("phvalue");
		
		s3=intent.getStringExtra("landsize");

		s4=intent.getStringExtra("region");
		
		
		
		
		t1 = (TextView) findViewById(R.id.textView_collegename);
		t1.setText(s1);
		
		t2 = (TextView) findViewById(R.id.textView_addr);
		t2.setText(s2);

		t3 = (TextView) findViewById(R.id.textView_city);
		t3.setText(s3);

		
		t4 = (TextView) findViewById(R.id.textView_city1);
		t4.setText(s4);


	
		b2 = (Button)findViewById(R.id.recommendbtn);
		b2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				try {

					Intent intent = new Intent(AdminViewLand1.this,AdminAddCrop.class);
					intent.putExtra("soiltype",s1);
					intent.putExtra("phvalue" ,s2);
					intent.putExtra("landsize",s3);
					intent.putExtra("region", s4);
					
					startActivity(intent);

				}
				catch(Exception e){
						Toast.makeText(getBaseContext(),e.toString(),Toast.LENGTH_LONG).show();
				}
			}
		});
		
	
		b3 = (Button)findViewById(R.id.backbtn);
		b3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				try {

					//String solved = "solved";
					//new StatusUpdate().execute(solved);
					startActivity(new Intent(AdminViewLand1.this,AdminActivity.class));

				}
				catch(Exception e){
					//	Toast.makeText(applicationContext.getApplicationContext(),e.toString(),Toast.LENGTH_LONG).show();
				}
			}
		});


	}

	

	
}
