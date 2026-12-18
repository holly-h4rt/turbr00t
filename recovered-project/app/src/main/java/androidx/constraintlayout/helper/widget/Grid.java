package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import i.m02;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Grid extends VirtualLayout {
    public int O;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public boolean[][] f660;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public int f661;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public int f662;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public String f663;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public String f664;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public String f665;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public String f666;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public float f667;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public float f668;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public View[] f669;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f670;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f671;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public ConstraintLayout f672;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f673;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public int[] f674;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final HashSet f675;

    public Grid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f662 = 0;
        this.f675 = new HashSet();
    }

    public Grid(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f662 = 0;
        this.f675 = new HashSet();
    }

    public static int[][] O(String str) {
        String[] split = str.split(",");
        int length = split.length;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, length, 3);
        for (int i2 = 0; i2 < length; i2++) {
            String[] split2 = split[i2].trim().split(":");
            String[] split3 = split2[1].split("x");
            iArr[i2][0] = Integer.parseInt(split2[0]);
            iArr[i2][1] = Integer.parseInt(split3[0]);
            iArr[i2][2] = Integer.parseInt(split3[1]);
        }
        return iArr;
    }

    private int getNextPosition() {
        boolean z = false;
        int i2 = 0;
        while (!z) {
            i2 = this.f662;
            if (i2 >= this.f673 * this.O) {
                return -1;
            }
            int m2140 = m2140(i2);
            int m2139 = m2139(this.f662);
            boolean[] zArr = this.f660[m2140];
            if (zArr[m2139]) {
                zArr[m2139] = false;
                z = true;
            }
            this.f662++;
        }
        return i2;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static void m2135(View view) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        layoutParams.f903 = -1.0f;
        layoutParams.f887 = -1;
        layoutParams.f886 = -1;
        layoutParams.f891 = -1;
        layoutParams.f892 = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = -1;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static float[] m2136(int i2, String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        String[] split = str.split(",");
        if (split.length != i2) {
            return null;
        }
        float[] fArr = new float[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            fArr[i3] = Float.parseFloat(split[i3].trim());
        }
        return fArr;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static void m2137(View view) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        layoutParams.f904 = -1.0f;
        layoutParams.f890 = -1;
        layoutParams.f889 = -1;
        layoutParams.f882 = -1;
        layoutParams.f883 = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = -1;
        view.setLayoutParams(layoutParams);
    }

    public String getColumnWeights() {
        return this.f664;
    }

    public int getColumns() {
        return this.f671;
    }

    public float getHorizontalGaps() {
        return this.f667;
    }

    public int getOrientation() {
        return this.f661;
    }

    public String getRowWeights() {
        return this.f663;
    }

    public int getRows() {
        return this.f670;
    }

    public String getSkips() {
        return this.f666;
    }

    public String getSpans() {
        return this.f665;
    }

    public float getVerticalGaps() {
        return this.f668;
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f672 = (ConstraintLayout) getParent();
        m2141(false);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            Paint paint = new Paint();
            paint.setColor(-65536);
            paint.setStyle(Paint.Style.STROKE);
            int top = getTop();
            int left = getLeft();
            int bottom = getBottom();
            int right = getRight();
            View[] viewArr = this.f669;
            int length = viewArr.length;
            int i2 = 0;
            while (i2 < length) {
                View view = viewArr[i2];
                int left2 = view.getLeft() - left;
                int top2 = view.getTop() - top;
                int right2 = view.getRight() - left;
                int bottom2 = view.getBottom() - top;
                Canvas canvas2 = canvas;
                canvas2.drawRect(left2, 0.0f, right2, bottom - top, paint);
                canvas2.drawRect(0.0f, top2, right - left, bottom2, paint);
                i2++;
                canvas = canvas2;
            }
        }
    }

    public void setColumnWeights(String str) {
        String str2 = this.f664;
        if (str2 == null || !str2.equals(str)) {
            this.f664 = str;
            m2141(true);
            invalidate();
        }
    }

    public void setColumns(int i2) {
        if (i2 > 50 || this.f671 == i2) {
            return;
        }
        this.f671 = i2;
        m2138();
        m2143();
        m2141(false);
        invalidate();
    }

    public void setHorizontalGaps(float f) {
        if (f < 0.0f || this.f667 == f) {
            return;
        }
        this.f667 = f;
        m2141(true);
        invalidate();
    }

    public void setOrientation(int i2) {
        if ((i2 == 0 || i2 == 1) && this.f661 != i2) {
            this.f661 = i2;
            m2141(true);
            invalidate();
        }
    }

    public void setRowWeights(String str) {
        String str2 = this.f663;
        if (str2 == null || !str2.equals(str)) {
            this.f663 = str;
            m2141(true);
            invalidate();
        }
    }

    public void setRows(int i2) {
        if (i2 > 50 || this.f670 == i2) {
            return;
        }
        this.f670 = i2;
        m2138();
        m2143();
        m2141(false);
        invalidate();
    }

    public void setSkips(String str) {
        String str2 = this.f666;
        if (str2 == null || !str2.equals(str)) {
            this.f666 = str;
            m2141(true);
            invalidate();
        }
    }

    public void setSpans(CharSequence charSequence) {
        String str = this.f665;
        if (str == null || !str.contentEquals(charSequence)) {
            this.f665 = charSequence.toString();
            m2141(true);
            invalidate();
        }
    }

    public void setVerticalGaps(float f) {
        if (f < 0.0f || this.f668 == f) {
            return;
        }
        this.f668 = f;
        m2141(true);
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۚ */
    public final void mo2130(AttributeSet attributeSet) {
        super.mo2130(attributeSet);
        this.f868 = true;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m02.f9295);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 5) {
                    this.f670 = obtainStyledAttributes.getInteger(index, 0);
                } else if (index == 1) {
                    this.f671 = obtainStyledAttributes.getInteger(index, 0);
                } else if (index == 7) {
                    this.f665 = obtainStyledAttributes.getString(index);
                } else if (index == 6) {
                    this.f666 = obtainStyledAttributes.getString(index);
                } else if (index == 4) {
                    this.f663 = obtainStyledAttributes.getString(index);
                } else if (index == 0) {
                    this.f664 = obtainStyledAttributes.getString(index);
                } else if (index == 3) {
                    this.f661 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 2) {
                    this.f667 = obtainStyledAttributes.getDimension(index, 0.0f);
                } else if (index == 10) {
                    this.f668 = obtainStyledAttributes.getDimension(index, 0.0f);
                } else if (index == 9 || index == 8) {
                    obtainStyledAttributes.getBoolean(index, false);
                }
            }
            m2138();
            m2143();
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final void m2138() {
        int i2;
        int i3 = this.f670;
        if (i3 == 0 || (i2 = this.f671) == 0) {
            int i4 = this.f671;
            if (i4 > 0) {
                this.O = i4;
                this.f673 = ((this.f872 + i4) - 1) / i4;
                return;
            } else {
                if (i3 <= 0) {
                    i3 = (int) (Math.sqrt(this.f872) + 1.5d);
                }
                this.f673 = i3;
                i2 = ((this.f872 + i3) - 1) / i3;
            }
        } else {
            this.f673 = i3;
        }
        this.O = i2;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final int m2139(int i2) {
        return this.f661 == 1 ? i2 / this.f673 : i2 % this.O;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final int m2140(int i2) {
        return this.f661 == 1 ? i2 % this.f673 : i2 / this.O;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void m2141(boolean z) {
        int i2;
        int i3;
        int[][] O;
        int[][] O2;
        if (this.f672 == null || this.f673 < 1 || this.O < 1) {
            return;
        }
        HashSet hashSet = this.f675;
        if (z) {
            for (int i4 = 0; i4 < this.f660.length; i4++) {
                int i5 = 0;
                while (true) {
                    boolean[][] zArr = this.f660;
                    if (i5 < zArr[0].length) {
                        zArr[i4][i5] = true;
                        i5++;
                    }
                }
            }
            hashSet.clear();
        }
        this.f662 = 0;
        int max = Math.max(this.f673, this.O);
        View[] viewArr = this.f669;
        if (viewArr == null) {
            this.f669 = new View[max];
            int i6 = 0;
            while (true) {
                View[] viewArr2 = this.f669;
                if (i6 >= viewArr2.length) {
                    break;
                }
                viewArr2[i6] = m2142();
                i6++;
            }
        } else if (max != viewArr.length) {
            View[] viewArr3 = new View[max];
            for (int i7 = 0; i7 < max; i7++) {
                View[] viewArr4 = this.f669;
                if (i7 < viewArr4.length) {
                    viewArr3[i7] = viewArr4[i7];
                } else {
                    viewArr3[i7] = m2142();
                }
            }
            int i8 = max;
            while (true) {
                View[] viewArr5 = this.f669;
                if (i8 >= viewArr5.length) {
                    break;
                }
                this.f672.removeView(viewArr5[i8]);
                i8++;
            }
            this.f669 = viewArr3;
        }
        this.f674 = new int[max];
        int i9 = 0;
        while (true) {
            View[] viewArr6 = this.f669;
            if (i9 >= viewArr6.length) {
                break;
            }
            this.f674[i9] = viewArr6[i9].getId();
            i9++;
        }
        int id = getId();
        int max2 = Math.max(this.f673, this.O);
        float[] m2136 = m2136(this.f673, this.f663);
        if (this.f673 == 1) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f669[0].getLayoutParams();
            m2137(this.f669[0]);
            layoutParams.f889 = id;
            layoutParams.f883 = id;
            this.f669[0].setLayoutParams(layoutParams);
        } else {
            int i10 = 0;
            while (true) {
                i2 = this.f673;
                if (i10 >= i2) {
                    break;
                }
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f669[i10].getLayoutParams();
                m2137(this.f669[i10]);
                if (m2136 != null) {
                    layoutParams2.f904 = m2136[i10];
                }
                if (i10 > 0) {
                    layoutParams2.f890 = this.f674[i10 - 1];
                } else {
                    layoutParams2.f889 = id;
                }
                if (i10 < this.f673 - 1) {
                    layoutParams2.f882 = this.f674[i10 + 1];
                } else {
                    layoutParams2.f883 = id;
                }
                if (i10 > 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) this.f667;
                }
                this.f669[i10].setLayoutParams(layoutParams2);
                i10++;
            }
            while (i2 < max2) {
                ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.f669[i2].getLayoutParams();
                m2137(this.f669[i2]);
                layoutParams3.f889 = id;
                layoutParams3.f883 = id;
                this.f669[i2].setLayoutParams(layoutParams3);
                i2++;
            }
        }
        int id2 = getId();
        int max3 = Math.max(this.f673, this.O);
        float[] m21362 = m2136(this.O, this.f664);
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) this.f669[0].getLayoutParams();
        if (this.O == 1) {
            m2135(this.f669[0]);
            layoutParams4.f886 = id2;
            layoutParams4.f892 = id2;
            this.f669[0].setLayoutParams(layoutParams4);
        } else {
            int i11 = 0;
            while (true) {
                i3 = this.O;
                if (i11 >= i3) {
                    break;
                }
                ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) this.f669[i11].getLayoutParams();
                m2135(this.f669[i11]);
                if (m21362 != null) {
                    layoutParams5.f903 = m21362[i11];
                }
                if (i11 > 0) {
                    layoutParams5.f887 = this.f674[i11 - 1];
                } else {
                    layoutParams5.f886 = id2;
                }
                if (i11 < this.O - 1) {
                    layoutParams5.f891 = this.f674[i11 + 1];
                } else {
                    layoutParams5.f892 = id2;
                }
                if (i11 > 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin = (int) this.f667;
                }
                this.f669[i11].setLayoutParams(layoutParams5);
                i11++;
            }
            while (i3 < max3) {
                ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) this.f669[i3].getLayoutParams();
                m2135(this.f669[i3]);
                layoutParams6.f886 = id2;
                layoutParams6.f892 = id2;
                this.f669[i3].setLayoutParams(layoutParams6);
                i3++;
            }
        }
        String str = this.f666;
        if (str != null && !str.trim().isEmpty() && (O2 = O(this.f666)) != null) {
            for (int i12 = 0; i12 < O2.length; i12++) {
                int m2140 = m2140(O2[i12][0]);
                int m2139 = m2139(O2[i12][0]);
                int[] iArr = O2[i12];
                if (!m2144(m2140, m2139, iArr[1], iArr[2])) {
                    break;
                }
            }
        }
        String str2 = this.f665;
        if (str2 != null && !str2.trim().isEmpty() && (O = O(this.f665)) != null) {
            int[] iArr2 = this.f871;
            View[] m2196 = m2196(this.f672);
            int i13 = 0;
            while (i13 < O.length) {
                int m21402 = this.m2140(O[i13][0]);
                int m21392 = this.m2139(O[i13][0]);
                int[] iArr3 = O[i13];
                if (!this.m2144(m21402, m21392, iArr3[1], iArr3[2])) {
                    break;
                }
                View view = m2196[i13];
                int[] iArr4 = O[i13];
                int i14 = iArr4[1];
                int i15 = iArr4[2];
                Grid grid = this;
                grid.m2145(view, m21402, m21392, i14, i15);
                hashSet.add(Integer.valueOf(iArr2[i13]));
                i13++;
                this = grid;
            }
        }
        Grid grid2 = this;
        View[] m21962 = grid2.m2196(grid2.f672);
        for (int i16 = 0; i16 < grid2.f872; i16++) {
            if (!hashSet.contains(Integer.valueOf(grid2.f871[i16]))) {
                int nextPosition = grid2.getNextPosition();
                int m21403 = grid2.m2140(nextPosition);
                int m21393 = grid2.m2139(nextPosition);
                if (nextPosition == -1) {
                    return;
                } else {
                    grid2.m2145(m21962[i16], m21403, m21393, 1, 1);
                }
            }
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final View m2142() {
        View view = new View(getContext());
        view.setId(View.generateViewId());
        view.setVisibility(4);
        this.f672.addView(view, new ConstraintLayout.LayoutParams(0, 0));
        return view;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m2143() {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, this.f673, this.O);
        this.f660 = zArr;
        for (boolean[] zArr2 : zArr) {
            Arrays.fill(zArr2, true);
        }
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final boolean m2144(int i2, int i3, int i4, int i5) {
        for (int i6 = i2; i6 < i2 + i4; i6++) {
            for (int i7 = i3; i7 < i3 + i5; i7++) {
                boolean[][] zArr = this.f660;
                if (i6 >= zArr.length || i7 >= zArr[0].length) {
                    return false;
                }
                boolean[] zArr2 = zArr[i6];
                if (!zArr2[i7]) {
                    return false;
                }
                zArr2[i7] = false;
            }
        }
        return true;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void m2145(View view, int i2, int i3, int i4, int i5) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        int[] iArr = this.f674;
        layoutParams.f886 = iArr[i3];
        layoutParams.f889 = iArr[i2];
        layoutParams.f892 = iArr[(i3 + i5) - 1];
        layoutParams.f883 = iArr[(i2 + i4) - 1];
        view.setLayoutParams(layoutParams);
    }
}
