package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.TooltipCompat;
import i.g2;
import i.h2;
import i.jl1;
import i.sk1;
import i.t02;
import i.zk1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements jl1, View.OnClickListener, ActionMenuView.ActionMenuChildView {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public g2 f592;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public h2 f593;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f594;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public zk1 f595;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public CharSequence f596;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public sk1 f597;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Drawable f598;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final int f599;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f600;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f601;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final int f602;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Resources resources = context.getResources();
        this.f594 = m2114();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t02.f13754, i2, 0);
        this.f602 = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f599 = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f600 = -1;
        setSaveEnabled(false);
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // i.jl1
    public zk1 getItemData() {
        return this.f595;
    }

    @Override // i.jl1
    public final void initialize(zk1 zk1Var, int i2) {
        this.f595 = zk1Var;
        setIcon(zk1Var.getIcon());
        setTitle(zk1Var.getTitleCondensed());
        setId(zk1Var.f17376);
        setVisibility(zk1Var.isVisible() ? 0 : 8);
        setEnabled(zk1Var.isEnabled());
        if (zk1Var.hasSubMenu() && this.f592 == null) {
            this.f592 = new g2(this);
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
    public final boolean needsDividerAfter() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
    public final boolean needsDividerBefore() {
        return !TextUtils.isEmpty(getText()) && this.f595.getIcon() == null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        sk1 sk1Var = this.f597;
        if (sk1Var != null) {
            sk1Var.invokeItem(this.f595);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f594 = m2114();
        m2115();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i4 = this.f600) >= 0) {
            super.setPadding(i4, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i2, i3);
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int measuredWidth = getMeasuredWidth();
        int i5 = this.f602;
        int min = mode == Integer.MIN_VALUE ? Math.min(size, i5) : i5;
        if (mode != 1073741824 && i5 > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i3);
        }
        if (!isEmpty || this.f598 == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f598.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        g2 g2Var;
        if (this.f595.hasSubMenu() && (g2Var = this.f592) != null && g2Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.f601 != z) {
            this.f601 = z;
            zk1 zk1Var = this.f595;
            if (zk1Var != null) {
                zk1Var.f17363.onItemActionRequestChanged(zk1Var);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f598 = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i2 = this.f599;
            if (intrinsicWidth > i2) {
                intrinsicHeight = (int) (intrinsicHeight * (i2 / intrinsicWidth));
                intrinsicWidth = i2;
            }
            if (intrinsicHeight > i2) {
                intrinsicWidth = (int) (intrinsicWidth * (i2 / intrinsicHeight));
            } else {
                i2 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i2);
        }
        setCompoundDrawables(drawable, null, null, null);
        m2115();
    }

    public void setItemInvoker(sk1 sk1Var) {
        this.f597 = sk1Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
        this.f600 = i2;
        super.setPadding(i2, i3, i4, i5);
    }

    public void setPopupCallback(h2 h2Var) {
        this.f593 = h2Var;
    }

    public void setTitle(CharSequence charSequence) {
        this.f596 = charSequence;
        m2115();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m2114() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        return i2 >= 480 || (i2 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2115() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f596);
        if (this.f598 != null && ((this.f595.f17384 & 4) != 4 || (!this.f594 && !this.f601))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.f596 : null);
        CharSequence charSequence = this.f595.f17359;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = z3 ? null : this.f595.f17368;
        }
        setContentDescription(charSequence);
        CharSequence charSequence2 = this.f595.f17360;
        if (TextUtils.isEmpty(charSequence2)) {
            TooltipCompat.setTooltipText(this, z3 ? null : this.f595.f17368);
        } else {
            TooltipCompat.setTooltipText(this, charSequence2);
        }
    }
}
