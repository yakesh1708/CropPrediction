package com.prop.cropprediction;


import android.os.Bundle;
import android.app.Activity;
import android.content.Intent;
import android.view.Menu;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;

public class AdminActivity extends Activity {

	Button adminbtn1,userbtn1,logoutbtn;
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.admin_main);
		
		adminbtn1=(Button)findViewById(R.id.admbtn);
	
		logoutbtn=(Button)findViewById(R.id.logoutbtn);
		
		
		adminbtn1.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
				
				startActivity(new Intent(AdminActivity.this,AdminViewLand.class));
					
				
				
			}
			
		});
		
		
		logoutbtn.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
				startActivity(new Intent(AdminActivity.this,MainActivity.class));		
				
			}
			
		});
	}


	
}
