package com.aspsine.multithreaddownload.util;

import android.os.Parcel;
import android.os.Parcelable;
import i.t2;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class LongPair implements Parcelable {
    public static final Parcelable.Creator<LongPair> CREATOR = new t2(9);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public long f1804;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public long f1805;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f1804);
        parcel.writeLong(this.f1805);
    }
}
