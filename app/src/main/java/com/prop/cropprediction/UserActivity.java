package com.prop.cropprediction;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


import android.os.AsyncTask;
import android.os.Bundle;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.Toast;

public class UserActivity extends Activity {

	Button adminbtn1,userbtn1,logoutbtn,orderbtn,viewbtn,predictbtn;
	String username;
	Connection conn;
	int totprice;
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.user_main);
		
		adminbtn1=(Button)findViewById(R.id.addbtn);
		userbtn1=(Button)findViewById(R.id.chatbtn);
		orderbtn=(Button)findViewById(R.id.weatherbtn);
		viewbtn=(Button)findViewById(R.id.viewbtn);
		predictbtn=(Button)findViewById(R.id.predictbtn);
		logoutbtn=(Button)findViewById(R.id.logoutbtn);
		
		
		adminbtn1.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
				
				startActivity(new Intent(UserActivity.this,UserAddLand.class));
					
				
				
			}
			
		});
		userbtn1.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
				startActivity(new Intent(UserActivity.this,Message.class));		
				
			}
			
		});
		
		orderbtn.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
				startActivity(new Intent(UserActivity.this,WeatherReport.class));		
				
			}
			
		});
		
		viewbtn.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
				startActivity(new Intent(UserActivity.this,UserViewSuggestion.class));		
				
			}
			
		});
		
		predictbtn.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
				startActivity(new Intent(UserActivity.this,UserViewPrediction.class));		
				
			}
			
		});
				
		logoutbtn.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
				startActivity(new Intent(UserActivity.this,MainActivity.class));		
				
			}
			
		});
	}

	

}