package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import i.d81;
import i.jk;
import i.lp0;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new b(0);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f1092;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final String f1093;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final int f1094;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int[] f1095;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f1096;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int[] f1097;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int[] f1098;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final CharSequence f1099;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final ArrayList f1100;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final int f1101;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final ArrayList f1102;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final boolean f1103;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final int f1104;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final CharSequence f1105;

    public BackStackRecordState(Parcel parcel) {
        this.f1095 = parcel.createIntArray();
        this.f1096 = parcel.createStringArrayList();
        this.f1098 = parcel.createIntArray();
        this.f1097 = parcel.createIntArray();
        this.f1092 = parcel.readInt();
        this.f1093 = parcel.readString();
        this.f1094 = parcel.readInt();
        this.f1104 = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f1105 = (CharSequence) creator.createFromParcel(parcel);
        this.f1101 = parcel.readInt();
        this.f1099 = (CharSequence) creator.createFromParcel(parcel);
        this.f1100 = parcel.createStringArrayList();
        this.f1102 = parcel.createStringArrayList();
        this.f1103 = parcel.readInt() != 0;
    }

    public BackStackRecordState(a aVar) {
        int size = aVar.mOps.size();
        this.f1095 = new int[size * 6];
        if (!aVar.mAddToBackStack) {
            jk.m6318("Not on back stack");
            throw null;
        }
        this.f1096 = new ArrayList(size);
        this.f1098 = new int[size];
        this.f1097 = new int[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            lp0 lp0Var = aVar.mOps.get(i3);
            int i4 = i2 + 1;
            this.f1095[i2] = lp0Var.f9082;
            ArrayList arrayList = this.f1096;
            Fragment fragment = lp0Var.f9081;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f1095;
            iArr[i4] = lp0Var.f9083 ? 1 : 0;
            iArr[i2 + 2] = lp0Var.f9077;
            iArr[i2 + 3] = lp0Var.f9075;
            int i5 = i2 + 5;
            iArr[i2 + 4] = lp0Var.f9076;
            i2 += 6;
            iArr[i5] = lp0Var.f9079;
            this.f1098[i3] = lp0Var.f9080.ordinal();
            this.f1097[i3] = lp0Var.f9078.ordinal();
        }
        this.f1092 = aVar.mTransition;
        this.f1093 = aVar.mName;
        this.f1094 = aVar.f1144;
        this.f1104 = aVar.mBreadCrumbTitleRes;
        this.f1105 = aVar.mBreadCrumbTitleText;
        this.f1101 = aVar.mBreadCrumbShortTitleRes;
        this.f1099 = aVar.mBreadCrumbShortTitleText;
        this.f1100 = aVar.mSharedElementSourceNames;
        this.f1102 = aVar.mSharedElementTargetNames;
        this.f1103 = aVar.mReorderingAllowed;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeIntArray(this.f1095);
        parcel.writeStringList(this.f1096);
        parcel.writeIntArray(this.f1098);
        parcel.writeIntArray(this.f1097);
        parcel.writeInt(this.f1092);
        parcel.writeString(this.f1093);
        parcel.writeInt(this.f1094);
        parcel.writeInt(this.f1104);
        TextUtils.writeToParcel(this.f1105, parcel, 0);
        parcel.writeInt(this.f1101);
        TextUtils.writeToParcel(this.f1099, parcel, 0);
        parcel.writeStringList(this.f1100);
        parcel.writeStringList(this.f1102);
        parcel.writeInt(this.f1103 ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [i.lp0, java.lang.Object] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2278(a aVar) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f1095;
            boolean z = true;
            if (i2 >= iArr.length) {
                aVar.mTransition = this.f1092;
                aVar.mName = this.f1093;
                aVar.mAddToBackStack = true;
                aVar.mBreadCrumbTitleRes = this.f1104;
                aVar.mBreadCrumbTitleText = this.f1105;
                aVar.mBreadCrumbShortTitleRes = this.f1101;
                aVar.mBreadCrumbShortTitleText = this.f1099;
                aVar.mSharedElementSourceNames = this.f1100;
                aVar.mSharedElementTargetNames = this.f1102;
                aVar.mReorderingAllowed = this.f1103;
                return;
            }
            ?? obj = new Object();
            int i4 = i2 + 1;
            obj.f9082 = iArr[i2];
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(aVar);
                int i5 = iArr[i4];
            }
            obj.f9080 = d81.values()[this.f1098[i3]];
            obj.f9078 = d81.values()[this.f1097[i3]];
            int i6 = i2 + 2;
            if (iArr[i4] == 0) {
                z = false;
            }
            obj.f9083 = z;
            int i7 = iArr[i6];
            obj.f9077 = i7;
            int i8 = iArr[i2 + 3];
            obj.f9075 = i8;
            int i9 = i2 + 5;
            int i10 = iArr[i2 + 4];
            obj.f9076 = i10;
            i2 += 6;
            int i11 = iArr[i9];
            obj.f9079 = i11;
            aVar.mEnterAnim = i7;
            aVar.mExitAnim = i8;
            aVar.mPopEnterAnim = i10;
            aVar.mPopExitAnim = i11;
            aVar.addOp(obj);
            i3++;
        }
    }
}
