package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import i.q23;
import i.t2;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new t2(13);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f1221;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f1222;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f1223;

    static {
        q23.m8333(0);
        q23.m8333(1);
        q23.m8333(2);
    }

    public StreamKey(Parcel parcel) {
        this.f1221 = parcel.readInt();
        this.f1222 = parcel.readInt();
        this.f1223 = parcel.readInt();
    }

    @Override // java.lang.Comparable
    public final int compareTo(StreamKey streamKey) {
        StreamKey streamKey2 = streamKey;
        int i2 = this.f1221 - streamKey2.f1221;
        if (i2 != 0) {
            return i2;
        }
        int i3 = this.f1222 - streamKey2.f1222;
        return i3 == 0 ? this.f1223 - streamKey2.f1223 : i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StreamKey.class == obj.getClass()) {
            StreamKey streamKey = (StreamKey) obj;
            if (this.f1221 == streamKey.f1221 && this.f1222 == streamKey.f1222 && this.f1223 == streamKey.f1223) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f1221 * 31) + this.f1222) * 31) + this.f1223;
    }

    public final String toString() {
        return this.f1221 + "." + this.f1222 + "." + this.f1223;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f1221);
        parcel.writeInt(this.f1222);
        parcel.writeInt(this.f1223);
    }
}
