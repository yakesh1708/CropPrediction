package com.prop.cropprediction;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

import com.prop.cropprediction.UserAddLand.QuerySQL;

public class UserViewSuggestion extends Activity {
	ListView listView;
	Connection conn;
	Double lat,lon;
	String username;
	EditText edtName, edtMobileNo, edtEmail, edtusername,	edtPassword,  edtName1,	edtPassword1;
	String lati,longi,loginname,areaname1;
	Button btnSubmit,btnSubmit1;
	String sendername, name, irrigation, landsize, soiltype,prof, phvalue,region;
	String collegecode;
	HashMap<String,String> usersList1 = null;
	ArrayList<HashMap<String,String>> usersList2 = new ArrayList<HashMap<String,String>>();
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.userview_suggest);
		 //listView = (ListView) findViewById(R.id.listView1);

		 SharedPreferences preferences1=getSharedPreferences("username", Context.MODE_PRIVATE);
			username=preferences1.getString("username",null);
			
			
			edtName = (EditText) findViewById(R.id.register_name);
			edtName1 = (EditText) findViewById(R.id.register_ph);
			edtusername = (EditText) findViewById(R.id.register_username);
			
			edtPassword1 = (EditText) findViewById(R.id.register_region);
			
			
			
			btnSubmit = (Button) findViewById(R.id.register_btn_reg);
			
			btnSubmit.setOnClickListener(new OnClickListener() {

				public void onClick(View v) {
					soiltype = edtName.getText().toString();
					phvalue = edtName1.getText().toString();
					landsize = edtusername.getText().toString();
					
					region = edtPassword1.getText().toString();
					
					
					
					
					try {
						
						
						Intent intent = new Intent(
								UserViewSuggestion.this,
								UserViewSuggestion1.class);
						
						intent.putExtra("s1",soiltype);
						intent.putExtra("s2", phvalue);
						
						intent.putExtra("s3",landsize);
						intent.putExtra("s4", region);
						
											
						startActivity(intent);
						
			
						} catch (Exception e) {
			        Log.e("ERRO",e.getMessage());
					}

					
				}
			});
			
			btnSubmit1 = (Button) findViewById(R.id.register_btn_cancel);
			btnSubmit1.setOnClickListener(new OnClickListener() {

				public void onClick(View v) {
					Intent i = new Intent(getApplicationContext(),UserLoginActivity.class);
					startActivity(i);
					
					
				}
			});

		}
		
		public boolean verify()
		{
//			EditText name, userName, password, cpassword, email, phoneNumber;
			Boolean ret=true;
			if(edtName.getText().toString().length()<1){edtName.setError("Field Required");ret=false;}
			if(edtusername.getText().toString().length()<1){edtusername.setError("Field Required");ret=false;}
			
			if(edtName1.getText().toString().length()<1){edtName1.setError("Field Required");ret=false;}
			if(edtPassword1.getText().toString().length()<1){edtPassword1.setError("Field Required");ret=false;}
			
			
			
			return ret;
		}
		

	


}
