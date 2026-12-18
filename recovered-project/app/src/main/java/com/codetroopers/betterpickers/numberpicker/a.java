package com.codetroopers.betterpickers.numberpicker;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.codetroopers.betterpickers.numberpicker.NumberPicker;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View$BaseSavedState, com.codetroopers.betterpickers.numberpicker.NumberPicker$SavedState, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ?? baseSavedState = new View.BaseSavedState(parcel);
        baseSavedState.f1959 = parcel.readInt();
        int readInt = parcel.readInt();
        if (readInt > 0) {
            int[] iArr = new int[readInt];
            baseSavedState.f1960 = iArr;
            parcel.readIntArray(iArr);
        }
        baseSavedState.f1961 = parcel.readInt();
        return baseSavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new NumberPicker.SavedState[i2];
    }
}
