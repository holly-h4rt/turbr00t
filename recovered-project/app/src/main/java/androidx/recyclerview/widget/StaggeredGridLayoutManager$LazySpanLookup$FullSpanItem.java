package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
class StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem implements Parcelable {
    public static final Parcelable.Creator<StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> CREATOR = new Object();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f1443;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f1444;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f1445;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int[] f1446;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f1443 + ", mGapDir=" + this.f1444 + ", mHasUnwantedGapAfter=" + this.f1445 + ", mGapPerSpan=" + Arrays.toString(this.f1446) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int length;
        parcel.writeInt(this.f1443);
        parcel.writeInt(this.f1444);
        parcel.writeInt(this.f1445 ? 1 : 0);
        int[] iArr = this.f1446;
        if (iArr == null || (length = iArr.length) <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(length);
            parcel.writeIntArray(this.f1446);
        }
    }
}
