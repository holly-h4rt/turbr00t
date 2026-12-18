package androidx.viewpager2.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class a implements Parcelable.ClassLoaderCreator {
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View$BaseSavedState, androidx.viewpager2.widget.ViewPager2$SavedState, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ?? baseSavedState = new View.BaseSavedState(parcel, null);
        baseSavedState.f1707 = parcel.readInt();
        baseSavedState.f1708 = parcel.readInt();
        baseSavedState.f1709 = parcel.readParcelable(null);
        return baseSavedState;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View$BaseSavedState, androidx.viewpager2.widget.ViewPager2$SavedState, java.lang.Object] */
    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        ?? baseSavedState = new View.BaseSavedState(parcel, classLoader);
        baseSavedState.f1707 = parcel.readInt();
        baseSavedState.f1708 = parcel.readInt();
        baseSavedState.f1709 = parcel.readParcelable(classLoader);
        return baseSavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new ViewPager2.SavedState[i2];
    }
}
