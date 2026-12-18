package androidx.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.ui.LegacyPlayerControlView;
import com.turbr00t.idm.R;
import i.an2;
import i.m31;
import i.mw;
import i.ov1;
import i.q23;
import i.r02;
import i.rj1;
import i.w71;
import i.x71;
import i.y21;
import i.y71;
import i.zm2;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class LegacyPlayerControlView extends FrameLayout {

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static final /* synthetic */ int f1270 = 0;
    public final w71 O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final View f1271;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final View f1272;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final View f1273;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final CopyOnWriteArrayList f1274;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final View f1275;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final View f1276;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final View f1277;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public int f1278;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public boolean f1279;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public int f1280;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final float f1281;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final float f1282;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final String f1283;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final Drawable f1284;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final String f1285;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public boolean f1286;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final TextView f1287;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final zm2 f1288;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final View f1289;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final w71 f1290;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final Drawable f1291;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final StringBuilder f1292;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final Formatter f1293;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final ImageView f1294;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final ImageView f1295;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public boolean f1296;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public boolean f1297;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public boolean f1298;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public long f1299;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public long f1300;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public boolean f1301;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public boolean f1302;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public int f1303;

    static {
        rj1.m8835();
    }

    public LegacyPlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [i.w71] */
    /* JADX WARN: Type inference failed for: r5v2, types: [i.w71] */
    public LegacyPlayerControlView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Context context2;
        this.f1280 = 5000;
        final int i3 = 0;
        this.f1303 = 0;
        this.f1278 = m31.DEFAULT_DRAG_ANIMATION_DURATION;
        this.f1299 = -9223372036854775807L;
        final int i4 = 1;
        this.f1302 = true;
        this.f1297 = true;
        this.f1298 = true;
        this.f1296 = true;
        this.f1301 = false;
        int i5 = R.layout.exo_legacy_player_control_view;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, r02.f12645, i2, 0);
            try {
                this.f1280 = obtainStyledAttributes.getInt(19, this.f1280);
                i5 = obtainStyledAttributes.getResourceId(5, R.layout.exo_legacy_player_control_view);
                this.f1303 = obtainStyledAttributes.getInt(8, this.f1303);
                this.f1302 = obtainStyledAttributes.getBoolean(17, this.f1302);
                this.f1297 = obtainStyledAttributes.getBoolean(14, this.f1297);
                this.f1298 = obtainStyledAttributes.getBoolean(16, this.f1298);
                this.f1296 = obtainStyledAttributes.getBoolean(15, this.f1296);
                this.f1301 = obtainStyledAttributes.getBoolean(18, this.f1301);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(20, this.f1278));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f1274 = new CopyOnWriteArrayList();
        new an2();
        StringBuilder sb = new StringBuilder();
        this.f1292 = sb;
        this.f1293 = new Formatter(sb, Locale.getDefault());
        x71 x71Var = new x71(this);
        this.f1290 = new Runnable(this) { // from class: i.w71

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ LegacyPlayerControlView f15590;

            {
                this.f15590 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i6 = i3;
                LegacyPlayerControlView legacyPlayerControlView = this.f15590;
                if (i6 != 0) {
                    legacyPlayerControlView.m2362();
                    return;
                }
                int i7 = LegacyPlayerControlView.f1270;
                zm2 zm2Var = legacyPlayerControlView.f1288;
                if (legacyPlayerControlView.m2363() && legacyPlayerControlView.f1286) {
                    boolean z = 0 != legacyPlayerControlView.f1300;
                    legacyPlayerControlView.f1300 = 0L;
                    TextView textView = legacyPlayerControlView.f1287;
                    if (textView != null && !legacyPlayerControlView.f1279 && z) {
                        textView.setText(q23.m8334(legacyPlayerControlView.f1292, legacyPlayerControlView.f1293, 0L));
                    }
                    if (zm2Var != null) {
                        zm2Var.setPosition(0L);
                        zm2Var.setBufferedPosition(0L);
                    }
                    legacyPlayerControlView.removeCallbacks(legacyPlayerControlView.f1290);
                }
            }
        };
        this.O = new Runnable(this) { // from class: i.w71

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ LegacyPlayerControlView f15590;

            {
                this.f15590 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i6 = i4;
                LegacyPlayerControlView legacyPlayerControlView = this.f15590;
                if (i6 != 0) {
                    legacyPlayerControlView.m2362();
                    return;
                }
                int i7 = LegacyPlayerControlView.f1270;
                zm2 zm2Var = legacyPlayerControlView.f1288;
                if (legacyPlayerControlView.m2363() && legacyPlayerControlView.f1286) {
                    boolean z = 0 != legacyPlayerControlView.f1300;
                    legacyPlayerControlView.f1300 = 0L;
                    TextView textView = legacyPlayerControlView.f1287;
                    if (textView != null && !legacyPlayerControlView.f1279 && z) {
                        textView.setText(q23.m8334(legacyPlayerControlView.f1292, legacyPlayerControlView.f1293, 0L));
                    }
                    if (zm2Var != null) {
                        zm2Var.setPosition(0L);
                        zm2Var.setBufferedPosition(0L);
                    }
                    legacyPlayerControlView.removeCallbacks(legacyPlayerControlView.f1290);
                }
            }
        };
        LayoutInflater.from(context).inflate(i5, this);
        setDescendantFocusability(262144);
        zm2 zm2Var = (zm2) findViewById(R.id.exo_progress);
        View findViewById = findViewById(R.id.exo_progress_placeholder);
        if (zm2Var != null) {
            this.f1288 = zm2Var;
            context2 = context;
        } else if (findViewById != null) {
            context2 = context;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context2, null, 0, attributeSet, 0);
            defaultTimeBar.setId(R.id.exo_progress);
            defaultTimeBar.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(defaultTimeBar, indexOfChild);
            this.f1288 = defaultTimeBar;
            zm2Var = defaultTimeBar;
        } else {
            context2 = context;
            zm2Var = null;
            this.f1288 = null;
        }
        this.f1287 = (TextView) findViewById(R.id.exo_position);
        if (zm2Var != null) {
            ((DefaultTimeBar) zm2Var).f1249.add(x71Var);
        }
        View findViewById2 = findViewById(R.id.exo_play);
        this.f1276 = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(x71Var);
        }
        View findViewById3 = findViewById(R.id.exo_pause);
        this.f1271 = findViewById3;
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(x71Var);
        }
        View findViewById4 = findViewById(R.id.exo_prev);
        this.f1275 = findViewById4;
        if (findViewById4 != null) {
            findViewById4.setOnClickListener(x71Var);
        }
        View findViewById5 = findViewById(R.id.exo_next);
        this.f1277 = findViewById5;
        if (findViewById5 != null) {
            findViewById5.setOnClickListener(x71Var);
        }
        View findViewById6 = findViewById(R.id.exo_rew);
        this.f1273 = findViewById6;
        if (findViewById6 != null) {
            findViewById6.setOnClickListener(x71Var);
        }
        View findViewById7 = findViewById(R.id.exo_ffwd);
        this.f1272 = findViewById7;
        if (findViewById7 != null) {
            findViewById7.setOnClickListener(x71Var);
        }
        ImageView imageView = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.f1294 = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(x71Var);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_shuffle);
        this.f1295 = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(x71Var);
        }
        View findViewById8 = findViewById(R.id.exo_vr);
        this.f1289 = findViewById8;
        setShowVrButton(false);
        m2358(findViewById8, false, false);
        Resources resources = context2.getResources();
        this.f1281 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.f1282 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.f1291 = resources.getDrawable(R.drawable.exo_legacy_controls_repeat_off, context2.getTheme());
        resources.getDrawable(R.drawable.exo_legacy_controls_repeat_one, context2.getTheme());
        resources.getDrawable(R.drawable.exo_legacy_controls_repeat_all, context2.getTheme());
        resources.getDrawable(R.drawable.exo_legacy_controls_shuffle_on, context2.getTheme());
        this.f1284 = resources.getDrawable(R.drawable.exo_legacy_controls_shuffle_off, context2.getTheme());
        this.f1283 = resources.getString(R.string.exo_controls_repeat_off_description);
        resources.getString(R.string.exo_controls_repeat_one_description);
        resources.getString(R.string.exo_controls_repeat_all_description);
        resources.getString(R.string.exo_controls_shuffle_on_description);
        this.f1285 = resources.getString(R.string.exo_controls_shuffle_off_description);
        this.f1300 = -9223372036854775807L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.O);
        } else if (motionEvent.getAction() == 1) {
            m2361();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public ov1 getPlayer() {
        return null;
    }

    public int getRepeatToggleModes() {
        return this.f1303;
    }

    public boolean getShowShuffleButton() {
        return this.f1301;
    }

    public int getShowTimeoutMs() {
        return this.f1280;
    }

    public boolean getShowVrButton() {
        View view = this.f1289;
        return view != null && view.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1286 = true;
        long j = this.f1299;
        if (j != -9223372036854775807L) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                m2362();
            } else {
                postDelayed(this.O, uptimeMillis);
            }
        } else if (m2363()) {
            m2361();
        }
        m2357();
        m2356();
        m2359();
        m2360();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1286 = false;
        removeCallbacks(this.f1290);
        removeCallbacks(this.O);
    }

    public void setPlayer(ov1 ov1Var) {
        y21.m9970(Looper.myLooper() == Looper.getMainLooper());
        y21.m9975(ov1Var == null || ov1Var.m7767() == Looper.getMainLooper());
        if (ov1Var != null) {
            ov1Var.m7770();
            m2357();
            m2356();
            m2359();
            m2360();
        }
    }

    public void setProgressUpdateListener(y71 y71Var) {
    }

    public void setRepeatToggleModes(int i2) {
        this.f1303 = i2;
        m2359();
    }

    public void setShowFastForwardButton(boolean z) {
        this.f1297 = z;
        m2356();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
    }

    public void setShowNextButton(boolean z) {
        this.f1296 = z;
        m2356();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        m2357();
    }

    public void setShowPreviousButton(boolean z) {
        this.f1298 = z;
        m2356();
    }

    public void setShowRewindButton(boolean z) {
        this.f1302 = z;
        m2356();
    }

    public void setShowShuffleButton(boolean z) {
        this.f1301 = z;
        m2360();
    }

    public void setShowTimeoutMs(int i2) {
        this.f1280 = i2;
        if (m2363()) {
            m2361();
        }
    }

    public void setShowVrButton(boolean z) {
        View view = this.f1289;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i2) {
        int i3 = q23.f11970;
        this.f1278 = Math.max(16, Math.min(i2, 1000));
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f1289;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m2358(view, getShowVrButton(), onClickListener != null);
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2356() {
        if (m2363() && this.f1286) {
            m2358(this.f1275, this.f1298, false);
            m2358(this.f1273, this.f1302, false);
            m2358(this.f1272, this.f1297, false);
            m2358(this.f1277, this.f1296, false);
            zm2 zm2Var = this.f1288;
            if (zm2Var != null) {
                zm2Var.setEnabled(false);
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m2357() {
        boolean z;
        if (m2363() && this.f1286) {
            int i2 = q23.f11970;
            View view = this.f1276;
            boolean z2 = false;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.f1271;
            if (view2 != null) {
                z2 = view2.isFocused();
                z = view2.isAccessibilityFocused();
                view2.setVisibility(8);
            } else {
                z = false;
            }
            if (z2 && view != null) {
                view.requestFocus();
            }
            if (!z || view == null) {
                return;
            }
            view.sendAccessibilityEvent(8);
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2358(View view, boolean z, boolean z2) {
        if (view != null) {
            view.setEnabled(z2);
            view.setAlpha(z2 ? this.f1281 : this.f1282);
            view.setVisibility(z ? 0 : 8);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m2359() {
        ImageView imageView;
        if (m2363() && this.f1286 && (imageView = this.f1294) != null) {
            if (this.f1303 == 0) {
                m2358(imageView, false, false);
                return;
            }
            m2358(imageView, true, false);
            imageView.setImageDrawable(this.f1291);
            imageView.setContentDescription(this.f1283);
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m2360() {
        ImageView imageView;
        if (m2363() && this.f1286 && (imageView = this.f1295) != null) {
            if (!this.f1301) {
                m2358(imageView, false, false);
                return;
            }
            m2358(imageView, true, false);
            imageView.setImageDrawable(this.f1284);
            imageView.setContentDescription(this.f1285);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2361() {
        w71 w71Var = this.O;
        removeCallbacks(w71Var);
        if (this.f1280 <= 0) {
            this.f1299 = -9223372036854775807L;
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.f1280;
        this.f1299 = uptimeMillis + j;
        if (this.f1286) {
            postDelayed(w71Var, j);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2362() {
        if (m2363()) {
            setVisibility(8);
            Iterator it = this.f1274.iterator();
            if (!it.hasNext()) {
                removeCallbacks(this.f1290);
                removeCallbacks(this.O);
                this.f1299 = -9223372036854775807L;
            } else if (it.next() != null) {
                mw.m7332();
            } else {
                getVisibility();
                throw null;
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m2363() {
        return getVisibility() == 0;
    }
}
