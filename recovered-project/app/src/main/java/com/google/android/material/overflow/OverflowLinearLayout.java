package com.google.android.material.overflow;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.TooltipCompat;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonGroup;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.overflow.OverflowLinearLayout;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import i.qy0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class OverflowLinearLayout extends LinearLayout {
    private static final int DEF_STYLE_RES = R.style.Widget_Material3_OverflowLinearLayout;
    private final MaterialButton overflowButton;
    private boolean overflowButtonAdded;
    private final Set<View> overflowViews;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class LayoutParams extends LinearLayout.LayoutParams {
        public Drawable overflowIcon;
        public CharSequence overflowText;

        public LayoutParams(int i2, int i3) {
            super(i2, i3);
            this.overflowIcon = null;
            this.overflowText = null;
        }

        public LayoutParams(int i2, int i3, float f) {
            super(i2, i3, f);
            this.overflowIcon = null;
            this.overflowText = null;
        }

        public LayoutParams(int i2, int i3, float f, Drawable drawable, CharSequence charSequence) {
            super(i2, i3, f);
            this.overflowIcon = drawable;
            this.overflowText = charSequence;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.overflowIcon = null;
            this.overflowText = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.OverflowLinearLayout_Layout);
            this.overflowIcon = obtainStyledAttributes.getDrawable(R.styleable.OverflowLinearLayout_Layout_layout_overflowIcon);
            this.overflowText = obtainStyledAttributes.getText(R.styleable.OverflowLinearLayout_Layout_layout_overflowText);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.overflowIcon = null;
            this.overflowText = null;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.overflowIcon = null;
            this.overflowText = null;
        }

        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.overflowIcon = null;
            this.overflowText = null;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((LinearLayout.LayoutParams) layoutParams);
            this.overflowIcon = null;
            this.overflowText = null;
            this.overflowText = layoutParams.overflowText;
            this.overflowIcon = layoutParams.overflowIcon;
        }
    }

    public OverflowLinearLayout(Context context) {
        this(context, null);
    }

    public OverflowLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.overflowLinearLayoutStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OverflowLinearLayout(Context context, AttributeSet attributeSet, int i2) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i2, r4), attributeSet, i2);
        int i3 = DEF_STYLE_RES;
        this.overflowButtonAdded = false;
        this.overflowViews = new LinkedHashSet();
        Context context2 = getContext();
        TintTypedArray obtainTintedStyledAttributes = ThemeEnforcement.obtainTintedStyledAttributes(context2, attributeSet, R.styleable.OverflowLinearLayout, i2, i3, new int[0]);
        Drawable drawable = obtainTintedStyledAttributes.getDrawable(R.styleable.OverflowLinearLayout_overflowButtonIcon);
        obtainTintedStyledAttributes.recycle();
        MaterialButton materialButton = (MaterialButton) LayoutInflater.from(context2).inflate(R.layout.m3_overflow_linear_layout_overflow_button, (ViewGroup) this, false);
        this.overflowButton = materialButton;
        TooltipCompat.setTooltipText(materialButton, getResources().getString(R.string.m3_overflow_linear_layout_button_tooltip_text));
        setOverflowButtonIcon(drawable);
        if (materialButton.getContentDescription() == null) {
            materialButton.setContentDescription(context2.getString(R.string.m3_overflow_linear_layout_button_content_description));
        }
        materialButton.setOnClickListener(new qy0(this, new PopupMenu(getContext(), materialButton, 17, 0, MaterialAttributes.resolveOrThrow(this, R.attr.overflowLinearLayoutPopupMenuStyle)), context2.getResources().getDimensionPixelOffset(R.dimen.m3_overflow_item_icon_horizontal_padding)));
    }

    private int getChildSize(boolean z, View view, int i2, int i3) {
        int measuredHeight;
        int i4;
        int minimumHeight;
        int i5;
        measureChild(view, i2, i3);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (z) {
            measuredHeight = view.getMeasuredWidth() + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
            i4 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
        } else {
            measuredHeight = view.getMeasuredHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin;
            i4 = ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
        }
        int i6 = measuredHeight + i4;
        if (i6 != 0) {
            return i6;
        }
        if (z) {
            minimumHeight = view.getMinimumWidth() + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
            i5 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
        } else {
            minimumHeight = view.getMinimumHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin;
            i5 = ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
        }
        return minimumHeight + i5;
    }

    private int getOverflowButtonSize(boolean z, View view, int i2, int i3) {
        int measuredHeight;
        int i4;
        measureChild(view, i2, i3);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (z) {
            measuredHeight = view.getMeasuredWidth() + layoutParams.leftMargin;
            i4 = layoutParams.rightMargin;
        } else {
            measuredHeight = view.getMeasuredHeight() + layoutParams.topMargin;
            i4 = layoutParams.bottomMargin;
        }
        return measuredHeight + i4;
    }

    private void handleOverflowButtonClick(PopupMenu popupMenu, int i2) {
        int i3;
        popupMenu.getMenu().clear();
        popupMenu.setForceShowIcon(true);
        for (final View view : this.overflowViews) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            final MenuItem add = popupMenu.getMenu().add(MaterialButtonGroup.OverflowUtils.getMenuItemText(view, layoutParams.overflowText));
            Drawable drawable = layoutParams.overflowIcon;
            if (drawable != null) {
                i3 = i2;
                add.setIcon(new InsetDrawable(drawable, i3, 0, i2, 0));
            } else {
                i3 = i2;
            }
            if (view instanceof MaterialButton) {
                MaterialButton materialButton = (MaterialButton) view;
                add.setCheckable(materialButton.isCheckable());
                add.setChecked(materialButton.isChecked());
            }
            add.setEnabled(view.isEnabled());
            add.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: i.zs1
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean lambda$handleOverflowButtonClick$1;
                    lambda$handleOverflowButtonClick$1 = OverflowLinearLayout.lambda$handleOverflowButtonClick$1(view, add, menuItem);
                    return lambda$handleOverflowButtonClick$1;
                }
            });
            i2 = i3;
        }
        popupMenu.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$handleOverflowButtonClick$1(View view, MenuItem menuItem, MenuItem menuItem2) {
        view.performClick();
        if (menuItem.isCheckable()) {
            menuItem.setChecked(!menuItem.isChecked());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(PopupMenu popupMenu, int i2, View view) {
        handleOverflowButtonClick(popupMenu, i2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return getOrientation() == 0 ? new LayoutParams(-2, -2) : new LayoutParams(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams(layoutParams) : layoutParams instanceof LinearLayout.LayoutParams ? new LayoutParams((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public Drawable getOverflowButtonIcon() {
        return this.overflowButton.getIcon();
    }

    public Set<View> getOverflowedViews() {
        return this.overflowViews;
    }

    public boolean isOverflowed() {
        return !this.overflowViews.isEmpty();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        Set<View> set;
        boolean z = getOrientation() == 0;
        int childCount = this.overflowButtonAdded ? getChildCount() - 1 : getChildCount();
        int size = z ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i3);
        int overflowButtonSize = getOverflowButtonSize(z, this.overflowButton, i2, i3);
        this.overflowButton.setVisibility(8);
        this.overflowViews.clear();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 >= childCount) {
                this.overflowButton.setVisibility(8);
                this.overflowViews.clear();
                break;
            }
            View childAt = getChildAt(i4);
            childAt.setVisibility(0);
            i5 += getChildSize(z, childAt, i2, i3);
            if (i5 + overflowButtonSize > size) {
                this.overflowViews.add(childAt);
            }
            if (i5 > size) {
                int i6 = i4 + 1;
                while (true) {
                    set = this.overflowViews;
                    if (i6 >= childCount) {
                        break;
                    }
                    set.add(getChildAt(i6));
                    i6++;
                }
                Iterator<View> it = set.iterator();
                while (it.hasNext()) {
                    it.next().setVisibility(8);
                }
                if (!this.overflowButtonAdded) {
                    addView(this.overflowButton);
                    this.overflowButtonAdded = true;
                }
                this.overflowButton.setVisibility(0);
            } else {
                i4++;
            }
        }
        super.onMeasure(i2, i3);
    }

    public void setOverflowButtonIcon(Drawable drawable) {
        this.overflowButton.lambda$setSecondaryIcon$3(drawable);
    }

    public void setOverflowButtonIconResource(int i2) {
        this.overflowButton.setIconResource(i2);
    }
}
