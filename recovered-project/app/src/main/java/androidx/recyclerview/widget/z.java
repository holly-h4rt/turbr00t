package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class z implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ?? obj = new Object();
        obj.f1443 = parcel.readInt();
        obj.f1444 = parcel.readInt();
        obj.f1445 = parcel.readInt() == 1;
        int readInt = parcel.readInt();
        if (readInt > 0) {
            int[] iArr = new int[readInt];
            obj.f1446 = iArr;
            parcel.readIntArray(iArr);
        }
        return obj;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[i2];
    }
}
