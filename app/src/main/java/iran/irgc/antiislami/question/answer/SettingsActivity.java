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
import android.widget.Button;
import android.content.Intent;
import android.net.Uri;
import java.util.Timer;
import java.util.TimerTask;
import android.animation.ObjectAnimator;
import android.view.animation.LinearInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.View;
import com.shashank.sony.fancytoastlib.*;
import com.sdsmdg.tastytoast.*;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.DialogFragment;

public class SettingsActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	
	private LinearLayout linear17;
	private LinearLayout linear1;
	private ImageView imageview2;
	private TextView textview9;
	private LinearLayout linear9;
	private LinearLayout linear3;
	private LinearLayout linear2;
	private Button button1;
	private LinearLayout linear10;
	private LinearLayout linear12;
	private LinearLayout linear13;
	private LinearLayout linear16;
	private TextView textview14;
	private TextView textview17;
	private TextView textview18;
	private TextView textview28;
	private TextView textview19;
	private TextView textview20;
	private TextView textview25;
	private TextView textview27;
	private TextView textview26;
	private TextView textview3;
	private TextView textview4;
	private TextView textview2;
	private Button button2;
	private Button button54;
	
	private Intent in = new Intent();
	private TimerTask t;
	private ObjectAnimator o = new ObjectAnimator();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.settings);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear17 = findViewById(R.id.linear17);
		linear1 = findViewById(R.id.linear1);
		imageview2 = findViewById(R.id.imageview2);
		textview9 = findViewById(R.id.textview9);
		linear9 = findViewById(R.id.linear9);
		linear3 = findViewById(R.id.linear3);
		linear2 = findViewById(R.id.linear2);
		button1 = findViewById(R.id.button1);
		linear10 = findViewById(R.id.linear10);
		linear12 = findViewById(R.id.linear12);
		linear13 = findViewById(R.id.linear13);
		linear16 = findViewById(R.id.linear16);
		textview14 = findViewById(R.id.textview14);
		textview17 = findViewById(R.id.textview17);
		textview18 = findViewById(R.id.textview18);
		textview28 = findViewById(R.id.textview28);
		textview19 = findViewById(R.id.textview19);
		textview20 = findViewById(R.id.textview20);
		textview25 = findViewById(R.id.textview25);
		textview27 = findViewById(R.id.textview27);
		textview26 = findViewById(R.id.textview26);
		textview3 = findViewById(R.id.textview3);
		textview4 = findViewById(R.id.textview4);
		textview2 = findViewById(R.id.textview2);
		button2 = findViewById(R.id.button2);
		button54 = findViewById(R.id.button54);
		
		imageview2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				in.setClass(getApplicationContext(), NewmainActivity.class);
				startActivity(in);
				finish();
			}
		});
		
		button1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				TastyToast.makeText(getApplicationContext(), "Message Us", TastyToast.LENGTH_LONG, TastyToast.INFO);
				in.setAction(Intent.ACTION_VIEW);
				in.setData(Uri.parse("https://www.facebook.com/profile.php?id=100091772891655"));
				startActivity(in);
			}
		});
		
		textview4.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				in.setAction(Intent.ACTION_VIEW);
				in.setData(Uri.parse("https://www.Frommuslim.com"));
				startActivity(in);
			}
		});
		
		button2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				in.setAction(Intent.ACTION_VIEW);
				in.setData(Uri.parse("https://www.facebook.com/Md.MahbubTanmay"));
				startActivity(in);
			}
		});
		
		button54.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				in.setAction(Intent.ACTION_VIEW);
				in.setData(Uri.parse("https://www.facebook.com/profile.php?id=100091772891655"));
				startActivity(in);
			}
		});
	}
	
	private void initializeLogic() {
		imageview2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFB71C1C, 0xFFFFFFFF));
		if (button2.getText().toString().equals("Md Mahbub Tanmay (Codding,Designing,Security)")) {
			button2.setText("Md Mahbub Tanmay (Codding,Designing,Security)");
		}
		else {
			in.setClass(getApplicationContext(), AnticheatActivity.class);
			startActivity(in);
			finish();
		}
		t = new TimerTask() {
				@Override
				public void run() {
						runOnUiThread(new Runnable() {
								@Override
								public void run() {
										ObjectAnimator o = ObjectAnimator.ofArgb(textview2, "TextColor", Color.MAGENTA, Color.BLUE, Color.CYAN, Color.GREEN, Color.YELLOW);
										o.setDuration(5000);
										AnimatorSet animSet = new AnimatorSet(); 
										animSet.play(o);
										animSet.start();
								}
						});
				}
		};
		_timer.scheduleAtFixedRate(t, (int)(0), (int)(5000));
		_anticheat();
		button1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)50, (int)10, 0xFF00B0FF, 0xFFFFFFFF));
		button2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)50, (int)10, 0xFF000000, 0xFFFFFFFF));
		button54.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)50, (int)10, 0xFF000000, 0xFFFFFFFF));
		linear9.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)30, (int)7, 0xFFFFFFFF, 0xFF424242));
		linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)30, (int)7, 0xFFFFFFFF, 0xFF424242));
		BatteryManager bm = (BatteryManager)getSystemService(BATTERY_SERVICE);
		int batLevel = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
		textview18.setText(Integer.toString(batLevel));
		textview20.setText(Build.MANUFACTURER.concat(" ".concat(Build.MODEL)));
		textview26.setText(Build.VERSION.RELEASE);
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
	}
	
	@Override
	public void onBackPressed() {
		
	}
	public void _anticheat() {
		if ("Md Mahbub Tanmay (Codding,Designing,Security)".equals(button2.getText().toString()) || "Md Mehedi Hasan (Questions,Answers,Online Support)".equals(button54.getText().toString())) {
			
		}
		else {
			in.setClass(getApplicationContext(), AnticheatActivity.class);
			startActivity(in);
			finish();
		}
		if ("Frommuslim.com".equals(textview4.getText().toString()) || "Contact Us".equals(button1.getText().toString())) {
			
		}
		else {
			in.setClass(getApplicationContext(), AnticheatActivity.class);
			startActivity(in);
			finish();
		}
		if ("Developers:".equals(textview2.getText().toString()) || "Email: gobarhindu@gmail.com".equals("")) {
			
		}
		else {
			in.setClass(getApplicationContext(), AnticheatActivity.class);
			startActivity(in);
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