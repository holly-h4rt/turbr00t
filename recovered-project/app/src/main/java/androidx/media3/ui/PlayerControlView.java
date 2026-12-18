package androidx.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import com.turbr00t.idm.R;
import i.an2;
import i.bw1;
import i.co;
import i.hq;
import i.j83;
import i.jk;
import i.k9;
import i.la1;
import i.m31;
import i.n2;
import i.ov1;
import i.pv1;
import i.q23;
import i.qv1;
import i.r02;
import i.rj1;
import i.rv1;
import i.sv1;
import i.t52;
import i.t80;
import i.ta;
import i.uv1;
import i.xq0;
import i.y21;
import i.ym0;
import i.zm2;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class PlayerControlView extends FrameLayout {

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public static final float[] f1304;
    public final View O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final CopyOnWriteArrayList f1305;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final RecyclerView f1306;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final uv1 f1307;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final bw1 f1308;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Resources f1309;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final qv1 f1310;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Handler f1311;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final zm2 f1312;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final View f1313;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final TextView f1314;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final ImageView f1315;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final ImageView f1316;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final ImageView f1317;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final ImageView f1318;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final ImageView f1319;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final ImageView f1320;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final PopupWindow f1321;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final int f1322;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final pv1 f1323;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final ImageView f1324;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final View f1325;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final ImageView f1326;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final ImageView f1327;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final k9 f1328;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final pv1 f1329;

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public boolean f1330;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public int f1331;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public boolean f1332;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public boolean f1333;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final String f1334;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final Drawable f1335;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final float f1336;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public final String f1337;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final Drawable f1338;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public final String f1339;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final Drawable f1340;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final ym0 f1341;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final Drawable f1342;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final Drawable f1343;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final float f1344;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final String f1345;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final Formatter f1346;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final StringBuilder f1347;

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public boolean f1348;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public int f1349;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public int f1350;

    static {
        rj1.m8835();
        f1304 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public PlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:53:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PlayerControlView(Context context, AttributeSet attributeSet, int i2, AttributeSet attributeSet2) {
        super(context, attributeSet, i2);
        Class cls;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i12;
        int i13;
        int i14;
        boolean z7;
        boolean z8;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        ImageView imageView;
        int i21;
        boolean z9;
        int i22;
        int i23;
        int i24;
        boolean z10;
        zm2 zm2Var;
        View view;
        ImageView imageView2;
        View view2;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        Class cls2 = Boolean.TYPE;
        this.f1331 = 5000;
        this.f1350 = 0;
        this.f1349 = m31.DEFAULT_DRAG_ANIMATION_DURATION;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, r02.f12642, i2, 0);
            try {
                int resourceId = obtainStyledAttributes.getResourceId(6, R.layout.exo_player_control_view);
                int resourceId2 = obtainStyledAttributes.getResourceId(12, R.drawable.exo_styled_controls_play);
                int resourceId3 = obtainStyledAttributes.getResourceId(11, R.drawable.exo_styled_controls_pause);
                int resourceId4 = obtainStyledAttributes.getResourceId(10, R.drawable.exo_styled_controls_next);
                int resourceId5 = obtainStyledAttributes.getResourceId(7, R.drawable.exo_styled_controls_simple_fastforward);
                int resourceId6 = obtainStyledAttributes.getResourceId(15, R.drawable.exo_styled_controls_previous);
                int resourceId7 = obtainStyledAttributes.getResourceId(20, R.drawable.exo_styled_controls_simple_rewind);
                int resourceId8 = obtainStyledAttributes.getResourceId(9, R.drawable.exo_styled_controls_fullscreen_exit);
                int resourceId9 = obtainStyledAttributes.getResourceId(8, R.drawable.exo_styled_controls_fullscreen_enter);
                cls = cls2;
                int resourceId10 = obtainStyledAttributes.getResourceId(17, R.drawable.exo_styled_controls_repeat_off);
                int resourceId11 = obtainStyledAttributes.getResourceId(18, R.drawable.exo_styled_controls_repeat_one);
                int resourceId12 = obtainStyledAttributes.getResourceId(16, R.drawable.exo_styled_controls_repeat_all);
                int resourceId13 = obtainStyledAttributes.getResourceId(35, R.drawable.exo_styled_controls_shuffle_on);
                i4 = obtainStyledAttributes.getResourceId(34, R.drawable.exo_styled_controls_shuffle_off);
                i3 = obtainStyledAttributes.getResourceId(37, R.drawable.exo_styled_controls_subtitle_on);
                int resourceId14 = obtainStyledAttributes.getResourceId(36, R.drawable.exo_styled_controls_subtitle_off);
                int resourceId15 = obtainStyledAttributes.getResourceId(42, R.drawable.exo_styled_controls_vr);
                this.f1331 = obtainStyledAttributes.getInt(32, this.f1331);
                this.f1350 = obtainStyledAttributes.getInt(19, this.f1350);
                boolean z11 = obtainStyledAttributes.getBoolean(29, true);
                z5 = obtainStyledAttributes.getBoolean(26, true);
                boolean z12 = obtainStyledAttributes.getBoolean(28, true);
                boolean z13 = obtainStyledAttributes.getBoolean(27, true);
                boolean z14 = obtainStyledAttributes.getBoolean(30, false);
                boolean z15 = obtainStyledAttributes.getBoolean(31, false);
                boolean z16 = obtainStyledAttributes.getBoolean(33, false);
                obtainStyledAttributes.getBoolean(39, false);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(38, this.f1349));
                boolean z17 = obtainStyledAttributes.getBoolean(2, true);
                obtainStyledAttributes.recycle();
                i11 = resourceId10;
                i5 = resourceId9;
                i14 = resourceId;
                i6 = resourceId2;
                i7 = resourceId4;
                i8 = resourceId5;
                i9 = resourceId6;
                i10 = resourceId7;
                i12 = resourceId15;
                z4 = z11;
                z2 = z12;
                z3 = z13;
                z7 = z15;
                z6 = z17;
                i13 = resourceId8;
                z8 = z14;
                z = z16;
                i17 = resourceId13;
                i18 = resourceId12;
                i19 = resourceId11;
                i15 = resourceId3;
                i16 = resourceId14;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            cls = cls2;
            i3 = R.drawable.exo_styled_controls_subtitle_on;
            i4 = R.drawable.exo_styled_controls_shuffle_off;
            i5 = R.drawable.exo_styled_controls_fullscreen_enter;
            i6 = R.drawable.exo_styled_controls_play;
            i7 = R.drawable.exo_styled_controls_next;
            i8 = R.drawable.exo_styled_controls_simple_fastforward;
            i9 = R.drawable.exo_styled_controls_previous;
            i10 = R.drawable.exo_styled_controls_simple_rewind;
            i11 = R.drawable.exo_styled_controls_repeat_off;
            z = false;
            z2 = true;
            z3 = true;
            z4 = true;
            z5 = true;
            z6 = true;
            i12 = R.drawable.exo_styled_controls_vr;
            i13 = R.drawable.exo_styled_controls_fullscreen_exit;
            i14 = R.layout.exo_player_control_view;
            z7 = false;
            z8 = false;
            i15 = R.drawable.exo_styled_controls_pause;
            i16 = R.drawable.exo_styled_controls_subtitle_off;
            i17 = R.drawable.exo_styled_controls_shuffle_on;
            i18 = R.drawable.exo_styled_controls_repeat_all;
            i19 = R.drawable.exo_styled_controls_repeat_one;
        }
        LayoutInflater.from(context).inflate(i14, this);
        setDescendantFocusability(262144);
        this.f1310 = new qv1(this);
        this.f1305 = new CopyOnWriteArrayList();
        new an2();
        StringBuilder sb = new StringBuilder();
        this.f1347 = sb;
        int i25 = i6;
        this.f1346 = new Formatter(sb, Locale.getDefault());
        this.f1341 = new ym0(this, 18);
        try {
            Class<?> cls3 = Class.forName("androidx.media3.exoplayer.ExoPlayer");
            cls3.getMethod("setScrubbingModeEnabled", cls);
            cls3.getMethod("isScrubbingModeEnabled", null);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
        try {
            Class<?> cls4 = Class.forName("androidx.media3.transformer.CompositionPlayer");
            cls4.getMethod("setScrubbingModeEnabled", cls);
            cls4.getMethod("isScrubbingModeEnabled", null);
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
        }
        this.f1314 = (TextView) findViewById(R.id.exo_position);
        ImageView imageView6 = (ImageView) findViewById(R.id.exo_subtitle);
        this.f1316 = imageView6;
        if (imageView6 != null) {
            imageView6.setOnClickListener(this.f1310);
        }
        ImageView imageView7 = (ImageView) findViewById(R.id.exo_fullscreen);
        this.f1319 = imageView7;
        int i26 = 13;
        n2 n2Var = new n2(this, i26);
        if (imageView7 != null) {
            imageView7.setVisibility(8);
            imageView7.setOnClickListener(n2Var);
        }
        ImageView imageView8 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
        this.f1320 = imageView8;
        n2 n2Var2 = new n2(this, i26);
        if (imageView8 != null) {
            imageView8.setVisibility(8);
            imageView8.setOnClickListener(n2Var2);
        }
        View findViewById = findViewById(R.id.exo_settings);
        this.f1313 = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(this.f1310);
        }
        View findViewById2 = findViewById(R.id.exo_playback_speed);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(this.f1310);
        }
        View findViewById3 = findViewById(R.id.exo_audio_track);
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(this.f1310);
        }
        zm2 zm2Var2 = (zm2) findViewById(R.id.exo_progress);
        View findViewById4 = findViewById(R.id.exo_progress_placeholder);
        if (zm2Var2 != null) {
            this.f1312 = zm2Var2;
            i20 = i5;
            imageView = imageView6;
            zm2Var = zm2Var2;
            i21 = i15;
            z9 = z;
            i22 = i25;
            i23 = i3;
            i24 = i4;
            z10 = z5;
        } else if (findViewById4 != null) {
            i20 = i5;
            z9 = z;
            i22 = i25;
            i23 = i3;
            i24 = i4;
            i21 = i15;
            imageView = imageView6;
            z10 = z5;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, R.style.ExoStyledControls_TimeBar);
            defaultTimeBar.setId(R.id.exo_progress);
            defaultTimeBar.setLayoutParams(findViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById4.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById4);
            viewGroup.removeView(findViewById4);
            viewGroup.addView(defaultTimeBar, indexOfChild);
            this.f1312 = defaultTimeBar;
            zm2Var = defaultTimeBar;
        } else {
            i20 = i5;
            imageView = imageView6;
            i21 = i15;
            z9 = z;
            i22 = i25;
            i23 = i3;
            i24 = i4;
            z10 = z5;
            this.f1312 = null;
            zm2Var = null;
        }
        if (zm2Var != null) {
            qv1 qv1Var = this.f1310;
            qv1Var.getClass();
            ((DefaultTimeBar) zm2Var).f1249.add(qv1Var);
        }
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.f1311 = new Handler(myLooper, null);
        Resources resources = context.getResources();
        this.f1309 = resources;
        ImageView imageView9 = (ImageView) findViewById(R.id.exo_play_pause);
        this.f1324 = imageView9;
        if (imageView9 != null) {
            imageView9.setOnClickListener(this.f1310);
        }
        ImageView imageView10 = (ImageView) findViewById(R.id.exo_prev);
        this.f1326 = imageView10;
        if (imageView10 != null) {
            imageView10.setImageDrawable(resources.getDrawable(i9, context.getTheme()));
            imageView10.setOnClickListener(this.f1310);
        }
        ImageView imageView11 = (ImageView) findViewById(R.id.exo_next);
        this.f1327 = imageView11;
        if (imageView11 != null) {
            imageView11.setImageDrawable(resources.getDrawable(i7, context.getTheme()));
            imageView11.setOnClickListener(this.f1310);
        }
        WeakHashMap weakHashMap = t52.f13826;
        Typeface m9231 = context.isRestricted() ? null : t52.m9231(context, R.font.roboto_medium_numbers, new TypedValue(), 0, null, false, false);
        ImageView imageView12 = (ImageView) findViewById(R.id.exo_rew);
        TextView textView = (TextView) findViewById(R.id.exo_rew_with_amount);
        if (imageView12 != null) {
            imageView12.setImageDrawable(resources.getDrawable(i10, context.getTheme()));
        } else {
            if (textView != null) {
                textView.setTypeface(m9231);
                this.f1325 = textView;
                view = this.f1325;
                if (view != null) {
                    view.setOnClickListener(this.f1310);
                }
                imageView2 = (ImageView) findViewById(R.id.exo_ffwd);
                TextView textView2 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
                if (imageView2 == null) {
                    imageView2.setImageDrawable(resources.getDrawable(i8, context.getTheme()));
                } else {
                    if (textView2 != null) {
                        textView2.setTypeface(m9231);
                        this.O = textView2;
                        view2 = this.O;
                        if (view2 != null) {
                            view2.setOnClickListener(this.f1310);
                        }
                        imageView3 = (ImageView) findViewById(R.id.exo_repeat_toggle);
                        this.f1317 = imageView3;
                        if (imageView3 != null) {
                            imageView3.setOnClickListener(this.f1310);
                        }
                        imageView4 = (ImageView) findViewById(R.id.exo_shuffle);
                        this.f1318 = imageView4;
                        if (imageView4 != null) {
                            imageView4.setOnClickListener(this.f1310);
                        }
                        this.f1344 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
                        this.f1336 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
                        imageView5 = (ImageView) findViewById(R.id.exo_vr);
                        this.f1315 = imageView5;
                        if (imageView5 != null) {
                            imageView5.setImageDrawable(resources.getDrawable(i12, context.getTheme()));
                            m2368(imageView5, false);
                        }
                        bw1 bw1Var = new bw1(this);
                        this.f1308 = bw1Var;
                        bw1Var.f3463 = z6;
                        boolean z18 = z7;
                        uv1 uv1Var = new uv1(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
                        this.f1307 = uv1Var;
                        this.f1322 = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
                        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
                        this.f1306 = recyclerView;
                        recyclerView.setAdapter(uv1Var);
                        getContext();
                        recyclerView.setLayoutManager(new LinearLayoutManager());
                        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
                        this.f1321 = popupWindow;
                        popupWindow.setOnDismissListener(this.f1310);
                        this.f1348 = true;
                        new hq(getResources());
                        resources.getDrawable(i23, context.getTheme());
                        resources.getDrawable(i16, context.getTheme());
                        resources.getString(R.string.exo_controls_cc_enabled_description);
                        resources.getString(R.string.exo_controls_cc_disabled_description);
                        this.f1329 = new pv1(this, 1);
                        this.f1323 = new pv1(this, 0);
                        this.f1328 = new k9(this, resources.getStringArray(R.array.exo_controls_playback_speeds), f1304);
                        this.f1342 = resources.getDrawable(i22, context.getTheme());
                        resources.getDrawable(i21, context.getTheme());
                        this.f1335 = resources.getDrawable(i13, context.getTheme());
                        this.f1338 = resources.getDrawable(i20, context.getTheme());
                        this.f1340 = resources.getDrawable(i11, context.getTheme());
                        resources.getDrawable(i19, context.getTheme());
                        resources.getDrawable(i18, context.getTheme());
                        resources.getDrawable(i17, context.getTheme());
                        this.f1343 = resources.getDrawable(i24, context.getTheme());
                        this.f1339 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
                        this.f1337 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
                        this.f1345 = resources.getString(R.string.exo_controls_repeat_off_description);
                        resources.getString(R.string.exo_controls_repeat_one_description);
                        resources.getString(R.string.exo_controls_repeat_all_description);
                        resources.getString(R.string.exo_controls_shuffle_on_description);
                        this.f1334 = resources.getString(R.string.exo_controls_shuffle_off_description);
                        bw1Var.m3864((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
                        bw1Var.m3864(this.O, z10);
                        bw1Var.m3864(this.f1325, z4);
                        bw1Var.m3864(imageView10, z2);
                        bw1Var.m3864(imageView11, z3);
                        bw1Var.m3864(imageView4, z8);
                        bw1Var.m3864(imageView, z18);
                        bw1Var.m3864(imageView5, z9);
                        bw1Var.m3864(imageView3, this.f1350 != 0);
                        addOnLayoutChangeListener(new co(this, 2));
                    }
                    imageView2 = null;
                }
                this.O = imageView2;
                view2 = this.O;
                if (view2 != null) {
                }
                imageView3 = (ImageView) findViewById(R.id.exo_repeat_toggle);
                this.f1317 = imageView3;
                if (imageView3 != null) {
                }
                imageView4 = (ImageView) findViewById(R.id.exo_shuffle);
                this.f1318 = imageView4;
                if (imageView4 != null) {
                }
                this.f1344 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
                this.f1336 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
                imageView5 = (ImageView) findViewById(R.id.exo_vr);
                this.f1315 = imageView5;
                if (imageView5 != null) {
                }
                bw1 bw1Var2 = new bw1(this);
                this.f1308 = bw1Var2;
                bw1Var2.f3463 = z6;
                boolean z182 = z7;
                uv1 uv1Var2 = new uv1(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
                this.f1307 = uv1Var2;
                this.f1322 = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
                RecyclerView recyclerView2 = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
                this.f1306 = recyclerView2;
                recyclerView2.setAdapter(uv1Var2);
                getContext();
                recyclerView2.setLayoutManager(new LinearLayoutManager());
                PopupWindow popupWindow2 = new PopupWindow((View) recyclerView2, -2, -2, true);
                this.f1321 = popupWindow2;
                popupWindow2.setOnDismissListener(this.f1310);
                this.f1348 = true;
                new hq(getResources());
                resources.getDrawable(i23, context.getTheme());
                resources.getDrawable(i16, context.getTheme());
                resources.getString(R.string.exo_controls_cc_enabled_description);
                resources.getString(R.string.exo_controls_cc_disabled_description);
                this.f1329 = new pv1(this, 1);
                this.f1323 = new pv1(this, 0);
                this.f1328 = new k9(this, resources.getStringArray(R.array.exo_controls_playback_speeds), f1304);
                this.f1342 = resources.getDrawable(i22, context.getTheme());
                resources.getDrawable(i21, context.getTheme());
                this.f1335 = resources.getDrawable(i13, context.getTheme());
                this.f1338 = resources.getDrawable(i20, context.getTheme());
                this.f1340 = resources.getDrawable(i11, context.getTheme());
                resources.getDrawable(i19, context.getTheme());
                resources.getDrawable(i18, context.getTheme());
                resources.getDrawable(i17, context.getTheme());
                this.f1343 = resources.getDrawable(i24, context.getTheme());
                this.f1339 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
                this.f1337 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
                this.f1345 = resources.getString(R.string.exo_controls_repeat_off_description);
                resources.getString(R.string.exo_controls_repeat_one_description);
                resources.getString(R.string.exo_controls_repeat_all_description);
                resources.getString(R.string.exo_controls_shuffle_on_description);
                this.f1334 = resources.getString(R.string.exo_controls_shuffle_off_description);
                bw1Var2.m3864((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
                bw1Var2.m3864(this.O, z10);
                bw1Var2.m3864(this.f1325, z4);
                bw1Var2.m3864(imageView10, z2);
                bw1Var2.m3864(imageView11, z3);
                bw1Var2.m3864(imageView4, z8);
                bw1Var2.m3864(imageView, z182);
                bw1Var2.m3864(imageView5, z9);
                bw1Var2.m3864(imageView3, this.f1350 != 0);
                addOnLayoutChangeListener(new co(this, 2));
            }
            imageView12 = null;
        }
        this.f1325 = imageView12;
        view = this.f1325;
        if (view != null) {
        }
        imageView2 = (ImageView) findViewById(R.id.exo_ffwd);
        TextView textView22 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
        if (imageView2 == null) {
        }
        this.O = imageView2;
        view2 = this.O;
        if (view2 != null) {
        }
        imageView3 = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.f1317 = imageView3;
        if (imageView3 != null) {
        }
        imageView4 = (ImageView) findViewById(R.id.exo_shuffle);
        this.f1318 = imageView4;
        if (imageView4 != null) {
        }
        this.f1344 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.f1336 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        imageView5 = (ImageView) findViewById(R.id.exo_vr);
        this.f1315 = imageView5;
        if (imageView5 != null) {
        }
        bw1 bw1Var22 = new bw1(this);
        this.f1308 = bw1Var22;
        bw1Var22.f3463 = z6;
        boolean z1822 = z7;
        uv1 uv1Var22 = new uv1(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
        this.f1307 = uv1Var22;
        this.f1322 = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
        RecyclerView recyclerView22 = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
        this.f1306 = recyclerView22;
        recyclerView22.setAdapter(uv1Var22);
        getContext();
        recyclerView22.setLayoutManager(new LinearLayoutManager());
        PopupWindow popupWindow22 = new PopupWindow((View) recyclerView22, -2, -2, true);
        this.f1321 = popupWindow22;
        popupWindow22.setOnDismissListener(this.f1310);
        this.f1348 = true;
        new hq(getResources());
        resources.getDrawable(i23, context.getTheme());
        resources.getDrawable(i16, context.getTheme());
        resources.getString(R.string.exo_controls_cc_enabled_description);
        resources.getString(R.string.exo_controls_cc_disabled_description);
        this.f1329 = new pv1(this, 1);
        this.f1323 = new pv1(this, 0);
        this.f1328 = new k9(this, resources.getStringArray(R.array.exo_controls_playback_speeds), f1304);
        this.f1342 = resources.getDrawable(i22, context.getTheme());
        resources.getDrawable(i21, context.getTheme());
        this.f1335 = resources.getDrawable(i13, context.getTheme());
        this.f1338 = resources.getDrawable(i20, context.getTheme());
        this.f1340 = resources.getDrawable(i11, context.getTheme());
        resources.getDrawable(i19, context.getTheme());
        resources.getDrawable(i18, context.getTheme());
        resources.getDrawable(i17, context.getTheme());
        this.f1343 = resources.getDrawable(i24, context.getTheme());
        this.f1339 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
        this.f1337 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
        this.f1345 = resources.getString(R.string.exo_controls_repeat_off_description);
        resources.getString(R.string.exo_controls_repeat_one_description);
        resources.getString(R.string.exo_controls_repeat_all_description);
        resources.getString(R.string.exo_controls_shuffle_on_description);
        this.f1334 = resources.getString(R.string.exo_controls_shuffle_off_description);
        bw1Var22.m3864((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
        bw1Var22.m3864(this.O, z10);
        bw1Var22.m3864(this.f1325, z4);
        bw1Var22.m3864(imageView10, z2);
        bw1Var22.m3864(imageView11, z3);
        bw1Var22.m3864(imageView4, z8);
        bw1Var22.m3864(imageView, z1822);
        bw1Var22.m3864(imageView5, z9);
        bw1Var22.m3864(imageView3, this.f1350 != 0);
        addOnLayoutChangeListener(new co(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        return super.dispatchKeyEvent(keyEvent);
    }

    public ov1 getPlayer() {
        return null;
    }

    public int getRepeatToggleModes() {
        return this.f1350;
    }

    public boolean getShowShuffleButton() {
        return this.f1308.m3865(this.f1318);
    }

    public boolean getShowSubtitleButton() {
        return this.f1308.m3865(this.f1316);
    }

    public int getShowTimeoutMs() {
        return this.f1331;
    }

    public boolean getShowVrButton() {
        return this.f1308.m3865(this.f1315);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bw1 bw1Var = this.f1308;
        bw1Var.f3461.addOnLayoutChangeListener(bw1Var.f3469);
        this.f1333 = true;
        if (m2375()) {
            bw1Var.m3863();
        }
        m2367();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw1 bw1Var = this.f1308;
        bw1Var.f3461.removeOnLayoutChangeListener(bw1Var.f3469);
        this.f1333 = false;
        removeCallbacks(this.f1341);
        bw1Var.m3861();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        View view = this.f1308.f3460;
        if (view != null) {
            view.layout(0, 0, i4 - i2, i5 - i3);
        }
    }

    public void setAnimationEnabled(boolean z) {
        this.f1308.f3463 = z;
    }

    public void setMediaRouteButtonViewProvider(j83 j83Var) {
        String str;
        View findViewById = findViewById(R.id.exo_media_route_button_placeholder);
        if (findViewById == null) {
            str = "The media route button placeholder is missing.";
        } else {
            if (j83Var == null) {
                findViewById.setVisibility(8);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            if (viewGroup != null) {
                la1 m6205 = j83Var.m6205();
                t80 t80Var = new t80(this, findViewById, viewGroup, 24, false);
                Handler handler = this.f1311;
                Objects.requireNonNull(handler);
                m6205.addListener(new xq0(0, m6205, t80Var), new ta(handler, 1));
                return;
            }
            str = "The media route button placeholder has no parent view.";
        }
        jk.m6318(str);
    }

    public void setOnFullScreenModeChangedListener(rv1 rv1Var) {
        boolean z = rv1Var != null;
        ImageView imageView = this.f1319;
        if (imageView != null) {
            if (z) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        boolean z2 = rv1Var != null;
        ImageView imageView2 = this.f1320;
        if (imageView2 != null) {
            if (z2) {
                imageView2.setVisibility(0);
            } else {
                imageView2.setVisibility(8);
            }
        }
    }

    public void setPlayer(ov1 ov1Var) {
        y21.m9970(Looper.myLooper() == Looper.getMainLooper());
        y21.m9975(ov1Var == null || ov1Var.m7767() == Looper.getMainLooper());
        if (ov1Var != null) {
            ov1Var.m7770();
            m2367();
        }
    }

    public void setProgressUpdateListener(sv1 sv1Var) {
    }

    public void setRepeatToggleModes(int i2) {
        this.f1350 = i2;
        this.f1308.m3864(this.f1317, i2 != 0);
        m2371();
    }

    public void setShowFastForwardButton(boolean z) {
        this.f1308.m3864(this.O, z);
        m2373();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
    }

    public void setShowNextButton(boolean z) {
        this.f1308.m3864(this.f1327, z);
        m2373();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        m2370();
    }

    public void setShowPreviousButton(boolean z) {
        this.f1308.m3864(this.f1326, z);
        m2373();
    }

    public void setShowRewindButton(boolean z) {
        this.f1308.m3864(this.f1325, z);
        m2373();
    }

    public void setShowShuffleButton(boolean z) {
        this.f1308.m3864(this.f1318, z);
        m2366();
    }

    public void setShowSubtitleButton(boolean z) {
        this.f1308.m3864(this.f1316, z);
    }

    public void setShowTimeoutMs(int i2) {
        this.f1331 = i2;
        if (m2375()) {
            this.f1308.m3863();
        }
    }

    public void setShowVrButton(boolean z) {
        this.f1308.m3864(this.f1315, z);
    }

    public void setTimeBarMinUpdateInterval(int i2) {
        int i3 = q23.f11970;
        this.f1349 = Math.max(16, Math.min(i2, 1000));
    }

    public void setTimeBarScrubbingEnabled(boolean z) {
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f1315;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            m2368(imageView, onClickListener != null);
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m2365() {
        RecyclerView recyclerView = this.f1306;
        recyclerView.measure(0, 0);
        int width = getWidth();
        int i2 = this.f1322 << 1;
        int min = Math.min(recyclerView.getMeasuredWidth(), width - i2);
        PopupWindow popupWindow = this.f1321;
        popupWindow.setWidth(min);
        popupWindow.setHeight(Math.min(getHeight() - i2, recyclerView.getMeasuredHeight()));
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m2366() {
        ImageView imageView;
        if (m2369() && this.f1333 && (imageView = this.f1318) != null) {
            boolean m3865 = this.f1308.m3865(imageView);
            m2368(imageView, false);
            if (m3865) {
                imageView.setImageDrawable(this.f1343);
                imageView.setContentDescription(this.f1334);
            }
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2367() {
        m2370();
        m2373();
        m2371();
        m2366();
        pv1 pv1Var = this.f1329;
        pv1Var.getClass();
        List list = Collections.EMPTY_LIST;
        pv1Var.f11861 = list;
        pv1 pv1Var2 = this.f1323;
        pv1Var2.getClass();
        pv1Var2.f11861 = list;
        m2368(this.f1316, pv1Var.getItemCount() > 0);
        this.f1307.getClass();
        m2368(this.f1313, false);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m2368(View view, boolean z) {
        if (view != null) {
            view.setEnabled(z);
            view.setAlpha(z ? this.f1344 : this.f1336);
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m2369() {
        return getVisibility() == 0;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m2370() {
        ImageView imageView;
        if (m2369() && this.f1333 && (imageView = this.f1324) != null) {
            int i2 = q23.f11970;
            imageView.setImageDrawable(this.f1342);
            imageView.setContentDescription(this.f1309.getString(R.string.exo_controls_play_description));
            m2368(imageView, false);
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m2371() {
        ImageView imageView;
        if (m2369() && this.f1333 && (imageView = this.f1317) != null) {
            int i2 = this.f1350;
            m2368(imageView, false);
            if (i2 != 0) {
                imageView.setImageDrawable(this.f1340);
                imageView.setContentDescription(this.f1345);
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m2372(boolean z) {
        if (this.f1332 != z) {
            this.f1332 = z;
            String str = this.f1337;
            Drawable drawable = this.f1338;
            String str2 = this.f1339;
            Drawable drawable2 = this.f1335;
            ImageView imageView = this.f1319;
            if (imageView != null) {
                if (z) {
                    imageView.setImageDrawable(drawable2);
                    imageView.setContentDescription(str2);
                } else {
                    imageView.setImageDrawable(drawable);
                    imageView.setContentDescription(str);
                }
            }
            ImageView imageView2 = this.f1320;
            if (imageView2 != null) {
                if (z) {
                    imageView2.setImageDrawable(drawable2);
                    imageView2.setContentDescription(str2);
                } else {
                    imageView2.setImageDrawable(drawable);
                    imageView2.setContentDescription(str);
                }
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m2373() {
        if (m2369() && this.f1333) {
            m2368(this.f1326, false);
            m2368(this.f1325, false);
            m2368(this.O, false);
            m2368(this.f1327, false);
            zm2 zm2Var = this.f1312;
            if (zm2Var != null) {
                zm2Var.setEnabled(false);
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2374(m mVar, View view) {
        this.f1306.setAdapter(mVar);
        m2365();
        this.f1348 = false;
        PopupWindow popupWindow = this.f1321;
        popupWindow.dismiss();
        this.f1348 = true;
        int width = getWidth() - popupWindow.getWidth();
        int i2 = this.f1322;
        popupWindow.showAsDropDown(view, width - i2, (-popupWindow.getHeight()) - i2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m2375() {
        bw1 bw1Var = this.f1308;
        return bw1Var.f3467 == 0 && bw1Var.f3461.m2369();
    }
}
