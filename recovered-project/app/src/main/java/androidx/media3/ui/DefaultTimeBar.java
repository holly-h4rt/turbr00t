package androidx.media3.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import i.n1;
import i.n20;
import i.q23;
import i.r02;
import i.y21;
import i.ym2;
import i.zm2;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DefaultTimeBar extends View implements zm2 {

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static final /* synthetic */ int f1233 = 0;
    public final int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Paint f1234;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final Paint f1235;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final Paint f1236;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Rect f1237;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Rect f1238;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Rect f1239;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Rect f1240;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public int f1241;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final Point f1242;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final float f1243;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final StringBuilder f1244;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final Formatter f1245;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final int f1246;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final int f1247;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final n1 f1248;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final CopyOnWriteArraySet f1249;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final Drawable f1250;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final int f1251;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final Paint f1252;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final int f1253;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final int f1254;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final int f1255;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final int f1256;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Paint f1257;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final Paint f1258;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public long f1259;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public long f1260;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public long f1261;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public float f1262;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public Rect f1263;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final ValueAnimator f1264;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public boolean f1265;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public long f1266;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public boolean f1267;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public int f1268;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public long f1269;

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, attributeSet, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i2, AttributeSet attributeSet2, int i3) {
        super(context, attributeSet, i2);
        this.f1237 = new Rect();
        this.f1238 = new Rect();
        this.f1240 = new Rect();
        this.f1239 = new Rect();
        Paint paint = new Paint();
        this.f1234 = paint;
        Paint paint2 = new Paint();
        this.f1235 = paint2;
        Paint paint3 = new Paint();
        this.f1236 = paint3;
        Paint paint4 = new Paint();
        this.f1257 = paint4;
        Paint paint5 = new Paint();
        this.f1258 = paint5;
        Paint paint6 = new Paint();
        this.f1252 = paint6;
        paint6.setAntiAlias(true);
        this.f1249 = new CopyOnWriteArraySet();
        this.f1242 = new Point();
        float f = context.getResources().getDisplayMetrics().density;
        this.f1243 = f;
        this.f1247 = m2350(f, -50);
        int m2350 = m2350(f, 4);
        int m23502 = m2350(f, 26);
        int m23503 = m2350(f, 4);
        int m23504 = m2350(f, 12);
        int m23505 = m2350(f, 0);
        int m23506 = m2350(f, 16);
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, r02.f12643, i2, i3);
            try {
                Drawable drawable = obtainStyledAttributes.getDrawable(10);
                this.f1250 = drawable;
                if (drawable != null) {
                    drawable.setLayoutDirection(getLayoutDirection());
                    m23502 = Math.max(drawable.getMinimumHeight(), m23502);
                }
                this.f1251 = obtainStyledAttributes.getDimensionPixelSize(3, m2350);
                this.f1255 = obtainStyledAttributes.getDimensionPixelSize(12, m23502);
                this.f1256 = obtainStyledAttributes.getInt(2, 0);
                obtainStyledAttributes.getDimensionPixelSize(1, m23503);
                m23504 = obtainStyledAttributes.getDimensionPixelSize(11, m23504);
                this.f1253 = m23504;
                m23505 = obtainStyledAttributes.getDimensionPixelSize(8, m23505);
                this.O = m23505;
                m23506 = obtainStyledAttributes.getDimensionPixelSize(9, m23506);
                this.f1254 = m23506;
                int i4 = obtainStyledAttributes.getInt(6, -1);
                int i5 = obtainStyledAttributes.getInt(7, -1);
                int i6 = obtainStyledAttributes.getInt(4, -855638017);
                int i7 = obtainStyledAttributes.getInt(13, 872415231);
                int i8 = obtainStyledAttributes.getInt(0, -1291845888);
                int i9 = obtainStyledAttributes.getInt(5, 872414976);
                paint.setColor(i4);
                paint6.setColor(i5);
                paint2.setColor(i6);
                paint3.setColor(i7);
                paint4.setColor(i8);
                paint5.setColor(i9);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.f1251 = m2350;
            this.f1255 = m23502;
            this.f1256 = 0;
            this.f1253 = m23504;
            this.O = m23505;
            this.f1254 = m23506;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f1250 = null;
        }
        StringBuilder sb = new StringBuilder();
        this.f1244 = sb;
        this.f1245 = new Formatter(sb, Locale.getDefault());
        this.f1248 = new n1(this, 10);
        Drawable drawable2 = this.f1250;
        this.f1246 = ((drawable2 != null ? drawable2.getMinimumWidth() : Math.max(m23505, Math.max(m23504, m23506))) + 1) / 2;
        this.f1262 = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f1264 = valueAnimator;
        valueAnimator.addUpdateListener(new n20(this, 0));
        this.f1261 = -9223372036854775807L;
        this.f1269 = -9223372036854775807L;
        this.f1241 = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    private long getPositionIncrement() {
        long j = this.f1269;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = this.f1261;
        if (j2 == -9223372036854775807L) {
            return 0L;
        }
        return j2 / this.f1241;
    }

    private String getProgressText() {
        return q23.m8334(this.f1244, this.f1245, this.f1259);
    }

    private long getScrubberPosition() {
        if (this.f1238.width() <= 0 || this.f1261 == -9223372036854775807L) {
            return 0L;
        }
        return (this.f1239.width() * this.f1261) / r0.width();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int m2350(float f, int i2) {
        return (int) ((i2 * f) + 0.5f);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1250;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    public long getPreferredUpdateDelay() {
        int width = (int) (this.f1238.width() / this.f1243);
        if (width != 0) {
            long j = this.f1261;
            if (j != 0 && j != -9223372036854775807L) {
                return j / width;
            }
        }
        return Long.MAX_VALUE;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1250;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0077  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        float f4;
        canvas.save();
        Rect rect = this.f1238;
        int height = rect.height();
        int centerY = rect.centerY() - (height / 2);
        int i2 = height + centerY;
        long j = this.f1261;
        Paint paint = this.f1236;
        Rect rect2 = this.f1239;
        if (j > 0) {
            Rect rect3 = this.f1240;
            int i3 = rect3.left;
            int i4 = rect3.right;
            int max = Math.max(Math.max(rect.left, i4), rect2.right);
            int i5 = rect.right;
            if (max < i5) {
                canvas2 = canvas;
                canvas2.drawRect(max, centerY, i5, i2, paint);
            } else {
                canvas2 = canvas;
            }
            int max2 = Math.max(i3, rect2.right);
            if (i4 > max2) {
                canvas2.drawRect(max2, centerY, i4, i2, this.f1235);
            }
            if (rect2.width() > 0) {
                f = rect2.left;
                f2 = centerY;
                float f5 = rect2.right;
                f3 = i2;
                paint = this.f1234;
                f4 = f5;
            }
            if (this.f1261 > 0) {
                int i6 = rect2.right;
                int i7 = rect2.left;
                int i8 = rect.right;
                int i9 = q23.f11970;
                int max3 = Math.max(i7, Math.min(i6, i8));
                int centerY2 = rect2.centerY();
                Drawable drawable = this.f1250;
                if (drawable == null) {
                    canvas2.drawCircle(max3, centerY2, (int) ((((this.f1265 || isFocused()) ? this.f1254 : isEnabled() ? this.f1253 : this.O) * this.f1262) / 2.0f), this.f1252);
                } else {
                    int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f1262)) / 2;
                    int intrinsicHeight = ((int) (drawable.getIntrinsicHeight() * this.f1262)) / 2;
                    drawable.setBounds(max3 - intrinsicWidth, centerY2 - intrinsicHeight, max3 + intrinsicWidth, centerY2 + intrinsicHeight);
                    drawable.draw(canvas2);
                }
            }
            canvas2.restore();
        }
        f = rect.left;
        f2 = centerY;
        f3 = i2;
        f4 = rect.right;
        canvas2 = canvas;
        canvas2.drawRect(f, f2, f4, f3, paint);
        if (this.f1261 > 0) {
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        super.onFocusChanged(z, i2, rect);
        if (!this.f1265 || z) {
            return;
        }
        m2353(false);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f1261 > 0) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i2 != 66) {
                switch (i2) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        break;
                }
                if (m2354(positionIncrement)) {
                    n1 n1Var = this.f1248;
                    removeCallbacks(n1Var);
                    postDelayed(n1Var, 1000L);
                    return true;
                }
            }
            if (this.f1265) {
                m2353(false);
                return true;
            }
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8 = i4 - i2;
        int i9 = i5 - i3;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i8 - getPaddingRight();
        int i10 = this.f1267 ? 0 : this.f1246;
        int i11 = this.f1256;
        int i12 = this.f1251;
        int i13 = this.f1255;
        if (i11 == 1) {
            i6 = (i9 - getPaddingBottom()) - i13;
            i7 = ((i9 - getPaddingBottom()) - i12) - Math.max(i10 - (i12 / 2), 0);
        } else {
            i6 = (i9 - i13) / 2;
            i7 = (i9 - i12) / 2;
        }
        Rect rect = this.f1237;
        rect.set(paddingLeft, i6, paddingRight, i13 + i6);
        this.f1238.set(rect.left + i10, i7, rect.right - i10, i12 + i7);
        Rect rect2 = this.f1263;
        if (rect2 == null || rect2.width() != i8 || this.f1263.height() != i9) {
            Rect rect3 = new Rect(0, 0, i8, i9);
            this.f1263 = rect3;
            setSystemGestureExclusionRects(Collections.singletonList(rect3));
        }
        m2351();
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int i4 = this.f1255;
        if (mode == 0) {
            size = i4;
        } else if (mode != 1073741824) {
            size = Math.min(i4, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i2), size);
        Drawable drawable = this.f1250;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        Drawable drawable = this.f1250;
        if (drawable == null || !drawable.setLayoutDirection(i2)) {
            return;
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || this.f1261 <= 0) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        Point point = this.f1242;
        point.set(x, y);
        int i2 = point.x;
        int i3 = point.y;
        int action = motionEvent.getAction();
        Rect rect = this.f1238;
        Rect rect2 = this.f1239;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                } else {
                    if (!this.f1265) {
                        return false;
                    }
                    if (i3 < this.f1247) {
                        int i4 = this.f1268;
                        i2 = ((i2 - i4) / 3) + i4;
                    } else {
                        this.f1268 = i2;
                    }
                    int i5 = i2;
                    int i6 = rect.left;
                    int i7 = rect.right;
                    int i8 = q23.f11970;
                    rect2.right = Math.max(i6, Math.min(i5, i7));
                    m2352(getScrubberPosition());
                }
            }
            if (!this.f1265) {
                return false;
            }
            m2353(motionEvent.getAction() == 3);
            return true;
        }
        int i9 = i2;
        if (!this.f1237.contains(i9, i3)) {
            return false;
        }
        int i10 = rect.left;
        int i11 = rect.right;
        int i12 = q23.f11970;
        rect2.right = Math.max(i10, Math.min(i9, i11));
        m2355(getScrubberPosition());
        m2351();
        invalidate();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        m2353(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (m2354(getPositionIncrement()) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (m2354(-getPositionIncrement()) != false) goto L15;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean performAccessibilityAction(int i2, Bundle bundle) {
        if (super.performAccessibilityAction(i2, bundle)) {
            return true;
        }
        if (this.f1261 > 0) {
            if (i2 != 8192) {
                if (i2 == 4096) {
                }
            }
            sendAccessibilityEvent(4);
            return true;
        }
        return false;
    }

    public void setAdMarkerColor(int i2) {
        this.f1257.setColor(i2);
        invalidate(this.f1237);
    }

    public void setBufferedColor(int i2) {
        this.f1235.setColor(i2);
        invalidate(this.f1237);
    }

    @Override // i.zm2
    public void setBufferedPosition(long j) {
        if (this.f1260 != j) {
            this.f1260 = j;
            m2351();
        }
    }

    public void setDuration(long j) {
        if (this.f1261 != j) {
            this.f1261 = j;
            if (this.f1265 && j == -9223372036854775807L) {
                m2353(true);
            }
            m2351();
        }
    }

    @Override // android.view.View, i.zm2
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.f1265 || z) {
            return;
        }
        m2353(true);
    }

    public void setKeyCountIncrement(int i2) {
        y21.m9975(i2 > 0);
        this.f1241 = i2;
        this.f1269 = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        y21.m9975(j > 0);
        this.f1241 = -1;
        this.f1269 = j;
    }

    public void setPlayedAdMarkerColor(int i2) {
        this.f1258.setColor(i2);
        invalidate(this.f1237);
    }

    public void setPlayedColor(int i2) {
        this.f1234.setColor(i2);
        invalidate(this.f1237);
    }

    @Override // i.zm2
    public void setPosition(long j) {
        if (this.f1259 != j) {
            this.f1259 = j;
            setContentDescription(getProgressText());
            m2351();
        }
    }

    public void setScrubberColor(int i2) {
        this.f1252.setColor(i2);
        invalidate(this.f1237);
    }

    public void setUnplayedColor(int i2) {
        this.f1236.setColor(i2);
        invalidate(this.f1237);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2351() {
        Rect rect = this.f1240;
        Rect rect2 = this.f1238;
        rect.set(rect2);
        Rect rect3 = this.f1239;
        rect3.set(rect2);
        long j = this.f1265 ? this.f1266 : this.f1259;
        if (this.f1261 > 0) {
            rect.right = Math.min(rect2.left + ((int) ((rect2.width() * this.f1260) / this.f1261)), rect2.right);
            rect3.right = Math.min(rect2.left + ((int) ((rect2.width() * j) / this.f1261)), rect2.right);
        } else {
            int i2 = rect2.left;
            rect.right = i2;
            rect3.right = i2;
        }
        invalidate(this.f1237);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m2352(long j) {
        if (this.f1266 != j) {
            this.f1266 = j;
            Iterator it = this.f1249.iterator();
            while (it.hasNext()) {
                ((ym2) it.next()).mo8702(j);
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2353(boolean z) {
        removeCallbacks(this.f1248);
        this.f1265 = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it = this.f1249.iterator();
        while (it.hasNext()) {
            ((ym2) it.next()).mo8703(z);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m2354(long j) {
        long j2 = this.f1261;
        if (j2 > 0) {
            long j3 = this.f1265 ? this.f1266 : this.f1259;
            int i2 = q23.f11970;
            long max = Math.max(0L, Math.min(j + j3, j2));
            if (max != j3) {
                if (this.f1265) {
                    m2352(max);
                } else {
                    m2355(max);
                }
                m2351();
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2355(long j) {
        this.f1266 = j;
        this.f1265 = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.f1249.iterator();
        while (it.hasNext()) {
            ((ym2) it.next()).mo8701(j);
        }
    }
}
