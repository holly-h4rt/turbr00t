package androidx.appcompat.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: RBMods */
/* loaded from: classes.dex */
class AppCompatDelegateImpl$PanelFeatureState$SavedState implements Parcelable {
    public static final Parcelable.Creator<AppCompatDelegateImpl$PanelFeatureState$SavedState> CREATOR = new Object();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f589;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f590;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Bundle f591;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static AppCompatDelegateImpl$PanelFeatureState$SavedState m2113(Parcel parcel, ClassLoader classLoader) {
        AppCompatDelegateImpl$PanelFeatureState$SavedState appCompatDelegateImpl$PanelFeatureState$SavedState = new AppCompatDelegateImpl$PanelFeatureState$SavedState();
        appCompatDelegateImpl$PanelFeatureState$SavedState.f589 = parcel.readInt();
        boolean z = parcel.readInt() == 1;
        appCompatDelegateImpl$PanelFeatureState$SavedState.f590 = z;
        if (z) {
            appCompatDelegateImpl$PanelFeatureState$SavedState.f591 = parcel.readBundle(classLoader);
        }
        return appCompatDelegateImpl$PanelFeatureState$SavedState;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f589);
        parcel.writeInt(this.f590 ? 1 : 0);
        if (this.f590) {
            parcel.writeBundle(this.f591);
        }
    }
}
