package com.weiwangcn.betterspinner.library.material;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;
import com.rengwuxian.materialedittext.MaterialAutoCompleteTextView;
import com.turbr00t.idm.R;
import i.d43;
import i.rh1;
import i.sh1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MaterialBetterSpinner extends MaterialAutoCompleteTextView {

    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public sh1 f2451;

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public View f2452;

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public int f2453;

    public MaterialBetterSpinner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2453 = -1;
        setInputType(524288);
        m3307();
    }

    public MaterialBetterSpinner(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2453 = -1;
        setInputType(524288);
        m3307();
    }

    @Override // com.rengwuxian.materialedittext.MaterialAutoCompleteTextView, android.widget.AutoCompleteTextView
    public final boolean enoughToFilter() {
        return true;
    }

    public int getSelectedIndex() {
        return this.f2453;
    }

    @Override // com.rengwuxian.materialedittext.MaterialAutoCompleteTextView, android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m3307();
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        super.onFocusChanged(z, i2, rect);
        if (z && isEnabled()) {
            if (getFilter() != null) {
                performFiltering("", 0);
            }
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(getWindowToken(), 0);
            setKeyListener(null);
        }
    }

    @Override // com.rengwuxian.materialedittext.MaterialAutoCompleteTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            if (motionEvent.getAction() == 1) {
                sh1 sh1Var = this.f2451;
                if (sh1Var != null && sh1Var.isDisablePopup(this)) {
                    if (this.f2451.showPopup(this)) {
                        return true;
                    }
                    dismissDropDown();
                    return true;
                }
                if (!isPopupShowing()) {
                    requestFocus();
                    showDropDown();
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        dismissDropDown();
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.rengwuxian.materialedittext.MaterialAutoCompleteTextView
    public void setBaseColor(int i2) {
        super.setBaseColor(i2);
        m3307();
    }

    public void setCallback(sh1 sh1Var) {
        this.f2451 = sh1Var;
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        Drawable drawable5 = ContextCompat.getDrawable(getContext(), R.drawable.ic_expand_more_black_18dp);
        if (drawable5 != null) {
            drawable3 = drawable5.mutate();
            Integer m7861 = d43.m4567(getContext()).m7861(null);
            if (m7861 != null) {
                drawable3.setColorFilter(m7861.intValue(), PorterDuff.Mode.SRC_IN);
            } else {
                int currentTextColor = getCurrentTextColor();
                drawable3.setColorFilter(Color.rgb(Color.red(currentTextColor), Color.green(currentTextColor), Color.blue(currentTextColor)), PorterDuff.Mode.SRC_IN);
                drawable3.setAlpha(66);
            }
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public void setDropDownWidthBounds(View view) {
        this.f2452 = view;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        dismissDropDown();
    }

    @Override // com.rengwuxian.materialedittext.MaterialAutoCompleteTextView
    public void setMetTextColor(int i2) {
        super.setMetTextColor(i2);
        m3307();
    }

    @Override // com.rengwuxian.materialedittext.MaterialAutoCompleteTextView
    public void setMetTextColor(ColorStateList colorStateList) {
        super.setMetTextColor(colorStateList);
        m3307();
    }

    public void setSelectedIndex(int i2) {
        this.f2453 = i2;
        setSelection(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0026 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:14:0x0004, B:16:0x000e, B:4:0x001c, B:6:0x0026, B:7:0x002b), top: B:13:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSelectedIndexAndText(int i2) {
        String obj;
        this.f2453 = i2;
        if (i2 >= 0) {
            try {
                if (i2 < getAdapter().getCount()) {
                    obj = getAdapter().getItem(i2).toString();
                    setText(obj);
                    if (getFilter() != null) {
                        performFiltering("", 0);
                    }
                    setSelection(0);
                }
            } catch (Throwable unused) {
                return;
            }
        }
        obj = null;
        setText(obj);
        if (getFilter() != null) {
        }
        setSelection(0);
    }

    public void setSelectedText(String str) {
        try {
            setText(str);
            if (getFilter() != null) {
                performFiltering("", 0);
            }
            setSelection(0);
        } catch (Throwable unused) {
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        sh1 sh1Var;
        if (!isEnabled() || ((sh1Var = this.f2451) != null && sh1Var.isDisablePopup(this))) {
            dismissDropDown();
            return;
        }
        if (this.f2452 != null && (getAdapter() instanceof rh1)) {
            Rect rect = new Rect();
            getWindowVisibleDisplayFrame(rect);
            int[] iArr = new int[2];
            this.f2452.getLocationOnScreen(iArr);
            rect.left = Math.max(rect.left, this.f2452.getPaddingLeft() + iArr[0]);
            rect.right = Math.min(rect.right, (this.f2452.getWidth() + iArr[0]) - this.f2452.getPaddingRight());
            int width = rect.width();
            if (width > 0) {
                Rect rect2 = new Rect();
                Drawable dropDownBackground = getDropDownBackground();
                if (dropDownBackground != null) {
                    dropDownBackground.getPadding(rect2);
                }
                int i2 = rect2.left + rect2.right;
                rh1 rh1Var = (rh1) getAdapter();
                int max = Math.max(0, width - i2);
                rh1Var.getClass();
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE);
                int count = rh1Var.getCount();
                int i3 = 0;
                View view = null;
                for (int i4 = 0; i4 < count && i3 < max; i4++) {
                    view = rh1Var.getView(i4, view, null);
                    view.measure(makeMeasureSpec, 0);
                    i3 = Math.max(i3, view.getMeasuredWidth());
                }
                int min = Math.min(width, Math.max(getWidth(), i3 + i2));
                setDropDownWidth(min);
                getLocationOnScreen(iArr);
                setDropDownHorizontalOffset(Math.max(rect.left, Math.min(iArr[0], rect.right - min)) - iArr[0]);
            }
        }
        super.showDropDown();
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m3307() {
        Drawable[] compoundDrawables = getCompoundDrawables();
        setCompoundDrawablesWithIntrinsicBounds(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
    }
}
