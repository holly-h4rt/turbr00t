package i;

import android.graphics.PointF;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class pt1 extends yf2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public androidx.recyclerview.widget.i f11820;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public androidx.recyclerview.widget.j f11821;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static View m8247(androidx.recyclerview.widget.r rVar, ws1 ws1Var) {
        int childCount = rVar.getChildCount();
        View view = null;
        if (childCount != 0) {
            int mo2505 = (ws1Var.mo2505() / 2) + ws1Var.mo2504();
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = rVar.getChildAt(i3);
                int abs = Math.abs(((ws1Var.mo2516(childAt) / 2) + ws1Var.mo2508(childAt)) - mo2505);
                if (abs < i2) {
                    view = childAt;
                    i2 = abs;
                }
            }
        }
        return view;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int m8248(View view, ws1 ws1Var) {
        return ((ws1Var.mo2516(view) / 2) + ws1Var.mo2508(view)) - ((ws1Var.mo2505() / 2) + ws1Var.mo2504());
    }

    @Override // i.yf2
    public final int[] calculateDistanceToFinalSnap(androidx.recyclerview.widget.r rVar, View view) {
        int[] iArr = new int[2];
        if (rVar.canScrollHorizontally()) {
            iArr[0] = m8248(view, m8250(rVar));
        } else {
            iArr[0] = 0;
        }
        if (rVar.canScrollVertically()) {
            iArr[1] = m8248(view, m8249(rVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // i.yf2
    public final androidx.recyclerview.widget.w createScroller(androidx.recyclerview.widget.r rVar) {
        if (rVar instanceof q32) {
            return new ot1(this, this.mRecyclerView.getContext(), 0);
        }
        return null;
    }

    @Override // i.yf2
    public View findSnapView(androidx.recyclerview.widget.r rVar) {
        ws1 m8250;
        if (rVar.canScrollVertically()) {
            m8250 = m8249(rVar);
        } else {
            if (!rVar.canScrollHorizontally()) {
                return null;
            }
            m8250 = m8250(rVar);
        }
        return m8247(rVar, m8250);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.yf2
    public final int findTargetSnapPosition(androidx.recyclerview.widget.r rVar, int i2, int i3) {
        PointF computeScrollVectorForPosition;
        int itemCount = rVar.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        View view = null;
        ws1 m8249 = rVar.canScrollVertically() ? m8249(rVar) : rVar.canScrollHorizontally() ? m8250(rVar) : null;
        if (m8249 == null) {
            return -1;
        }
        int childCount = rVar.getChildCount();
        boolean z = false;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = rVar.getChildAt(i6);
            if (childAt != null) {
                int m8248 = m8248(childAt, m8249);
                if (m8248 <= 0 && m8248 > i5) {
                    view = childAt;
                    i5 = m8248;
                }
                if (m8248 >= 0 && m8248 < i4) {
                    view2 = childAt;
                    i4 = m8248;
                }
            }
        }
        boolean z2 = !rVar.canScrollHorizontally() ? i3 <= 0 : i2 <= 0;
        if (!z2) {
            if (view != null) {
                return rVar.getPosition(view);
            }
            view = view2;
        } else if (view2 != null) {
            return rVar.getPosition(view2);
        }
        if (view == null) {
            return -1;
        }
        int position = rVar.getPosition(view);
        int itemCount2 = rVar.getItemCount();
        if ((rVar instanceof q32) && (computeScrollVectorForPosition = ((q32) rVar).computeScrollVectorForPosition(itemCount2 - 1)) != null && (computeScrollVectorForPosition.x < 0.0f || computeScrollVectorForPosition.y < 0.0f)) {
            z = true;
        }
        int i7 = position + (z == z2 ? -1 : 1);
        if (i7 < 0 || i7 >= itemCount) {
            return -1;
        }
        return i7;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.j, i.ws1] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ws1 m8249(androidx.recyclerview.widget.r rVar) {
        androidx.recyclerview.widget.j jVar = this.f11821;
        if (jVar != null && jVar.f15897 == rVar) {
            return jVar;
        }
        ?? ws1Var = new ws1(rVar);
        this.f11821 = ws1Var;
        return ws1Var;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.i, i.ws1] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ws1 m8250(androidx.recyclerview.widget.r rVar) {
        androidx.recyclerview.widget.i iVar = this.f11820;
        if (iVar != null && iVar.f15897 == rVar) {
            return iVar;
        }
        ?? ws1Var = new ws1(rVar);
        this.f11820 = ws1Var;
        return ws1Var;
    }
}
