package com.example.webservicesample;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapPrimitive;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.StrictMode;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.widget.TextView;

import com.example.webservicesample.R.id;

@SuppressLint("NewApi")
public class MainActivity extends Activity {
	
	private String TAG = "EFL";
    private final String NAMESPACE = "http://tempuri.org/";
    private final String URL = "http://www.w3schools.com/webservices/tempconvert.asmx";
    private final String SOAPACTION = "http://tempuri.org/FahrenheitToCelsius";
    private final String METHOD = "FahrenheitToCelsius";
    
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		
		setContentView(R.layout.activity_main);
		
		/* Saltarse la protección sobre accesos de red en el hilo principal. 
		 * Se debe establecer un cambio en las políticas de restricciones de Android para nuestra clase 
		 * Esto únicamente ocurre desde Honeycomb en adelante
		 */
		
		if (android.os.Build.VERSION.SDK_INT > 9) {
			StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
			StrictMode.setThreadPolicy(policy);
		}
		//StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitNetwork().build();
	    //StrictMode.setThreadPolicy(policy);
        
		AsyncCallWS task = new AsyncCallWS();
        task.execute(); 
	}
	
	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.main, menu);
		return true;
	}
	
    public void convertFahrenheitToCelsius(View v){
        TextView response_tv = (TextView)findViewById(id.response);
        final TextView input_tv = (TextView)findViewById(id.inputTemp);
        String fahrenheit_value = input_tv.getText().toString();
 
        if(fahrenheit_value == null || fahrenheit_value.length() == 0){
        	response_tv.setText("Error!");
            return;
        }
        
        input_tv.setText(null);
        response_tv.setText(null);
        
        SoapObject request = new SoapObject(NAMESPACE, METHOD);
        
        PropertyInfo FahrenheitProp = new PropertyInfo();
        FahrenheitProp.setName("Fahrenheit");
        FahrenheitProp.setValue(fahrenheit_value);
        FahrenheitProp.setType(String.class);
        request.addProperty(FahrenheitProp);
        
        SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        envelope.dotNet = true;
        envelope.setOutputSoapObject(request);
        HttpTransportSE androidHttpTransport = new HttpTransportSE(URL);
        try{
            androidHttpTransport.call(SOAPACTION, envelope);
            SoapPrimitive response = (SoapPrimitive)envelope.getResponse();
            response_tv.setText(fahrenheit_value + " F = " + response.toString() + " C"); 
        }catch(Exception e){
            e.printStackTrace();
        }
    }	
    
    public void clearFields(View v){
        TextView response_tv = (TextView)findViewById(id.response);
        final TextView input_tv = (TextView)findViewById(id.inputTemp);
    	
        input_tv.setText(null);
        response_tv.setText(null);
    }
    
    private class AsyncCallWS extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... params) {
            Log.i(TAG, "doInBackground");
            //calculate();
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            Log.i(TAG, "onPostExecute");
        }

        @Override
        protected void onPreExecute() {
            Log.i(TAG, "onPreExecute");
        }

        @Override
        protected void onProgressUpdate(Void... values) {
            Log.i(TAG, "onProgressUpdate");
        }
    }   
    
}

