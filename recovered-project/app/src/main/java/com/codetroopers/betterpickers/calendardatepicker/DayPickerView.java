package com.codetroopers.betterpickers.calendardatepicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import i.b10;
import i.cm1;
import i.em1;
import i.gf2;
import i.ji;
import i.m31;
import i.rm;
import i.tm;
import i.vm;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class DayPickerView extends ListView implements AbsListView.OnScrollListener, tm {

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final SimpleDateFormat f1809 = new SimpleDateFormat("yyyy", Locale.getDefault());

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public MonthAdapter$CalendarDay f1810;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f1811;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f1812;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public float f1813;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Handler f1814;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public gf2 f1815;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public MonthAdapter$CalendarDay f1816;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public b10 f1817;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public rm f1818;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f1819;

    public DayPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1813 = 1.0f;
        this.f1816 = new MonthAdapter$CalendarDay();
        this.f1810 = new MonthAdapter$CalendarDay();
        this.f1811 = 0;
        this.f1812 = 0;
        this.f1817 = new b10(this);
        m2669();
    }

    public int getMostVisiblePosition() {
        int firstVisiblePosition = getFirstVisiblePosition();
        int height = getHeight();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 < height) {
            View childAt = getChildAt(i3);
            if (childAt == null) {
                break;
            }
            int bottom = childAt.getBottom();
            int min = Math.min(bottom, height) - Math.max(0, childAt.getTop());
            if (min > i5) {
                i4 = i3;
                i5 = min;
            }
            i3++;
            i2 = bottom;
        }
        return firstVisiblePosition + i4;
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public final void layoutChildren() {
        MonthAdapter$CalendarDay monthAdapter$CalendarDay;
        int i2;
        int childCount = getChildCount();
        int i3 = 0;
        while (true) {
            if (i3 >= childCount) {
                monthAdapter$CalendarDay = null;
                break;
            }
            View childAt = getChildAt(i3);
            if ((childAt instanceof em1) && (monthAdapter$CalendarDay = ((em1) childAt).getAccessibilityFocus()) != null) {
                break;
            } else {
                i3++;
            }
        }
        super.layoutChildren();
        if (this.f1819) {
            this.f1819 = false;
            return;
        }
        if (monthAdapter$CalendarDay != null) {
            int childCount2 = getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = getChildAt(i4);
                if (childAt2 instanceof em1) {
                    em1 em1Var = (em1) childAt2;
                    if (monthAdapter$CalendarDay.f1820 == em1Var.f5118 && monthAdapter$CalendarDay.f1821 == em1Var.f5117 && (i2 = monthAdapter$CalendarDay.f1822) <= em1Var.f5112) {
                        cm1 cm1Var = em1Var.f5108;
                        cm1Var.getAccessibilityNodeProvider(cm1Var.f3789).mo5969(i2, 64, null);
                        return;
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setItemCount(-1);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(4096);
        accessibilityNodeInfo.addAction(8192);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i2, int i3, int i4) {
        em1 em1Var = (em1) absListView.getChildAt(0);
        if (em1Var != null) {
            absListView.getFirstVisiblePosition();
            em1Var.getHeight();
            em1Var.getBottom();
            this.f1811 = this.f1812;
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i2) {
        b10 b10Var = this.f1817;
        DayPickerView dayPickerView = b10Var.f2948;
        dayPickerView.f1814.removeCallbacks(b10Var);
        b10Var.f2947 = i2;
        dayPickerView.f1814.postDelayed(b10Var, 40L);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i2, Bundle bundle) {
        View childAt;
        int i3;
        if (i2 != 4096 && i2 != 8192) {
            return super.performAccessibilityAction(i2, bundle);
        }
        int firstVisiblePosition = getFirstVisiblePosition();
        MonthAdapter$CalendarDay monthAdapter$CalendarDay = new MonthAdapter$CalendarDay((firstVisiblePosition / 12) + ((vm) this.f1818).f15343.f1820, firstVisiblePosition % 12, 1);
        if (i2 == 4096) {
            int i4 = monthAdapter$CalendarDay.f1821 + 1;
            monthAdapter$CalendarDay.f1821 = i4;
            if (i4 == 12) {
                monthAdapter$CalendarDay.f1821 = 0;
                i3 = monthAdapter$CalendarDay.f1820 + 1;
                monthAdapter$CalendarDay.f1820 = i3;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.set(monthAdapter$CalendarDay.f1820, monthAdapter$CalendarDay.f1821, monthAdapter$CalendarDay.f1822);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(calendar.getDisplayName(2, 2, Locale.getDefault()));
            stringBuffer.append(" ");
            stringBuffer.append(f1809.format(calendar.getTime()));
            ji.m6302(this, stringBuffer.toString());
            m2672(monthAdapter$CalendarDay, true, false);
            this.f1819 = true;
            return true;
        }
        if (i2 == 8192 && (childAt = getChildAt(0)) != null && childAt.getTop() >= -1) {
            int i5 = monthAdapter$CalendarDay.f1821 - 1;
            monthAdapter$CalendarDay.f1821 = i5;
            if (i5 == -1) {
                monthAdapter$CalendarDay.f1821 = 11;
                i3 = monthAdapter$CalendarDay.f1820 - 1;
                monthAdapter$CalendarDay.f1820 = i3;
            }
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(monthAdapter$CalendarDay.f1820, monthAdapter$CalendarDay.f1821, monthAdapter$CalendarDay.f1822);
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(calendar2.getDisplayName(2, 2, Locale.getDefault()));
        stringBuffer2.append(" ");
        stringBuffer2.append(f1809.format(calendar2.getTime()));
        ji.m6302(this, stringBuffer2.toString());
        m2672(monthAdapter$CalendarDay, true, false);
        this.f1819 = true;
        return true;
    }

    public void setController(rm rmVar) {
        this.f1818 = rmVar;
        ((vm) rmVar).f15330.add(this);
        gf2 gf2Var = this.f1815;
        if (gf2Var == null) {
            this.f1815 = mo2670(getContext(), this.f1818);
        } else {
            gf2Var.f6167 = this.f1816;
            gf2Var.notifyDataSetChanged();
        }
        setAdapter((ListAdapter) this.f1815);
        mo2671();
    }

    public void setMonthDisplayed(MonthAdapter$CalendarDay monthAdapter$CalendarDay) {
        int i2 = monthAdapter$CalendarDay.f1821;
        invalidateViews();
    }

    public void setTheme(TypedArray typedArray) {
        gf2 gf2Var = this.f1815;
        if (gf2Var != null) {
            gf2Var.f6166 = typedArray;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2669() {
        this.f1814 = new Handler();
        setLayoutParams(new AbsListView.LayoutParams(-1, -1));
        setDrawSelectorOnTop(false);
        setCacheColorHint(0);
        setDivider(null);
        setItemsCanFocus(true);
        setFastScrollEnabled(false);
        setVerticalScrollBarEnabled(false);
        setOnScrollListener(this);
        setFadingEdgeLength(0);
        setFriction(ViewConfiguration.getScrollFriction() * this.f1813);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public abstract gf2 mo2670(Context context, rm rmVar);

    @Override // i.tm
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo2671() {
        m2672(((vm) this.f1818).m9725(), false, true);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2672(MonthAdapter$CalendarDay monthAdapter$CalendarDay, boolean z, boolean z2) {
        MonthAdapter$CalendarDay monthAdapter$CalendarDay2 = this.f1810;
        MonthAdapter$CalendarDay monthAdapter$CalendarDay3 = this.f1816;
        if (z2) {
            monthAdapter$CalendarDay3.f1820 = monthAdapter$CalendarDay.f1820;
            monthAdapter$CalendarDay3.f1821 = monthAdapter$CalendarDay.f1821;
            monthAdapter$CalendarDay3.f1822 = monthAdapter$CalendarDay.f1822;
        }
        monthAdapter$CalendarDay2.f1820 = monthAdapter$CalendarDay.f1820;
        monthAdapter$CalendarDay2.f1821 = monthAdapter$CalendarDay.f1821;
        monthAdapter$CalendarDay2.f1822 = monthAdapter$CalendarDay.f1822;
        int i2 = monthAdapter$CalendarDay.f1820;
        MonthAdapter$CalendarDay monthAdapter$CalendarDay4 = ((vm) this.f1818).f15343;
        int i3 = (monthAdapter$CalendarDay.f1821 - monthAdapter$CalendarDay4.f1821) + ((i2 - monthAdapter$CalendarDay4.f1820) * 12);
        int i4 = 0;
        while (true) {
            int i5 = i4 + 1;
            View childAt = getChildAt(i4);
            if (childAt == null) {
                break;
            }
            if (childAt.getTop() >= 0) {
                getPositionForView(childAt);
                break;
            }
            i4 = i5;
        }
        if (z2) {
            gf2 gf2Var = this.f1815;
            gf2Var.f6167 = monthAdapter$CalendarDay3;
            gf2Var.notifyDataSetChanged();
        }
        setMonthDisplayed(monthAdapter$CalendarDay2);
        this.f1811 = 2;
        if (z) {
            smoothScrollToPositionFromTop(i3, -1, m31.DEFAULT_SWIPE_ANIMATION_DURATION);
            return;
        }
        clearFocus();
        post(new b10(this, i3));
        onScrollStateChanged(this, 0);
    }
}
