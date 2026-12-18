package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import i.a53;
import i.t2;
import i.z43;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new t2(11);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final a53 f1646;

    public ParcelImpl(Parcel parcel) {
        this.f1646 = new z43(parcel).m10041();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        new z43(parcel).m10034(this.f1646);
    }
}
