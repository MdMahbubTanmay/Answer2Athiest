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
import android.widget.Button;
import android.widget.SeekBar;
import java.util.Timer;
import java.util.TimerTask;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.content.Context;
import android.os.Vibrator;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.CompoundButton;
import android.content.ClipData;
import android.content.ClipboardManager;
import com.shashank.sony.fancytoastlib.*;
import com.sdsmdg.tastytoast.*;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.DialogFragment;

public class AnswerActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	
	private String question = "";
	private String answer = "";
	private double home = 0;
	private double tt = 0;
	
	private LinearLayout linear3;
	private ScrollView vscroll1;
	private LinearLayout linear16;
	private LinearLayout linearadvance;
	private LinearLayout linear17;
	private TextView textview3;
	private ImageView imageview2;
	private TextView textview9;
	private ImageView imageview3;
	private LinearLayout linear8;
	private LinearLayout linearselect;
	private LinearLayout linear18;
	private LinearLayout linearcolor;
	private LinearLayout linearsize;
	private ScrollView vscroll2;
	private LinearLayout linear14;
	private Button button54;
	private LinearLayout linear9;
	private ImageView imageview1;
	private TextView textview8;
	private RadioButton radiobutton1;
	private LinearLayout linear13;
	private RadioButton radiobutton2;
	private TextView textview13;
	private LinearLayout linear19;
	private LinearLayout linear20;
	private LinearLayout linear21;
	private LinearLayout linear22;
	private LinearLayout linear23;
	private TextView textview12;
	private LinearLayout red;
	private LinearLayout yellow;
	private LinearLayout lightblue;
	private LinearLayout green;
	private LinearLayout orange;
	private TextView textview6;
	private SeekBar seekbar1;
	private TextView textview7;
	private LinearLayout linear7;
	private TextView textview4;
	private LinearLayout linear1;
	private Button button1;
	private Button button3;
	private Button button4;
	private Button button5;
	private Button button6;
	private Button button7;
	private Button button8;
	private Button button9;
	private Button button10;
	private Button button11;
	private Button button12;
	private Button button13;
	private Button button14;
	private Button button15;
	private Button button16;
	private Button button17;
	private Button button18;
	private Button button21;
	private Button button22;
	private Button button24;
	private Button button23;
	private Button button34;
	private Button button20;
	private Button button35;
	private Button button36;
	private Button button39;
	private Button button48;
	private Button button47;
	private Button button49;
	private Button button46;
	private Button button45;
	private Button button44;
	private Button button40;
	private Button button41;
	private Button button43;
	private Button button51;
	private Button button50;
	private Button tnxforreading;
	
	private TimerTask t;
	private AlertDialog.Builder tost;
	private Intent i = new Intent();
	private TimerTask glitch;
	private Vibrator v;
	private TimerTask s;
	private TextToSpeech tp;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.answer);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear3 = findViewById(R.id.linear3);
		vscroll1 = findViewById(R.id.vscroll1);
		linear16 = findViewById(R.id.linear16);
		linearadvance = findViewById(R.id.linearadvance);
		linear17 = findViewById(R.id.linear17);
		textview3 = findViewById(R.id.textview3);
		imageview2 = findViewById(R.id.imageview2);
		textview9 = findViewById(R.id.textview9);
		imageview3 = findViewById(R.id.imageview3);
		linear8 = findViewById(R.id.linear8);
		linearselect = findViewById(R.id.linearselect);
		linear18 = findViewById(R.id.linear18);
		linearcolor = findViewById(R.id.linearcolor);
		linearsize = findViewById(R.id.linearsize);
		vscroll2 = findViewById(R.id.vscroll2);
		linear14 = findViewById(R.id.linear14);
		button54 = findViewById(R.id.button54);
		linear9 = findViewById(R.id.linear9);
		imageview1 = findViewById(R.id.imageview1);
		textview8 = findViewById(R.id.textview8);
		radiobutton1 = findViewById(R.id.radiobutton1);
		linear13 = findViewById(R.id.linear13);
		radiobutton2 = findViewById(R.id.radiobutton2);
		textview13 = findViewById(R.id.textview13);
		linear19 = findViewById(R.id.linear19);
		linear20 = findViewById(R.id.linear20);
		linear21 = findViewById(R.id.linear21);
		linear22 = findViewById(R.id.linear22);
		linear23 = findViewById(R.id.linear23);
		textview12 = findViewById(R.id.textview12);
		red = findViewById(R.id.red);
		yellow = findViewById(R.id.yellow);
		lightblue = findViewById(R.id.lightblue);
		green = findViewById(R.id.green);
		orange = findViewById(R.id.orange);
		textview6 = findViewById(R.id.textview6);
		seekbar1 = findViewById(R.id.seekbar1);
		textview7 = findViewById(R.id.textview7);
		linear7 = findViewById(R.id.linear7);
		textview4 = findViewById(R.id.textview4);
		linear1 = findViewById(R.id.linear1);
		button1 = findViewById(R.id.button1);
		button3 = findViewById(R.id.button3);
		button4 = findViewById(R.id.button4);
		button5 = findViewById(R.id.button5);
		button6 = findViewById(R.id.button6);
		button7 = findViewById(R.id.button7);
		button8 = findViewById(R.id.button8);
		button9 = findViewById(R.id.button9);
		button10 = findViewById(R.id.button10);
		button11 = findViewById(R.id.button11);
		button12 = findViewById(R.id.button12);
		button13 = findViewById(R.id.button13);
		button14 = findViewById(R.id.button14);
		button15 = findViewById(R.id.button15);
		button16 = findViewById(R.id.button16);
		button17 = findViewById(R.id.button17);
		button18 = findViewById(R.id.button18);
		button21 = findViewById(R.id.button21);
		button22 = findViewById(R.id.button22);
		button24 = findViewById(R.id.button24);
		button23 = findViewById(R.id.button23);
		button34 = findViewById(R.id.button34);
		button20 = findViewById(R.id.button20);
		button35 = findViewById(R.id.button35);
		button36 = findViewById(R.id.button36);
		button39 = findViewById(R.id.button39);
		button48 = findViewById(R.id.button48);
		button47 = findViewById(R.id.button47);
		button49 = findViewById(R.id.button49);
		button46 = findViewById(R.id.button46);
		button45 = findViewById(R.id.button45);
		button44 = findViewById(R.id.button44);
		button40 = findViewById(R.id.button40);
		button41 = findViewById(R.id.button41);
		button43 = findViewById(R.id.button43);
		button51 = findViewById(R.id.button51);
		button50 = findViewById(R.id.button50);
		tnxforreading = findViewById(R.id.tnxforreading);
		tost = new AlertDialog.Builder(this);
		v = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
		tp = new TextToSpeech(getApplicationContext(), null);
		
		imageview2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (linearadvance.getVisibility() == View.VISIBLE) {
					tost.setTitle("আপনি কি প্রশ্নে ফিরে যেতে চান?");
					tost.setIcon(R.drawable.ic_check_circle_black);
					tost.setPositiveButton("না", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							
						}
					});
					tost.setNeutralButton("হ্যাঁ ", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							textview3.setVisibility(View.VISIBLE);
							linearadvance.setVisibility(View.GONE);
							vscroll1.setVisibility(View.VISIBLE);
							imageview1.setImageResource(R.drawable.ic_brightness_5_white);
							tp.stop();
						}
					});
					tost.create().show();
				}
				else {
					tost.setTitle("আপনি কি একদম হোম পেজে ফিরে যেতে চান??");
					tost.setIcon(R.drawable.ic_check_circle_black);
					tost.setPositiveButton("না", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							
						}
					});
					tost.setNeutralButton("হ্যাঁ ", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							i.setClass(getApplicationContext(), NewmainActivity.class);
							startActivity(i);
							finish();
						}
					});
					tost.create().show();
				}
			}
		});
		
		imageview3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (linearadvance.getVisibility() == View.VISIBLE) {
					if (tp.isSpeaking()) {
						tp.stop();
						imageview3.setImageResource(R.drawable.ic_play_circle_fill_black);
					}
					else {
						tp.speak(question.concat("\n".concat(answer)), TextToSpeech.QUEUE_ADD, null);
						imageview3.setImageResource(R.drawable.ic_pause_circle_fill_black);
					}
				}
				else {
					i.setClass(getApplicationContext(), SearchActivity.class);
					startActivity(i);
				}
			}
		});
		
		button54.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", question.concat("\n").concat(answer)));
				TastyToast.makeText(getApplicationContext(), "কপি হয়েছে", TastyToast.LENGTH_LONG, TastyToast.SUCCESS);
			}
		});
		
		imageview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (tt == 0) {
					imageview1.setImageResource(R.drawable.ic_brightness_high_white);
					red.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFF000000));
					yellow.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFFF9A825));
					lightblue.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFF00838F));
					green.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFF558B2F));
					orange.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFFFFFFFF));
					linear19.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFF000000));
					linear20.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFFFFFF00));
					linear21.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFF18FFFF));
					linear22.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFF76FF03));
					linear23.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFFFFFFFF));
					linear8.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)5, 0xFFFFFFFF, 0xFF000000));
					linearcolor.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)5, 0xFFFFFFFF, 0xFF000000));
					linear18.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)5, 0xFFFFFFFF, 0xFF000000));
					linearsize.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)5, 0xFFFFFFFF, 0xFF000000));
					linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)10, 0xFF18FFFF, 0xFF000000));
					linearselect.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)5, 0xFFFFFFFF, 0xFF000000));
					button54.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)30, (int)5, 0xFF76FF03, 0xFF000000));
					textview4.setTextIsSelectable(true);
					radiobutton1.setChecked(true);
					tt++;
					linearselect.setVisibility(View.VISIBLE);
					linearcolor.setVisibility(View.VISIBLE);
					linearsize.setVisibility(View.VISIBLE);
					linear18.setVisibility(View.VISIBLE);
					v.vibrate((long)(100));
				}
				else {
					tt--;
					imageview1.setImageResource(R.drawable.ic_brightness_5_white);
					linearselect.setVisibility(View.GONE);
					linearcolor.setVisibility(View.GONE);
					linearsize.setVisibility(View.GONE);
					linear18.setVisibility(View.GONE);
				}
			}
		});
		
		radiobutton1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
			@Override
			public void onCheckedChanged(CompoundButton _param1, boolean _param2) {
				final boolean _isChecked = _param2;
				if (_isChecked) {
					radiobutton2.setChecked(false);
					textview4.setTextIsSelectable(true);
				}
			}
		});
		
		radiobutton2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
			@Override
			public void onCheckedChanged(CompoundButton _param1, boolean _param2) {
				final boolean _isChecked = _param2;
				if (_isChecked) {
					radiobutton1.setChecked(false);
					textview4.setTextIsSelectable(false);
				}
			}
		});
		
		linear19.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				textview4.setTextColor(0xFF455A64);
			}
		});
		
		linear20.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				textview4.setTextColor(0xFFFFEB3B);
			}
		});
		
		linear21.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				textview4.setTextColor(0xFF18FFFF);
			}
		});
		
		linear22.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				textview4.setTextColor(0xFF76FF03);
			}
		});
		
		linear23.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				textview4.setTextColor(0xFFFFFFFF);
			}
		});
		
		red.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFF000000));
			}
		});
		
		yellow.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFFF9A825));
			}
		});
		
		lightblue.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFF00838F));
			}
		});
		
		green.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFFFFFFF, 0xFF2E7D32));
			}
		});
		
		orange.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFF000000, 0xFFFFFFFF));
			}
		});
		
		seekbar1.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
			@Override
			public void onProgressChanged(SeekBar _param1, int _param2, boolean _param3) {
				final int _progressValue = _param2;
				textview7.setText(String.valueOf((long)(_progressValue + 12)));
				textview4.setTextSize((float)_progressValue + 12);
			}
			
			@Override
			public void onStartTrackingTouch(SeekBar _param1) {
				
			}
			
			@Override
			public void onStopTrackingTouch(SeekBar _param2) {
				
			}
		});
		
		button1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				question = "Q1. স্রষ্টা আছে তার ভিত্তি  কি বা প্রমাণ কি?";
				answer = "উওর:-\nকালাম কসমো লজিক্যাল আরগুমেন্ট সম্পর্কে জানে না এমন অনেক নাস্তিকরা( স্রষ্টা আছে নাকি নেই) সেই ব্যাপারে সন্দিহান তাদের জন্য লেখাটি:\n\nকালাম কসমোলজিক্যাল আরগুমেন্ট মোতাবেক \n\n\" যার শুরু আছে তার একটা কারণ আছে \"\n\nমহাবিশ্ব এর শুরু আছে ( বিগ ব্যাং এর মাধ্যমে ২৬ বিলিয়ন বছর আগে শুরু হয় বা সৃষ্টি হয় এই ইউনিভার্স এর ; জেমস ওয়েব টেলিস্কোপ ) \n\nতো সূত্র মোতাবেক অবশ্যই এর তাহলে একটা কারণ থাকবে \n\nএখন এখানে সম্ভাব্য অনেক কারণই থাকতে পারে\n\nযেমন : ১. \n\nকোয়ান্টাম ফ্লাকচুয়েশন এর মাধ্যমে অস্তিত্বে আসা \n\n২. হঠাৎ একসিডেন্ট এর মাধ্যমে ইউনিভার্স আসা\n\n৩. কোনো স্রষ্টার মাধ্যমে আসা \n\nইত্যাদি ইত্যাদি \n\nতো এখান থেকে প্রথম দুটো বাতিল, কারণ কোয়ান্টাম ফ্লাকচুয়েশন বলে ' নেগেটিভ আর পজেটিব আগের থেকেই ছিল যা তৈরি আর ধ্বংস হচ্চিল হঠাৎ দুই শক্তি এক হয়ে বিস্ফোরণ গঠে আর বিশ্বের আবির্ভাব হয় \"\n\nএটা এই কারণে বাতিল কারণ এখানে অচেতন থেকে সচেতন মেথর্ড এর আসার কথা বলা হচ্ছে, আর আমরা জানি যে অচেতন থেকে কখনো সচেতন জিনিস আসে না। তাই এটা বাতিল। আর দ্বিতীয় ধারণাও একই লজিক এতে বাতিল। \n\nতাহলে বাকি থাকে শুধু স্রষ্টা \n\nতাই উত্তর হবে বিনা সন্দেহে স্রষ্টাই এই বিশ্বকে আবির্ভাবে নিয়ে এসেছে\n\nএখন তাহলে প্রশ্ন হতে পারে \n\n\" কালাম কসমোলজিক্যাল আরগুমেন্ট মোতাবেক তো স্রষ্টারও স্রষ্টা থাকার কথা???\n\nতো উত্তরে বলব যে না স্রষ্টার কোনো স্রষ্টা নেই৷ \n\nকারণ সূত্রে বলা হয়েছে যে\n\n\" যার শুরু আছে তার পিছনে কারণ আছে \"\n\nআল্লাহ বলেন \n\n\" আমি চিরজীব চিরস্থায়ী \"( বাকারা-২৫৫) \n\nতো যিনি চিরজীব আর চিরস্থায়ী তাঁর শুরু আসবে কোথা থেকে??? \n\nযিনি চিরস্থায়ী তার তে কোনে শুরুই নেই তাই না! আর যার কোনো শুরুই নেই তার উপর উক্ত সূত্র প্রয়োগ হবে না কারণ সূত্রে বলেছে যার শুরু আছে তার কোনো কারণ আছে, আল্লাহর য়েহেতু কোনো শুরু নেই তাই তার আবিভাব এর জন্য কোনো কারণ নেই মানে অন্য কোন স্রষ্টা নেই। আশা করি কথা ক্লিয়ার \n\n";
				s = new TimerTask() {
					@Override
					public void run() {
						runOnUiThread(new Runnable() {
							@Override
							public void run() {
								textview3.setVisibility(View.GONE);
								textview4.setText(question.concat("\n").concat(answer));
								linearadvance.setVisibility(View.VISIBLE);
								vscroll1.setVisibility(View.GONE);
								linearselect.setVisibility(View.GONE);
								linearcolor.setVisibility(View.GONE);
								linear18.setVisibility(View.GONE);
								linearsize.setVisibility(View.GONE);
								linear8.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)5, 0xFFFFFFFF, 0xFF000000));
								button54.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)30, (int)5, 0xFF76FF03, 0xFF000000));
								textview4.setTextIsSelectable(true);
								radiobutton1.setChecked(true);
								linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)10, 0xFF18FFFF, 0xFF000000));
								v.vibrate((long)(10));
							}
						});
					}
				};
				_timer.schedule(s, (int)(100));
			}
		});
		
		button3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				question = "Q2. আমরা কেন স্রষ্টা হিসাবে এক আল্লাহ কে বিশ্বাস করি? ";
				answer = "উওর \n\nআসসালামু আলাইকুম ওরাহমাতুল্লাহ \nপ্রিয় নাস্তিক ভাইয়েরা ভাববেন না যে আমরা আস্তিকরা( মুসলিম) রা মূর্খ তাই আমরা ইশ্বরে বিশ্বাস করি বা স্রষ্টা হিসাবে এক আল্লাহকে মানি।  আমরা বুঝে-শুনেই সত্যকে গ্রহণ করেছি।  বলতে পারেন যে,,  স্রষ্টা যে আছে তার প্রমাণ কি,,  তাকে শুধু একটা কথাই বলতে চাই যে,,  স্রষ্টা( আল্লাহ রব্বুল আলামিন)  যে আছেন,,  এবং তিনি যে বিশ্বজগৎ সৃষ্টি করেছেন তার সবচেয়ে বড় প্রমাণ আল-কোরআন।  অনেকে আবার হাসাহাসি করতে পারেন,,  যে এটা আবার প্রমাণ হলো কি করে,,  তাদের প্রথমে বলতে চাই যে,,  আল-কোরআন সত্য,,  তাই এর প্রতিটা বাণী সত্য,,  যেহেতু আল্লাহর কথা কোরআনে বলা হয়েছে তাই তিনি আছেন,,  এখন কেও আমাকে পাগল বলতে পারেন,,  যে,,  এরকম দাবি তো সবাই করে তাদের কিতাব সত্য,,  তো আমি বলব যে,,  শুধু মুখ দিয়ে বললেই হবে না সেই কিতাবটাকে যাছাই করতে হবে,,  যদি একজন বাচ্চা এসে বলে যে,,  এইখানে থাকা সকল লোক আমার পিতা,, তাহলে কিন্তু এটা মিথ্যা হবে,,  কারণ পিতা শুধু একজন,,  তো আমরা বুঝতে পারব কি করে,,  যে ছেলেটার পিতা কে? ,,  অনেক সোজা,,  আমরা DNA টেস্ট করব,,  তাহলেই কিন্তু সত্যটা জানতে পারব।  ঠিক সেরকম আমরা ধর্ম গ্রন্থকে যাছাই করব।  অথ্যাৎ DNA টেস্ট করব, তাহলেই জানতে পারব সত্যটা কি, এবং কোরআন নির্ভুল প্রমান হবে, তাতে কোনো সন্দেহ নেই।  যেহেতু কোরআন সত্য তাহলে এর বাণী সত্য,  যেহেতু এখানে আল্লাহর উল্লেখ আছে তাই আল্লাহ আছেন,,। অনেকে বলবেন যে এটা তো লজিক্যাল ফ্যালাসি।  তো তাদের উদ্দেশ্যে বলতে চাই যে কে কি দাবি করল সেটা ফ্যাক্ট না,  ফ্যাক্ট হল দাবির পক্ষে কতটুকু প্রমাণ উপস্থাপন করতে পারল।  আর আমরা আল কোরআন কে বিভিন্ন দিক দিয়ে প্রমাণ করতে পারি।    আর আল্লাহর দ্বিতীয় প্রমাণ হলো আমাদের চারপাশের সমস্ত কিছু,,  বেশি দূর যেতে হবে না,,  শুধু নিজের মানবদেহ নিয়ে গবেষণা করুন তাহলেই বুঝতে পারবেন যে,,  স্রষ্টা বলতে কেও একজন আছেন।  একমাত্র জ্ঞানহীন মূর্খরাই বলতে পারে স্রষ্টা নেই।  আশা করি বুঝতে পেরেছেন। \nএখন আসুন আল কোরআনের সভ্যতা প্রমাণ করার জন্য কিছু বৈজ্ঞানিক আয়াত খেয়াল করি \n_______________________\n★ ★★★★\n১.দিন ও রাত্রির বিবর্তন সম্পর্কে:\n\"তুমি কী দেখো না যে, আল্লাহ রাত্রিকে দিবসে প্রবিষ্ট করেন এবং দিবসকে রাত্রিতে প্রবিষ্ট করেন।\" (লুকমান: ২৯)\n২.পৃথীবির আকৃতি সম্পর্কে:\n\"এবং আল্লাহ পৃথিবীকে ডিম্বাকৃতি করে তৈরি করেছেন\" (আন-নাবিয়াত: ৩০)\n৩.বিশ্বের উত্‍পত্তি ও বিগ ব্যাঙ সম্পর্কে:\n\"কাফেররা কী দেখে না যে, আকালমন্ডলী ও পৃথিবীর মুখ বন্ধ ছিল (সৃষ্টির একটা অংশ হিসেবে) অতঃপর আমি উভয়কে খুলে দিলাম।\" (আম্বিয়া: ৩০)\n\"তারপর তিনি আকাশের দিকে মনযোগ দিলেন যা ছিল ধূমপুঞ্জ, তিনি তাকে এবং পৃথিবীকে বললেন, তোমরা আস ইচ্ছায় বা অনিচ্ছায়। তারা বলল, আমরা স্বেচ্ছায় এলাম।\" (হামীম মাজদাহ: ১১)\n৪.সূর্য ও চাঁদের আলোর পার্থক্য সম্পর্কে:\n\"কল্যানময় তিনি, যিনি নভোমন্ডলে রাশিচক্র সৃষ্টি করেছেন এবং তাতে রেখেছেন সূর্য ও দীপ্তিময় চঁন্দ্র।\" (আল-ফুরকান: ৬১)\n\"তিনিই সে মহান সত্তা, যিনি বানিয়েছেন সূর্যকে উজ্জল আলোকময়, আর চাঁদকে স্নিগ্ধ আলো বিতরনকারীরুপে। (ইউনুস-৫)\n৫.সূর্যের ও পৃথীবির আবর্তন সম্পর্কে:\n\"তিনিই সৃষ্টি করেছেন রাত ও দিন এবং সূর্য ও চন্দ্র। সবাই আপন আপন কক্ষপথে বিচরণ করে।\" (আম্বিয়া-৩৩)\n\"সূর্য নাগাল পেতে পারে না চন্দ্রের এবং রাত্রি আগে চলে না দিনের। প্রত্যেকেই আপন আপন কক্ষপথে প্রদক্ষিন করে।\" (ইয়াসিন:৩৩)\n\"সূর্য আবর্তন করে তার নির্দিষ্ট অবস্থানে। এটা পরাক্রমশীশ সর্বজ্ঞ আল্লাহর নিয়ন্ত্রনে।\"\n৬.মহাবিশ্বের সম্প্রসারন সম্পর্কে:\n\"আমি নিজ হাত দ্বারা আকাশ নির্মান করেছি এবং আমিই এর সম্প্রসারনকারী\" (যারিয়াত: ৪৭)\nএখানে উল্লেখ করা দরকার, খ্যাতনামা বিজ্ঞানী স্টিফেন হকিং তার 'সময়ের সংক্ষিপ্ত ইতিহাস' (A Brief History Of Time) নামক গ্রন্থে উল্লেখ করেছেন, \"মহাবিশ্ব সম্প্রসারিত হচ্ছে\"।\n৭.পানি বাষ্পে পরিনত হওয়া সম্পর্কে:\n\"আমি বৃষ্টিগর্ভ বায়ু পরিচালনা করি, অতঃপর আকাশ থেকে পানি বর্ষন করি, অতঃপর তোমাদেরকে তা পান করাই।\" (হিজর: ২২)\n৮.পানি, বৃষ্টি ও বায়ু সম্পর্কে:\n\"তুমি কি দেখনা যে, আল্লাহ মেঘমালাকে সঞ্চালিত করেন, অতঃপর তাকে পুঞ্জীভূত করেন, অতঃপর তাকে স্তরে \nস্তরে রাখেন; অতঃপর তুমি দেখ যে, তা হতে বৃষ্টিনারা নির্গত করেন।\" (আন-নূর: ৪৩) \nএজাড়াও সুরা ত্বারিক ১১, রাদ ১৭, ফুরকান ৪৮,৪৯, ফাতির ৯, আরাফ ৫৭, ইয়াসীন ৩৪, জামিয়া ৫, কাফ ৯,১০,১১, ওয়াক্বিয়া ১৯ উল্লেখযোগ্য।\n৯.পাহাড় পর্বতের পেরেক সাদৃশতা সম্পর্কে:\n\"আমি কি ভূমিকে বিছানা করিনি, এবং পর্বতমালাকে পেরেক তৈরি করিনি\" (নাবা: ৬-৭)\n\"আমি পৃথিবীতে ভারি বোঝা রেখে দিয়েছি যাতে পৃথিবী ঝুঁকে না পড়ে।\" (আম্বিয়া: ৩১)\n১০.সুমুদ্র, মিষ্টি ও লবনাক্ত পানি সম্পর্কে:\n\"তিনি পাশাপাশি দুই দরিয়া প্রবাহিত করেছেন, উভয়ের মাঝখানে রয়েছে অন্তরাল, যা কখনো অতিক্রম করে না।\" (আর রাহমান: ১৯-২০)\n\"তিনিই সমান্তরালে দুই সমুদ্র করেছেন, এটি মিষ্ট তৃষ্ঞা নিবারক ও এটি লোনা বিস্বাদ; উভয়ের মাঝখানে রেখেছেন একটি অন্তরায়, একটি দুর্ভেদ্য আড়াল।\" (ফুরক্বান: ৫৩)\n_________________________\n★★★★★\nউপরে যে ১০ টা বৈজ্ঞানিক তথ্য দিলাম এগুলো মানুষ জানতে পেরেছে এই  বিশ্ব শতাব্দীতে এসে কিন্তু আল্লাহ রব্বুল আলামিন সেটা আমাদেরকে বলেছেন ১৪০০ বছর আগে\nএখন এগুলো পড়ার পর যদি কোনো নাস্তিক আমার কমেন্ট বক্সে এসে বলে যে \" সব ভূয়া \" তাহলে আমি মোঃ মেহেদী হাসান আমার আর কিছুই বলার নেই। \nএরকম আরও শত শত বৈজ্ঞানিক তথ্য দিতে পারতাম কিন্তু লেখাটা বড় হবে অনেক তাই মাত্র  ১০ টা তথ্য দিলাম। \nএখন হয় তো আর কারো কোনো অভিযোগ থাকবে না স্রষ্টার ব্যাপারে \nতো আজকের লেখা এই পযন্তই।  \nতো সবাই ভালো থাকবেন, সুস্থ থাকবেন \n     কলমে: মোঃ মেহেদী হাসান \nআল্লাহ হাফেজ,  আসসালামু আলাইকুম ওরাহমাতুল্লাহ";
				s = new TimerTask() {
						@Override
						public void run() {
								runOnUiThread(new Runnable() {
										@Override
										public void run() {
												textview3.setVisibility(View.GONE);
												textview4.setText(question.concat("\n").concat(answer));
												linearadvance.setVisibility(View.VISIBLE);
												vscroll1.setVisibility(View.GONE);
												linearselect.setVisibility(View.GONE);
												linearcolor.setVisibility(View.GONE);
												linear18.setVisibility(View.GONE);
												linearsize.setVisibility(View.GONE);
												linear8.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)5, 0xFFFFFFFF, 0xFF000000));
												button54.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)30, (int)5, 0xFF76FF03, 0xFF000000));
												textview4.setTextIsSelectable(true);
												radiobutton1.setChecked(true);
												linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)10, 0xFF18FFFF, 0xFF000000));
												v.vibrate((long)(10));
										}
								});
						}
				};
				_timer.schedule(s, (int)(100));
			}
		});
		
		button4.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				question = "Q3. আল্লাহ কেন সবসময় আমাদের সাহায্য করেন না বা আমদের মোনাজাত এর ফলাফল কেন শূন্য?";
				answer = "উওর \n\nআসসালামু আলাইকুম ওরাহমাতুল্লাহ \n\nবর্তমান মুসলিমরা সকল জায়গায় নির্যাতিত। ফিলিস্তিন থেকে ভারত, ভারত থেকে মায়ানমার, মায়ানমার থেকে...... সকল জায়গায় মুসলিমরা অমুসলিমদের কাছে অপমানিত হচ্ছে । আর এই পরিস্থিতিতে স্বাভাবিক ভাবেই একটা প্রশ্ন মানুষের মনে আসতে পারে আর তা হলো \" আল্লাহ কেন আমাদের ( মুসলিম) সাহায্য করছেন না? আল্লাহ তো আমাদেরকে কোরআনে সাহায্য এর ওয়াদা করেছেন ( কোরআন: রুম-৪৭; হজ্ব-৩৮....) । আমরা যদি কোরআনের দিকে লক্ষ্য করি তাহলে দেখতে পাবো যে কোরআনে বলা হয়েছে আল্লাহ মোমিনদের সাহায্য করবেন ( কোরআন-৩০/৪৭) এখন কথা হলো আমরা কি মোমিন?? উত্তর হলো আমরা বড়জোর মুসলিম কিন্তু মোমিন না। মোমিনের বৈশিষ্ট্য সম্পর্কে আলোচনা করতে গিয়ে আল্লাহ রব্বুল আলামিন বলেন -\n\nমুমিন তো তারাই যাদের অন্তর কম্পিত হয় যখন আল্লাহর নাম নেয়া হয়, আর যখন তাদের সামনে তার আয়াত পাঠ করা হয় তখন তাদের ঈমান বৃদ্ধি পায় এবং তারা স্বীয় প্রতিপালকের ওপরই ভরসা করে। যারা নামাজ প্রতিষ্ঠা করে এবং আমি তাদের যা দিয়েছি তা থেকে ব্যয় করে, তারাই হলো প্রকৃত ঈমানদার।( আনফাল-২) \n\nএই আয়াতে মোমিন এর কিছু বৈশিষ্ট্য দেখতে পাচ্ছি সেগুলো হলো-\n\n১. আল্লাহর নাম নেওয়া মাত্র তাদের অন্তর কম্পিত হয়\n\n২. কোরআন পাঠ করা শুনলে ইমান বৃদ্ধি পেয়ে থাকে\n\n৩. আল্লাহর উপর ভরসা করে\n\n৪. নামায পড়ে\n\n৫. হালাল থেকে ব্যয় করে\n\nএখানে একজন ইমানদার মোমিন এর পাঁচটা গুন দেখতে পাচ্ছি। এখন আপনি আপনার বুকে হাত রেখে বলুন তো আপনার ভিতর কি এই পাঁচটা গুন আছে??? যখন আজানে আল্লাহ আকবার বলা হয় তখন কি আপনার অন্তর কম্পিত হয় আল্লাহর ভয়ে? যখন মাগরিবের বা এশার এর আজান দেওয়া হয় তখন আমরা টিভি এর সাউন্ড কমিয়ে টিভি দেখতে থাকি ( আর নারীরা মাথাই কাপড় দিয়ে দেখে...) যখন হুজুর মাইকে সেহরির সময় কোরআন তেলাওয়াত করে তখন আমরা রাগান্বিত হয়। আমরা আল্লাহর উপর যতটা না ভরসা করি তার চেয়ে অধিক ভরসা করি জাতিসংঘে এর মতো তাগুতদের উপর। সালাত তো সপ্তাহে শুধু একদিন পড়ি। আর হালাল খাওয়া-দাওয়ার তো প্রশ্নই উঠে না কারণ সবাই কুফরি গণতন্ত্র এর ব্যাংক নাম সুদি কারবারের সাথে জড়িত কোনো না কোনো ভাবে। আল্লাহর বলা এই পাঁচটা গুন কি আমাদের মধ্যে আছে? উত্তর হলো না নেই। যখন এই গুন গুলোই আমার ও আপনার মাঝে নেই তখন আমি আপনি মোমিন হলাম কখন? আর যখন আমরা মোমিনই না তখন আমাদেরকে আল্লাহ সাহায্য করবে কেন? আল্লাহ বলছেন \" আল্লাহ মোমিনদের সঙ্গে আছেন ( আনফাল-১৯) আর আমরা তো মোমিনই না তাহলে আমরা কিসের আশাতে সাহায্যের আশা করি??? \n\nআমরা এই কারণে সাহায্য পাচ্ছি না কারণ \n\n১. আমরা মোমিন না ; নাম মাত্র মুসলিম\n\n২. আমরা আল্লাহর রজ্জু ( কোরআন) মানি না\n\n৩. আমরা নিজেরাই বিচ্ছিন্ন \n\nআল্লাহ রব্বুল আলামিন বলেন \n\n\" তোমরা আল্লাহর রজ্জুকে আকড়িয়ে ধরো এবং বিভক্তি হয়ো না \"( কোরআন-৩/১০৩) \n\nএইখানে রজ্জু বা রশি বলতে কোরআনে বুঝানো হয়েছে আর বিভক্তি বলতে ' মুসলিমদের বিভিন্ন দলে ভাগ হয়ে যাওয়াকে বুঝানো হয়েছে '( দেখুন : উক্ত আয়াতের তাফসীর : তাফসীরে আহসানুল বয়ান) \n\nআজ আমরা কথায় কথায় মুসলিম ভাইদের কাফের ফতোয়া দিয়ে থাকি। শিয়া, সুন্নি, কাদরিয়াসহ আরও নানা দলে বিভক্ত । আল্লাহ বলছেন বিভক্ত হয়ো না আর আমরা বিভক্ত হয়ে গেছি। কোরআনের বিধান অমান্য করার পরেও আপনি কিভাবে আশা করেন যে আল্লাহ আমাদের সাহায্য করবেন??? \n\nআপনি কি এখন বুঝতে পাচ্ছেন কেন আল্লাহ আমাদের সাহায্য করছেন না?? যদি এখনও না বুঝতে পারেন তাহলে আমার এই লেখা সত্যিই ব্যর্থ \n\nআল্লাহ আমাদের রহম করুক\n\nআসসালামু আলাইকুম ওরাহমাতুল্লাহ \n";
				s = new TimerTask() {
						@Override
						public void run() {
								runOnUiThread(new Runnable() {
										@Override
										public void run() {
												textview3.setVisibility(View.GONE);
												textview4.setText(question.concat("\n").concat(answer));
												linearadvance.setVisibility(View.VISIBLE);
												vscroll1.setVisibility(View.GONE);
												linearselect.setVisibility(View.GONE);
												linearcolor.setVisibility(View.GONE);
												linear18.setVisibility(View.GONE);
												linearsize.setVisibility(View.GONE);
												linear8.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)5, 0xFFFFFFFF, 0xFF000000));
												button54.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)30, (int)5, 0xFF76FF03, 0xFF000000));
												textview4.setTextIsSelectable(true);
												radiobutton1.setChecked(true);
												linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)10, 0xFF18FFFF, 0xFF000000));
												v.vibrate((long)(10));
										}
								});
						}
				};
				_timer.schedule(s, (int)(100));
			}
		});
	}
	
	private void initializeLogic() {
		linear1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)40, (int)5, 0xFF000000, 0xFF000000));
		linearadvance.setVisibility(View.GONE);
		tnxforreading.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)30, (int)5, 0xFF76FF03, 0xFF000000));
		imageview2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFB71C1C, 0xFFFFFFFF));
		imageview3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)70, (int)5, 0xFFB71C1C, 0xFFFFFFFF));
		s = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						if (linearadvance.getVisibility() == View.VISIBLE) {
							imageview3.setImageResource(R.drawable.ic_volume_down_black);
						}
						else {
							imageview3.setImageResource(R.drawable.ic_search_black);
						}
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(s, (int)(0), (int)(500));
		_clik();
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
			SketchUi.setColor(0xFF000000);SketchUi.setStroke(d*2,0xFF18FFFF);
			linear3.setElevation(d*5);
			linear3.setBackground(SketchUi);
		}
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF000000);SketchUi.setStroke(d*2,0xFF18FFFF);
			vscroll1.setElevation(d*5);
			vscroll1.setBackground(SketchUi);
		}
	}
	
	@Override
	public void onBackPressed() {
		if (linearadvance.getVisibility() == View.VISIBLE) {
			tost.setTitle("আপনি কি প্রশ্নে ফিরে যেতে চান?");
			tost.setIcon(R.drawable.ic_check_circle_black);
			tost.setPositiveButton("না", new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface _dialog, int _which) {
					
				}
			});
			tost.setNeutralButton("হ্যাঁ ", new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface _dialog, int _which) {
					textview3.setVisibility(View.VISIBLE);
					linearadvance.setVisibility(View.GONE);
					vscroll1.setVisibility(View.VISIBLE);
					imageview1.setImageResource(R.drawable.ic_brightness_5_white);
					tp.stop();
				}
			});
			tost.create().show();
		}
		else {
			glitch = new TimerTask() {
				@Override
				public void run() {
					runOnUiThread(new Runnable() {
						@Override
						public void run() {
							tost.setTitle("আপনি কি একদম হোম পেজে ফিরে যেতে চান??");
							tost.setIcon(R.drawable.ic_check_circle_black);
							tost.setPositiveButton("না", new DialogInterface.OnClickListener() {
								@Override
								public void onClick(DialogInterface _dialog, int _which) {
									
								}
							});
							tost.setNeutralButton("হ্যাঁ ", new DialogInterface.OnClickListener() {
								@Override
								public void onClick(DialogInterface _dialog, int _which) {
									i.setClass(getApplicationContext(), NewmainActivity.class);
									startActivity(i);
									finish();
								}
							});
							tost.create().show();
						}
					});
				}
			};
			_timer.schedule(glitch, (int)(200));
		}
	}
	public void _clik() {
		_redious(button1);
		_redious(button3);
		_redious(button4);
		_redious(button5);
	}
	
	
	public void _redious(final View _vew) {
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFF000000);
			SketchUi.setCornerRadius(d*28);
			SketchUi.setStroke(d*1,0xFFFFFFFF);
			_vew.setElevation(d*5);
			android.graphics.drawable.RippleDrawable SketchUi_RD = new android.graphics.drawable.RippleDrawable(new android.content.res.ColorStateList(new int[][]{new int[]{}}, new int[]{0xFFFFEB3B}), SketchUi, null);
			_vew.setBackground(SketchUi_RD);
			_vew.setClickable(true);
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