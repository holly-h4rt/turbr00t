package com.codetroopers.betterpickers.timepicker;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.codetroopers.betterpickers.timepicker.TimePicker;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View$BaseSavedState, com.codetroopers.betterpickers.timepicker.TimePicker$SavedState, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ?? baseSavedState = new View.BaseSavedState(parcel);
        baseSavedState.f2032 = parcel.readInt();
        parcel.readIntArray(baseSavedState.f2033);
        baseSavedState.f2034 = parcel.readInt();
        return baseSavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new TimePicker.SavedState[i2];
    }
}
