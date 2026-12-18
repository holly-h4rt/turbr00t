package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new b(2);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public String f1115 = null;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public ArrayList f1116 = new ArrayList();

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public ArrayList f1117 = new ArrayList();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ArrayList f1118;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ArrayList f1119;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f1120;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public BackStackRecordState[] f1121;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public ArrayList f1122;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeStringList(this.f1118);
        parcel.writeStringList(this.f1119);
        parcel.writeTypedArray(this.f1121, i2);
        parcel.writeInt(this.f1120);
        parcel.writeString(this.f1115);
        parcel.writeStringList(this.f1116);
        parcel.writeTypedList(this.f1117);
        parcel.writeTypedList(this.f1122);
    }
}
