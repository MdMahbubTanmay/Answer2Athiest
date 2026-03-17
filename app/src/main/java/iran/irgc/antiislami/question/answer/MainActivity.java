package iran.irgc.antiislami.question.answer;

import iran.irgc.antiislami.question.answer.LunchActivity;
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
import android.widget.Button;
import android.widget.TextView;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import java.util.Timer;
import java.util.TimerTask;
import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import com.shashank.sony.fancytoastlib.*;
import com.sdsmdg.tastytoast.*;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.DialogFragment;

public class MainActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	
	private LinearLayout linear1;
	private ImageView imageview7;
	private Button button1;
	private Button button2;
	private Button button4;
	private Button button3;
	private TextView textview1;
	
	private AlertDialog.Builder d;
	private Intent i = new Intent();
	private TimerTask t;
	private SharedPreferences sp;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.main);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		imageview7 = findViewById(R.id.imageview7);
		button1 = findViewById(R.id.button1);
		button2 = findViewById(R.id.button2);
		button4 = findViewById(R.id.button4);
		button3 = findViewById(R.id.button3);
		textview1 = findViewById(R.id.textview1);
		d = new AlertDialog.Builder(this);
		sp = getSharedPreferences("sr", Activity.MODE_PRIVATE);
		
		imageview7.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), SettingsActivity.class);
				startActivity(i);
				TastyToast.makeText(getApplicationContext(), "About Us", TastyToast.LENGTH_LONG, TastyToast.DEFAULT);
			}
		});
		
		button1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), LoadingActivity.class);
				startActivity(i);
			}
		});
		
		button2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), SearchActivity.class);
				startActivity(i);
				TastyToast.makeText(getApplicationContext(), "আপনার প্রশ্ন খুঁজুন", TastyToast.LENGTH_LONG, TastyToast.CONFUSING);
			}
		});
		
		button4.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), ImportantActivity.class);
				startActivity(i);
			}
		});
		
		button3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_loadingShow(true, "Checking For Update....");
				t = new TimerTask() {
					@Override
					public void run() {
						runOnUiThread(new Runnable() {
							@Override
							public void run() {
								_loadingShow(false, "");
								TastyToast.makeText(getApplicationContext(), "জলদি আসছে ", TastyToast.LENGTH_LONG, TastyToast.INFO);
							}
						});
					}
				};
				_timer.schedule(t, (int)(5000));
			}
		});
	}
	
	private void initializeLogic() {
		button1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)8, 0xFF18FFFF, 0xFFFFFFFF));
		button2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)8, 0xFF18FFFF, 0xFFFFFFFF));
		button3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)8, 0xFF18FFFF, 0xFFFFFFFF));
		button4.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)8, 0xFF18FFFF, 0xFFFFFFFF));
		textview1.setText("V1.0");
		//Change Version
		_anticheat();
		if (sp.getString("sp", "").equals("1")) {
			
		}
		else {
			d.setTitle("আস-সালামু-আলাইকুম ( ٱلسَّلَامُ عَلَيْكُمْ )");
			d.setIcon(R.drawable.ic_check_circle_black);
			d.setMessage("এই অ্যাপ্লিকেশন টি কোনো প্রোগ্রামার নয় বরং কিছু বিজ্ঞানের ছাত্রদের দ্বারা ডেভেলপ করা হয়েছে ।\n\nতাই এখানে অনেক bugs,glitch বা ভাষা ও বানানের ভুল থাকতে পারে । আশা করি ব্যবহারকারীরা এটি ক্ষমাসুন্দর দৃষ্টিতে দেখবেন।\n\n\nআপনার কোনো মতামত,প্রশ্ন বা রিপোর্ট থাকলে আমাদের সাথে যোগাযোগ করতে পারেন।\n\nআসলে আমরা আমাদের ধর্ম কে প্রচন্ড ভালোবাসি। কিছু ধর্ম ব্যবসায়ী নাস্তিকদের প্রশ্নের উত্তর ও মুসলিমদের সংশয় দুর করতে অ্যাপ্লিকেশন টি ডেভেলপ করা হয়েছে।\n\nআমাদের এই কাজ দ্বারা কেউ সামান্য পরিমাণ জ্ঞান লাভ করলেও আমদের প্রচেষ্টা সফল হয়েছে বলে মনে করবো।\n\nসবশেষে মহান আল্লাহর নামে শেষ করছি।আপনার গন্তব্য শুভ হোক\n\n--- ধন্যবাদ");
			d.setPositiveButton("বুঝতে পেরেছি", new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface _dialog, int _which) {
					sp.edit().putString("sp", "1").commit();
					TastyToast.makeText(getApplicationContext(), "আলোর পথের সন্ধানী আপনাকে স্বাগতম", TastyToast.LENGTH_LONG, TastyToast.SUCCESS);
				}
			});
			d.create().show();
		}
	}
	
	@Override
	public void onBackPressed() {
		d.setTitle("আপনি কি আ্যাপ থেকে বার হতে চাচ্ছেন?");
		d.setIcon(R.drawable.ic_check_circle_black);
		d.setMessage(" ");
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
	public void _loadingShow(final boolean _ifShow, final String _title) {
		if (_ifShow) {
			if (prog ==  null){prog = new ProgressDialog(this);
				prog.setMax(100);
				prog.setIndeterminate(true);
				prog.setCancelable(false);
				prog.setCanceledOnTouchOutside(false);}
			prog.setMessage(_title);
			prog.show();
		}
		else {
			if (prog != null){prog.dismiss();}
		}
	} private ProgressDialog prog; {
	}
	
	
	public void _anticheat() {
		if ("সকল প্রশ্ন ও উত্তর".equals(button1.getText().toString()) || ("আপনার প্রশ্ন খুজুন".equals(button2.getText().toString()) || "আপডেট চেক করুন".equals(button3.getText().toString()))) {
			
		}
		else {
			i.setClass(getApplicationContext(), AnticheatActivity.class);
			startActivity(i);
			finish();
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