package com.afollestad.materialdialogs.internal;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.turbr00t.idm.R;
import i.b02;
import i.gc1;
import i.hc1;
import i.hs0;
import i.qk0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MDRootLayout extends ViewGroup {

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final /* synthetic */ int f1750 = 0;
    public Paint O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final MDButton[] f1751;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f1752;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f1753;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public View f1754;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public View f1755;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f1756;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f1757;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f1758;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f1759;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f1760;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f1761;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f1762;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public hc1 f1763;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f1764;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public hs0 f1765;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f1766;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f1767;

    public MDRootLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1757 = false;
        this.f1756 = false;
        this.f1751 = new MDButton[3];
        this.f1752 = false;
        this.f1753 = false;
        this.f1766 = true;
        this.f1765 = hs0.f6834;
        m2631(context, attributeSet, 0);
    }

    public MDRootLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f1757 = false;
        this.f1756 = false;
        this.f1751 = new MDButton[3];
        this.f1752 = false;
        this.f1753 = false;
        this.f1766 = true;
        this.f1765 = hs0.f6834;
        m2631(context, attributeSet, i2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m2629(View view) {
        boolean z = (view == null || view.getVisibility() == 8) ? false : true;
        return (z && (view instanceof MDButton)) ? ((MDButton) view).getText().toString().trim().length() > 0 : z;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        View view = this.f1755;
        if (view != null) {
            if (this.f1757) {
                canvas.drawRect(0.0f, r0 - this.f1758, getMeasuredWidth(), view.getTop(), this.O);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            if (this.f1756) {
                canvas2.drawRect(0.0f, this.f1755.getBottom(), getMeasuredWidth(), r8 + this.f1758, this.O);
            }
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getId() == R.id.titleFrame) {
                this.f1754 = childAt;
            } else {
                int id = childAt.getId();
                MDButton[] mDButtonArr = this.f1751;
                if (id == R.id.buttonDefaultNeutral) {
                    mDButtonArr[0] = (MDButton) childAt;
                } else if (childAt.getId() == R.id.buttonDefaultNegative) {
                    mDButtonArr[1] = (MDButton) childAt;
                } else if (childAt.getId() == R.id.buttonDefaultPositive) {
                    mDButtonArr[2] = (MDButton) childAt;
                } else {
                    this.f1755 = childAt;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        char c;
        int i7;
        MDButton mDButton;
        int i8;
        int i9;
        int i10;
        int measuredWidth;
        int measuredWidth2;
        int i11;
        int i12 = i3;
        if (m2629(this.f1754)) {
            int measuredHeight = this.f1754.getMeasuredHeight() + i12;
            this.f1754.layout(i2, i12, i4, measuredHeight);
            i12 = measuredHeight;
        } else if (!this.f1761 && this.f1766) {
            i12 += this.f1759;
        }
        if (m2629(this.f1755)) {
            View view = this.f1755;
            view.layout(i2, i12, i4, view.getMeasuredHeight() + i12);
        }
        boolean z2 = this.f1753;
        MDButton[] mDButtonArr = this.f1751;
        if (z2) {
            int i13 = i5 - this.f1760;
            for (MDButton mDButton2 : mDButtonArr) {
                if (m2629(mDButton2)) {
                    mDButton2.layout(i2, i13 - mDButton2.getMeasuredHeight(), i4, i13);
                    i13 -= mDButton2.getMeasuredHeight();
                }
            }
        } else {
            int i14 = this.f1766 ? i5 - this.f1760 : i5;
            int i15 = i14 - this.f1764;
            int i16 = this.f1762;
            boolean m2629 = m2629(mDButtonArr[2]);
            hs0 hs0Var = hs0.f6837;
            if (m2629) {
                if (this.f1765 == hs0Var) {
                    measuredWidth2 = i2 + i16;
                    i11 = mDButtonArr[2].getMeasuredWidth() + measuredWidth2;
                    i6 = -1;
                } else {
                    int i17 = i4 - i16;
                    measuredWidth2 = i17 - mDButtonArr[2].getMeasuredWidth();
                    i11 = i17;
                    i6 = measuredWidth2;
                }
                mDButtonArr[2].layout(measuredWidth2, i15, i11, i14);
                i16 += mDButtonArr[2].getMeasuredWidth();
            } else {
                i6 = -1;
            }
            boolean m26292 = m2629(mDButtonArr[1]);
            hs0 hs0Var2 = hs0.f6834;
            if (m26292) {
                hs0 hs0Var3 = this.f1765;
                if (hs0Var3 == hs0Var) {
                    i10 = i16 + i2;
                    measuredWidth = mDButtonArr[1].getMeasuredWidth() + i10;
                } else if (hs0Var3 == hs0Var2) {
                    measuredWidth = i4 - i16;
                    i10 = measuredWidth - mDButtonArr[1].getMeasuredWidth();
                } else {
                    i10 = this.f1762 + i2;
                    measuredWidth = mDButtonArr[1].getMeasuredWidth() + i10;
                    i7 = measuredWidth;
                    c = 0;
                    mDButtonArr[1].layout(i10, i15, measuredWidth, i14);
                }
                i7 = -1;
                c = 0;
                mDButtonArr[1].layout(i10, i15, measuredWidth, i14);
            } else {
                c = 0;
                i7 = -1;
            }
            if (m2629(mDButtonArr[c])) {
                hs0 hs0Var4 = this.f1765;
                if (hs0Var4 == hs0Var) {
                    i8 = i4 - this.f1762;
                    i9 = i8 - mDButtonArr[c].getMeasuredWidth();
                } else if (hs0Var4 == hs0Var2) {
                    i9 = this.f1762 + i2;
                    i8 = mDButtonArr[c].getMeasuredWidth() + i9;
                } else {
                    if (i7 == -1 && i6 != -1) {
                        i7 = i6 - mDButtonArr[c].getMeasuredWidth();
                    } else if (i6 == -1) {
                        if (i7 != -1) {
                            mDButton = mDButtonArr[c];
                        } else {
                            i7 = ((i4 - i2) / 2) - (mDButtonArr[c].getMeasuredWidth() / 2);
                            mDButton = mDButtonArr[c];
                        }
                        i6 = mDButton.getMeasuredWidth() + i7;
                    }
                    i8 = i6;
                    i9 = i7;
                }
                mDButtonArr[c].layout(i9, i15, i8, i14);
            }
        }
        m2630(this.f1755, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i2, int i3) {
        boolean z;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        this.f1766 = true;
        boolean z3 = this.f1752;
        MDButton[] mDButtonArr = this.f1751;
        int i8 = 0;
        if (z3) {
            z = true;
            z2 = false;
        } else {
            int i9 = 0;
            z2 = false;
            for (MDButton mDButton : mDButtonArr) {
                if (mDButton != null && m2629(mDButton)) {
                    mDButton.m2628(false, false);
                    measureChild(mDButton, i2, i3);
                    i9 += mDButton.getMeasuredWidth();
                    z2 = true;
                }
            }
            z = i9 > size - (getContext().getResources().getDimensionPixelSize(R.dimen.md_neutral_button_margin) << 1);
        }
        this.f1753 = z;
        if (z) {
            i4 = 0;
            for (MDButton mDButton2 : mDButtonArr) {
                if (mDButton2 != null && m2629(mDButton2)) {
                    mDButton2.m2628(true, false);
                    measureChild(mDButton2, i2, i3);
                    i4 += mDButton2.getMeasuredHeight();
                    z2 = true;
                }
            }
        } else {
            i4 = 0;
        }
        if (!z2) {
            i5 = this.f1760 << 1;
            i6 = size2;
        } else {
            if (this.f1753) {
                i6 = size2 - i4;
                i5 = this.f1760 << 1;
                i7 = i5;
                if (!m2629(this.f1754)) {
                    this.f1754.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
                    i6 -= this.f1754.getMeasuredHeight();
                } else if (!this.f1761) {
                    i5 += this.f1759;
                }
                if (m2629(this.f1755)) {
                    i8 = i6;
                } else {
                    this.f1755.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i6 - i7, Integer.MIN_VALUE));
                    if (this.f1755.getMeasuredHeight() > i6 - i5) {
                        this.f1766 = false;
                    } else if (!this.f1767 || m2629(this.f1754) || z2) {
                        this.f1766 = true;
                        i8 = i6 - (this.f1755.getMeasuredHeight() + i5);
                    } else {
                        this.f1766 = false;
                        i8 = i6 - (this.f1755.getMeasuredHeight() + i7);
                    }
                }
                setMeasuredDimension(size, size2 - i8);
            }
            i6 = size2 - this.f1764;
            i5 = this.f1760 << 1;
        }
        i7 = 0;
        if (!m2629(this.f1754)) {
        }
        if (m2629(this.f1755)) {
        }
        setMeasuredDimension(size, size2 - i8);
    }

    public void setButtonGravity(hs0 hs0Var) {
        hs0 hs0Var2;
        this.f1765 = hs0Var;
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
            int ordinal = this.f1765.ordinal();
            if (ordinal == 0) {
                hs0Var2 = hs0.f6837;
            } else if (ordinal != 2) {
                return;
            } else {
                hs0Var2 = hs0.f6834;
            }
            this.f1765 = hs0Var2;
        }
    }

    public void setButtonStackedGravity(hs0 hs0Var) {
        for (MDButton mDButton : this.f1751) {
            if (mDButton != null) {
                mDButton.setStackedGravity(hs0Var);
            }
        }
    }

    public void setDividerColor(int i2) {
        this.O.setColor(i2);
        invalidate();
    }

    public void setForceStack(boolean z) {
        this.f1752 = z;
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r8 != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00ef, code lost:
    
        r6.f1757 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007e, code lost:
    
        if (r7.getChildAt(r7.getChildCount() - 1).getBottom() <= (r7.getHeight() - r7.getPaddingBottom())) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
    
        if (r8 != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ed, code lost:
    
        if (r8 != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0025, code lost:
    
        if (((r7.getMeasuredHeight() - r7.getPaddingTop()) - r7.getPaddingBottom()) >= r7.getChildAt(0).getMeasuredHeight()) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.afollestad.materialdialogs.internal.MDRootLayout] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.view.View, android.widget.AdapterView, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.widget.ScrollView, android.view.View, android.view.ViewGroup] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2630(View view, boolean z) {
        View view2;
        ?? r7;
        if (view != null) {
            boolean z2 = false;
            if (view instanceof ScrollView) {
                r7 = (ScrollView) view;
                if (r7.getChildCount() != 0) {
                }
            } else if (view instanceof AdapterView) {
                r7 = (AdapterView) view;
                if (r7.getLastVisiblePosition() != -1) {
                    boolean z3 = r7.getFirstVisiblePosition() == 0;
                    boolean z4 = r7.getLastVisiblePosition() == r7.getCount() - 1;
                    if (z3) {
                        if (z4) {
                            if (r7.getChildCount() > 0) {
                                if (r7.getChildAt(0).getTop() >= r7.getPaddingTop()) {
                                }
                            }
                        }
                    }
                    m2632(r7, z);
                    return;
                }
            } else {
                if (view instanceof WebView) {
                    view.getViewTreeObserver().addOnPreDrawListener(new gc1(this, view, z));
                    return;
                }
                if (!(view instanceof RecyclerView)) {
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        View view3 = null;
                        if (viewGroup.getChildCount() != 0) {
                            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                                view2 = viewGroup.getChildAt(childCount);
                                if (view2.getVisibility() == 0 && view2.getTop() == 0) {
                                    break;
                                }
                            }
                        }
                        view2 = null;
                        m2630(view2, z);
                        if (viewGroup.getChildCount() != 0) {
                            int childCount2 = viewGroup.getChildCount() - 1;
                            while (true) {
                                if (childCount2 < 0) {
                                    break;
                                }
                                View childAt = viewGroup.getChildAt(childCount2);
                                if (childAt.getVisibility() == 0 && childAt.getBottom() == viewGroup.getMeasuredHeight()) {
                                    view3 = childAt;
                                    break;
                                }
                                childCount2--;
                            }
                        }
                        if (view3 != view2) {
                            m2630(view3, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                RecyclerView recyclerView = (RecyclerView) view;
                if (recyclerView.getAdapter() != null && recyclerView.getLayoutManager() != null) {
                    r layoutManager = recyclerView.getLayoutManager();
                    int itemCount = recyclerView.getAdapter().getItemCount();
                    if (!(layoutManager instanceof LinearLayoutManager)) {
                        throw new Error("Material Dialogs currently only supports LinearLayoutManager. Please report any new layout managers.");
                    }
                    int findLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                    if (findLastVisibleItemPosition != -1 && (findLastVisibleItemPosition != itemCount - 1 || (recyclerView.getChildCount() > 0 && recyclerView.getChildAt(recyclerView.getChildCount() - 1).getBottom() > recyclerView.getHeight() - recyclerView.getPaddingBottom()))) {
                        z2 = true;
                    }
                }
            }
            this.f1756 = z2;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2631(Context context, AttributeSet attributeSet, int i2) {
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b02.f2941, i2, 0);
        this.f1767 = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        this.f1759 = resources.getDimensionPixelSize(R.dimen.md_notitle_vertical_padding);
        this.f1760 = resources.getDimensionPixelSize(R.dimen.md_button_frame_vertical_padding);
        this.f1762 = resources.getDimensionPixelSize(R.dimen.md_button_padding_frame_side);
        this.f1764 = resources.getDimensionPixelSize(R.dimen.md_button_height);
        this.O = new Paint();
        this.f1758 = resources.getDimensionPixelSize(R.dimen.md_divider_height);
        this.O.setColor(qk0.m8594(context, R.attr.md_divider_color, 0));
        setWillNotDraw(false);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2632(ViewGroup viewGroup, boolean z) {
        if (this.f1763 == null) {
            hc1 hc1Var = new hc1(this, viewGroup, z);
            this.f1763 = hc1Var;
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(this.f1763);
            hc1Var.onScrollChanged();
        }
    }
}
