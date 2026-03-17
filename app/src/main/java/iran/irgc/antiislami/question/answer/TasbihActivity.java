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
import android.content.Context;
import android.os.Vibrator;
import android.view.View;
import com.shashank.sony.fancytoastlib.*;
import com.sdsmdg.tastytoast.*;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.DialogFragment;

public class TasbihActivity extends AppCompatActivity {
	
	private double count = 0;
	private double bar = 0;
	
	private LinearLayout linear17;
	private LinearLayout linear18;
	private ImageView imageview2;
	private TextView textview9;
	private TextView textview10;
	private LinearLayout linear19;
	private LinearLayout linear20;
	private Button button2;
	private TextView textview13;
	private TextView textview11;
	private LinearLayout linear23;
	private LinearLayout linear24;
	private TextView textview12;
	private TextView textview14;
	
	private Intent i = new Intent();
	private Vibrator vb;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.tasbih);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear17 = findViewById(R.id.linear17);
		linear18 = findViewById(R.id.linear18);
		imageview2 = findViewById(R.id.imageview2);
		textview9 = findViewById(R.id.textview9);
		textview10 = findViewById(R.id.textview10);
		linear19 = findViewById(R.id.linear19);
		linear20 = findViewById(R.id.linear20);
		button2 = findViewById(R.id.button2);
		textview13 = findViewById(R.id.textview13);
		textview11 = findViewById(R.id.textview11);
		linear23 = findViewById(R.id.linear23);
		linear24 = findViewById(R.id.linear24);
		textview12 = findViewById(R.id.textview12);
		textview14 = findViewById(R.id.textview14);
		vb = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
		
		imageview2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), NewmainActivity.class);
				startActivity(i);
				finish();
			}
		});
		
		button2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				vb.vibrate((long)(70));
				count++;
				if ((100 > count) || (100 == count)) {
					textview13.setText(String.valueOf((long)(count)));
				}
				else {
					vb.vibrate((long)(500));
					count = 0;
					textview13.setText(String.valueOf((long)(count)));
					bar++;
					textview12.setText(String.valueOf((long)(bar)));
				}
			}
		});
		
		linear24.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				count = 0;
				bar = 0;
				textview12.setText("0");
				textview13.setText("0");
			}
		});
	}
	
	private void initializeLogic() {
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF000000);SketchUi.setStroke(d*2,0xFF18FFFF);
			linear18.setElevation(d*5);
			linear18.setBackground(SketchUi);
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
			SketchUi.setColor(0xFFFFFFFF);
			SketchUi.setCornerRadius(d*45);
			SketchUi.setStroke(d*2,0xFF64DD17);
			linear23.setElevation(d*5);
			android.graphics.drawable.RippleDrawable SketchUi_RD = new android.graphics.drawable.RippleDrawable(new android.content.res.ColorStateList(new int[][]{new int[]{}}, new int[]{0xFFFFEB3B}), SketchUi, null);
			linear23.setBackground(SketchUi_RD);
			linear23.setClickable(false);
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFFFFFFFF);
			SketchUi.setCornerRadius(d*45);
			SketchUi.setStroke(d*2,0xFF64DD17);
			linear24.setElevation(d*5);
			android.graphics.drawable.RippleDrawable SketchUi_RD = new android.graphics.drawable.RippleDrawable(new android.content.res.ColorStateList(new int[][]{new int[]{}}, new int[]{0xFFFFEB3B}), SketchUi, null);
			linear24.setBackground(SketchUi_RD);
			linear24.setClickable(true);
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFFFFFFFF);
			SketchUi.setCornerRadius(d*45);
			SketchUi.setStroke(d*2,0xFF64DD17);
			linear19.setElevation(d*5);
			android.graphics.drawable.RippleDrawable SketchUi_RD = new android.graphics.drawable.RippleDrawable(new android.content.res.ColorStateList(new int[][]{new int[]{}}, new int[]{0xFFFFEB3B}), SketchUi, null);
			linear19.setBackground(SketchUi_RD);
			linear19.setClickable(false);
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF64DD17);
			SketchUi.setCornerRadius(d*85);
			SketchUi.setStroke(d*2,0xFFF44336);
			button2.setElevation(d*15);
			android.graphics.drawable.RippleDrawable SketchUi_RD = new android.graphics.drawable.RippleDrawable(new android.content.res.ColorStateList(new int[][]{new int[]{}}, new int[]{0xFFAA00FF}), SketchUi, null);
			button2.setBackground(SketchUi_RD);
			button2.setClickable(true);
		}
		count = 0;
		bar = 0;
		imageview2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFB71C1C, 0xFFFFFFFF));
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