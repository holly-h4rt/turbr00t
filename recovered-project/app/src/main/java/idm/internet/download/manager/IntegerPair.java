package idm.internet.download.manager;

import android.os.Parcel;
import android.os.Parcelable;
import i.t2;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class IntegerPair implements Parcelable {
    public static final Parcelable.Creator<IntegerPair> CREATOR = new t2(7);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f17888;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f17889;

    public IntegerPair(int i2, int i3) {
        this.f17888 = i2;
        this.f17889 = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f17888);
        parcel.writeInt(this.f17889);
    }
}
