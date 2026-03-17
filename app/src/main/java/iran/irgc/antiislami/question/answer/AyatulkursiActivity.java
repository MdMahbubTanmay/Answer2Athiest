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
import android.widget.ScrollView;
import android.media.MediaPlayer;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.shashank.sony.fancytoastlib.*;
import com.sdsmdg.tastytoast.*;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.DialogFragment;

public class AyatulkursiActivity extends AppCompatActivity {
	
	private LinearLayout linear17;
	private LinearLayout linear1;
	private ImageView imageview2;
	private TextView textview9;
	private ImageView imageview5;
	private ImageView imageview4;
	private ImageView imageview6;
	private LinearLayout linear18;
	private ScrollView vscroll1;
	private LinearLayout linear19;
	private TextView textview10;
	private ImageView imageview7;
	private TextView textview11;
	private ImageView imageview8;
	private TextView textview12;
	private TextView textview13;
	
	private MediaPlayer mp;
	private Intent i = new Intent();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.ayatulkursi);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear17 = findViewById(R.id.linear17);
		linear1 = findViewById(R.id.linear1);
		imageview2 = findViewById(R.id.imageview2);
		textview9 = findViewById(R.id.textview9);
		imageview5 = findViewById(R.id.imageview5);
		imageview4 = findViewById(R.id.imageview4);
		imageview6 = findViewById(R.id.imageview6);
		linear18 = findViewById(R.id.linear18);
		vscroll1 = findViewById(R.id.vscroll1);
		linear19 = findViewById(R.id.linear19);
		textview10 = findViewById(R.id.textview10);
		imageview7 = findViewById(R.id.imageview7);
		textview11 = findViewById(R.id.textview11);
		imageview8 = findViewById(R.id.imageview8);
		textview12 = findViewById(R.id.textview12);
		textview13 = findViewById(R.id.textview13);
		
		imageview2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), NewmainActivity.class);
				startActivity(i);
				finish();
			}
		});
		
		imageview5.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				mp.reset();
				imageview5.setVisibility(View.INVISIBLE);
				imageview4.setImageResource(R.drawable.ic_volume_down_black);
				mp = MediaPlayer.create(getApplicationContext(), R.raw.kursi);
			}
		});
		
		imageview4.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (mp.isPlaying()) {
					mp.pause();
					imageview4.setImageResource(R.drawable.ic_play_circle_fill_black);
				}
				else {
					mp.start();
					imageview4.setImageResource(R.drawable.ic_pause_circle_fill_black);
					imageview5.setVisibility(View.VISIBLE);
				}
			}
		});
	}
	
	private void initializeLogic() {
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
		imageview2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFB71C1C, 0xFFFFFFFF));
		imageview4.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFB71C1C, 0xFFFFFFFF));
		imageview5.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFB71C1C, 0xFFFFFFFF));
		imageview5.setVisibility(View.INVISIBLE);
		mp = MediaPlayer.create(getApplicationContext(), R.raw.kursi);
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF000000);
			SketchUi.setCornerRadius(d*30);
			SketchUi.setStroke(d*2,0xFFFFFFFF);
			linear18.setElevation(d*5);
			linear18.setBackground(SketchUi);
		}
	}
	
	@Override
	public void onBackPressed() {
		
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