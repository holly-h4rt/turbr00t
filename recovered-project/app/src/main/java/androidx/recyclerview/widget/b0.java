package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class b0 implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ?? obj = new Object();
        obj.f1450 = parcel.readInt();
        obj.f1451 = parcel.readInt();
        int readInt = parcel.readInt();
        obj.f1453 = readInt;
        if (readInt > 0) {
            int[] iArr = new int[readInt];
            obj.f1452 = iArr;
            parcel.readIntArray(iArr);
        }
        int readInt2 = parcel.readInt();
        obj.f1447 = readInt2;
        if (readInt2 > 0) {
            int[] iArr2 = new int[readInt2];
            obj.f1448 = iArr2;
            parcel.readIntArray(iArr2);
        }
        obj.f1455 = parcel.readInt() == 1;
        obj.f1456 = parcel.readInt() == 1;
        obj.f1454 = parcel.readInt() == 1;
        obj.f1449 = parcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
        return obj;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new StaggeredGridLayoutManager.SavedState[i2];
    }
}
