package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new b(1);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f1106;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f1107;

    public BackStackState(Parcel parcel) {
        this.f1106 = parcel.createStringArrayList();
        this.f1107 = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
    }

    public BackStackState(ArrayList arrayList, ArrayList arrayList2) {
        this.f1106 = arrayList;
        this.f1107 = arrayList2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeStringList(this.f1106);
        parcel.writeTypedList(this.f1107);
    }
}
