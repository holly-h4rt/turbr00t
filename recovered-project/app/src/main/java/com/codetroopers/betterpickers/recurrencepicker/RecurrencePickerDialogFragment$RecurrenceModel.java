package com.codetroopers.betterpickers.recurrencepicker;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.Time;
import i.vs1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
class RecurrencePickerDialogFragment$RecurrenceModel implements Parcelable {
    public static final Parcelable.Creator<RecurrencePickerDialogFragment$RecurrenceModel> CREATOR = new Object();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Time f1999;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f2000;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean[] f2001;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f2002;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f2003;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f2004;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f2005;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f2006;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public boolean f2007;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f2008;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f2009;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f2010;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Model [freq=");
        sb.append(this.f2003);
        sb.append(", interval=");
        sb.append(this.f2005);
        sb.append(", end=");
        sb.append(this.f2004);
        sb.append(", endDate=");
        sb.append(this.f1999);
        sb.append(", endCount=");
        sb.append(this.f2000);
        sb.append(", weeklyByDayOfWeek=");
        sb.append(Arrays.toString(this.f2001));
        sb.append(", monthlyRepeat=");
        sb.append(this.f2009);
        sb.append(", monthlyByMonthDay=");
        sb.append(this.f2010);
        sb.append(", monthlyByDayOfWeek=");
        sb.append(this.f2008);
        sb.append(", monthlyByNthDayOfWeek=");
        return vs1.m9731(sb, this.f2006, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f2002);
        parcel.writeInt(this.f2003);
        parcel.writeInt(this.f2005);
        parcel.writeInt(this.f2004);
        Time time = this.f1999;
        parcel.writeInt(time.year);
        parcel.writeInt(time.month);
        parcel.writeInt(time.monthDay);
        parcel.writeInt(this.f2000);
        parcel.writeBooleanArray(this.f2001);
        parcel.writeInt(this.f2009);
        parcel.writeInt(this.f2010);
        parcel.writeInt(this.f2008);
        parcel.writeInt(this.f2006);
        parcel.writeByte(this.f2007 ? (byte) 1 : (byte) 0);
    }
}
