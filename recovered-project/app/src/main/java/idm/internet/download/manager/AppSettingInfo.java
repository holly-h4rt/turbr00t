package idm.internet.download.manager;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import i.d43;
import i.gi1;
import i.t2;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class AppSettingInfo implements Parcelable, gi1 {
    public static final Parcelable.Creator<AppSettingInfo> CREATOR = new t2(1);
    public String O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Class f17541;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f17544;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f17545;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String f17546;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public String f17547;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public String f17548;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public String f17549;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public String f17550;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public String f17551;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public String f17552;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public String f17553;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f17542 = -1;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f17543 = -1;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f17554 = -1;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f17555 = -1;

    public AppSettingInfo() {
    }

    public AppSettingInfo(String str, String str2, String str3, boolean z) {
        this.f17544 = z;
        this.f17546 = str;
        this.f17545 = str2;
        this.f17547 = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // i.gi1
    public final CharSequence getText(Context context) {
        String str = this.f17548;
        String str2 = this.f17549;
        HashMap hashMap = d43.O;
        return str == null ? str2 : str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeByte(this.f17544 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f17545);
        parcel.writeString(this.f17547);
        parcel.writeString(this.f17546);
        parcel.writeInt(this.f17542);
        parcel.writeInt(this.f17543);
        parcel.writeInt(this.f17554);
        parcel.writeInt(this.f17555);
        parcel.writeString(this.f17550);
        parcel.writeString(this.f17548);
        parcel.writeString(this.f17549);
        parcel.writeString(this.f17552);
        parcel.writeString(this.f17553);
        parcel.writeString(this.f17551);
        parcel.writeString(this.O);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m10463(String str) {
        this.f17550 = str;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m10464(String str) {
        this.f17548 = str;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m10465(String str) {
        this.O = str;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m10466(int i2) {
        this.f17542 = i2;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m10467(String str) {
        this.f17552 = str;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String m10468() {
        return this.f17553;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final String m10469() {
        return this.f17552;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m10470(String str) {
        this.f17551 = str;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final String m10471() {
        return this.f17550;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final String m10472() {
        return this.f17548;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String m10473() {
        return this.O;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String m10474() {
        return this.f17551;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String m10475() {
        return this.f17549;
    }
}
