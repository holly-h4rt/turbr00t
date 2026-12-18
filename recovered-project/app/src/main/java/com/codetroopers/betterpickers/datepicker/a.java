package com.codetroopers.betterpickers.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.codetroopers.betterpickers.datepicker.DatePicker;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View$BaseSavedState, java.lang.Object, com.codetroopers.betterpickers.datepicker.DatePicker$SavedState] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ?? baseSavedState = new View.BaseSavedState(parcel);
        baseSavedState.f1866 = parcel.readInt();
        baseSavedState.f1867 = parcel.readInt();
        parcel.readIntArray(baseSavedState.f1869);
        parcel.readIntArray(baseSavedState.f1868);
        baseSavedState.f1865 = parcel.readInt();
        return baseSavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new DatePicker.SavedState[i2];
    }
}
