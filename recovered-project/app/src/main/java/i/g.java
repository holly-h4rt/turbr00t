package i;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class g implements Parcelable.ClassLoaderCreator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        if (parcel.readParcelable(null) == null) {
            return AbsSavedState.EMPTY_STATE;
        }
        jk.m6318("superState must be null");
        return null;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        if (parcel.readParcelable(classLoader) == null) {
            return AbsSavedState.EMPTY_STATE;
        }
        jk.m6318("superState must be null");
        return null;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new AbsSavedState[i2];
    }
}
