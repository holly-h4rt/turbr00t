package com.codetroopers.betterpickers.radialtimepicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.text.format.DateUtils;
import android.text.format.Time;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import com.turbr00t.idm.R;
import i.d12;
import i.g7;
import i.kq;
import i.r5;
import i.v02;
import i.x02;
import i.xq0;
import i.y02;
import i.ys0;
import i.zh1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class RadialPickerLayout extends FrameLayout implements View.OnTouchListener {
    public final x02 O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public v02 f1971;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f1972;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f1973;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f1974;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f1975;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ys0 f1976;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f1977;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public float f1978;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public int f1979;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public float f1980;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public boolean f1981;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f1982;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final View f1983;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final int[] f1984;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public boolean f1985;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public boolean f1986;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f1987;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final kq f1988;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f1989;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final y02 f1990;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final x02 f1991;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final r5 f1992;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final y02 f1993;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f1994;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f1995;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final Handler f1996;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public g7 f1997;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final AccessibilityManager f1998;

    public RadialPickerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1982 = -1;
        this.f1996 = new Handler();
        setOnTouchListener(this);
        this.f1974 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f1975 = ViewConfiguration.getTapTimeout();
        this.f1985 = false;
        kq kqVar = new kq(context);
        this.f1988 = kqVar;
        addView(kqVar);
        r5 r5Var = new r5(context);
        this.f1992 = r5Var;
        addView(r5Var);
        y02 y02Var = new y02(context);
        this.f1993 = y02Var;
        addView(y02Var);
        y02 y02Var2 = new y02(context);
        this.f1990 = y02Var2;
        addView(y02Var2);
        x02 x02Var = new x02(context);
        this.O = x02Var;
        addView(x02Var);
        x02 x02Var2 = new x02(context);
        this.f1991 = x02Var2;
        addView(x02Var2);
        this.f1984 = new int[361];
        int i2 = 8;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (true) {
            int i6 = 4;
            if (i3 >= 361) {
                this.f1977 = -1;
                this.f1981 = true;
                View view = new View(context);
                this.f1983 = view;
                view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                view.setBackgroundColor(context.getResources().getColor(R.color.bpTransparent_black));
                view.setVisibility(4);
                addView(view);
                this.f1998 = (AccessibilityManager) context.getSystemService("accessibility");
                this.f1972 = false;
                return;
            }
            this.f1984[i3] = i4;
            if (i5 == i2) {
                i4 += 6;
                if (i4 == 360) {
                    i6 = 7;
                } else if (i4 % 30 == 0) {
                    i6 = 14;
                }
                i5 = 1;
                i2 = i6;
            } else {
                i5++;
            }
            i3++;
        }
    }

    private int getCurrentlyShowingValue() {
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            return this.f1973;
        }
        if (currentItemShowing == 1) {
            return this.f1994;
        }
        return -1;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static int m2694(int i2, int i3) {
        int i4 = (i2 / 30) * 30;
        int i5 = i4 + 30;
        if (i3 != 1) {
            if (i3 == -1) {
                return i2 == i4 ? i4 - 30 : i4;
            }
            if (i2 - i4 < i5 - i2) {
                return i4;
            }
        }
        return i5;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        accessibilityEvent.getText().clear();
        Time time = new Time();
        time.hour = getHours();
        time.minute = getMinutes();
        accessibilityEvent.getText().add(DateUtils.formatDateTime(getContext(), time.normalize(true), this.f1995 ? 129 : 1));
        return true;
    }

    public int getCurrentItemShowing() {
        int i2 = this.f1987;
        if (i2 == 0 || i2 == 1) {
            return i2;
        }
        return -1;
    }

    public int getHours() {
        return this.f1973;
    }

    public int getIsCurrentlyAmOrPm() {
        int i2 = this.f1973;
        if (i2 < 12) {
            return 0;
        }
        return i2 < 24 ? 1 : -1;
    }

    public int getMinutes() {
        return this.f1994;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(4096);
        accessibilityNodeInfo.addAction(8192);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        int min = Math.min(size, size2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(min, mode2));
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i2;
        Runnable zh1Var;
        int m2697;
        int m2696;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        Boolean[] boolArr = {Boolean.FALSE};
        int action = motionEvent.getAction();
        Handler handler = this.f1996;
        r5 r5Var = this.f1992;
        int i3 = 12;
        boolean z = false;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    return false;
                }
                if (this.f1981) {
                    float abs = Math.abs(y - this.f1978);
                    float abs2 = Math.abs(x - this.f1980);
                    if (!this.f1985) {
                        float f = this.f1974;
                        if (abs2 <= f && abs <= f) {
                            return false;
                        }
                    }
                    int i4 = this.f1982;
                    if (i4 == 0 || i4 == 1) {
                        handler.removeCallbacksAndMessages(null);
                        if (r5Var.m8762(x, y) == this.f1982) {
                            return false;
                        }
                        r5Var.setAmOrPmPressed(-1);
                        r5Var.invalidate();
                        this.f1982 = -1;
                        return false;
                    }
                    if (this.f1979 == -1) {
                        return false;
                    }
                    this.f1985 = true;
                    handler.removeCallbacksAndMessages(null);
                    int m26972 = m2697(x, y, true, boolArr);
                    if (m26972 != -1 && (m2696 = m2696(m26972, boolArr[0].booleanValue(), false, true)) != this.f1977) {
                        this.f1976.m10216();
                        this.f1977 = m2696;
                        ((d12) this.f1971).m4183(getCurrentItemShowing(), m2696, false);
                    }
                }
            } else if (this.f1981) {
                handler.removeCallbacksAndMessages(null);
                this.f1986 = false;
                int i5 = this.f1982;
                if (i5 == 0 || i5 == 1) {
                    int m8762 = r5Var.m8762(x, y);
                    r5Var.setAmOrPmPressed(-1);
                    r5Var.invalidate();
                    if (m8762 == this.f1982) {
                        r5Var.setAmOrPm(m8762);
                        if (getIsCurrentlyAmOrPm() != m8762) {
                            ((d12) this.f1971).m4183(2, this.f1982, false);
                            m2695(2, m8762);
                        }
                    }
                    this.f1982 = -1;
                    return false;
                }
                if (this.f1979 != -1 && (m2697 = m2697(x, y, this.f1985, boolArr)) != -1) {
                    int m26962 = m2696(m2697, boolArr[0].booleanValue(), !this.f1985, false);
                    if (getCurrentItemShowing() == 0 && !this.f1995) {
                        int isCurrentlyAmOrPm = getIsCurrentlyAmOrPm();
                        if (isCurrentlyAmOrPm == 0 && m26962 == 12) {
                            m26962 = 0;
                        } else if (isCurrentlyAmOrPm == 1 && m26962 != 12) {
                            m26962 += 12;
                        }
                    }
                    m2695(getCurrentItemShowing(), m26962);
                    ((d12) this.f1971).m4183(getCurrentItemShowing(), m26962, true);
                }
                this.f1985 = false;
            } else {
                ((d12) this.f1971).m4183(3, 1, false);
            }
        } else if (this.f1981) {
            this.f1980 = x;
            this.f1978 = y;
            this.f1977 = -1;
            this.f1985 = false;
            this.f1986 = true;
            if (this.f1989) {
                this.f1982 = -1;
                i2 = -1;
            } else {
                i2 = r5Var.m8762(x, y);
                this.f1982 = i2;
            }
            int i6 = this.f1975;
            if (i2 == 0 || i2 == 1) {
                this.f1976.m10216();
                this.f1979 = -1;
                zh1Var = new zh1(this, 18);
            } else {
                int m26973 = m2697(x, y, this.f1998.isTouchExplorationEnabled(), boolArr);
                this.f1979 = m26973;
                if (m26973 != -1) {
                    this.f1976.m10216();
                    zh1Var = new xq0(this, boolArr, z, i3);
                }
            }
            handler.postDelayed(zh1Var, i6);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean performAccessibilityAction(int i2, Bundle bundle) {
        int i3;
        int i4;
        int i5;
        if (super.performAccessibilityAction(i2, bundle)) {
            return true;
        }
        int i6 = i2 == 4096 ? 1 : i2 == 8192 ? -1 : 0;
        if (i6 == 0) {
            return false;
        }
        int currentlyShowingValue = getCurrentlyShowingValue();
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            currentlyShowingValue %= 12;
            i3 = 30;
        } else {
            i3 = currentItemShowing == 1 ? 6 : 0;
        }
        int m2694 = m2694(currentlyShowingValue * i3, i6) / i3;
        if (currentItemShowing != 0) {
            i4 = 55;
        } else {
            if (!this.f1995) {
                i4 = 12;
                i5 = 1;
                if (m2694 <= i4) {
                    m2694 = i5;
                } else if (m2694 < i5) {
                    m2694 = i4;
                }
                m2698(currentItemShowing, m2694);
                ((d12) this.f1971).m4183(currentItemShowing, m2694, false);
                return true;
            }
            i4 = 23;
        }
        i5 = 0;
        if (m2694 <= i4) {
        }
        m2698(currentItemShowing, m2694);
        ((d12) this.f1971).m4183(currentItemShowing, m2694, false);
        return true;
    }

    public void setAmOrPm(int i2) {
        r5 r5Var = this.f1992;
        r5Var.setAmOrPm(i2);
        r5Var.invalidate();
        m2695(2, i2);
    }

    public void setOnValueSelectedListener(v02 v02Var) {
        this.f1971 = v02Var;
    }

    public void setTheme(TypedArray typedArray) {
        this.f1988.setTheme(typedArray);
        this.f1992.setTheme(typedArray);
        this.f1993.setTheme(typedArray);
        this.f1990.setTheme(typedArray);
        this.O.setTheme(typedArray);
        this.f1991.setTheme(typedArray);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2695(int i2, int i3) {
        int i4;
        if (i2 == 0) {
            this.f1973 = i3;
            return;
        }
        if (i2 == 1) {
            this.f1994 = i3;
            return;
        }
        if (i2 == 2) {
            if (i3 == 0) {
                i4 = this.f1973 % 12;
            } else if (i3 != 1) {
                return;
            } else {
                i4 = (this.f1973 % 12) + 12;
            }
            this.f1973 = i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0036, code lost:
    
        if (r6 == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0039, code lost:
    
        if (r0 == 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003f, code lost:
    
        if (r1 == 1) goto L28;
     */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m2696(int i2, boolean z, boolean z2, boolean z3) {
        x02 x02Var;
        int i3;
        int i4 = -1;
        if (i2 == -1) {
            return -1;
        }
        int currentItemShowing = getCurrentItemShowing();
        int i5 = 0;
        if (z2 || currentItemShowing != 1) {
            i4 = m2694(i2, 0);
        } else {
            int[] iArr = this.f1984;
            if (iArr != null) {
                i4 = iArr[i2];
            }
        }
        if (currentItemShowing == 0) {
            x02Var = this.O;
            i3 = 30;
        } else {
            x02Var = this.f1991;
            i3 = 6;
        }
        x02Var.m9866(i4, z, z3);
        x02Var.invalidate();
        if (currentItemShowing != 0) {
            if (i4 == 360) {
            }
            i5 = i4;
        } else if (this.f1995) {
            if (i4 != 0 || !z) {
                if (i4 == 360) {
                }
                i5 = i4;
            }
            i5 = 360;
        }
        int i6 = i5 / i3;
        return (currentItemShowing != 0 || !this.f1995 || z || i5 == 0) ? i6 : i6 + 12;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m2697(float f, float f2, boolean z, Boolean[] boolArr) {
        x02 x02Var;
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            x02Var = this.O;
        } else {
            if (currentItemShowing != 1) {
                return -1;
            }
            x02Var = this.f1991;
        }
        return x02Var.m9865(f, f2, z, boolArr);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2698(int i2, int i3) {
        x02 x02Var;
        if (i2 == 0) {
            m2695(0, i3);
            int i4 = (i3 % 12) * 30;
            boolean z = this.f1995 && i3 <= 12 && i3 != 0;
            x02Var = this.O;
            x02Var.m9866(i4, z, false);
        } else {
            if (i2 != 1) {
                return;
            }
            m2695(1, i3);
            x02Var = this.f1991;
            x02Var.m9866(i3 * 6, false, false);
        }
        x02Var.invalidate();
    }
}
