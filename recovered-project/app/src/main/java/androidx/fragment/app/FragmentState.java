package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import i.d81;
import i.oo0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new b(3);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f1123;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final String f1124;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final boolean f1125;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f1126;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f1127;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f1128;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f1129;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final int f1130;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final String f1131;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final boolean f1132;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final int f1133;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final boolean f1134;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final boolean f1135;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final boolean f1136;

    public FragmentState(Parcel parcel) {
        this.f1126 = parcel.readString();
        this.f1127 = parcel.readString();
        this.f1129 = parcel.readInt() != 0;
        this.f1128 = parcel.readInt();
        this.f1123 = parcel.readInt();
        this.f1124 = parcel.readString();
        this.f1125 = parcel.readInt() != 0;
        this.f1135 = parcel.readInt() != 0;
        this.f1136 = parcel.readInt() != 0;
        this.f1132 = parcel.readInt() != 0;
        this.f1130 = parcel.readInt();
        this.f1131 = parcel.readString();
        this.f1133 = parcel.readInt();
        this.f1134 = parcel.readInt() != 0;
    }

    public FragmentState(Fragment fragment) {
        this.f1126 = fragment.getClass().getName();
        this.f1127 = fragment.mWho;
        this.f1129 = fragment.mFromLayout;
        this.f1128 = fragment.mFragmentId;
        this.f1123 = fragment.mContainerId;
        this.f1124 = fragment.mTag;
        this.f1125 = fragment.mRetainInstance;
        this.f1135 = fragment.mRemoving;
        this.f1136 = fragment.mDetached;
        this.f1132 = fragment.mHidden;
        this.f1130 = fragment.mMaxState.ordinal();
        this.f1131 = fragment.mTargetWho;
        this.f1133 = fragment.mTargetRequestCode;
        this.f1134 = fragment.mUserVisibleHint;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f1126);
        sb.append(" (");
        sb.append(this.f1127);
        sb.append(")}:");
        if (this.f1129) {
            sb.append(" fromLayout");
        }
        int i2 = this.f1123;
        if (i2 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i2));
        }
        String str = this.f1124;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f1125) {
            sb.append(" retainInstance");
        }
        if (this.f1135) {
            sb.append(" removing");
        }
        if (this.f1136) {
            sb.append(" detached");
        }
        if (this.f1132) {
            sb.append(" hidden");
        }
        String str2 = this.f1131;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.f1133);
        }
        if (this.f1134) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f1126);
        parcel.writeString(this.f1127);
        parcel.writeInt(this.f1129 ? 1 : 0);
        parcel.writeInt(this.f1128);
        parcel.writeInt(this.f1123);
        parcel.writeString(this.f1124);
        parcel.writeInt(this.f1125 ? 1 : 0);
        parcel.writeInt(this.f1135 ? 1 : 0);
        parcel.writeInt(this.f1136 ? 1 : 0);
        parcel.writeInt(this.f1132 ? 1 : 0);
        parcel.writeInt(this.f1130);
        parcel.writeString(this.f1131);
        parcel.writeInt(this.f1133);
        parcel.writeInt(this.f1134 ? 1 : 0);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Fragment m2290(oo0 oo0Var, ClassLoader classLoader) {
        Fragment mo7743 = oo0Var.mo7743(this.f1126);
        mo7743.mWho = this.f1127;
        mo7743.mFromLayout = this.f1129;
        mo7743.mRestored = true;
        mo7743.mFragmentId = this.f1128;
        mo7743.mContainerId = this.f1123;
        mo7743.mTag = this.f1124;
        mo7743.mRetainInstance = this.f1125;
        mo7743.mRemoving = this.f1135;
        mo7743.mDetached = this.f1136;
        mo7743.mHidden = this.f1132;
        mo7743.mMaxState = d81.values()[this.f1130];
        mo7743.mTargetWho = this.f1131;
        mo7743.mTargetRequestCode = this.f1133;
        mo7743.mUserVisibleHint = this.f1134;
        return mo7743;
    }
}
