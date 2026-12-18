package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f1145;

    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.fragment.app.FragmentManagerState, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i2 = this.f1145;
        if (i2 == 0) {
            return new BackStackRecordState(parcel);
        }
        if (i2 == 1) {
            return new BackStackState(parcel);
        }
        if (i2 != 2) {
            return new FragmentState(parcel);
        }
        ?? obj = new Object();
        obj.f1115 = null;
        obj.f1116 = new ArrayList();
        obj.f1117 = new ArrayList();
        obj.f1118 = parcel.createStringArrayList();
        obj.f1119 = parcel.createStringArrayList();
        obj.f1121 = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        obj.f1120 = parcel.readInt();
        obj.f1115 = parcel.readString();
        obj.f1116 = parcel.createStringArrayList();
        obj.f1117 = parcel.createTypedArrayList(BackStackState.CREATOR);
        obj.f1122 = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
        return obj;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        int i3 = this.f1145;
        return i3 != 0 ? i3 != 1 ? i3 != 2 ? new FragmentState[i2] : new FragmentManagerState[i2] : new BackStackState[i2] : new BackStackRecordState[i2];
    }
}
