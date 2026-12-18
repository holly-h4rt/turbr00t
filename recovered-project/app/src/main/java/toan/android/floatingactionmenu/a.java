package toan.android.floatingactionmenu;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import toan.android.floatingactionmenu.FloatingActionsMenu;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View$BaseSavedState, java.lang.Object, toan.android.floatingactionmenu.FloatingActionsMenu$SavedState] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ?? baseSavedState = new View.BaseSavedState(parcel);
        baseSavedState.f18715 = parcel.readInt() == 1;
        return baseSavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new FloatingActionsMenu.SavedState[i2];
    }
}
