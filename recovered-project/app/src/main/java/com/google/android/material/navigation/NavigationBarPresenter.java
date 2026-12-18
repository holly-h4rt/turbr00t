package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import com.google.android.material.badge.BadgeUtils;
import com.google.android.material.internal.ParcelableSparseArray;
import i.gl1;
import i.hl1;
import i.kl1;
import i.rj2;
import i.tk1;
import i.zk1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class NavigationBarPresenter implements hl1 {
    private int id;
    private NavigationBarMenuView menuView;
    private boolean updateSuspended = false;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.material.navigation.NavigationBarPresenter.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i2) {
                return new SavedState[i2];
            }
        };
        ParcelableSparseArray badgeSavedStates;
        int selectedItemId;

        public SavedState() {
        }

        public SavedState(Parcel parcel) {
            this.selectedItemId = parcel.readInt();
            this.badgeSavedStates = (ParcelableSparseArray) parcel.readParcelable(getClass().getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.selectedItemId);
            parcel.writeParcelable(this.badgeSavedStates, 0);
        }
    }

    @Override // i.hl1
    public boolean collapseItemActionView(tk1 tk1Var, zk1 zk1Var) {
        return false;
    }

    @Override // i.hl1
    public boolean expandItemActionView(tk1 tk1Var, zk1 zk1Var) {
        return false;
    }

    @Override // i.hl1
    public boolean flagActionItems() {
        return false;
    }

    @Override // i.hl1
    public int getId() {
        return this.id;
    }

    public kl1 getMenuView(ViewGroup viewGroup) {
        return this.menuView;
    }

    @Override // i.hl1
    public void initForMenu(Context context, tk1 tk1Var) {
        this.menuView.initialize(tk1Var);
    }

    @Override // i.hl1
    public void onCloseMenu(tk1 tk1Var, boolean z) {
    }

    @Override // i.hl1
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.menuView.tryRestoreSelectedItemId(savedState.selectedItemId);
            this.menuView.restoreBadgeDrawables(BadgeUtils.createBadgeDrawablesFromSavedStates(this.menuView.getContext(), savedState.badgeSavedStates));
        }
    }

    @Override // i.hl1
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.selectedItemId = this.menuView.getSelectedItemId();
        savedState.badgeSavedStates = BadgeUtils.createParcelableBadgeStates(this.menuView.getBadgeDrawables());
        return savedState;
    }

    @Override // i.hl1
    public boolean onSubMenuSelected(rj2 rj2Var) {
        return false;
    }

    @Override // i.hl1
    public void setCallback(gl1 gl1Var) {
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setMenuView(NavigationBarMenuView navigationBarMenuView) {
        this.menuView = navigationBarMenuView;
    }

    public void setUpdateSuspended(boolean z) {
        this.updateSuspended = z;
    }

    @Override // i.hl1
    public void updateMenuView(boolean z) {
        if (this.updateSuspended) {
            return;
        }
        NavigationBarMenuView navigationBarMenuView = this.menuView;
        if (z) {
            navigationBarMenuView.buildMenuView();
        } else {
            navigationBarMenuView.updateMenuView();
        }
    }
}
