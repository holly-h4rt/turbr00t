package i;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.ToolbarWidgetWrapper;
import androidx.constraintlayout.helper.widget.Carousel;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.codetroopers.betterpickers.numberpicker.NumberPickerErrorTextView;
import com.codetroopers.betterpickers.radialtimepicker.RadialPickerLayout;
import com.turbr00t.idm.R;
import idm.internet.download.manager.BannerView;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zh1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17317;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f17318;

    public /* synthetic */ zh1(Object obj, int i2) {
        this.f17317 = i2;
        this.f17318 = obj;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m10364() {
        am2 m5178;
        am2 m51782;
        em2 em2Var = (em2) this.f17318;
        synchronized (em2Var) {
            em2Var.f5142++;
            m5178 = em2Var.m5178();
        }
        if (m5178 != null) {
            Thread currentThread = Thread.currentThread();
            String name = currentThread.getName();
            while (true) {
                try {
                    currentThread.setName(m5178.f2789);
                    Logger logger = ((em2) this.f17318).f5144;
                    m5178.f2790.getClass();
                    Level level = Level.FINE;
                    long mo3521 = m5178.mo3521();
                    em2 em2Var2 = (em2) this.f17318;
                    synchronized (em2Var2) {
                        em2.m5175(em2Var2, m5178, mo3521, true);
                        m51782 = em2Var2.m5178();
                    }
                    if (m51782 == null) {
                        break;
                    } else {
                        m5178 = m51782;
                    }
                } catch (Throwable th) {
                    try {
                        em2 em2Var3 = (em2) this.f17318;
                        synchronized (em2Var3) {
                            em2.m5175(em2Var3, m5178, -1L, false);
                            if (!(th instanceof InterruptedException)) {
                                throw th;
                            }
                            Thread.currentThread().interrupt();
                        }
                    } finally {
                        currentThread.setName(name);
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x041e  */
    /* JADX WARN: Type inference failed for: r5v52, types: [i.c83, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v56, types: [i.h83, java.lang.Object] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String format;
        View view;
        int i2;
        int i3;
        androidx.recyclerview.widget.y yVar;
        Object obj;
        k43 k43Var;
        Interpolator interpolator;
        int i4 = 2;
        int i5 = 0;
        try {
            switch (this.f17317) {
                case 0:
                    mi1 mi1Var = (mi1) this.f17318;
                    ei1 ei1Var = mi1Var.f9647;
                    TextView textView = mi1Var.f9654;
                    if (textView != null) {
                        NumberFormat numberFormat = ei1Var.progressPercentFormat;
                        ProgressBar progressBar = mi1Var.f9656;
                        float progress = progressBar == null ? -1 : progressBar.getProgress();
                        textView.setText(numberFormat.format(progress / (mi1Var.f9656 == null ? -1 : r7.getMax())));
                    }
                    TextView textView2 = mi1Var.f9655;
                    if (textView2 != null) {
                        if (ei1Var.showProgressInSizeFormat) {
                            format = String.format("%1s/%2s", d43.m4704(mi1Var.f9656 == null ? -1 : r5.getProgress(), "KB", 1, false), d43.m4704(mi1Var.f9656 != null ? r1.getMax() : -1, "KB", 1, false));
                        } else {
                            String str = ei1Var.progressNumberFormat;
                            ProgressBar progressBar2 = mi1Var.f9656;
                            Integer valueOf = Integer.valueOf(progressBar2 == null ? -1 : progressBar2.getProgress());
                            ProgressBar progressBar3 = mi1Var.f9656;
                            format = String.format(str, valueOf, Integer.valueOf(progressBar3 != null ? progressBar3.getMax() : -1));
                        }
                        textView2.setText(format);
                        return;
                    }
                    return;
                case 1:
                    ka1 ka1Var = (ka1) this.f17318;
                    View view2 = ka1Var.f8306;
                    dc dcVar = ka1Var.f8303;
                    if (ka1Var.f8310) {
                        if (ka1Var.f8312) {
                            ka1Var.f8312 = false;
                            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                            dcVar.f4332 = currentAnimationTimeMillis;
                            dcVar.f4336 = -1L;
                            dcVar.f4333 = currentAnimationTimeMillis;
                            dcVar.f4337 = 0.5f;
                        }
                        if ((dcVar.f4336 > 0 && AnimationUtils.currentAnimationTimeMillis() > dcVar.f4336 + dcVar.f4335) || !ka1Var.m6488()) {
                            ka1Var.f8310 = false;
                            return;
                        }
                        if (ka1Var.f8313) {
                            ka1Var.f8313 = false;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                            view2.onTouchEvent(obtain);
                            obtain.recycle();
                        }
                        if (dcVar.f4333 == 0) {
                            jw0.m6363("Cannot compute scroll delta before calling start()");
                            return;
                        }
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float m4807 = dcVar.m4807(currentAnimationTimeMillis2);
                        long j = currentAnimationTimeMillis2 - dcVar.f4333;
                        dcVar.f4333 = currentAnimationTimeMillis2;
                        ka1Var.f8311.scrollListBy((int) (((float) j) * ((m4807 * 4.0f) + ((-4.0f) * m4807 * m4807)) * dcVar.f4334));
                        u53 u53Var = i63.f7043;
                        view2.postOnAnimation(this);
                        return;
                    }
                    return;
                case 2:
                    BannerView bannerView = (BannerView) ((fg) this.f17318).f5586;
                    long j2 = bannerView.f17570 + 1;
                    bannerView.f17570 = j2;
                    long j3 = j2 % 10;
                    if (j3 == 0) {
                        bannerView.f17572.setVisibility(8);
                        bannerView.f17574.setVisibility(8);
                        bannerView.f17575.setVisibility(8);
                        bannerView.f17573.setVisibility(8);
                        return;
                    }
                    if (j3 == 1) {
                        bannerView.f17572.setVisibility(0);
                        return;
                    }
                    if (j3 == 2) {
                        view = bannerView.f17574;
                    } else if (j3 == 3) {
                        view = bannerView.f17575;
                    } else if (j3 != 4) {
                        return;
                    } else {
                        view = bannerView.f17573;
                    }
                    view.setVisibility(0);
                    return;
                case 3:
                    ((Carousel) this.f17318).O.setProgress(0.0f);
                    throw null;
                case 4:
                    androidx.fragment.app.g gVar = (androidx.fragment.app.g) this.f17318;
                    androidx.fragment.app.g.access$100(gVar).onDismiss(androidx.fragment.app.g.access$000(gVar));
                    return;
                case 5:
                    ib0 ib0Var = (ib0) this.f17318;
                    List list = ib0Var.f7197;
                    mi1 mi1Var2 = ib0Var.f7166;
                    Downloader downloader = ib0Var.f7190;
                    TextView textView3 = ib0Var.f7196;
                    if (mi1Var2.isShowing()) {
                        ib0Var.f7183.setEnabled(true);
                        ib0Var.f7179.setEnabled(true);
                        ib0Var.f7191.setVisibility(8);
                        textView3.setText("");
                        textView3.setTag("");
                        textView3.setVisibility(8);
                        ib0Var.f7187.setVisibility(8);
                        ib0Var.f7188.setVisibility(8);
                        View view3 = ib0Var.f7195;
                        View view4 = ib0Var.f7189;
                        DownloadInfo downloadInfo = ib0Var.f7165;
                        ThreadInfo threadInfo = list.size() > 0 ? (ThreadInfo) list.get(0) : null;
                        int i6 = Downloader.f17708;
                        downloader.m10704(view3, view4, downloadInfo, threadInfo);
                        mi1Var2.m7278(downloader.getString(R.string.connect));
                        mi1Var2.m7277(downloader.getString(R.string.add));
                        return;
                    }
                    return;
                case 6:
                    while (!((qc0) this.f17318).f12196 && ((qc0) this.f17318).m8448() && !((qc0) this.f17318).f12215.get() && !((qc0) this.f17318).f12214.get() && !((qc0) this.f17318).f12212.get()) {
                        try {
                            synchronized (((qc0) this.f17318).f12205) {
                                try {
                                    ((qc0) this.f17318).f12205.wait(10000L);
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                    return;
                                }
                            }
                            if (!((qc0) this.f17318).f12196 && !((qc0) this.f17318).f12214.get() && !((qc0) this.f17318).f12212.get() && !((qc0) this.f17318).f12215.get()) {
                                ((qc0) this.f17318).m8404();
                                ((qc0) this.f17318).m8458();
                            }
                        } catch (Throwable unused2) {
                            continue;
                        }
                    }
                    return;
                case 7:
                    p6 p6Var = (p6) this.f17318;
                    p6Var.m8071(true);
                    p6Var.invalidateSelf();
                    return;
                case 8:
                    ti0 ti0Var = (ti0) this.f17318;
                    ValueAnimator valueAnimator = ti0Var.f14118;
                    int i7 = ti0Var.f14116;
                    if (i7 == 1) {
                        valueAnimator.cancel();
                    } else if (i7 != 2) {
                        return;
                    }
                    ti0Var.f14116 = 3;
                    valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                    valueAnimator.setDuration(500L);
                    valueAnimator.start();
                    return;
                case 9:
                    lk0 lk0Var = (lk0) this.f17318;
                    Context context = lk0Var.getContext();
                    if (context != null) {
                        lk0Var.f9020.m9800(1);
                        lk0Var.f9020.m9798(context.getString(R.string.fingerprint_dialog_touch_sensor));
                        return;
                    }
                    return;
                case 10:
                    ((androidx.fragment.app.f) this.f17318).m2304();
                    return;
                case 11:
                    ((FragmentManager) this.f17318).execPendingActions(true);
                    return;
                case 12:
                    q31 q31Var = (q31) this.f17318;
                    if (q31Var.f11999 != null) {
                        long currentTimeMillis = System.currentTimeMillis();
                        long j4 = q31Var.O;
                        long j5 = j4 != Long.MIN_VALUE ? currentTimeMillis - j4 : 0L;
                        androidx.recyclerview.widget.r layoutManager = q31Var.f11982.getLayoutManager();
                        Rect rect = q31Var.f12003;
                        if (rect == null) {
                            rect = new Rect();
                            q31Var.f12003 = rect;
                        }
                        layoutManager.calculateItemDecorationsForChild(q31Var.f11999.itemView, rect);
                        if (layoutManager.canScrollHorizontally()) {
                            int i8 = (int) (q31Var.f11994 + q31Var.f11996);
                            int paddingLeft = (i8 - q31Var.f12003.left) - q31Var.f11982.getPaddingLeft();
                            float f = q31Var.f11996;
                            if ((f < 0.0f && paddingLeft < 0) || (f > 0.0f && (paddingLeft = ((q31Var.f11999.itemView.getWidth() + i8) + q31Var.f12003.right) - (q31Var.f11982.getWidth() - q31Var.f11982.getPaddingRight())) > 0)) {
                                i2 = paddingLeft;
                                if (layoutManager.canScrollVertically()) {
                                    int i9 = (int) (q31Var.f11986 + q31Var.f11993);
                                    int paddingTop = (i9 - q31Var.f12003.top) - q31Var.f11982.getPaddingTop();
                                    float f2 = q31Var.f11993;
                                    if ((f2 < 0.0f && paddingTop < 0) || (f2 > 0.0f && (paddingTop = ((q31Var.f11999.itemView.getHeight() + i9) + q31Var.f12003.bottom) - (q31Var.f11982.getHeight() - q31Var.f11982.getPaddingBottom())) > 0)) {
                                        i5 = paddingTop;
                                    }
                                }
                                if (i2 != 0) {
                                    i2 = q31Var.f11984.interpolateOutOfBoundsScroll(q31Var.f11982, q31Var.f11999.itemView.getWidth(), i2, q31Var.f11982.getWidth(), j5);
                                }
                                i3 = i2;
                                if (i5 != 0) {
                                    i5 = q31Var.f11984.interpolateOutOfBoundsScroll(q31Var.f11982, q31Var.f11999.itemView.getHeight(), i5, q31Var.f11982.getHeight(), j5);
                                }
                                if (i3 != 0 && i5 == 0) {
                                    q31Var.O = Long.MIN_VALUE;
                                    return;
                                }
                                if (q31Var.O == Long.MIN_VALUE) {
                                    q31Var.O = currentTimeMillis;
                                }
                                q31Var.f11982.scrollBy(i3, i5);
                                yVar = q31Var.f11999;
                                if (yVar != null) {
                                    q31Var.m8337(yVar);
                                }
                                q31Var.f11982.removeCallbacks(q31Var.f11983);
                                RecyclerView recyclerView = q31Var.f11982;
                                u53 u53Var2 = i63.f7043;
                                recyclerView.postOnAnimation(this);
                                return;
                            }
                        }
                        i2 = 0;
                        if (layoutManager.canScrollVertically()) {
                        }
                        if (i2 != 0) {
                        }
                        i3 = i2;
                        if (i5 != 0) {
                        }
                        if (i3 != 0) {
                        }
                        if (q31Var.O == Long.MIN_VALUE) {
                        }
                        q31Var.f11982.scrollBy(i3, i5);
                        yVar = q31Var.f11999;
                        if (yVar != null) {
                        }
                        q31Var.f11982.removeCallbacks(q31Var.f11983);
                        RecyclerView recyclerView2 = q31Var.f11982;
                        u53 u53Var22 = i63.f7043;
                        recyclerView2.postOnAnimation(this);
                        return;
                    }
                    return;
                case 13:
                    synchronized (((wa1) this.f17318).f15679) {
                        obj = ((wa1) this.f17318).f15672;
                        ((wa1) this.f17318).f15672 = wa1.f15670;
                    }
                    ((wa1) this.f17318).mo8841(obj);
                    return;
                case 14:
                    try {
                        ((MainActivity) ((rr) this.f17318).f13003).m10797(true);
                        MainActivity mainActivity = (MainActivity) ((rr) this.f17318).f13003;
                        mainActivity.f17895.m10972(mainActivity.f17915, mainActivity.f17914, mainActivity.f17907, ((MainActivity) ((rr) this.f17318).f13003).f17909, false);
                    } catch (Throwable unused3) {
                    }
                    MainActivity mainActivity2 = (MainActivity) ((rr) this.f17318).f13003;
                    int i10 = MainActivity.f17890;
                    try {
                        p7.m8078().m8117(new mc1(mainActivity2, 5));
                    } catch (Throwable unused4) {
                    }
                    ((AtomicLong) ((rr) this.f17318).f13007).set(System.currentTimeMillis());
                    return;
                case 15:
                    ((ViewGroup) this.f17318).setNestedScrollingEnabled(true);
                    return;
                case 16:
                    NumberPickerErrorTextView numberPickerErrorTextView = (NumberPickerErrorTextView) this.f17318;
                    numberPickerErrorTextView.f1963.removeCallbacks(numberPickerErrorTextView.f1962);
                    Animation loadAnimation = AnimationUtils.loadAnimation(numberPickerErrorTextView.getContext(), android.R.anim.fade_out);
                    loadAnimation.setAnimationListener(new vk2(i4, numberPickerErrorTextView));
                    numberPickerErrorTextView.startAnimation(loadAnimation);
                    return;
                case 17:
                    ir1 ir1Var = (ir1) this.f17318;
                    ir1Var.f7406.onSubscribe(new hr1(null, ir1Var));
                    return;
                case 18:
                    RadialPickerLayout radialPickerLayout = (RadialPickerLayout) this.f17318;
                    r5 r5Var = radialPickerLayout.f1992;
                    r5Var.setAmOrPmPressed(radialPickerLayout.f1982);
                    r5Var.invalidate();
                    return;
                case 19:
                    ((StaggeredGridLayoutManager) this.f17318).m2449();
                    return;
                case 20:
                    int[] iArr = new int[2];
                    xl2 xl2Var = (xl2) this.f17318;
                    ViewGroup viewGroup = xl2Var.f16330;
                    yl2 yl2Var = xl2Var.f16328;
                    Rect rect2 = yl2Var.O;
                    Rect rect3 = xl2Var.f16329.f14172;
                    if (rect3 == null) {
                        jk.m6318("Requesting bounds that are not set! Make sure your target is ready");
                        return;
                    }
                    rect2.set(rect3);
                    yl2Var.getLocationOnScreen(iArr);
                    yl2Var.O.offset(-iArr[0], -iArr[1]);
                    if (viewGroup != null) {
                        WindowManager windowManager = (WindowManager) xl2Var.f16332.getSystemService("window");
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                        Rect rect4 = new Rect();
                        viewGroup.getWindowVisibleDisplayFrame(rect4);
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationInWindow(iArr2);
                        int i11 = iArr2[1];
                        rect4.top = i11;
                        int height = viewGroup.getHeight() + i11;
                        rect4.bottom = height;
                        boolean z = xl2Var.f16331;
                        int i12 = rect4.top;
                        if (z) {
                            yl2Var.f16880 = Math.max(0, i12);
                            yl2Var.f16883 = Math.min(rect4.bottom, displayMetrics.heightPixels);
                        } else {
                            yl2Var.f16880 = i12;
                            yl2Var.f16883 = height;
                        }
                    }
                    Drawable drawable = yl2Var.f16848.f14174;
                    if (!yl2Var.f16871 || drawable == null) {
                        yl2Var.f16884 = null;
                    } else if (yl2Var.f16884 == null) {
                        yl2Var.f16884 = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(yl2Var.f16884);
                        drawable.setColorFilter(new PorterDuffColorFilter(yl2Var.f16842.getColor(), PorterDuff.Mode.SRC_ATOP));
                        drawable.draw(canvas);
                        drawable.setColorFilter(null);
                    }
                    yl2Var.requestFocus();
                    yl2Var.f16860 = yl2Var.getTextBounds();
                    int[] outerCircleCenterPoint = yl2Var.getOuterCircleCenterPoint();
                    yl2Var.f16863 = outerCircleCenterPoint;
                    int i13 = outerCircleCenterPoint[0];
                    int i14 = outerCircleCenterPoint[1];
                    Rect rect5 = yl2Var.f16860;
                    Rect rect6 = yl2Var.O;
                    int centerX = rect6.centerX();
                    int centerY = rect6.centerY();
                    Rect rect7 = new Rect(centerX, centerY, centerX, centerY);
                    int i15 = -((int) (yl2Var.f16829 * 1.1f));
                    rect7.inset(i15, i15);
                    yl2Var.f16862 = Math.max(yl2.m10150(rect5, i13, i14), yl2.m10150(rect7, i13, i14)) + yl2Var.f16846;
                    if (yl2Var.f16865) {
                        return;
                    }
                    yl2Var.f16835 = false;
                    yl2Var.f16878.start();
                    yl2Var.f16865 = true;
                    return;
                case 21:
                    m10364();
                    return;
                case 22:
                    qq2 qq2Var = (qq2) this.f17318;
                    Window.Callback callback = qq2Var.f12434;
                    ToolbarWidgetWrapper toolbarWidgetWrapper = qq2Var.f12435;
                    if (!qq2Var.f12429) {
                        toolbarWidgetWrapper.setMenuCallbacks(new rd0(qq2Var), new pq2(qq2Var));
                        qq2Var.f12429 = true;
                    }
                    Menu menu = toolbarWidgetWrapper.getMenu();
                    tk1 tk1Var = menu instanceof tk1 ? (tk1) menu : null;
                    if (tk1Var != null) {
                        tk1Var.stopDispatchingItemsChanged();
                    }
                    try {
                        menu.clear();
                        if (!callback.onCreatePanelMenu(0, menu) || !callback.onPreparePanel(0, null, menu)) {
                            menu.clear();
                        }
                        if (tk1Var != null) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        if (tk1Var != null) {
                            tk1Var.startDispatchingItemsChanged();
                        }
                    }
                case 23:
                    kr2 kr2Var = (kr2) this.f17318;
                    AtomicBoolean atomicBoolean = kr2Var.f8550;
                    try {
                        if (!atomicBoolean.get() && kr2Var.swig() != null && kr2Var.isRunning()) {
                            kr2Var.postTorrentUpdates();
                        }
                    } catch (Throwable unused5) {
                        if (atomicBoolean.get()) {
                            return;
                        }
                    }
                    if (atomicBoolean.get()) {
                        return;
                    }
                    kr2Var.m6616().postDelayed(this, 1000L);
                    return;
                case 24:
                    ((l63) this.f17318).m6688(0);
                    return;
                case 25:
                    ViewPager viewPager = (ViewPager) this.f17318;
                    viewPager.setScrollState(0);
                    viewPager.populate();
                    return;
                case 26:
                    d83 d83Var = (d83) this.f17318;
                    a83 a83Var = d83Var.f4288;
                    k43Var = new k43();
                    k43Var.mo6466(1.0f);
                    ArrayList arrayList = d83Var.f4285;
                    ArrayList arrayList2 = (ArrayList) arrayList.clone();
                    arrayList.clear();
                    int size = arrayList2.size();
                    int i16 = 0;
                    for (int i17 = 0; i17 < size; i17++) {
                        i16 |= ((b83) arrayList2.get(i17)).f3072;
                    }
                    HashMap hashMap = d83Var.f4281;
                    ?? obj2 = new Object();
                    obj2.f3606 = i16;
                    obj2.f3605 = arrayList2;
                    hashMap.put(k43Var, obj2);
                    k43Var.m6475(a83Var);
                    k43Var.m3348(a83Var);
                    if (d83Var.f4284) {
                        k43Var.mo3345(d83Var.f4290);
                    }
                    if (d83Var.f4283) {
                        interpolator = d83Var.f4282;
                        k43Var.m6467(interpolator);
                    }
                    k43Var.m6477(false);
                    return;
                default:
                    i83 i83Var = (i83) this.f17318;
                    a83 a83Var2 = i83Var.f7086;
                    k43Var = new k43();
                    k43Var.mo6466(1.0f);
                    ArrayList arrayList3 = i83Var.f7087;
                    ArrayList arrayList4 = (ArrayList) arrayList3.clone();
                    arrayList3.clear();
                    int size2 = arrayList4.size();
                    int i18 = 0;
                    for (int i19 = 0; i19 < size2; i19++) {
                        i18 |= ((g83) arrayList4.get(i19)).f5999;
                    }
                    HashMap hashMap2 = i83Var.f7082;
                    ?? obj3 = new Object();
                    obj3.f6517 = i18;
                    obj3.f6516 = arrayList4;
                    hashMap2.put(k43Var, obj3);
                    k43Var.m6475(a83Var2);
                    k43Var.m3348(a83Var2);
                    if (i83Var.f7083) {
                        k43Var.mo3345(i83Var.f7085);
                    }
                    if (i83Var.f7088) {
                        interpolator = i83Var.f7084;
                        k43Var.m6467(interpolator);
                    }
                    k43Var.m6477(false);
                    return;
            }
        } catch (Throwable unused6) {
        }
    }
}
