package com.codetroopers.betterpickers.calendardatepicker;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.Time;
import i.t2;
import java.util.Calendar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MonthAdapter$CalendarDay implements Comparable<MonthAdapter$CalendarDay>, Parcelable {
    public static final Parcelable.Creator<MonthAdapter$CalendarDay> CREATOR = new t2(10);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f1820;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f1821;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f1822;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Calendar f1823;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public long f1824;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public long f1825;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Time f1826;

    public MonthAdapter$CalendarDay() {
        m2673(System.currentTimeMillis());
    }

    public MonthAdapter$CalendarDay(int i2, int i3, int i4) {
        Calendar calendar = Calendar.getInstance();
        this.f1823 = calendar;
        calendar.set(i2, i3, i4, 0, 0, 0);
        this.f1820 = this.f1823.get(1);
        this.f1821 = this.f1823.get(2);
        this.f1822 = this.f1823.get(5);
    }

    public MonthAdapter$CalendarDay(long j) {
        m2673(j);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        Calendar calendar = this.f1823;
        if (calendar != null) {
            this.f1824 = calendar.getTimeInMillis();
        }
        parcel.writeLong(this.f1824);
        Time time = this.f1826;
        if (time != null) {
            this.f1825 = time.toMillis(false);
        }
        parcel.writeInt(this.f1820);
        parcel.writeInt(this.f1821);
        parcel.writeInt(this.f1822);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2673(long j) {
        Calendar calendar = this.f1823;
        if (calendar == null) {
            calendar = Calendar.getInstance();
            this.f1823 = calendar;
        }
        calendar.setTimeInMillis(j);
        this.f1821 = this.f1823.get(2);
        this.f1820 = this.f1823.get(1);
        this.f1822 = this.f1823.get(5);
    }

    @Override // java.lang.Comparable
    /* renamed from: ۦۖ۫, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final int compareTo(MonthAdapter$CalendarDay monthAdapter$CalendarDay) {
        int i2;
        int i3;
        int i4 = this.f1820;
        int i5 = monthAdapter$CalendarDay.f1820;
        if (i4 < i5 || (i4 == i5 && ((i2 = this.f1821) < (i3 = monthAdapter$CalendarDay.f1821) || (i2 == i3 && this.f1822 < monthAdapter$CalendarDay.f1822)))) {
            return -1;
        }
        return (i4 == i5 && this.f1821 == monthAdapter$CalendarDay.f1821 && this.f1822 == monthAdapter$CalendarDay.f1822) ? 0 : 1;
    }
}
