package com.aspsine.multithreaddownload.db;

import android.os.Parcel;
import android.os.Parcelable;
import i.t2;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ThreadInfo implements Parcelable {
    public static final Parcelable.Creator<ThreadInfo> CREATOR = new t2(15);
    public String O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public long f1787;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public long f1788;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public long f1789;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f1790;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f1791;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public long f1792;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public long f1793;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public String f1794;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public String f1795;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f1796;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public String f1797;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f1798;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f1799;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public long f1800;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public double f1801;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public String f1802;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public String f1803;

    public ThreadInfo() {
        this.f1787 = 0L;
        this.f1788 = 0L;
        this.f1789 = 0L;
        this.f1796 = 0;
        this.f1800 = 0L;
        this.f1801 = 0.0d;
        this.f1798 = false;
        this.f1799 = 0;
    }

    public ThreadInfo(int i2, String str, long j, long j2, long j3) {
        this.f1787 = 0L;
        this.f1788 = 0L;
        this.f1789 = 0L;
        this.f1796 = 0;
        this.f1800 = 0L;
        this.f1801 = 0.0d;
        this.f1798 = false;
        this.f1799 = 0;
        this.f1790 = i2;
        this.f1791 = str != null ? str.toUpperCase(Locale.ROOT) : str;
        this.f1793 = j;
        this.f1792 = j2;
        this.f1787 = 0L;
        this.f1788 = j3;
    }

    public ThreadInfo(long j, long j2, String str, int i2) {
        this.f1787 = 0L;
        this.f1788 = 0L;
        this.f1789 = 0L;
        this.f1796 = 0;
        this.f1800 = 0L;
        this.f1801 = 0.0d;
        this.f1798 = false;
        this.f1799 = 0;
        this.f1790 = i2;
        this.f1791 = str != null ? str.toUpperCase(Locale.ROOT) : str;
        this.f1787 = j;
        this.f1788 = j2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f1790);
        parcel.writeString(this.f1791);
        parcel.writeLong(this.f1793);
        parcel.writeLong(this.f1792);
        parcel.writeLong(this.f1787);
        parcel.writeLong(this.f1788);
        parcel.writeLong(this.f1789);
        parcel.writeString(this.f1802);
        parcel.writeString(this.f1803);
        parcel.writeString(this.f1797);
        parcel.writeString(this.f1795);
        parcel.writeInt(this.f1796);
        parcel.writeLong(this.f1800);
        parcel.writeDouble(this.f1801);
        parcel.writeByte(this.f1798 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.O);
        parcel.writeInt(this.f1799);
        parcel.writeString(this.f1794);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m2642(boolean z) {
        this.f1798 = z;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m2643(int i2) {
        this.f1790 = i2;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m2644(String str) {
        if (str != null) {
            str = str.toUpperCase(Locale.ROOT);
        }
        this.f1791 = str;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final long m2645() {
        return this.f1793;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String m2646() {
        String str = this.f1802;
        return str == null ? "" : str;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final String m2647() {
        String str = this.f1794;
        return str == null ? "" : str;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final int m2648() {
        return this.f1796;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m2649(long j) {
        this.f1792 = j;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String m2650() {
        String str = this.f1803;
        return str == null ? "" : str;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int m2651() {
        return this.f1790;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final String m2652() {
        String str = this.f1795;
        return str == null ? "" : str;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final String m2653() {
        String str = this.f1797;
        return str == null ? "" : str;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final String m2654() {
        return this.f1791;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final long m2655() {
        return this.f1788;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String m2656() {
        String str = this.O;
        return str == null ? "" : str;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, com.aspsine.multithreaddownload.db.ThreadInfo] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ThreadInfo m2657() {
        int i2 = this.f1790;
        String str = this.f1791;
        long j = this.f1793;
        long j2 = this.f1792;
        long j3 = this.f1787;
        long j4 = this.f1788;
        long j5 = this.f1789;
        String str2 = this.f1802;
        String str3 = this.f1803;
        String str4 = this.f1797;
        String str5 = this.f1795;
        int i3 = this.f1796;
        long j6 = this.f1800;
        boolean z = this.f1798;
        String str6 = this.O;
        double d = this.f1801;
        int i4 = this.f1799;
        String str7 = this.f1794;
        ?? obj = new Object();
        obj.f1790 = i2;
        obj.f1791 = str;
        obj.f1793 = j;
        obj.f1792 = j2;
        obj.f1787 = j3;
        obj.f1788 = j4;
        obj.f1789 = j5;
        obj.f1802 = str2;
        obj.f1803 = str3;
        obj.f1797 = str4;
        obj.f1795 = str5;
        obj.f1796 = i3;
        obj.f1800 = j6;
        obj.f1798 = z;
        obj.O = str6;
        obj.f1801 = d;
        obj.f1799 = i4;
        obj.f1794 = str7;
        return obj;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final long m2658() {
        return this.f1787;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final void m2659() {
        this.f1793 = 0L;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m2660(String str, String str2) {
        this.f1802 = str;
        this.f1794 = str2;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void m2661(int i2) {
        this.f1796 = i2;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m2662(String str) {
        this.f1802 = str;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m2663(long j) {
        this.f1788 = j;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void m2664() {
        this.f1799 = 1;
    }
}
