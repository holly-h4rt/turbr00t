package com.codetroopers.betterpickers.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.codetroopers.betterpickers.widget.UnderlinePageIndicatorPicker;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View$BaseSavedState, com.codetroopers.betterpickers.widget.UnderlinePageIndicatorPicker$SavedState, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ?? baseSavedState = new View.BaseSavedState(parcel);
        baseSavedState.f2054 = parcel.readInt();
        return baseSavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new UnderlinePageIndicatorPicker.SavedState[i2];
    }
}
