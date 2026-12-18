package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.google.android.flexbox.FlexItem;
import i.f73;
import i.jk;
import i.rt1;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
@f73
/* loaded from: classes.dex */
public class PagerTitleStrip extends ViewGroup {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f1664;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f1665;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f1666;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ViewPager f1667;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final TextView f1668;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final TextView f1669;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final TextView f1670;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final rt1 f1671;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public WeakReference f1672;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f1673;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f1674;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f1675;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f1676;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f1677;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static final int[] f1663 = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};
    public static final int[] O = {R.attr.textAllCaps};

    public PagerTitleStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1664 = -1;
        this.f1665 = -1.0f;
        this.f1671 = new rt1(this);
        TextView textView = new TextView(context);
        this.f1668 = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f1670 = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f1669 = textView3;
        addView(textView3);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1663);
        boolean z = false;
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            textView.setTextAppearance(resourceId);
            textView2.setTextAppearance(resourceId);
            textView3.setTextAppearance(resourceId);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            float f = dimensionPixelSize;
            textView.setTextSize(0, f);
            textView2.setTextSize(0, f);
            textView3.setTextSize(0, f);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            int color = obtainStyledAttributes.getColor(2, 0);
            textView.setTextColor(color);
            textView2.setTextColor(color);
            textView3.setTextColor(color);
        }
        this.f1676 = obtainStyledAttributes.getInteger(3, 80);
        obtainStyledAttributes.recycle();
        this.f1675 = textView2.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView2.setEllipsize(truncateAt);
        textView3.setEllipsize(truncateAt);
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, O);
            z = obtainStyledAttributes2.getBoolean(0, false);
            obtainStyledAttributes2.recycle();
        }
        if (z) {
            setSingleLineAllCaps(textView);
            setSingleLineAllCaps(textView2);
            setSingleLineAllCaps(textView3);
        } else {
            textView.setSingleLine();
            textView2.setSingleLine();
            textView3.setSingleLine();
        }
        this.f1666 = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [i.st1, android.text.method.SingleLineTransformationMethod, android.text.method.TransformationMethod] */
    private static void setSingleLineAllCaps(TextView textView) {
        Context context = textView.getContext();
        ?? singleLineTransformationMethod = new SingleLineTransformationMethod();
        singleLineTransformationMethod.f13615 = context.getResources().getConfiguration().locale;
        textView.setTransformationMethod(singleLineTransformationMethod);
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f1666;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            jk.m6318("PagerTitleStrip must be a direct child of a ViewPager.");
            return;
        }
        ViewPager viewPager = (ViewPager) parent;
        PagerAdapter adapter = viewPager.getAdapter();
        rt1 rt1Var = this.f1671;
        viewPager.setInternalPageChangeListener(rt1Var);
        viewPager.addOnAdapterChangeListener(rt1Var);
        this.f1667 = viewPager;
        WeakReference weakReference = this.f1672;
        m2592(weakReference != null ? (PagerAdapter) weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f1667;
        if (viewPager != null) {
            m2592(viewPager.getAdapter(), null);
            this.f1667.setInternalPageChangeListener(null);
            this.f1667.removeOnAdapterChangeListener(this.f1671);
            this.f1667 = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (this.f1667 != null) {
            float f = this.f1665;
            if (f < 0.0f) {
                f = 0.0f;
            }
            mo2590(this.f1664, f, true);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int max;
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            jk.m6318("Must measure with an exact width");
            return;
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, paddingBottom, -2);
        int size = View.MeasureSpec.getSize(i2);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, (int) (size * 0.2f), -2);
        this.f1668.measure(childMeasureSpec2, childMeasureSpec);
        TextView textView = this.f1670;
        textView.measure(childMeasureSpec2, childMeasureSpec);
        this.f1669.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i3) == 1073741824) {
            max = View.MeasureSpec.getSize(i3);
        } else {
            max = Math.max(getMinHeight(), textView.getMeasuredHeight() + paddingBottom);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(max, i3, textView.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f1677) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i2) {
        this.f1676 = i2;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
        int i2 = ((int) (f * 255.0f)) & 255;
        this.f1674 = i2;
        int i3 = (i2 << 24) | (this.f1675 & FlexItem.MAX_SIZE);
        this.f1668.setTextColor(i3);
        this.f1669.setTextColor(i3);
    }

    public void setTextColor(int i2) {
        this.f1675 = i2;
        this.f1670.setTextColor(i2);
        int i3 = (this.f1674 << 24) | (this.f1675 & FlexItem.MAX_SIZE);
        this.f1668.setTextColor(i3);
        this.f1669.setTextColor(i3);
    }

    public void setTextSpacing(int i2) {
        this.f1666 = i2;
        requestLayout();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2591(int i2, PagerAdapter pagerAdapter) {
        int count = pagerAdapter != null ? pagerAdapter.getCount() : 0;
        this.f1677 = true;
        CharSequence charSequence = null;
        CharSequence pageTitle = (i2 < 1 || pagerAdapter == null) ? null : pagerAdapter.getPageTitle(i2 - 1);
        TextView textView = this.f1668;
        textView.setText(pageTitle);
        CharSequence pageTitle2 = (pagerAdapter == null || i2 >= count) ? null : pagerAdapter.getPageTitle(i2);
        TextView textView2 = this.f1670;
        textView2.setText(pageTitle2);
        int i3 = i2 + 1;
        if (i3 < count && pagerAdapter != null) {
            charSequence = pagerAdapter.getPageTitle(i3);
        }
        TextView textView3 = this.f1669;
        textView3.setText(charSequence);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        textView.measure(makeMeasureSpec, makeMeasureSpec2);
        textView2.measure(makeMeasureSpec, makeMeasureSpec2);
        textView3.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f1664 = i2;
        if (!this.f1673) {
            mo2590(i2, this.f1665, false);
        }
        this.f1677 = false;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2592(PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        rt1 rt1Var = this.f1671;
        if (pagerAdapter != null) {
            pagerAdapter.unregisterDataSetObserver(rt1Var);
            this.f1672 = null;
        }
        if (pagerAdapter2 != null) {
            pagerAdapter2.registerDataSetObserver(rt1Var);
            this.f1672 = new WeakReference(pagerAdapter2);
        }
        ViewPager viewPager = this.f1667;
        if (viewPager != null) {
            this.f1664 = -1;
            this.f1665 = -1.0f;
            m2591(viewPager.getCurrentItem(), pagerAdapter2);
            requestLayout();
        }
    }

    /* renamed from: ۦۖ۬ */
    public void mo2590(int i2, float f, boolean z) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (i2 != this.f1664) {
            m2591(i2, this.f1667.getAdapter());
        } else if (!z && f == this.f1665) {
            return;
        }
        this.f1673 = true;
        TextView textView = this.f1668;
        int measuredWidth = textView.getMeasuredWidth();
        TextView textView2 = this.f1670;
        int measuredWidth2 = textView2.getMeasuredWidth();
        TextView textView3 = this.f1669;
        int measuredWidth3 = textView3.getMeasuredWidth();
        int i7 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i8 = paddingRight + i7;
        int i9 = (width - (paddingLeft + i7)) - i8;
        float f2 = f + 0.5f;
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        int i10 = ((width - i8) - ((int) (i9 * f2))) - i7;
        int i11 = measuredWidth2 + i10;
        int baseline = textView.getBaseline();
        int baseline2 = textView2.getBaseline();
        int baseline3 = textView3.getBaseline();
        int max = Math.max(Math.max(baseline, baseline2), baseline3);
        int i12 = max - baseline;
        int i13 = max - baseline2;
        int i14 = max - baseline3;
        int max2 = Math.max(Math.max(textView.getMeasuredHeight() + i12, textView2.getMeasuredHeight() + i13), textView3.getMeasuredHeight() + i14);
        int i15 = this.f1676 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        if (i15 == 16) {
            i3 = (((height - paddingTop) - paddingBottom) - max2) / 2;
        } else {
            if (i15 != 80) {
                i4 = i12 + paddingTop;
                i5 = paddingTop + i13;
                i6 = paddingTop + i14;
                textView2.layout(i10, i5, i11, textView2.getMeasuredHeight() + i5);
                int min = Math.min(paddingLeft, (i10 - this.f1666) - measuredWidth);
                textView.layout(min, i4, min + measuredWidth, textView.getMeasuredHeight() + i4);
                int max3 = Math.max((width - paddingRight) - measuredWidth3, i11 + this.f1666);
                textView3.layout(max3, i6, max3 + measuredWidth3, textView3.getMeasuredHeight() + i6);
                this.f1665 = f;
                this.f1673 = false;
            }
            i3 = (height - paddingBottom) - max2;
        }
        i4 = i12 + i3;
        i5 = i3 + i13;
        i6 = i3 + i14;
        textView2.layout(i10, i5, i11, textView2.getMeasuredHeight() + i5);
        int min2 = Math.min(paddingLeft, (i10 - this.f1666) - measuredWidth);
        textView.layout(min2, i4, min2 + measuredWidth, textView.getMeasuredHeight() + i4);
        int max32 = Math.max((width - paddingRight) - measuredWidth3, i11 + this.f1666);
        textView3.layout(max32, i6, max32 + measuredWidth3, textView3.getMeasuredHeight() + i6);
        this.f1665 = f;
        this.f1673 = false;
    }
}
