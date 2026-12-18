package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.TooltipCompat;
import i.f1;
import i.i63;
import i.jl1;
import i.t52;
import i.y0;
import i.zk1;
import java.util.WeakHashMap;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements jl1 {
    private static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    private final y0 accessibilityDelegate;
    private FrameLayout actionArea;
    boolean checkable;
    private Drawable emptyDrawable;
    private boolean hasIconTintList;
    private int iconSize;
    private ColorStateList iconTintList;
    boolean isBold;
    private zk1 itemData;
    private boolean needsEmptyIcon;
    private final CheckedTextView textView;

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.isBold = true;
        y0 y0Var = new y0() { // from class: com.google.android.material.internal.NavigationMenuItemView.1
            @Override // i.y0
            public void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
                super.onInitializeAccessibilityNodeInfo(view, f1Var);
                boolean z = NavigationMenuItemView.this.checkable;
                AccessibilityNodeInfo accessibilityNodeInfo = f1Var.f5306;
                accessibilityNodeInfo.setCheckable(z);
                accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", NavigationMenuItemView.this.getResources().getString(com.google.android.material.R.string.item_view_role_description));
            }
        };
        this.accessibilityDelegate = y0Var;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.google.android.material.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.google.android.material.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.google.android.material.R.id.design_menu_item_text);
        this.textView = checkedTextView;
        i63.m6030(checkedTextView, y0Var);
    }

    private void adjustAppearance() {
        LinearLayoutCompat.LayoutParams layoutParams;
        int i2;
        boolean shouldExpandActionArea = shouldExpandActionArea();
        CheckedTextView checkedTextView = this.textView;
        if (shouldExpandActionArea) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.actionArea;
            if (frameLayout == null) {
                return;
            }
            layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
            i2 = -1;
        } else {
            checkedTextView.setVisibility(0);
            FrameLayout frameLayout2 = this.actionArea;
            if (frameLayout2 == null) {
                return;
            }
            layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            i2 = -2;
        }
        ((LinearLayout.LayoutParams) layoutParams).width = i2;
        this.actionArea.setLayoutParams(layoutParams);
    }

    private StateListDrawable createDefaultBackground() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(com.turbr00t.idm.R.attr.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(CHECKED_STATE_SET, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.actionArea == null) {
                this.actionArea = (FrameLayout) ((ViewStub) findViewById(com.google.android.material.R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.actionArea.removeAllViews();
            this.actionArea.addView(view);
        }
    }

    private boolean shouldExpandActionArea() {
        zk1 zk1Var = this.itemData;
        return zk1Var.f17368 == null && zk1Var.getIcon() == null && this.itemData.getActionView() != null;
    }

    @Override // i.jl1
    public zk1 getItemData() {
        return this.itemData;
    }

    @Override // i.jl1
    public void initialize(zk1 zk1Var, int i2) {
        this.itemData = zk1Var;
        int i3 = zk1Var.f17376;
        if (i3 > 0) {
            setId(i3);
        }
        setVisibility(zk1Var.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            setBackground(createDefaultBackground());
        }
        setCheckable(zk1Var.isCheckable());
        setChecked(zk1Var.isChecked());
        setEnabled(zk1Var.isEnabled());
        setTitle(zk1Var.f17368);
        setIcon(zk1Var.getIcon());
        setActionView(zk1Var.getActionView());
        setContentDescription(zk1Var.f17359);
        TooltipCompat.setTooltipText(this, zk1Var.f17360);
        adjustAppearance();
    }

    public void initialize(zk1 zk1Var, boolean z) {
        this.isBold = z;
        initialize(zk1Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i2) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i2 + 1);
        zk1 zk1Var = this.itemData;
        if (zk1Var != null && zk1Var.isCheckable() && this.itemData.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, CHECKED_STATE_SET);
        }
        return onCreateDrawableState;
    }

    public boolean prefersCondensedTitle() {
        return false;
    }

    public void recycle() {
        FrameLayout frameLayout = this.actionArea;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.textView.setCompoundDrawables(null, null, null, null);
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.checkable != z) {
            this.checkable = z;
            this.accessibilityDelegate.sendAccessibilityEvent(this.textView, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.textView.setChecked(z);
        CheckedTextView checkedTextView = this.textView;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z && this.isBold) ? 1 : 0);
    }

    public void setHorizontalPadding(int i2) {
        setPadding(i2, getPaddingTop(), i2, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.hasIconTintList) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                drawable.setTintList(this.iconTintList);
            }
            int i2 = this.iconSize;
            drawable.setBounds(0, 0, i2, i2);
        } else if (this.needsEmptyIcon) {
            if (this.emptyDrawable == null) {
                Resources resources = getResources();
                int i3 = com.google.android.material.R.drawable.navigation_empty_icon;
                Resources.Theme theme = getContext().getTheme();
                WeakHashMap weakHashMap = t52.f13826;
                Drawable drawable2 = resources.getDrawable(i3, theme);
                this.emptyDrawable = drawable2;
                if (drawable2 != null) {
                    int i4 = this.iconSize;
                    drawable2.setBounds(0, 0, i4, i4);
                }
            }
            drawable = this.emptyDrawable;
        }
        this.textView.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i2) {
        this.textView.setCompoundDrawablePadding(i2);
    }

    public void setIconSize(int i2) {
        this.iconSize = i2;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.iconTintList = colorStateList;
        this.hasIconTintList = colorStateList != null;
        zk1 zk1Var = this.itemData;
        if (zk1Var != null) {
            setIcon(zk1Var.getIcon());
        }
    }

    public void setMaxLines(int i2) {
        this.textView.setMaxLines(i2);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.needsEmptyIcon = z;
    }

    public void setShortcut(boolean z, char c) {
    }

    public void setTextAppearance(int i2) {
        this.textView.setTextAppearance(i2);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.textView.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.textView.setText(charSequence);
    }

    public boolean showsIcon() {
        return true;
    }
}
