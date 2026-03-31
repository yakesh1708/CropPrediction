package com.prop.cropprediction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import android.os.AsyncTask;
import android.os.Bundle;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class UserViewPrediction extends MainActivity {

	EditText edtName, edtName2, edtMobileNo, edtEmail, edtusername,	edtPassword,  edtName1,	edtPassword1, edtprof,edtclinic,edtaddr,edtcaste,edtlat,edtlong;
Button btnSubmit,btnSubmit1;
Connection conn;
TextView textcrop;

private String name, temp, cropname, soiltype,rainfall, ph,region,s1,s2,s3,s4,age;


	 
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.user_predictcrop);
		
				
		
		edtName = (EditText) findViewById(R.id.register_name);
		edtName1 = (EditText) findViewById(R.id.register_name1);
		edtName2 = (EditText) findViewById(R.id.register_name2);
		
		textcrop = (TextView) findViewById(R.id.cropname);
		
		
		btnSubmit = (Button) findViewById(R.id.register_btn_reg);
		
		btnSubmit.setOnClickListener(new OnClickListener() {

			public void onClick(View v) {
				rainfall = edtName.getText().toString();
				ph = edtName1.getText().toString();
				temp = edtName2.getText().toString();
				
				
				try {
					if(verify())
					{
						new QuerySQL().execute();
					}
					
		
					} catch (Exception e) {
		        Log.e("ERRO",e.getMessage());
				}

				
			}
		});
		
		btnSubmit1 = (Button) findViewById(R.id.register_btn_cancel);
		btnSubmit1.setOnClickListener(new OnClickListener() {

			public void onClick(View v) {
				Intent i = new Intent(getApplicationContext(),UserActivity.class);
				startActivity(i);
				
				
			}
		});

	}
	
	public boolean verify()
	{
//		EditText name, userName, password, cpassword, email, phoneNumber;
		Boolean ret=true;
		if(edtName.getText().toString().length()<1){edtName.setError("Field Required");ret=false;}
		if(edtName1.getText().toString().length()<1){edtName1.setError("Field Required");ret=false;}
		if(edtName2.getText().toString().length()<1){edtName2.setError("Field Required");ret=false;}
		
		return ret;
	}
	
	
	public class QuerySQL extends AsyncTask<String, Void, Boolean> {

		ProgressDialog pDialog ;
		Exception error;
		ResultSet rs;
	    @Override
	    protected void onPreExecute() {
	        super.onPreExecute();
	        
	        pDialog = new ProgressDialog(UserViewPrediction.this);
	        pDialog.setTitle("Crop Prediction");
	        pDialog.setMessage("Prediction details...");
	        pDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
	        pDialog.setIndeterminate(false);
	        pDialog.setCancelable(false);
	        pDialog.show();
	    }

	    @Override
	    protected Boolean doInBackground(String... args) {
	    	
	    	
	    	
	    	
			try {
				
				
				Class.forName("com.mysql.jdbc.Driver");
				conn = DriverManager.getConnection("jdbc:mysql://mysql-75344-0.cloudclusters.net:18880/cropprediction","admin","cU5zYktH");		
				} catch (SQLException se) {
				Log.e("ERRO1",se.getMessage());
			} catch (ClassNotFoundException e) {
				Log.e("ERRO2",e.getMessage());
			} catch (Exception e) {
			    Log.e("ERRO3",e.getMessage());
			}
			

			try {
				String COMANDOSQL1="select * from croppredict";
				Statement statement1 = conn.createStatement();
				ResultSet rs1 = statement1.executeQuery(COMANDOSQL1);
				while(rs1.next()){
					String r1=rs1.getString(1);
					String t1=rs1.getString(2);
					String p1=rs1.getString(3);
					double rainfall1=Double.parseDouble(r1);
					double temperature1=Double.parseDouble(t1);
					double ph1=Double.parseDouble(p1);
					double diff1=0.0;
					double diff2=0.0;
					double diff3=0.0;
					if(Double.parseDouble(rainfall)>=rainfall1)
					{
						diff1=(double)(Double.parseDouble(rainfall)-(double)rainfall1);
					}
					else
					{
						diff1=(double)((double)rainfall1-Double.parseDouble(rainfall));
					}
					if(Double.parseDouble(temp)>=temperature1)
					{
						diff2=(double)(Double.parseDouble(temp)-(double)temperature1);
					}
					else
					{
						diff2=(double)((double)temperature1-Double.parseDouble(temp));
					}
					if(Double.parseDouble(ph)>=ph1)
					{
						diff3=(double)(Double.parseDouble(ph)-(double)ph1);
					}
					else
					{
						diff3=(double)((double)ph1-Double.parseDouble(ph));
					}
					diff1=(double)((double)diff1/(double)3000);
					diff2=(double)((double)diff2/(double)40);
					diff3=(double)((double)diff3/(double)10);

					double diff=(double)((double)diff1+(double)diff2+(double)diff3);
					diff = (double)((double)diff/(double)3);


					String query = "update croppredict set score = ? where rainfall = ? && temperature = ? && ph = ?";
					PreparedStatement preparedStmt = conn.prepareStatement(query);
					preparedStmt.setString(1, ""+diff);
					preparedStmt.setString(2, r1);
					preparedStmt.setString(3, t1);
					preparedStmt.setString(4, p1);
					// execute the java preparedstatement
					preparedStmt.executeUpdate();
				}



				String COMANDOSQL="select * from croppredict ORDER BY score DESC";
				Statement statement = conn.createStatement();
				rs = statement.executeQuery(COMANDOSQL);
			if(rs.next()){
				
				 cropname = rs.getString(4);
				
				
			}
			return true;
				// Toast.makeText(getBaseContext(),
				// "Successfully Inserted.", Toast.LENGTH_LONG).show();
			} catch (Exception e) {
				error = e;
				return false;
//				Toast.makeText(getBaseContext(),"Successfully Registered...", Toast.LENGTH_LONG).show();
			}


	    }

	    @SuppressLint("NewApi")
		@Override
	    protected void onPostExecute(Boolean result1) {
	    	pDialog.dismiss ( ) ;
	    	if(result1)
	    	{
                
	    		textcrop.setText(cropname);
            
	    	}else
	    	{
	    		if(error!=null)
	    		{
	    			Toast.makeText(getApplicationContext(),error.toString() ,Toast.LENGTH_LONG).show();
	    			Log.d("Error not null...", error.toString());
	    		}
	    		else
	    		{
	    			Toast.makeText(getBaseContext(),"Not Predicted!!!" ,Toast.LENGTH_LONG).show();
	    		}
	    	}
	    	super.onPostExecute(result1);
	    }
	}


}
