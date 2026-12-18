package toan.android.floatingactionmenu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.BaseInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.turbr00t.idm.R;
import i.b7;
import i.c2;
import i.d43;
import i.ds2;
import i.fi0;
import i.g7;
import i.hd1;
import i.jk;
import i.k02;
import i.nl0;
import i.ol0;
import i.qk0;
import i.ql0;
import i.rl0;
import i.sl0;
import i.v73;
import i.yq1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class FloatingActionsMenu extends ViewGroup {
    public int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f18694;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f18695;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f18696;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f18697;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f18698;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f18699;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f18700;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public boolean f18701;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public ds2 f18702;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f18703;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public Drawable f18704;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public rl0 f18705;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final g7 f18706;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public nl0 f18707;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final g7 f18708;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f18709;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f18710;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public sl0 f18711;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f18712;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f18713;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f18714;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static final OvershootInterpolator f18693 = new OvershootInterpolator();

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static final DecelerateInterpolator f18691 = new DecelerateInterpolator(3.0f);

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static final DecelerateInterpolator f18692 = new DecelerateInterpolator();

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public boolean f18715;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f18715 ? 1 : 0);
        }
    }

    public FloatingActionsMenu(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        g7 g7Var = new g7();
        g7Var.m5491(300L);
        this.f18708 = g7Var;
        g7 g7Var2 = new g7();
        g7Var2.m5491(300L);
        this.f18706 = g7Var2;
        this.f18701 = true;
        m11200(context, attributeSet, 0);
    }

    public FloatingActionsMenu(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        g7 g7Var = new g7();
        g7Var.m5491(300L);
        this.f18708 = g7Var;
        g7 g7Var2 = new g7();
        g7Var2.m5491(300L);
        this.f18706 = g7Var2;
        this.f18701 = true;
        m11200(context, attributeSet, i2);
    }

    private int getMarginBottom() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return 0;
    }

    private int getMarginRight() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }
        return 0;
    }

    private void setClickAbleAll(boolean z) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            getChildAt(i2).setEnabled(z);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ql0(this, super.generateDefaultLayoutParams());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ql0(this, super.generateLayoutParams(attributeSet));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ql0(this, super.generateLayoutParams(layoutParams));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a4, code lost:
    
        if (r6 != 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a6, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a7, code lost:
    
        r4.setTextAppearance(r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        if (r6 == 0) goto L37;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onFinishInflate() {
        Context context;
        int i2;
        int i3;
        super.onFinishInflate();
        bringChildToFront(this.f18707);
        this.f18703 = getChildCount();
        if (this.O != 0) {
            for (int i4 = 0; i4 < this.f18703; i4++) {
                FloatingActionButton floatingActionButton = (FloatingActionButton) getChildAt(i4);
                Context context2 = getContext();
                int i5 = this.O;
                int i6 = floatingActionButton.f18688;
                if (i6 != 0) {
                    i5 = i6;
                }
                Context contextThemeWrapper = new ContextThemeWrapper(context2, i5);
                String title = floatingActionButton.getTitle();
                if (floatingActionButton != this.f18707 && title != null && floatingActionButton.getTag(R.id.fab_label) == null) {
                    Integer num = null;
                    if (floatingActionButton.getFABType() == 1) {
                        num = d43.m4567(getContext()).m7867(null);
                    } else if (floatingActionButton.getFABType() == 2) {
                        num = d43.m4567(getContext()).m7868(null);
                    } else if (floatingActionButton.getFABType() == 3) {
                        num = d43.m4567(getContext()).m7865(null);
                    }
                    if (num != null) {
                        contextThemeWrapper = getContext();
                    }
                    TextView textView = new TextView(contextThemeWrapper);
                    if (num != null) {
                        try {
                            m11202(textView, num.intValue());
                        } catch (Throwable unused) {
                            context = getContext();
                            i2 = this.O;
                            i3 = floatingActionButton.f18688;
                        }
                        textView.setText(floatingActionButton.getTitle());
                        addView(textView);
                        floatingActionButton.setTag(R.id.fab_label, textView);
                    } else {
                        context = getContext();
                        i2 = this.O;
                        i3 = floatingActionButton.f18688;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        Object[] objArr;
        boolean z2;
        float f;
        char c;
        int i6;
        int i7;
        Object[] objArr2;
        int i8 = this.f18694;
        int i9 = 8;
        boolean z3 = false;
        float f2 = 0.0f;
        char c2 = 1;
        int i10 = 2;
        if (i8 == 0) {
            objArr = true;
        } else {
            if (i8 != 1) {
                if (i8 == 2) {
                    objArr2 = true;
                } else if (i8 != 3) {
                    return;
                } else {
                    objArr2 = false;
                }
                int measuredWidth = objArr2 != false ? (i4 - i2) - this.f18707.getMeasuredWidth() : 0;
                int i11 = this.f18709;
                int measuredHeight = ((i11 - this.f18707.getMeasuredHeight()) / 2) + ((i5 - i3) - i11);
                nl0 nl0Var = this.f18707;
                nl0Var.layout(measuredWidth, measuredHeight, nl0Var.getMeasuredWidth() + measuredWidth, this.f18707.getMeasuredHeight() + measuredHeight);
                int measuredWidth2 = objArr2 != false ? measuredWidth - this.f18695 : this.f18707.getMeasuredWidth() + measuredWidth + this.f18695;
                for (int i12 = this.f18703 - 1; i12 >= 0; i12--) {
                    View childAt = getChildAt(i12);
                    if (childAt != this.f18707 && childAt.getVisibility() != 8) {
                        if (objArr2 != false) {
                            measuredWidth2 -= childAt.getMeasuredWidth();
                        }
                        int measuredHeight2 = ((this.f18707.getMeasuredHeight() - childAt.getMeasuredHeight()) / 2) + measuredHeight;
                        childAt.layout(measuredWidth2, measuredHeight2, childAt.getMeasuredWidth() + measuredWidth2, childAt.getMeasuredHeight() + measuredHeight2);
                        float f3 = measuredWidth - measuredWidth2;
                        float f4 = this.f18714 ? 0.0f : f3;
                        if (b7.f3011) {
                            b7.m3677(childAt).m3678(f4);
                        } else {
                            childAt.setTranslationX(f4);
                        }
                        qk0.m8596(this.f18714 ? 1.0f : 0.0f, childAt);
                        ql0 ql0Var = (ql0) childAt.getLayoutParams();
                        ql0Var.f12371.mo6466(0.0f, f3);
                        ql0Var.f12370.mo6466(f3, 0.0f);
                        ql0Var.m8605(childAt);
                        measuredWidth2 = objArr2 != false ? measuredWidth2 - this.f18695 : this.f18695 + childAt.getMeasuredWidth() + measuredWidth2;
                    }
                }
                return;
            }
            objArr = false;
        }
        if (z) {
            ds2 ds2Var = this.f18702;
            ds2Var.f4598.clear();
            ds2Var.f4597 = null;
        }
        int measuredHeight3 = objArr != false ? (i5 - i3) - this.f18707.getMeasuredHeight() : 0;
        int i13 = this.f18710;
        int i14 = this.f18712;
        int i15 = i13 == 0 ? (i4 - i2) - (i14 / 2) : i14 / 2;
        int measuredWidth3 = i15 - (this.f18707.getMeasuredWidth() / 2);
        nl0 nl0Var2 = this.f18707;
        nl0Var2.layout(measuredWidth3, measuredHeight3, nl0Var2.getMeasuredWidth() + measuredWidth3, this.f18707.getMeasuredHeight() + measuredHeight3);
        int i16 = (this.f18712 / 2) + this.f18696;
        int i17 = this.f18710 == 0 ? i15 - i16 : i16 + i15;
        int measuredHeight4 = objArr != false ? measuredHeight3 - this.f18695 : this.f18707.getMeasuredHeight() + measuredHeight3 + this.f18695;
        int i18 = this.f18703 - 1;
        while (i18 >= 0) {
            View childAt2 = getChildAt(i18);
            if (childAt2 == this.f18707 || childAt2.getVisibility() == i9) {
                z2 = z3;
                f = f2;
                c = c2;
                i6 = i10;
            } else {
                int measuredWidth4 = i15 - (childAt2.getMeasuredWidth() / i10);
                if (objArr != false) {
                    measuredHeight4 -= childAt2.getMeasuredHeight();
                }
                childAt2.layout(measuredWidth4, measuredHeight4, childAt2.getMeasuredWidth() + measuredWidth4, childAt2.getMeasuredHeight() + measuredHeight4);
                float f5 = measuredHeight3 - measuredHeight4;
                float f6 = this.f18714 ? f2 : f5;
                boolean z4 = b7.f3011;
                if (z4) {
                    b7.m3677(childAt2).m3679(f6);
                } else {
                    childAt2.setTranslationY(f6);
                }
                qk0.m8596(this.f18714 ? 1.0f : f2, childAt2);
                ql0 ql0Var2 = (ql0) childAt2.getLayoutParams();
                yq1 yq1Var = ql0Var2.f12371;
                z2 = z3;
                float[] fArr = new float[i10];
                fArr[z2 ? 1 : 0] = f2;
                fArr[c2] = f5;
                yq1Var.mo6466(fArr);
                yq1 yq1Var2 = ql0Var2.f12370;
                float[] fArr2 = new float[i10];
                fArr2[z2 ? 1 : 0] = f5;
                fArr2[c2] = f2;
                yq1Var2.mo6466(fArr2);
                ql0Var2.m8605(childAt2);
                View view = (View) childAt2.getTag(R.id.fab_label);
                if (view != null) {
                    int measuredWidth5 = this.f18710 == 0 ? i17 - view.getMeasuredWidth() : view.getMeasuredWidth() + i17;
                    if (this.f18710 == 0) {
                        i7 = i17;
                    } else {
                        i7 = measuredWidth5;
                        measuredWidth5 = i17;
                    }
                    f = f2;
                    int measuredHeight5 = ((childAt2.getMeasuredHeight() - view.getMeasuredHeight()) / 2) + (measuredHeight4 - this.f18713);
                    c = c2;
                    view.layout(measuredWidth5, measuredHeight5, i7, view.getMeasuredHeight() + measuredHeight5);
                    int i19 = i10;
                    this.f18702.f4598.add(new TouchDelegate(new Rect(Math.min(measuredWidth4, measuredWidth5), measuredHeight4 - (this.f18695 / i10), Math.max(childAt2.getMeasuredWidth() + measuredWidth4, i7), (this.f18695 / 2) + childAt2.getMeasuredHeight() + measuredHeight4), childAt2));
                    float f7 = this.f18714 ? f : f5;
                    if (z4) {
                        b7.m3677(view).m3679(f7);
                    } else {
                        view.setTranslationY(f7);
                    }
                    qk0.m8596(this.f18714 ? 1.0f : f, view);
                    ql0 ql0Var3 = (ql0) view.getLayoutParams();
                    yq1 yq1Var3 = ql0Var3.f12371;
                    i6 = i19;
                    float[] fArr3 = new float[i6];
                    fArr3[z2 ? 1 : 0] = f;
                    fArr3[c] = f5;
                    yq1Var3.mo6466(fArr3);
                    yq1 yq1Var4 = ql0Var3.f12370;
                    float[] fArr4 = new float[i6];
                    fArr4[z2 ? 1 : 0] = f5;
                    fArr4[c] = f;
                    yq1Var4.mo6466(fArr4);
                    ql0Var3.m8605(view);
                } else {
                    f = f2;
                    c = c2;
                    i6 = i10;
                }
                measuredHeight4 = objArr != false ? measuredHeight4 - this.f18695 : childAt2.getMeasuredHeight() + measuredHeight4 + this.f18695;
            }
            i18--;
            i10 = i6;
            z3 = z2;
            f2 = f;
            c2 = c;
            i9 = 8;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        TextView textView;
        measureChildren(i2, i3);
        this.f18712 = 0;
        this.f18709 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i4 = this.f18703;
            if (i5 >= i4) {
                break;
            }
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                int i9 = this.f18694;
                if (i9 == 0 || i9 == 1) {
                    this.f18712 = Math.max(this.f18712, childAt.getMeasuredWidth());
                    i7 += childAt.getMeasuredHeight();
                } else if (i9 == 2 || i9 == 3) {
                    i8 += childAt.getMeasuredWidth();
                    this.f18709 = Math.max(this.f18709, childAt.getMeasuredHeight());
                }
                int i10 = this.f18694;
                if (i10 != 2 && i10 != 3 && (textView = (TextView) childAt.getTag(R.id.fab_label)) != null) {
                    i6 = Math.max(i6, textView.getMeasuredWidth());
                }
            }
            i5++;
        }
        int i11 = this.f18694;
        if (i11 == 2 || i11 == 3) {
            i7 = this.f18709;
        } else {
            i8 = this.f18712 + (i6 > 0 ? this.f18696 + i6 : 0);
        }
        if (i11 == 0 || i11 == 1) {
            i7 = ((((i4 - 1) * this.f18695) + i7) * 12) / 10;
        } else if (i11 == 2 || i11 == 3) {
            i8 = ((((i4 - 1) * this.f18695) + i8) * 12) / 10;
        }
        setMeasuredDimension(i8, i7);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            boolean z = savedState.f18715;
            this.f18714 = z;
            this.f18702.f4599 = z;
            sl0 sl0Var = this.f18711;
            if (sl0Var != null) {
                sl0Var.setRotation(z ? 135.0f : 0.0f);
            }
            parcelable = savedState.getSuperState();
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, toan.android.floatingactionmenu.FloatingActionsMenu$SavedState] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f18715 = this.f18714;
        return baseSavedState;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f18707.setEnabled(z);
    }

    public void setIcon(Drawable drawable) {
        if (drawable == null) {
            jk.m6313("FloatingActionsMenu setIcon can not be null!");
        } else {
            this.f18704 = drawable;
            this.f18707.setIconDrawable(drawable);
        }
    }

    public void setOnFloatingActionsMenuUpdateListener(rl0 rl0Var) {
        this.f18705 = rl0Var;
    }

    public void setVisible(boolean z) {
        m11199(z, false);
    }

    public void setVisibleWithAnimation(boolean z) {
        m11199(z, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [i.ei0, java.lang.Object] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m11199(boolean z, boolean z2) {
        BaseInterpolator baseInterpolator;
        float f;
        if (this.f18701 != z) {
            this.f18701 = z;
            if (!z2) {
                setVisibility(z ? 0 : 8);
                return;
            }
            nl0 nl0Var = this.f18707;
            OvershootInterpolator overshootInterpolator = fi0.f5612;
            ?? obj = new Object();
            obj.f5056 = this;
            obj.f5055 = z;
            if (z) {
                baseInterpolator = fi0.f5612;
                f = 1.0f;
            } else {
                baseInterpolator = fi0.f5613;
                f = 0.0f;
            }
            v73.m9616(nl0Var).mo4784(baseInterpolator).mo4786().mo4788(f);
            v73.m9616(nl0Var).mo4784(baseInterpolator).mo4786().mo4789(f).mo4785(obj);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m11200(Context context, AttributeSet attributeSet, int i2) {
        int color;
        int i3;
        Drawable drawable;
        this.f18695 = (int) ((context.getResources().getDimension(R.dimen.fab_actions_spacing) - context.getResources().getDimension(R.dimen.fab_shadow_radius)) - context.getResources().getDimension(R.dimen.fab_shadow_offset));
        this.f18696 = context.getResources().getDimensionPixelSize(R.dimen.fab_labels_margin);
        this.f18713 = context.getResources().getDimensionPixelSize(R.dimen.fab_shadow_offset);
        context.getResources().getDimensionPixelOffset(R.dimen.fab_scroll_threshold);
        ds2 ds2Var = new ds2(this);
        this.f18702 = ds2Var;
        setTouchDelegate(ds2Var);
        int i4 = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k02.f8087, i2, 0);
        Integer m7866 = d43.m4567(context).m7866(d43.m4567(context).m7844(null));
        if (m7866 != null) {
            this.f18697 = m7866.intValue();
            color = m7866.intValue();
        } else {
            this.f18697 = obtainStyledAttributes.getColor(0, ContextCompat.getColor(context, R.color.default_normal));
            color = obtainStyledAttributes.getColor(1, ContextCompat.getColor(context, R.color.default_pressed));
        }
        this.f18698 = color;
        int i5 = 3;
        this.f18700 = obtainStyledAttributes.getInt(3, -1);
        Configuration configuration = context.getResources().getConfiguration();
        if (this.f18700 == -1) {
            if (Math.max(configuration.screenWidthDp, configuration.screenHeightDp) < 470) {
                this.f18700 = 1;
            } else {
                this.f18700 = 0;
            }
        }
        this.f18699 = obtainStyledAttributes.getBoolean(4, true);
        this.f18694 = obtainStyledAttributes.getInt(6, 0);
        this.O = obtainStyledAttributes.getResourceId(7, 0);
        this.f18710 = obtainStyledAttributes.getInt(8, context.getResources().getConfiguration().getLayoutDirection() == 1 ? 1 : 0);
        obtainStyledAttributes.getInt(5, 0);
        Drawable drawable2 = obtainStyledAttributes.getDrawable(9);
        this.f18704 = drawable2;
        if (drawable2 != null && Math.max(configuration.screenWidthDp, configuration.screenHeightDp) < 470 && (drawable = obtainStyledAttributes.getDrawable(10)) != null) {
            this.f18704 = drawable;
        }
        if (this.f18704 == null) {
            boolean z = this.f18700 == 1;
            float dimension = context.getResources().getDimension(z ? R.dimen.fab_icon_size_mini : R.dimen.fab_icon_size);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new ol0((dimension - context.getResources().getDimension(z ? R.dimen.fab_plus_icon_size_mini : R.dimen.fab_plus_icon_size)) / 2.0f, dimension / 2.0f, context.getResources().getDimension(R.dimen.fab_plus_icon_stroke) / 2.0f, dimension));
            Paint paint = shapeDrawable.getPaint();
            paint.setColor(-1);
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            this.f18704 = shapeDrawable;
        }
        obtainStyledAttributes.recycle();
        if (this.O != 0 && ((i3 = this.f18694) == 2 || i3 == 3)) {
            jk.m6318("Action labels in horizontal expand orientation is not supported.");
            return;
        }
        nl0 nl0Var = new nl0(this, context);
        this.f18707 = nl0Var;
        Drawable drawable3 = this.f18704;
        if (drawable3 != null) {
            nl0Var.setIconDrawable(drawable3);
        }
        this.f18707.setId(R.id.fab_expand_menu_button);
        nl0 nl0Var2 = this.f18707;
        int i6 = this.f18700;
        nl0Var2.getClass();
        if (i6 != -1 && i6 != 1 && i6 != 0) {
            jk.m6316("Use @FAB_SIZE constants only!");
            return;
        }
        if (nl0Var2.f18679 != i6) {
            if (i6 == -1) {
                Configuration configuration2 = nl0Var2.getResources().getConfiguration();
                if (Math.max(configuration2.screenWidthDp, configuration2.screenHeightDp) < 470) {
                    nl0Var2.f18679 = 1;
                    i4 = 1;
                } else {
                    nl0Var2.f18679 = 0;
                }
            } else {
                nl0Var2.f18679 = i6;
                i4 = i6;
            }
            float dimension2 = context.getResources().getDimension(i4 == 0 ? R.dimen.fab_size_normal : R.dimen.fab_size_mini);
            nl0Var2.f18690 = dimension2;
            nl0Var2.f18685 = (int) ((nl0Var2.f18686 * 2.0f) + dimension2);
            nl0Var2.mo7549(context);
        }
        this.f18707.setOnClickListener(new c2(this, i5));
        addView(this.f18707, super.generateDefaultLayoutParams());
        this.f18703++;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m11201(boolean z) {
        g7 g7Var = this.f18706;
        try {
            if (this.f18714) {
                this.f18714 = false;
                this.f18702.f4599 = false;
                g7Var.m5491(z ? 0L : 300L);
                g7Var.mo3346();
                this.f18708.mo3347();
                rl0 rl0Var = this.f18705;
                if (rl0Var != null) {
                    ((hd1) rl0Var).f6590.f17903.setVisibility(8);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m11202(TextView textView, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float m4383 = d43.m4383(getContext(), 2);
        gradientDrawable.setCornerRadii(new float[]{m4383, m4383, m4383, m4383, m4383, m4383, m4383, m4383});
        gradientDrawable.setColor(i2);
        textView.setBackgroundDrawable(gradientDrawable);
        textView.setTextColor(-1);
        int m43832 = d43.m4383(getContext(), 12);
        int m43833 = d43.m4383(getContext(), 6);
        textView.setPadding(m43832, m43833, m43832, m43833);
    }
}
