package i;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ti0 extends androidx.recyclerview.widget.o implements k32 {
    public final zh1 O;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final RecyclerView f14096;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public float f14097;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f14098;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f14099;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f14100;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public float f14101;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f14102;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f14103;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f14104;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Drawable f14105;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int f14106;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final int f14107;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final StateListDrawable f14108;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final Drawable f14109;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f14110;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f14111;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final StateListDrawable f14112;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f14116;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final ValueAnimator f14118;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static final int[] f14093 = {R.attr.state_pressed};

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final int[] f14092 = new int[0];

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f14094 = 0;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f14095 = 0;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f14119 = false;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f14120 = false;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f14115 = 0;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f14113 = 0;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final int[] f14114 = new int[2];

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final int[] f14117 = new int[2];

    public ti0(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i2, int i3, int i4) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f14118 = ofFloat;
        this.f14116 = 0;
        zh1 zh1Var = new zh1(this, 8);
        this.O = zh1Var;
        qi0 qi0Var = new qi0(this);
        this.f14112 = stateListDrawable;
        this.f14105 = drawable;
        this.f14108 = stateListDrawable2;
        this.f14109 = drawable2;
        this.f14103 = Math.max(i2, stateListDrawable.getIntrinsicWidth());
        this.f14104 = Math.max(i2, drawable.getIntrinsicWidth());
        this.f14106 = Math.max(i2, stateListDrawable2.getIntrinsicWidth());
        this.f14107 = Math.max(i2, drawable2.getIntrinsicWidth());
        this.f14111 = i3;
        this.f14110 = i4;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new ri0(this));
        ofFloat.addUpdateListener(new si0(this, 0));
        RecyclerView recyclerView2 = this.f14096;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                recyclerView2.removeItemDecoration(this);
                this.f14096.removeOnItemTouchListener(this);
                this.f14096.removeOnScrollListener(qi0Var);
                this.f14096.removeCallbacks(zh1Var);
            }
            this.f14096 = recyclerView;
            recyclerView.addItemDecoration(this);
            recyclerView.addOnItemTouchListener(this);
            recyclerView.addOnScrollListener(qi0Var);
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static int m9328(float f, float f2, int[] iArr, int i2, int i3, int i4) {
        int i5 = iArr[1] - iArr[0];
        if (i5 == 0) {
            return 0;
        }
        int i6 = i2 - i4;
        int i7 = (int) (((f2 - f) / i5) * i6);
        int i8 = i3 + i7;
        if (i8 >= i6 || i8 < 0) {
            return 0;
        }
        return i7;
    }

    @Override // androidx.recyclerview.widget.o
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, r32 r32Var) {
        int i2;
        int i3 = this.f14094;
        RecyclerView recyclerView2 = this.f14096;
        if (i3 != recyclerView2.getWidth() || this.f14095 != recyclerView2.getHeight()) {
            this.f14094 = recyclerView2.getWidth();
            this.f14095 = recyclerView2.getHeight();
            m9329(0);
            return;
        }
        if (this.f14116 != 0) {
            if (this.f14119) {
                int i4 = this.f14094;
                int i5 = this.f14103;
                int i6 = i4 - i5;
                int i7 = this.f14100;
                int i8 = this.f14099;
                int i9 = i7 - (i8 / 2);
                StateListDrawable stateListDrawable = this.f14112;
                stateListDrawable.setBounds(0, 0, i5, i8);
                int i10 = this.f14104;
                int i11 = this.f14095;
                Drawable drawable = this.f14105;
                drawable.setBounds(0, 0, i10, i11);
                if (recyclerView2.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i5, i9);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    i2 = -i5;
                } else {
                    canvas.translate(i6, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i9);
                    stateListDrawable.draw(canvas);
                    i2 = -i6;
                }
                canvas.translate(i2, -i9);
            }
            if (this.f14120) {
                int i12 = this.f14095;
                int i13 = this.f14106;
                int i14 = i12 - i13;
                int i15 = this.f14102;
                int i16 = this.f14098;
                int i17 = i15 - (i16 / 2);
                StateListDrawable stateListDrawable2 = this.f14108;
                stateListDrawable2.setBounds(0, 0, i16, i13);
                int i18 = this.f14094;
                int i19 = this.f14107;
                Drawable drawable2 = this.f14109;
                drawable2.setBounds(0, 0, i18, i19);
                canvas.translate(0.0f, i14);
                drawable2.draw(canvas);
                canvas.translate(i17, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i17, -i14);
            }
        }
    }

    @Override // i.k32
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i2 = this.f14115;
        if (i2 == 1) {
            boolean m9330 = m9330(motionEvent.getX(), motionEvent.getY());
            boolean m9332 = m9332(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0 && (m9330 || m9332)) {
                if (m9332) {
                    this.f14113 = 1;
                    this.f14101 = (int) motionEvent.getX();
                } else if (m9330) {
                    this.f14113 = 2;
                    this.f14097 = (int) motionEvent.getY();
                }
                m9329(2);
                return true;
            }
        } else if (i2 == 2) {
            return true;
        }
        return false;
    }

    @Override // i.k32
    public final void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override // i.k32
    public final void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f14115 != 0) {
            if (motionEvent.getAction() == 0) {
                boolean m9330 = m9330(motionEvent.getX(), motionEvent.getY());
                boolean m9332 = m9332(motionEvent.getX(), motionEvent.getY());
                if (m9330 || m9332) {
                    if (m9332) {
                        this.f14113 = 1;
                        this.f14101 = (int) motionEvent.getX();
                    } else if (m9330) {
                        this.f14113 = 2;
                        this.f14097 = (int) motionEvent.getY();
                    }
                    m9329(2);
                    return;
                }
                return;
            }
            if (motionEvent.getAction() == 1 && this.f14115 == 2) {
                this.f14097 = 0.0f;
                this.f14101 = 0.0f;
                m9329(1);
                this.f14113 = 0;
                return;
            }
            if (motionEvent.getAction() == 2 && this.f14115 == 2) {
                m9331();
                int i2 = this.f14113;
                RecyclerView recyclerView2 = this.f14096;
                int i3 = this.f14110;
                if (i2 == 1) {
                    float x = motionEvent.getX();
                    int[] iArr = this.f14117;
                    iArr[0] = i3;
                    int i4 = this.f14094 - i3;
                    iArr[1] = i4;
                    float max = Math.max(i3, Math.min(i4, x));
                    if (Math.abs(this.f14102 - max) >= 2.0f) {
                        int m9328 = m9328(this.f14101, max, iArr, recyclerView2.computeHorizontalScrollRange(), recyclerView2.computeHorizontalScrollOffset(), this.f14094);
                        if (m9328 != 0) {
                            recyclerView2.scrollBy(m9328, 0);
                        }
                        this.f14101 = max;
                    }
                }
                if (this.f14113 == 2) {
                    float y = motionEvent.getY();
                    int[] iArr2 = this.f14114;
                    iArr2[0] = i3;
                    int i5 = this.f14095 - i3;
                    iArr2[1] = i5;
                    float max2 = Math.max(i3, Math.min(i5, y));
                    if (Math.abs(this.f14100 - max2) >= 2.0f) {
                        int m93282 = m9328(this.f14097, max2, iArr2, recyclerView2.computeVerticalScrollRange(), recyclerView2.computeVerticalScrollOffset(), this.f14095);
                        if (m93282 != 0) {
                            recyclerView2.scrollBy(0, m93282);
                        }
                        this.f14097 = max2;
                    }
                }
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m9329(int i2) {
        long j;
        RecyclerView recyclerView = this.f14096;
        zh1 zh1Var = this.O;
        StateListDrawable stateListDrawable = this.f14112;
        if (i2 == 2 && this.f14115 != 2) {
            stateListDrawable.setState(f14093);
            recyclerView.removeCallbacks(zh1Var);
        }
        if (i2 == 0) {
            recyclerView.invalidate();
        } else {
            m9331();
        }
        if (this.f14115 != 2 || i2 == 2) {
            if (i2 == 1) {
                recyclerView.removeCallbacks(zh1Var);
                j = 1500;
            }
            this.f14115 = i2;
        }
        stateListDrawable.setState(f14092);
        recyclerView.removeCallbacks(zh1Var);
        j = 1200;
        recyclerView.postDelayed(zh1Var, j);
        this.f14115 = i2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m9330(float f, float f2) {
        int layoutDirection = this.f14096.getLayoutDirection();
        int i2 = this.f14103;
        if (layoutDirection != 1 ? f >= this.f14094 - i2 : f <= i2) {
            int i3 = this.f14100;
            int i4 = this.f14099 / 2;
            if (f2 >= i3 - i4 && f2 <= i4 + i3) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m9331() {
        int i2 = this.f14116;
        ValueAnimator valueAnimator = this.f14118;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f14116 = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m9332(float f, float f2) {
        if (f2 >= this.f14095 - this.f14106) {
            int i2 = this.f14102;
            int i3 = this.f14098 / 2;
            if (f >= i2 - i3 && f <= i3 + i2) {
                return true;
            }
        }
        return false;
    }
}
