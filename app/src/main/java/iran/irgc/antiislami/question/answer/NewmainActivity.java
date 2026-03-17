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
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.ImageView;
import android.content.Intent;
import android.net.Uri;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.app.Activity;
import android.content.SharedPreferences;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.util.Timer;
import java.util.TimerTask;
import android.view.View;
import com.shashank.sony.fancytoastlib.*;
import com.sdsmdg.tastytoast.*;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.DialogFragment;

public class NewmainActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	
	private String mash = "";
	
	private LinearLayout linear1;
	private LinearLayout linear16;
	private ScrollView vscroll1;
	private LinearLayout linear22;
	private LinearLayout linear17;
	private TextView textview1;
	private ImageView imageview9;
	private LinearLayout linear2;
	private LinearLayout linear3;
	private LinearLayout linear7;
	private LinearLayout linear10;
	private LinearLayout linear13;
	private LinearLayout linear5;
	private LinearLayout linear6;
	private ImageView imageview1;
	private TextView textview2;
	private ImageView imageview2;
	private TextView textview3;
	private LinearLayout linear8;
	private LinearLayout linear9;
	private ImageView imageview3;
	private TextView textview4;
	private ImageView imageview4;
	private TextView textview5;
	private LinearLayout linear11;
	private LinearLayout linear12;
	private ImageView imageview5;
	private TextView textview6;
	private ImageView imageview6;
	private TextView textview7;
	private LinearLayout linear14;
	private LinearLayout linear15;
	private ImageView imageview7;
	private TextView textview8;
	private ImageView imageview8;
	private TextView textview9;
	
	private Intent i = new Intent();
	private AlertDialog.Builder d;
	private AlertDialog.Builder d2;
	private SharedPreferences sp;
	private Calendar clndr = Calendar.getInstance();
	private TimerTask t;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.newmain);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		linear16 = findViewById(R.id.linear16);
		vscroll1 = findViewById(R.id.vscroll1);
		linear22 = findViewById(R.id.linear22);
		linear17 = findViewById(R.id.linear17);
		textview1 = findViewById(R.id.textview1);
		imageview9 = findViewById(R.id.imageview9);
		linear2 = findViewById(R.id.linear2);
		linear3 = findViewById(R.id.linear3);
		linear7 = findViewById(R.id.linear7);
		linear10 = findViewById(R.id.linear10);
		linear13 = findViewById(R.id.linear13);
		linear5 = findViewById(R.id.linear5);
		linear6 = findViewById(R.id.linear6);
		imageview1 = findViewById(R.id.imageview1);
		textview2 = findViewById(R.id.textview2);
		imageview2 = findViewById(R.id.imageview2);
		textview3 = findViewById(R.id.textview3);
		linear8 = findViewById(R.id.linear8);
		linear9 = findViewById(R.id.linear9);
		imageview3 = findViewById(R.id.imageview3);
		textview4 = findViewById(R.id.textview4);
		imageview4 = findViewById(R.id.imageview4);
		textview5 = findViewById(R.id.textview5);
		linear11 = findViewById(R.id.linear11);
		linear12 = findViewById(R.id.linear12);
		imageview5 = findViewById(R.id.imageview5);
		textview6 = findViewById(R.id.textview6);
		imageview6 = findViewById(R.id.imageview6);
		textview7 = findViewById(R.id.textview7);
		linear14 = findViewById(R.id.linear14);
		linear15 = findViewById(R.id.linear15);
		imageview7 = findViewById(R.id.imageview7);
		textview8 = findViewById(R.id.textview8);
		imageview8 = findViewById(R.id.imageview8);
		textview9 = findViewById(R.id.textview9);
		d = new AlertDialog.Builder(this);
		d2 = new AlertDialog.Builder(this);
		sp = getSharedPreferences("file", Activity.MODE_PRIVATE);
		
		imageview9.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), SettingsActivity.class);
				startActivity(i);
			}
		});
		
		linear5.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), LoadingActivity.class);
				startActivity(i);
				finish();
			}
		});
		
		linear6.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), TasbihActivity.class);
				startActivity(i);
				finish();
			}
		});
		
		linear8.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), NamaztimeActivity.class);
				startActivity(i);
				finish();
			}
		});
		
		linear11.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), AyatulkursiActivity.class);
				startActivity(i);
				finish();
			}
		});
	}
	
	private void initializeLogic() {
		linear5.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)5, 0xFFFFFFFF, 0xFFFFCDD2));
		linear6.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)5, 0xFFFFFFFF, 0xFFC6FF00));
		linear8.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)5, 0xFFFFFFFF, 0xFF18FFFF));
		linear9.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)5, 0xFFFFFFFF, 0xFFFFEB3B));
		linear11.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)5, 0xFFFFFFFF, 0xFFFF4081));
		linear12.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)5, 0xFFFFFFFF, 0xFFFFAB40));
		linear14.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)5, 0xFFFFFFFF, 0xFF1DE9B6));
		linear15.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)5, 0xFFFFFFFF, 0xFFB388FF));
		if (sp.getString("sp", "").equals("1")) {
			
		}
		else {
			d2.setTitle("আস-সালামু-আলাইকুম ( ٱلسَّلَامُ عَلَيْكُمْ )");
			d2.setIcon(R.drawable.ic_check_circle_black);
			d2.setMessage("এই অ্যাপ্লিকেশন টি কোনো প্রোগ্রামার নয় বরং কিছু বিজ্ঞানের ছাত্রদের দ্বারা ডেভেলপ করা হয়েছে ।\n\nতাই এখানে অনেক bugs,glitch বা ভাষা ও বানানের ভুল থাকতে পারে । আশা করি ব্যবহারকারীরা এটি ক্ষমাসুন্দর দৃষ্টিতে দেখবেন।\n\n\nআপনার কোনো মতামত,প্রশ্ন বা রিপোর্ট থাকলে আমাদের সাথে যোগাযোগ করতে পারেন।\n\nআসলে আমরা আমাদের ধর্ম কে প্রচন্ড ভালোবাসি। কিছু ধর্ম ব্যবসায়ী নাস্তিকদের প্রশ্নের উত্তর ও মুসলিমদের সংশয় দুর করতে অ্যাপ্লিকেশন টি ডেভেলপ করা হয়েছে।\n\nআমাদের এই কাজ দ্বারা কেউ সামান্য পরিমাণ জ্ঞান লাভ করলেও আমদের প্রচেষ্টা সফল হয়েছে বলে মনে করবো।\n\nসবশেষে মহান আল্লাহর নামে শেষ করছি।আপনার গন্তব্য শুভ হোক\n\n--- ধন্যবাদ");
			d2.setPositiveButton("বুঝতে পেরেছি", new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface _dialog, int _which) {
					sp.edit().putString("sp", "1").commit();
					TastyToast.makeText(getApplicationContext(), "আলোর পথের সন্ধানী আপনাকে স্বাগতম", TastyToast.LENGTH_LONG, TastyToast.SUCCESS);
				}
			});
			d2.create().show();
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF000000);SketchUi.setCornerRadii(new float[]{
				d*38,d*38,d*39 ,d*39,d*0,d*0 ,d*0,d*0});
			SketchUi.setStroke(d*2,0xFF18FFFF);
			linear16.setElevation(d*30);
			linear16.setBackground(SketchUi);
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF000000);SketchUi.setStroke(d*2,0xFF18FFFF);
			vscroll1.setElevation(d*5);
			vscroll1.setBackground(SketchUi);
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF000000);SketchUi.setStroke(d*2,0xFF18FFFF);
			linear1.setElevation(d*5);
			linear1.setBackground(SketchUi);
		}
		_masher();
		t = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						textview1.setText("আজ ".concat(new SimpleDateFormat("dd ").format(clndr.getTime()).concat(mash).concat(new SimpleDateFormat(" yyyy").format(clndr.getTime()).concat("\n".concat("সময়: ".concat(new SimpleDateFormat(" hh").format(clndr.getTime()).concat(" : ".concat(new SimpleDateFormat("mm").format(clndr.getTime()).concat(" : ".concat(new SimpleDateFormat("ss").format(clndr.getTime())))))))))));
						clndr = Calendar.getInstance();
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(t, (int)(0), (int)(1000));
	}
	
	@Override
	public void onBackPressed() {
		d.setTitle("আপনি কি আ্যাপ থেকে বার হতে চাচ্ছেন?");
		d.setIcon(R.drawable.ic_check_circle_black);
		d.setPositiveButton("হ্যাঁ ", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface _dialog, int _which) {
				finishAffinity();
			}
		});
		d.setNegativeButton("না", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface _dialog, int _which) {
				
			}
		});
		d.create().show();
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