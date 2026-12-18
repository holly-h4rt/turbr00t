package idm.internet.download.manager;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import i.d43;
import i.ox0;
import i.t2;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class CustomColor implements Parcelable {
    public static final Parcelable.Creator<CustomColor> CREATOR = new t2(3);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public String f17597;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f17598;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f17599;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f17600;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f17601;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String f17602;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public String f17603;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f17604;

    public CustomColor(ColorSelection colorSelection, int i2, int i3, int i4, int i5) {
        this.f17604 = false;
        this.f17600 = i2;
        String string = colorSelection.getString(i3);
        this.f17601 = string;
        String string2 = colorSelection.getString(i4);
        this.f17603 = string2;
        String string3 = colorSelection.getApplicationContext().getString(i3);
        this.f17602 = string3;
        CharSequence[] charSequenceArr = {string3};
        String string4 = colorSelection.getApplicationContext().getString(i4);
        this.f17597 = string4;
        if (d43.m4339(string, charSequenceArr)) {
            this.f17602 = null;
        }
        if (d43.m4339(string2, string4)) {
            this.f17597 = null;
        }
        this.f17598 = i5;
        this.f17599 = i5;
        this.f17604 = false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f17600);
        parcel.writeString(this.f17601);
        parcel.writeString(this.f17603);
        parcel.writeString(this.f17602);
        parcel.writeString(this.f17597);
        parcel.writeInt(this.f17598);
        parcel.writeInt(this.f17599);
        parcel.writeByte(this.f17604 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10505(Context context) {
        boolean z;
        HashMap hashMap;
        StringBuilder sb;
        ox0 m4567 = d43.m4567(context);
        int i2 = this.f17600;
        int i3 = m4567.f11018;
        if (i3 == 2) {
            hashMap = m4567.f11132;
            sb = new StringBuilder("color_");
        } else if (i3 != 3) {
            z = false;
            this.f17604 = z;
        } else {
            hashMap = m4567.f11135;
            sb = new StringBuilder("color_");
        }
        sb.append(i2);
        z = hashMap.containsKey(sb.toString());
        this.f17604 = z;
    }
}
