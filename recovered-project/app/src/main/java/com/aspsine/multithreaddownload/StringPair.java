package com.aspsine.multithreaddownload;

import android.os.Parcel;
import android.os.Parcelable;
import i.md2;
import i.t2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class StringPair implements Parcelable {
    public static final Parcelable.Creator<StringPair> CREATOR = new t2(14);

    @md2("bol")
    @xh0
    private boolean bol;

    @md2("key")
    @xh0
    private String key;

    @md2("val")
    @xh0
    private String val;

    public StringPair() {
    }

    public StringPair(Parcel parcel) {
        this.key = parcel.readString();
        this.val = parcel.readString();
        this.bol = parcel.readByte() != 0;
    }

    public StringPair(String str) {
        this.key = str;
    }

    public StringPair(String str, String str2) {
        this.key = str;
        this.val = str2;
    }

    public StringPair(String str, String str2, boolean z) {
        this.key = str;
        this.val = str2;
        this.bol = z;
    }

    public StringPair(String str, boolean z) {
        this.key = str;
        this.bol = z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getKey() {
        return this.key;
    }

    public String getVal() {
        return this.val;
    }

    public boolean isBol() {
        return this.bol;
    }

    public void setBol(boolean z) {
        this.bol = z;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setVal(String str) {
        this.val = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.key);
        parcel.writeString(this.val);
        parcel.writeByte(this.bol ? (byte) 1 : (byte) 0);
    }
}
