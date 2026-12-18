package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.turbr00t.idm.R;
import i.fl1;
import i.gl1;
import i.h2;
import i.jl1;
import i.k2;
import i.kl1;
import i.m2;
import i.ng;
import i.rj2;
import i.tk1;
import i.yr0;
import i.ze2;
import i.zk1;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ActionMenuPresenter extends ng implements k2 {
    private static final String TAG = "ActionMenuPresenter";
    private final SparseBooleanArray mActionButtonGroups;
    ActionButtonSubmenu mActionButtonPopup;
    private int mActionItemWidthLimit;
    private boolean mExpandedActionViewsExclusive;
    private int mMaxItems;
    private boolean mMaxItemsSet;
    private int mMinCellSize;
    int mOpenSubMenuId;
    OverflowMenuButton mOverflowButton;
    OverflowPopup mOverflowPopup;
    private Drawable mPendingOverflowIcon;
    private boolean mPendingOverflowIconSet;
    private ActionMenuPopupCallback mPopupCallback;
    final PopupPresenterCallback mPopupPresenterCallback;
    OpenOverflowRunnable mPostedOpenRunnable;
    private boolean mReserveOverflow;
    private boolean mReserveOverflowSet;
    private boolean mStrictWidthLimit;
    private int mWidthLimit;
    private boolean mWidthLimitSet;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class ActionButtonSubmenu extends fl1 {
        public ActionButtonSubmenu(Context context, rj2 rj2Var, View view) {
            super(R.attr.actionOverflowMenuStyle, 0, context, view, rj2Var, false);
            if ((((zk1) rj2Var.getItem()).f17380 & 32) != 32) {
                View view2 = ActionMenuPresenter.this.mOverflowButton;
                setAnchorView(view2 == null ? (View) ((ng) ActionMenuPresenter.this).mMenuView : view2);
            }
            setPresenterCallback(ActionMenuPresenter.this.mPopupPresenterCallback);
        }

        @Override // i.fl1
        public void onDismiss() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.mActionButtonPopup = null;
            actionMenuPresenter.mOpenSubMenuId = 0;
            super.onDismiss();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class ActionMenuPopupCallback extends h2 {
        public ActionMenuPopupCallback() {
        }

        @Override // i.h2
        public ze2 getPopup() {
            ActionButtonSubmenu actionButtonSubmenu = ActionMenuPresenter.this.mActionButtonPopup;
            if (actionButtonSubmenu != null) {
                return actionButtonSubmenu.getPopup();
            }
            return null;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class OpenOverflowRunnable implements Runnable {
        private OverflowPopup mPopup;

        public OpenOverflowRunnable(OverflowPopup overflowPopup) {
            this.mPopup = overflowPopup;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((ng) ActionMenuPresenter.this).mMenu != null) {
                ((ng) ActionMenuPresenter.this).mMenu.changeMenuMode();
            }
            View view = (View) ((ng) ActionMenuPresenter.this).mMenuView;
            if (view != null && view.getWindowToken() != null && this.mPopup.tryShow()) {
                ActionMenuPresenter.this.mOverflowPopup = this.mPopup;
            }
            ActionMenuPresenter.this.mPostedOpenRunnable = null;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class OverflowMenuButton extends AppCompatImageView implements ActionMenuView.ActionMenuChildView {
        public OverflowMenuButton(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            TooltipCompat.setTooltipText(this, getContentDescription());
            setOnTouchListener(new ForwardingListener(this) { // from class: androidx.appcompat.widget.ActionMenuPresenter.OverflowMenuButton.1
                @Override // androidx.appcompat.widget.ForwardingListener
                public ze2 getPopup() {
                    OverflowPopup overflowPopup = ActionMenuPresenter.this.mOverflowPopup;
                    if (overflowPopup == null) {
                        return null;
                    }
                    return overflowPopup.getPopup();
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                public boolean onForwardingStarted() {
                    ActionMenuPresenter.this.showOverflowMenu();
                    return true;
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                public boolean onForwardingStopped() {
                    ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                    if (actionMenuPresenter.mPostedOpenRunnable != null) {
                        return false;
                    }
                    actionMenuPresenter.hideOverflowMenu();
                    return true;
                }
            });
        }

        @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
        public boolean needsDividerAfter() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
        public boolean needsDividerBefore() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (!super.performClick()) {
                playSoundEffect(0);
                ActionMenuPresenter.this.showOverflowMenu();
            }
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i2, int i3, int i4, int i5) {
            boolean frame = super.setFrame(i2, i3, i4, i5);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                background.setHotspotBounds(paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class OverflowPopup extends fl1 {
        public OverflowPopup(Context context, tk1 tk1Var, View view, boolean z) {
            super(R.attr.actionOverflowMenuStyle, 0, context, view, tk1Var, z);
            setGravity(8388613);
            setPresenterCallback(ActionMenuPresenter.this.mPopupPresenterCallback);
        }

        @Override // i.fl1
        public void onDismiss() {
            if (((ng) ActionMenuPresenter.this).mMenu != null) {
                ((ng) ActionMenuPresenter.this).mMenu.close();
            }
            ActionMenuPresenter.this.mOverflowPopup = null;
            super.onDismiss();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class PopupPresenterCallback implements gl1 {
        public PopupPresenterCallback() {
        }

        @Override // i.gl1
        public void onCloseMenu(tk1 tk1Var, boolean z) {
            if (tk1Var instanceof rj2) {
                tk1Var.getRootMenu().close(false);
            }
            gl1 callback = ActionMenuPresenter.this.getCallback();
            if (callback != null) {
                callback.onCloseMenu(tk1Var, z);
            }
        }

        @Override // i.gl1
        public boolean onOpenSubMenu(tk1 tk1Var) {
            if (tk1Var == ((ng) ActionMenuPresenter.this).mMenu) {
                return false;
            }
            ActionMenuPresenter.this.mOpenSubMenuId = ((rj2) tk1Var).getItem().getItemId();
            gl1 callback = ActionMenuPresenter.this.getCallback();
            if (callback != null) {
                return callback.onOpenSubMenu(tk1Var);
            }
            return false;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.appcompat.widget.ActionMenuPresenter.SavedState.1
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
        public int openSubMenuId;

        public SavedState() {
        }

        public SavedState(Parcel parcel) {
            this.openSubMenuId = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.openSubMenuId);
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context);
        this.mActionButtonGroups = new SparseBooleanArray();
        this.mPopupPresenterCallback = new PopupPresenterCallback();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View findViewForItem(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.mMenuView;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof jl1) && ((jl1) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public void bindItemView(zk1 zk1Var, jl1 jl1Var) {
        jl1Var.initialize(zk1Var, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) jl1Var;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.mMenuView);
        ActionMenuPopupCallback actionMenuPopupCallback = this.mPopupCallback;
        if (actionMenuPopupCallback == null) {
            actionMenuPopupCallback = new ActionMenuPopupCallback();
            this.mPopupCallback = actionMenuPopupCallback;
        }
        actionMenuItemView.setPopupCallback(actionMenuPopupCallback);
    }

    public boolean dismissPopupMenus() {
        return hideSubMenus() | hideOverflowMenu();
    }

    @Override // i.ng
    public boolean filterLeftoverView(ViewGroup viewGroup, int i2) {
        if (viewGroup.getChildAt(i2) == this.mOverflowButton) {
            return false;
        }
        viewGroup.removeViewAt(i2);
        return true;
    }

    @Override // i.hl1
    public boolean flagActionItems() {
        ArrayList<zk1> arrayList;
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        ActionMenuPresenter actionMenuPresenter = this;
        tk1 tk1Var = actionMenuPresenter.mMenu;
        View view = null;
        if (tk1Var != null) {
            arrayList = tk1Var.getVisibleItems();
            i2 = arrayList.size();
        } else {
            arrayList = null;
            i2 = 0;
        }
        int i7 = actionMenuPresenter.mMaxItems;
        int i8 = actionMenuPresenter.mActionItemWidthLimit;
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.mMenuView;
        int i9 = 0;
        boolean z2 = false;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i3 = 2;
            z = true;
            if (i9 >= i2) {
                break;
            }
            zk1 zk1Var = arrayList.get(i9);
            int i12 = zk1Var.f17384;
            if ((i12 & 2) == 2) {
                i10++;
            } else if ((i12 & 1) == 1) {
                i11++;
            } else {
                z2 = true;
            }
            if (actionMenuPresenter.mExpandedActionViewsExclusive && zk1Var.f17383) {
                i7 = 0;
            }
            i9++;
        }
        if (actionMenuPresenter.mReserveOverflow && (z2 || i11 + i10 > i7)) {
            i7--;
        }
        int i13 = i7 - i10;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.mActionButtonGroups;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.mStrictWidthLimit) {
            int i14 = actionMenuPresenter.mMinCellSize;
            i5 = i8 / i14;
            i4 = i14 + ((i8 % i14) / i5);
        } else {
            i4 = 0;
            i5 = 0;
        }
        int i15 = 0;
        int i16 = 0;
        while (i15 < i2) {
            zk1 zk1Var2 = arrayList.get(i15);
            int i17 = zk1Var2.f17384;
            boolean z3 = (i17 & 2) == i3;
            int i18 = zk1Var2.f17375;
            if (z3) {
                View itemView = actionMenuPresenter.getItemView(zk1Var2, view, viewGroup);
                if (actionMenuPresenter.mStrictWidthLimit) {
                    i5 -= ActionMenuView.measureChildForCells(itemView, i4, i5, 0, 0);
                } else {
                    itemView.measure(0, 0);
                }
                int measuredWidth = itemView.getMeasuredWidth();
                i8 -= measuredWidth;
                if (i16 == 0) {
                    i16 = measuredWidth;
                }
                if (i18 != 0) {
                    sparseBooleanArray.put(i18, true);
                }
                zk1Var2.m10420(true);
                i6 = i2;
            } else if ((i17 & 1) == 1) {
                boolean z4 = sparseBooleanArray.get(i18);
                boolean z5 = (i13 > 0 || z4) && i8 > 0 && (!actionMenuPresenter.mStrictWidthLimit || i5 > 0);
                i6 = i2;
                if (z5) {
                    View itemView2 = actionMenuPresenter.getItemView(zk1Var2, view, viewGroup);
                    if (actionMenuPresenter.mStrictWidthLimit) {
                        int measureChildForCells = ActionMenuView.measureChildForCells(itemView2, i4, i5, 0, 0);
                        i5 -= measureChildForCells;
                        if (measureChildForCells == 0) {
                            z5 = false;
                        }
                    } else {
                        itemView2.measure(0, 0);
                    }
                    int measuredWidth2 = itemView2.getMeasuredWidth();
                    i8 -= measuredWidth2;
                    if (i16 == 0) {
                        i16 = measuredWidth2;
                    }
                    z5 &= !actionMenuPresenter.mStrictWidthLimit ? i8 + i16 <= 0 : i8 < 0;
                }
                if (z5 && i18 != 0) {
                    sparseBooleanArray.put(i18, true);
                } else if (z4) {
                    sparseBooleanArray.put(i18, false);
                    for (int i19 = 0; i19 < i15; i19++) {
                        zk1 zk1Var3 = arrayList.get(i19);
                        if (zk1Var3.f17375 == i18) {
                            if ((zk1Var3.f17380 & 32) == 32) {
                                i13++;
                            }
                            zk1Var3.m10420(false);
                        }
                    }
                }
                if (z5) {
                    i13--;
                }
                zk1Var2.m10420(z5);
            } else {
                i6 = i2;
                zk1Var2.m10420(false);
            }
            i15++;
            view = null;
            i3 = 2;
            actionMenuPresenter = this;
            i2 = i6;
            z = true;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.ng
    public View getItemView(zk1 zk1Var, View view, ViewGroup viewGroup) {
        View actionView = zk1Var.getActionView();
        if (actionView == null || zk1Var.m10417()) {
            jl1 createItemView = view instanceof jl1 ? (jl1) view : createItemView(viewGroup);
            bindItemView(zk1Var, createItemView);
            actionView = (View) createItemView;
        }
        actionView.setVisibility(zk1Var.f17383 ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // i.ng
    public kl1 getMenuView(ViewGroup viewGroup) {
        kl1 kl1Var = this.mMenuView;
        kl1 menuView = super.getMenuView(viewGroup);
        if (kl1Var != menuView) {
            ((ActionMenuView) menuView).setPresenter(this);
        }
        return menuView;
    }

    public Drawable getOverflowIcon() {
        OverflowMenuButton overflowMenuButton = this.mOverflowButton;
        if (overflowMenuButton != null) {
            return overflowMenuButton.getDrawable();
        }
        if (this.mPendingOverflowIconSet) {
            return this.mPendingOverflowIcon;
        }
        return null;
    }

    public boolean hideOverflowMenu() {
        Object obj;
        OpenOverflowRunnable openOverflowRunnable = this.mPostedOpenRunnable;
        if (openOverflowRunnable != null && (obj = this.mMenuView) != null) {
            ((View) obj).removeCallbacks(openOverflowRunnable);
            this.mPostedOpenRunnable = null;
            return true;
        }
        OverflowPopup overflowPopup = this.mOverflowPopup;
        if (overflowPopup == null) {
            return false;
        }
        overflowPopup.dismiss();
        return true;
    }

    public boolean hideSubMenus() {
        ActionButtonSubmenu actionButtonSubmenu = this.mActionButtonPopup;
        if (actionButtonSubmenu == null) {
            return false;
        }
        actionButtonSubmenu.dismiss();
        return true;
    }

    @Override // i.ng, i.hl1
    public void initForMenu(Context context, tk1 tk1Var) {
        super.initForMenu(context, tk1Var);
        Resources resources = context.getResources();
        yr0 m10203 = yr0.m10203(context);
        if (!this.mReserveOverflowSet) {
            this.mReserveOverflow = true;
        }
        if (!this.mWidthLimitSet) {
            this.mWidthLimit = m10203.f16945.getResources().getDisplayMetrics().widthPixels / 2;
        }
        if (!this.mMaxItemsSet) {
            this.mMaxItems = m10203.m10205();
        }
        int i2 = this.mWidthLimit;
        if (this.mReserveOverflow) {
            if (this.mOverflowButton == null) {
                OverflowMenuButton overflowMenuButton = new OverflowMenuButton(this.mSystemContext);
                this.mOverflowButton = overflowMenuButton;
                if (this.mPendingOverflowIconSet) {
                    overflowMenuButton.setImageDrawable(this.mPendingOverflowIcon);
                    this.mPendingOverflowIcon = null;
                    this.mPendingOverflowIconSet = false;
                }
                this.mOverflowButton.measure(0, 0);
            }
            i2 -= this.mOverflowButton.getMeasuredWidth();
        } else {
            this.mOverflowButton = null;
        }
        this.mActionItemWidthLimit = i2;
        this.mMinCellSize = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    public boolean isOverflowMenuShowPending() {
        return this.mPostedOpenRunnable != null || isOverflowMenuShowing();
    }

    public boolean isOverflowMenuShowing() {
        OverflowPopup overflowPopup = this.mOverflowPopup;
        return overflowPopup != null && overflowPopup.isShowing();
    }

    public boolean isOverflowReserved() {
        return this.mReserveOverflow;
    }

    @Override // i.ng, i.hl1
    public void onCloseMenu(tk1 tk1Var, boolean z) {
        dismissPopupMenus();
        super.onCloseMenu(tk1Var, z);
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (!this.mMaxItemsSet) {
            this.mMaxItems = yr0.m10203(this.mContext).m10205();
        }
        tk1 tk1Var = this.mMenu;
        if (tk1Var != null) {
            tk1Var.onItemsChanged(true);
        }
    }

    @Override // i.hl1
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i2;
        MenuItem findItem;
        if (!(parcelable instanceof SavedState) || (i2 = ((SavedState) parcelable).openSubMenuId) <= 0 || (findItem = this.mMenu.findItem(i2)) == null) {
            return;
        }
        onSubMenuSelected((rj2) findItem.getSubMenu());
    }

    @Override // i.hl1
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.openSubMenuId = this.mOpenSubMenuId;
        return savedState;
    }

    @Override // i.ng, i.hl1
    public boolean onSubMenuSelected(rj2 rj2Var) {
        boolean z = false;
        if (!rj2Var.hasVisibleItems()) {
            return false;
        }
        rj2 rj2Var2 = rj2Var;
        while (rj2Var2.getParentMenu() != this.mMenu) {
            rj2Var2 = (rj2) rj2Var2.getParentMenu();
        }
        View findViewForItem = findViewForItem(rj2Var2.getItem());
        if (findViewForItem == null) {
            return false;
        }
        this.mOpenSubMenuId = rj2Var.getItem().getItemId();
        int size = rj2Var.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            MenuItem item = rj2Var.getItem(i2);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i2++;
        }
        ActionButtonSubmenu actionButtonSubmenu = new ActionButtonSubmenu(this.mContext, rj2Var, findViewForItem);
        this.mActionButtonPopup = actionButtonSubmenu;
        actionButtonSubmenu.setForceShowIcon(z);
        this.mActionButtonPopup.show();
        super.onSubMenuSelected(rj2Var);
        return true;
    }

    @Override // i.k2
    public void onSubUiVisibilityChanged(boolean z) {
        if (z) {
            super.onSubMenuSelected(null);
            return;
        }
        tk1 tk1Var = this.mMenu;
        if (tk1Var != null) {
            tk1Var.close(false);
        }
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.mExpandedActionViewsExclusive = z;
    }

    public void setItemLimit(int i2) {
        this.mMaxItems = i2;
        this.mMaxItemsSet = true;
    }

    public void setMenuView(ActionMenuView actionMenuView) {
        this.mMenuView = actionMenuView;
        actionMenuView.initialize(this.mMenu);
    }

    public void setOverflowIcon(Drawable drawable) {
        OverflowMenuButton overflowMenuButton = this.mOverflowButton;
        if (overflowMenuButton != null) {
            overflowMenuButton.setImageDrawable(drawable);
        } else {
            this.mPendingOverflowIconSet = true;
            this.mPendingOverflowIcon = drawable;
        }
    }

    public void setReserveOverflow(boolean z) {
        this.mReserveOverflow = z;
        this.mReserveOverflowSet = true;
    }

    public void setWidthLimit(int i2, boolean z) {
        this.mWidthLimit = i2;
        this.mStrictWidthLimit = z;
        this.mWidthLimitSet = true;
    }

    @Override // i.ng
    public boolean shouldIncludeItem(int i2, zk1 zk1Var) {
        return (zk1Var.f17380 & 32) == 32;
    }

    public boolean showOverflowMenu() {
        tk1 tk1Var;
        if (!this.mReserveOverflow || isOverflowMenuShowing() || (tk1Var = this.mMenu) == null || this.mMenuView == null || this.mPostedOpenRunnable != null || tk1Var.getNonActionItems().isEmpty()) {
            return false;
        }
        OpenOverflowRunnable openOverflowRunnable = new OpenOverflowRunnable(new OverflowPopup(this.mContext, this.mMenu, this.mOverflowButton, true));
        this.mPostedOpenRunnable = openOverflowRunnable;
        ((View) this.mMenuView).post(openOverflowRunnable);
        return true;
    }

    @Override // i.ng, i.hl1
    public void updateMenuView(boolean z) {
        super.updateMenuView(z);
        ((View) this.mMenuView).requestLayout();
        tk1 tk1Var = this.mMenu;
        boolean z2 = false;
        if (tk1Var != null) {
            ArrayList<zk1> actionItems = tk1Var.getActionItems();
            int size = actionItems.size();
            for (int i2 = 0; i2 < size; i2++) {
                m2 m2Var = actionItems.get(i2).f17382;
                if (m2Var != null) {
                    m2Var.setSubUiVisibilityListener(this);
                }
            }
        }
        tk1 tk1Var2 = this.mMenu;
        ArrayList<zk1> nonActionItems = tk1Var2 != null ? tk1Var2.getNonActionItems() : null;
        if (this.mReserveOverflow && nonActionItems != null) {
            int size2 = nonActionItems.size();
            if (size2 == 1) {
                z2 = !nonActionItems.get(0).f17383;
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        OverflowMenuButton overflowMenuButton = this.mOverflowButton;
        if (z2) {
            if (overflowMenuButton == null) {
                overflowMenuButton = new OverflowMenuButton(this.mSystemContext);
                this.mOverflowButton = overflowMenuButton;
            }
            ViewGroup viewGroup = (ViewGroup) overflowMenuButton.getParent();
            if (viewGroup != this.mMenuView) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.mOverflowButton);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.mMenuView;
                actionMenuView.addView(this.mOverflowButton, actionMenuView.generateOverflowButtonLayoutParams());
            }
        } else if (overflowMenuButton != null) {
            Object parent = overflowMenuButton.getParent();
            Object obj = this.mMenuView;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.mOverflowButton);
            }
        }
        ((ActionMenuView) this.mMenuView).setOverflowReserved(this.mReserveOverflow);
    }
}
