package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import com.codetroopers.betterpickers.calendardatepicker.MonthAdapter$CalendarDay;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gf2 extends BaseAdapter implements dm1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Context f6164;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final rm f6165;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public TypedArray f6166;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public MonthAdapter$CalendarDay f6167;

    public gf2(Context context, rm rmVar) {
        this.f6164 = context;
        this.f6165 = rmVar;
        MonthAdapter$CalendarDay monthAdapter$CalendarDay = new MonthAdapter$CalendarDay(System.currentTimeMillis());
        this.f6167 = monthAdapter$CalendarDay;
        vm vmVar = (vm) rmVar;
        if (monthAdapter$CalendarDay.compareTo(vmVar.O) > 0) {
            this.f6167 = vmVar.O;
        }
        if (this.f6167.compareTo(vmVar.f15343) < 0) {
            this.f6167 = vmVar.f15343;
        }
        this.f6167 = vmVar.m9725();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        vm vmVar = (vm) this.f6165;
        MonthAdapter$CalendarDay monthAdapter$CalendarDay = vmVar.O;
        int i2 = monthAdapter$CalendarDay.f1820;
        MonthAdapter$CalendarDay monthAdapter$CalendarDay2 = vmVar.f15343;
        return ((((i2 - monthAdapter$CalendarDay2.f1820) + 1) * 12) - (11 - monthAdapter$CalendarDay.f1821)) - monthAdapter$CalendarDay2.f1821;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        em1 em1Var;
        HashMap<String, Integer> hashMap;
        int i3 = -1;
        if (view != null) {
            em1Var = (em1) view;
            hashMap = (HashMap) em1Var.getTag();
        } else {
            em1Var = new em1(this.f6164);
            em1Var.setTheme(this.f6166);
            em1Var.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
            em1Var.setClickable(true);
            em1Var.setOnDayClickListener(this);
            hashMap = null;
        }
        if (hashMap == null) {
            hashMap = new HashMap<>();
        }
        hashMap.clear();
        vm vmVar = (vm) this.f6165;
        MonthAdapter$CalendarDay monthAdapter$CalendarDay = vmVar.f15343;
        int i4 = monthAdapter$CalendarDay.f1821;
        int i5 = i2 + i4;
        int i6 = i5 % 12;
        int i7 = monthAdapter$CalendarDay.f1820;
        int i8 = (i5 / 12) + i7;
        MonthAdapter$CalendarDay monthAdapter$CalendarDay2 = this.f6167;
        int i9 = (monthAdapter$CalendarDay2.f1820 == i8 && monthAdapter$CalendarDay2.f1821 == i6) ? monthAdapter$CalendarDay2.f1822 : -1;
        int i10 = (i7 == i8 && i4 == i6) ? monthAdapter$CalendarDay.f1822 : -1;
        MonthAdapter$CalendarDay monthAdapter$CalendarDay3 = vmVar.O;
        if (monthAdapter$CalendarDay3.f1820 == i8 && monthAdapter$CalendarDay3.f1821 == i6) {
            i3 = monthAdapter$CalendarDay3.f1822;
        }
        em1Var.f5134 = 6;
        em1Var.requestLayout();
        SparseArray<MonthAdapter$CalendarDay> sparseArray = vmVar.f15344;
        if (sparseArray != null) {
            em1Var.setDisabledDays(sparseArray);
        }
        zw1.m10440(i9, hashMap, "selected_day", i8, "year");
        hashMap.put("month", Integer.valueOf(i6));
        zw1.m10440(vmVar.f15346, hashMap, "week_start", i10, "range_min");
        hashMap.put("range_max", Integer.valueOf(i3));
        em1Var.setMonthParams(hashMap);
        em1Var.invalidate();
        return em1Var;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
