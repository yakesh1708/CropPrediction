package com.prop.cropprediction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Toast;

public class Message extends Activity {
	ListView msglist;
	String recvname="";
	String mobile="";
String sendername="",username;
	Connection conn;
	EditText edmessage;
	
	ImageButton sendmsg;
	HashMap<String,String> usersList1 = null;
	ArrayList<HashMap<String,String>> usersList2 = new ArrayList<HashMap<String,String>>();
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.chatbot_main);
				
		
		
		edmessage=(EditText)findViewById(R.id.msgInput);
		msglist=(ListView)findViewById(R.id.msglist);
		sendmsg=(ImageButton)findViewById(R.id.msgButton);

		SharedPreferences preferences1=getSharedPreferences("username", Context.MODE_PRIVATE);
		username=preferences1.getString("username",null);
		
		new MessageDisp().execute(username);
		
		sendmsg.setOnClickListener(new OnClickListener(){
			
		@Override
		public void onClick(View v) {
			// TODO Auto-generated method stub
			String message=edmessage.getText().toString();
			 new sendMessage().execute(message,username);
		}
		});
		
		
	
	}


	public class MessageDisp extends AsyncTask<String, Void, Boolean> {

		ProgressDialog pDialog ;
		Exception error;
		
		
		ResultSet rs;
		
	    @Override
	    protected void onPreExecute() {
	        super.onPreExecute();
	        
	        pDialog = new ProgressDialog(Message.this);
	        pDialog.setTitle("Chatbot");
	        pDialog.setMessage("Retrieving...");
	        pDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
	        pDialog.setIndeterminate(false);
	        pDialog.setCancelable(false);
	        pDialog.show();
	    }

	    @Override
	    protected Boolean doInBackground(String... args) {
	    	
	    	String sender = new String(args[0]);
	//    	String sender = new String(args[1]);
	    	
	    	
			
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
			
			usersList2 = new ArrayList<HashMap<String,String>>();
			try {
				String COMANDOSQL="select * from message where sender='"+sender+"'";
				Statement statement = conn.createStatement();
				rs = statement.executeQuery(COMANDOSQL);
				if(rs.next())
				{
					do
					{
						usersList1  = new HashMap<String,String>();				
						usersList1.put("questions",rs.getString("questions"));	                        
			            usersList1.put("answers",rs.getString("answers"));
			            usersList1.put("sender","");		
			            Log.d("message",usersList1.toString());
			            usersList2.add(usersList1);
			            
					}while(rs.next());
					return true;
				}
				else
				{
					return false;
				}

				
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
						
						msglist.setAdapter(new MessageAdapter(Message.this, usersList2));
						msglist.setOnItemClickListener(new OnItemClickListener() {

							public void onItemClick(AdapterView<?> parent, View v,
									int position, long id) {
							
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
	    			//Toast.makeText(getBaseContext(),error.getMessage().toString() ,Toast.LENGTH_LONG).show();
	    		}
	    		else
	    		{
	    			Toast.makeText(getBaseContext(),"Welcome to Chatbot!!!" ,Toast.LENGTH_LONG).show();
	    		}
	    	}
	    	super.onPostExecute(result1);
	    }
	}
	
	
	public class sendMessage extends AsyncTask<String, Void, Boolean> {

		ProgressDialog pDialog ;
		Exception error;
		String Text="";
		ResultSet rs,rs1,rs2;
		
	    @Override
	    protected void onPreExecute() {
	        super.onPreExecute();
	        
	        pDialog = new ProgressDialog(Message.this);
	        pDialog.setTitle("Chatbot");
	        pDialog.setMessage("Retrieving...");
	        pDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
	        pDialog.setIndeterminate(false);
	        pDialog.setCancelable(false);
	        pDialog.show();
	    }

	    @Override
	    protected Boolean doInBackground(String... args) {
	    	
	    	String message = new String(args[0]);
	    	String sender = new String(args[1]);
	    	//String sendername = new String(args[2]);
	    	
	    	
		
			System.out.println("Msg"+message);
			Log.d("Msg",message);

			try {
				String[] query1 = message.split(" ");
				
				String COMANDOSQL="select * from chatbot";
				Statement statement = conn.createStatement();
				rs1 = statement.executeQuery(COMANDOSQL);
			while(rs1.next()){
				
				String q1 = rs1.getString(1);
				int count=0;
				for(int i=0; i<query1.length; i++)
				{
					
					if(q1.contains(query1[i]))
						
					{
						
						count++;
					}
				}
				
				double score = 0.0;
				if(count>0)
				{
					score = (double)((double)count/((double)query1.length));
					
					}
				
				String query = "update chatbot set score=? where questions = ? " ;
			      PreparedStatement preparedStmt = conn.prepareStatement(query);
			      preparedStmt.setString(1, ""+score);
			      preparedStmt.setString(2, q1);
			      preparedStmt.execute();
			     
				
			}
				
				String COMANDOSQL1="select * from chatbot order by score DESC";
				Statement statement1 = conn.createStatement();
				rs = statement1.executeQuery(COMANDOSQL1);
			if(rs.next()){
				
				String answer = rs.getString(2);
				System.out.println("answer"+answer);
				
				Statement statement2 = conn.createStatement();
				int success=statement2.executeUpdate("insert into message values('"+message+"','"+answer+"','"+sender+"')");
				Log.d("Msg Updated", Integer.toString(success));
				if(success == 1){
				
//						edmessage.clearFocus();
//				edmessage.setText("");
				
				}
				else{
					Text="Can't say" ;
					return false;
				}
				return true;
			}
			return false;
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
                
	    		new MessageDisp().execute(username);
					
//					
						Toast.makeText( getApplicationContext(),Text,Toast.LENGTH_LONG).show();
						edmessage.clearFocus();
						edmessage.setText("");
									
            
	    	}else
	    	{
	    		if(error!=null)
	    		{
	    		//	Toast.makeText(getBaseContext(),error.getMessage().toString() ,Toast.LENGTH_LONG).show();
	    		}
	    		else
	    		{
	    			Toast.makeText( getApplicationContext(),Text,Toast.LENGTH_SHORT).show();
	    		}
	    	}
	    	super.onPostExecute(result1);
	    }
	}
	
}
