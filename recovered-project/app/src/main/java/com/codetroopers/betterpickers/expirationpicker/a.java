package com.codetroopers.betterpickers.expirationpicker;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.codetroopers.betterpickers.expirationpicker.ExpirationPicker;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View$BaseSavedState, java.lang.Object, com.codetroopers.betterpickers.expirationpicker.ExpirationPicker$SavedState] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ?? baseSavedState = new View.BaseSavedState(parcel);
        baseSavedState.f1902 = parcel.readInt();
        parcel.readIntArray(baseSavedState.f1903);
        baseSavedState.f1904 = parcel.readInt();
        return baseSavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new ExpirationPicker.SavedState[i2];
    }
}
