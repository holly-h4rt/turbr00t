package i;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Array;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dc2 extends l32 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean f4348;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public boolean f4349;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f4350;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f4351;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final LinearLayoutManager f4352;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f4353;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean f4354;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final cc2 f4355;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f4356;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ViewPager2 f4357;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public m73 f4358;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final t73 f4359;

    /* JADX WARN: Type inference failed for: r1v4, types: [i.cc2, java.lang.Object] */
    public dc2(ViewPager2 viewPager2) {
        this.f4357 = viewPager2;
        t73 t73Var = viewPager2.f1700;
        this.f4359 = t73Var;
        this.f4352 = (LinearLayoutManager) t73Var.getLayoutManager();
        this.f4355 = new Object();
        m4808();
    }

    @Override // i.l32
    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        m73 m73Var;
        m73 m73Var2;
        int i3 = this.f4350;
        if (!(i3 == 1 && this.f4351 == 1) && i2 == 1) {
            this.f4350 = 1;
            int i4 = this.f4353;
            if (i4 != -1) {
                this.f4356 = i4;
                this.f4353 = -1;
            } else if (this.f4356 == -1) {
                this.f4356 = this.f4352.findFirstVisibleItemPosition();
            }
            m4809(1);
            return;
        }
        if ((i3 == 1 || i3 == 4) && i2 == 2) {
            if (this.f4348) {
                m4809(2);
                this.f4354 = true;
                return;
            }
            return;
        }
        cc2 cc2Var = this.f4355;
        if ((i3 == 1 || i3 == 4) && i2 == 0) {
            m4810();
            if (!this.f4348) {
                int i5 = cc2Var.f3662;
                if (i5 != -1 && (m73Var2 = this.f4358) != null) {
                    m73Var2.onPageScrolled(i5, 0.0f, 0);
                }
            } else if (cc2Var.f3663 == 0) {
                int i6 = this.f4356;
                int i7 = cc2Var.f3662;
                if (i6 != i7 && (m73Var = this.f4358) != null) {
                    m73Var.onPageSelected(i7);
                }
            }
            m4809(0);
            m4808();
        }
        if (this.f4350 == 2 && i2 == 0 && this.f4349) {
            m4810();
            if (cc2Var.f3663 == 0) {
                int i8 = this.f4353;
                int i9 = cc2Var.f3662;
                if (i8 != i9) {
                    if (i9 == -1) {
                        i9 = 0;
                    }
                    m73 m73Var3 = this.f4358;
                    if (m73Var3 != null) {
                        m73Var3.onPageSelected(i9);
                    }
                }
                m4809(0);
                m4808();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        if (r8 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        r8.onPageSelected(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0045, code lost:
    
        if (r8 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if ((r7 >>> 31) == (r5.f4357.f1690.getLayoutDirection() == 1 ? 1 : 0)) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    @Override // i.l32
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        int i4;
        m73 m73Var;
        this.f4348 = true;
        m4810();
        boolean z = this.f4354;
        cc2 cc2Var = this.f4355;
        if (z) {
            this.f4354 = false;
            if (i3 <= 0) {
                if (i3 == 0) {
                }
                i4 = cc2Var.f3662;
                this.f4353 = i4;
                if (this.f4356 != i4) {
                    m73Var = this.f4358;
                }
            }
            if (cc2Var.f3663 != 0) {
                i4 = cc2Var.f3662 + 1;
                this.f4353 = i4;
                if (this.f4356 != i4) {
                }
            }
            i4 = cc2Var.f3662;
            this.f4353 = i4;
            if (this.f4356 != i4) {
            }
        } else if (this.f4350 == 0) {
            i4 = cc2Var.f3662;
            if (i4 == -1) {
                i4 = 0;
            }
            m73Var = this.f4358;
        }
        int i5 = cc2Var.f3662;
        if (i5 == -1) {
            i5 = 0;
        }
        float f = cc2Var.f3661;
        int i6 = cc2Var.f3663;
        m73 m73Var2 = this.f4358;
        if (m73Var2 != null) {
            m73Var2.onPageScrolled(i5, f, i6);
        }
        int i7 = cc2Var.f3662;
        int i8 = this.f4353;
        if ((i7 == i8 || i8 == -1) && cc2Var.f3663 == 0 && this.f4351 != 1) {
            m4809(0);
            m4808();
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m4808() {
        this.f4350 = 0;
        this.f4351 = 0;
        cc2 cc2Var = this.f4355;
        cc2Var.f3662 = -1;
        cc2Var.f3661 = 0.0f;
        cc2Var.f3663 = 0;
        this.f4356 = -1;
        this.f4353 = -1;
        this.f4354 = false;
        this.f4348 = false;
        this.f4349 = false;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m4809(int i2) {
        if ((this.f4350 == 3 && this.f4351 == 0) || this.f4351 == i2) {
            return;
        }
        this.f4351 = i2;
        m73 m73Var = this.f4358;
        if (m73Var != null) {
            m73Var.onPageScrollStateChanged(i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x012b, code lost:
    
        i.jk.m6318(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x010b, code lost:
    
        r12 = r0.getChildCount();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x010f, code lost:
    
        if (r3 >= r12) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0119, code lost:
    
        if (i.j6.m6193(r0.getChildAt(r3)) != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x011b, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x011e, code lost:
    
        r12 = "Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.";
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0121, code lost:
    
        r12 = java.util.Locale.US;
        r12 = i.f30.m5276(r2.f3663, "Page can only be offset by a positive amount, not by ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0103, code lost:
    
        if (r4[r12 - 1][1] >= r5) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0109, code lost:
    
        if (r0.getChildCount() <= 1) goto L53;
     */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4810() {
        View findViewByPosition;
        int top;
        int top2;
        int i2;
        int bottom;
        int i3;
        LinearLayoutManager linearLayoutManager = this.f4352;
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        cc2 cc2Var = this.f4355;
        cc2Var.f3662 = findFirstVisibleItemPosition;
        int i4 = 0;
        if (findFirstVisibleItemPosition == -1 || (findViewByPosition = linearLayoutManager.findViewByPosition(findFirstVisibleItemPosition)) == null) {
            cc2Var.f3662 = -1;
            cc2Var.f3661 = 0.0f;
            cc2Var.f3663 = 0;
            return;
        }
        int leftDecorationWidth = linearLayoutManager.getLeftDecorationWidth(findViewByPosition);
        int rightDecorationWidth = linearLayoutManager.getRightDecorationWidth(findViewByPosition);
        int topDecorationHeight = linearLayoutManager.getTopDecorationHeight(findViewByPosition);
        int bottomDecorationHeight = linearLayoutManager.getBottomDecorationHeight(findViewByPosition);
        ViewGroup.LayoutParams layoutParams = findViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = findViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = findViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        int orientation = linearLayoutManager.getOrientation();
        t73 t73Var = this.f4359;
        if (orientation == 0) {
            top = (findViewByPosition.getLeft() - leftDecorationWidth) - t73Var.getPaddingLeft();
            if (this.f4357.f1690.getLayoutDirection() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (findViewByPosition.getTop() - topDecorationHeight) - t73Var.getPaddingTop();
        }
        int i5 = -top;
        cc2Var.f3663 = i5;
        if (i5 >= 0) {
            cc2Var.f3661 = height != 0 ? i5 / height : 0.0f;
            return;
        }
        int childCount = linearLayoutManager.getChildCount();
        if (childCount != 0) {
            boolean z = linearLayoutManager.getOrientation() == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, childCount, 2);
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = linearLayoutManager.getChildAt(i6);
                if (childAt == null) {
                    String m5276 = "null view contained in the view hierarchy";
                    break;
                }
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : j6.f7606;
                int[] iArr2 = iArr[i6];
                if (z) {
                    top2 = childAt.getLeft();
                    i2 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = childAt.getTop();
                    i2 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i2;
                int[] iArr3 = iArr[i6];
                if (z) {
                    bottom = childAt.getRight();
                    i3 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = childAt.getBottom();
                    i3 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i3;
            }
            Arrays.sort(iArr, new i6(i4));
            int i7 = 1;
            while (true) {
                if (i7 >= childCount) {
                    int[] iArr4 = iArr[0];
                    int i8 = iArr4[1];
                    int i9 = iArr4[0];
                    int i10 = i8 - i9;
                    if (i9 <= 0) {
                    }
                } else if (iArr[i7 - 1][1] != iArr[i7][0]) {
                    break;
                } else {
                    i7++;
                }
            }
        }
    }
}
