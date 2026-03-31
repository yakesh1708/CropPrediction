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

public class UserViewSuggestion1 extends Activity {
	ListView listView;
	Connection conn;
	Double lat,lon;
	String username;
	EditText edtName, edtMobileNo, edtEmail, edtusername,	edtPassword,  edtName1,	edtPassword1;
	String lati,longi,loginname,areaname1;
	Button btnSubmit,btnSubmit1;
	String sendername, name, irrigation, landsize, soiltype,prof, phvalue,region;
	String collegecode,s1,s2,s3,s4,s5,s6;
	HashMap<String,String> usersList1 = null;
	ArrayList<HashMap<String,String>> usersList2 = new ArrayList<HashMap<String,String>>();
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.userview_suggestlist);
		 listView = (ListView) findViewById(R.id.listView1);

		 SharedPreferences preferences1=getSharedPreferences("username", Context.MODE_PRIVATE);
			username=preferences1.getString("username",null);
			
			
			Intent intent=getIntent();
			s1=intent.getStringExtra("s1");
			
			s2=intent.getStringExtra("s2");
			
			s3=intent.getStringExtra("s3");

			s4=intent.getStringExtra("s4");
			
						

			try{



				new QuerySQL().execute();
			}
			catch (Exception e){
				System.out.println("NumberFormatException: " + e.getMessage());
			}

		}
		
					

	public class QuerySQL extends AsyncTask<Object, Void, Boolean> {

		ProgressDialog pDialog ;
		Exception error;


		ResultSet rs;
		@Override
		protected void onPreExecute() {
			super.onPreExecute();

			pDialog = new ProgressDialog(UserViewSuggestion1.this);
			pDialog.setTitle("Suggestions");
			pDialog.setMessage("Getting Details...");
			pDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
			pDialog.setIndeterminate(false);
			pDialog.setCancelable(false);
			pDialog.show();
		}

		@Override
		protected Boolean doInBackground(Object... args) {



			try {


				Class.forName("com.mysql.jdbc.Driver");
				conn = DriverManager.getConnection("jdbc:mysql://mysql-75344-0.cloudclusters.net:18880/cropprediction","admin","cU5zYktH");
			} catch (SQLException se) {
				Log.e("ERRO1",se.getMessage());
			} catch (ClassNotFoundException e) {
				Log.e("ERRO22",e.getMessage());
			} catch (Exception e) {
				Log.e("ERRO3",e.getMessage());
			}


			try {
				
				String COMANDOSQL="select * from landdetails where soiltype='"+s1+"' && phvalue='"+s2+"' && landsize='"+s3+"' && region='"+s4+"'";
				Statement statement = conn.createStatement();
				rs = statement.executeQuery(COMANDOSQL);
				while(rs.next()){
					usersList1 = new HashMap<String, String>();
					//	usersList1.put("uname",rs.getString("name"));
					
					usersList1.put("soiltype",rs.getString(1));
					usersList1.put("phvalue",rs.getString(2));
					usersList1.put("landsize",rs.getString(3));
					usersList1.put("region",rs.getString(4));
					usersList1.put("cropname",rs.getString(5));
					
					//usersList1.put("totalseats",rs.getString(7));
					//usersList1.put("alloted",rs.getString(8));
					Log.d("Friend List Map :",usersList1.toString());

				
					usersList2.add(usersList1);

					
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

				

//					System.out.println("ELSE(JSON) LOOP EXE");
				try {// try3 open

					listView.setAdapter(new UserViewAdapter(UserViewSuggestion1.this, usersList2));
					listView.setOnItemClickListener(new OnItemClickListener() {

						public void onItemClick(AdapterView<?> parent, View v,
												int position, long id) {

							Intent intent = new Intent(
									UserViewSuggestion1.this,
									UserViewSuggestion2.class);
							
							intent.putExtra("soiltype", usersList2.get(position)
									.get("soiltype"));
							intent.putExtra("phvalue", usersList2.get(position)
									.get("phvalue"));
							
							intent.putExtra("landsize", usersList2.get(position)
									.get("landsize"));
							intent.putExtra("region", usersList2.get(position)
									.get("region"));
							
							intent.putExtra("cropname", usersList2.get(position)
									.get("cropname"));
							
							startActivity(intent);
							
							/*String totseats = usersList2.get(position)
									.get("totalseats");
							int totseats1 = Integer.parseInt(totseats);
							
							if(totseats1>0)
							{
							Intent intent = new Intent(
									ViewCollege.this,
									CollegeReport.class);
							intent.putExtra("collegecode", usersList2.get(position)
									.get("collegecode"));
							intent.putExtra("totalseats", usersList2.get(position)
									.get("totalseats"));
							
							
							startActivity(intent);
							}
							else
							{
								Toast.makeText(getBaseContext(), "College Almost full!!!",
										Toast.LENGTH_LONG).show();
							}
							*/
						}
					});

				} catch (Exception e1) {
					Toast.makeText(getBaseContext(), e1.toString(),
							Toast.LENGTH_LONG).show();

				}


			}else
			{
				if(error!=null)
				{
					Toast.makeText(getBaseContext(),error.getMessage().toString() ,Toast.LENGTH_LONG).show();
				}
			}
			super.onPostExecute(result1);
		}
	}


}
