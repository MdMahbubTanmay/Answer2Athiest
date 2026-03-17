package iran.irgc.antiislami.question.answer;

import androidx.appcompat.app.AppCompatActivity;
import androidx.annotation.*;
import android.app.*;
import android.os.*;
import android.view.*;
import android.view.View.*;
import android.widget.*;
import android.content.*;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.webkit.*;
import android.animation.*;
import android.view.animation.*;
import java.io.*;
import java.util.*;
import java.util.regex.*;
import java.text.*;
import org.json.*;
import android.widget.LinearLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import android.content.Intent;
import android.net.Uri;
import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import com.shashank.sony.fancytoastlib.*;
import com.sdsmdg.tastytoast.*;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.DialogFragment;

public class NamaztimeActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	
	private String mash = "";
	
	private LinearLayout linear17;
	private LinearLayout linear1;
	private ImageView imageview2;
	private TextView textview9;
	private ImageView imageview9;
	private TextView textview10;
	private LinearLayout linear21;
	private LinearLayout linear20;
	private LinearLayout linear22;
	private LinearLayout linear23;
	private LinearLayout linear24;
	private LinearLayout linear25;
	private TextView textview11;
	private ImageView imageview3;
	private TextView textview12;
	private TextView textview13;
	private ImageView imageview4;
	private TextView textview14;
	private TextView textview15;
	private ImageView imageview5;
	private TextView textview19;
	private TextView textview16;
	private ImageView imageview6;
	private TextView textview20;
	private TextView textview17;
	private ImageView imageview7;
	private TextView textview21;
	private TextView textview18;
	private ImageView imageview8;
	private TextView textview22;
	
	private TimerTask t;
	private Calendar clndr = Calendar.getInstance();
	private Intent i = new Intent();
	private SharedPreferences woktow;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.namaztime);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear17 = findViewById(R.id.linear17);
		linear1 = findViewById(R.id.linear1);
		imageview2 = findViewById(R.id.imageview2);
		textview9 = findViewById(R.id.textview9);
		imageview9 = findViewById(R.id.imageview9);
		textview10 = findViewById(R.id.textview10);
		linear21 = findViewById(R.id.linear21);
		linear20 = findViewById(R.id.linear20);
		linear22 = findViewById(R.id.linear22);
		linear23 = findViewById(R.id.linear23);
		linear24 = findViewById(R.id.linear24);
		linear25 = findViewById(R.id.linear25);
		textview11 = findViewById(R.id.textview11);
		imageview3 = findViewById(R.id.imageview3);
		textview12 = findViewById(R.id.textview12);
		textview13 = findViewById(R.id.textview13);
		imageview4 = findViewById(R.id.imageview4);
		textview14 = findViewById(R.id.textview14);
		textview15 = findViewById(R.id.textview15);
		imageview5 = findViewById(R.id.imageview5);
		textview19 = findViewById(R.id.textview19);
		textview16 = findViewById(R.id.textview16);
		imageview6 = findViewById(R.id.imageview6);
		textview20 = findViewById(R.id.textview20);
		textview17 = findViewById(R.id.textview17);
		imageview7 = findViewById(R.id.imageview7);
		textview21 = findViewById(R.id.textview21);
		textview18 = findViewById(R.id.textview18);
		imageview8 = findViewById(R.id.imageview8);
		textview22 = findViewById(R.id.textview22);
		woktow = getSharedPreferences("fol", Activity.MODE_PRIVATE);
		
		imageview2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), NewmainActivity.class);
				startActivity(i);
				finish();
			}
		});
	}
	
	private void initializeLogic() {
		imageview2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFB71C1C, 0xFFFFFFFF));
		imageview9.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFB71C1C, 0xFFFFFFFF));
		_masher();
		t = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						textview10.setText("আজ ".concat(new SimpleDateFormat("dd ").format(clndr.getTime()).concat(mash).concat(new SimpleDateFormat(" yyyy").format(clndr.getTime()).concat("\n".concat("সময়: ".concat(new SimpleDateFormat(" hh").format(clndr.getTime()).concat(" : ".concat(new SimpleDateFormat("mm").format(clndr.getTime()).concat(" : ".concat(new SimpleDateFormat("ss").format(clndr.getTime())))))))))));
						clndr = Calendar.getInstance();
						textview12.setText(woktow.getString("fojor", ""));
						textview14.setText(woktow.getString("surjo", ""));
						textview19.setText(woktow.getString("johor", ""));
						textview20.setText(woktow.getString("asor", ""));
						textview21.setText(woktow.getString("magrib", ""));
						textview22.setText(woktow.getString("isha", ""));
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(t, (int)(0), (int)(1000));
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF000000);SketchUi.setStroke(d*2,0xFF18FFFF);
			linear1.setElevation(d*5);
			linear1.setBackground(SketchUi);
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF000000);SketchUi.setCornerRadii(new float[]{
				d*38,d*38,d*39 ,d*39,d*0,d*0 ,d*0,d*0});
			SketchUi.setStroke(d*2,0xFF18FFFF);
			linear17.setElevation(d*30);
			linear17.setBackground(SketchUi);
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF64DD17);SketchUi.setCornerRadii(new float[]{
				d*33,d*33,d*33 ,d*33,d*0,d*0 ,d*0,d*0});
			SketchUi.setStroke(d*2,0xFFF44336);
			linear21.setElevation(d*5);
			linear21.setBackground(SketchUi);
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF64DD17);SketchUi.setCornerRadii(new float[]{
				d*0,d*0,d*0 ,d*0,d*33,d*33 ,d*33,d*33});
			SketchUi.setStroke(d*2,0xFFF44336);
			linear25.setElevation(d*5);
			linear25.setBackground(SketchUi);
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF64DD17);SketchUi.setStroke(d*2,0xFFF44336);
			linear20.setElevation(d*5);
			linear20.setBackground(SketchUi);
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF64DD17);SketchUi.setStroke(d*2,0xFFF44336);
			linear22.setElevation(d*5);
			linear22.setBackground(SketchUi);
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF64DD17);SketchUi.setStroke(d*2,0xFFF44336);
			linear23.setElevation(d*5);
			linear23.setBackground(SketchUi);
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF64DD17);SketchUi.setStroke(d*2,0xFFF44336);
			linear24.setElevation(d*5);
			linear24.setBackground(SketchUi);
		}
	}
	
	@Override
	public void onBackPressed() {
		
	}
	public void _masher() {
		if (new SimpleDateFormat("MM").format(clndr.getTime()).equals("01")) {
			mash = "জানুয়ারি";
		}
		else {
			if (new SimpleDateFormat("MM").format(clndr.getTime()).equals("02")) {
				mash = "ফেব্রুয়ারি";
			}
			else {
				if (new SimpleDateFormat("MM").format(clndr.getTime()).equals("03")) {
					mash = "মার্চ";
				}
				else {
					if (new SimpleDateFormat("MM").format(clndr.getTime()).equals("04")) {
						mash = "এপ্রিল";
					}
					else {
						if (new SimpleDateFormat("MM").format(clndr.getTime()).equals("05")) {
							mash = "মে";
						}
						else {
							if (new SimpleDateFormat("MM").format(clndr.getTime()).equals("06")) {
								mash = "জুন";
							}
							else {
								if (new SimpleDateFormat("MM").format(clndr.getTime()).equals("07")) {
									mash = "জুলাই";
								}
								else {
									if (new SimpleDateFormat("MM").format(clndr.getTime()).equals("08")) {
										mash = "আগস্ট";
									}
									else {
										if (new SimpleDateFormat("MM").format(clndr.getTime()).equals("09")) {
											mash = "সেপ্টেম্বর";
										}
										else {
											if (new SimpleDateFormat("MM").format(clndr.getTime()).equals("10")) {
												mash = "অক্টোবর";
											}
											else {
												if (new SimpleDateFormat("MM").format(clndr.getTime()).equals("11")) {
													mash = "নভেম্বর";
												}
												else {
													if (new SimpleDateFormat("MM").format(clndr.getTime()).equals("12")) {
														mash = "ডিসেম্বর";
													}
													else {
														
													}
												}
											}
										}
									}
								}
							}
						}
					}
				}
			}
		}
	}
	
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}