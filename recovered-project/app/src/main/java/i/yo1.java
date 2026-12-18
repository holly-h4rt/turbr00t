package i;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yo1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int[] f16911;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f16912;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ViewParent f16913;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ViewParent f16914;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ViewGroup f16915;

    public yo1(ViewGroup viewGroup) {
        this.f16915 = viewGroup;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ViewParent m10164(int i2) {
        if (i2 == 0) {
            return this.f16914;
        }
        if (i2 != 1) {
            return null;
        }
        return this.f16913;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean m10165(int i2) {
        return m10164(i2) != null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m10166(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        ViewParent m10164;
        int i7;
        int i8;
        int[] iArr3;
        if (!this.f16912 || (m10164 = m10164(i6)) == null) {
            return false;
        }
        if (i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) {
            if (iArr == null) {
                return false;
            }
            iArr[0] = 0;
            iArr[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f16915;
        if (iArr != null) {
            viewGroup.getLocationInWindow(iArr);
            i7 = iArr[0];
            i8 = iArr[1];
        } else {
            i7 = 0;
            i8 = 0;
        }
        if (iArr2 == null) {
            int[] iArr4 = this.f16911;
            if (iArr4 == null) {
                iArr4 = new int[2];
                this.f16911 = iArr4;
            }
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        if (m10164 instanceof ap1) {
            ((ap1) m10164).onNestedScroll(viewGroup, i2, i3, i4, i5, i6, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i4;
            iArr3[1] = iArr3[1] + i5;
            if (m10164 instanceof zo1) {
                ((zo1) m10164).onNestedScroll(viewGroup, i2, i3, i4, i5, i6);
            } else if (i6 == 0) {
                try {
                    m10164.onNestedScroll(viewGroup, i2, i3, i4, i5);
                } catch (AbstractMethodError unused) {
                    m10164.toString();
                }
            }
        }
        if (iArr != null) {
            viewGroup.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i7;
            iArr[1] = iArr[1] - i8;
        }
        return true;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean m10167(int i2, int i3) {
        boolean onStartNestedScroll;
        if (m10165(i3)) {
            return true;
        }
        if (this.f16912) {
            View view = this.f16915;
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                boolean z = parent instanceof zo1;
                if (z) {
                    onStartNestedScroll = ((zo1) parent).onStartNestedScroll(view2, view, i2, i3);
                } else {
                    if (i3 == 0) {
                        try {
                            onStartNestedScroll = parent.onStartNestedScroll(view2, view, i2);
                        } catch (AbstractMethodError unused) {
                            parent.toString();
                        }
                    }
                    onStartNestedScroll = false;
                }
                if (onStartNestedScroll) {
                    if (i3 == 0) {
                        this.f16914 = parent;
                    } else if (i3 == 1) {
                        this.f16913 = parent;
                    }
                    if (z) {
                        ((zo1) parent).onNestedScrollAccepted(view2, view, i2, i3);
                        return true;
                    }
                    if (i3 != 0) {
                        return true;
                    }
                    try {
                        parent.onNestedScrollAccepted(view2, view, i2);
                        return true;
                    } catch (AbstractMethodError unused2) {
                        parent.toString();
                        return true;
                    }
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m10168(int i2) {
        ViewParent m10164 = m10164(i2);
        if (m10164 != null) {
            boolean z = m10164 instanceof zo1;
            ViewGroup viewGroup = this.f16915;
            if (z) {
                ((zo1) m10164).onStopNestedScroll(viewGroup, i2);
            } else if (i2 == 0) {
                try {
                    m10164.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError unused) {
                    m10164.toString();
                }
            }
            if (i2 == 0) {
                this.f16914 = null;
            } else if (i2 == 1) {
                this.f16913 = null;
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m10169(float f, float f2) {
        ViewParent m10164;
        if (!this.f16912 || (m10164 = m10164(0)) == null) {
            return false;
        }
        try {
            return m10164.onNestedPreFling(this.f16915, f, f2);
        } catch (AbstractMethodError unused) {
            m10164.toString();
            return false;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m10170(float f, float f2, boolean z) {
        ViewParent m10164;
        if (!this.f16912 || (m10164 = m10164(0)) == null) {
            return false;
        }
        try {
            return m10164.onNestedFling(this.f16915, f, f2, z);
        } catch (AbstractMethodError unused) {
            m10164.toString();
            return false;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m10171(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        ViewParent m10164;
        int i5;
        int i6;
        int[] iArr3;
        ViewGroup viewGroup;
        if (!this.f16912 || (m10164 = m10164(i4)) == null) {
            return false;
        }
        if (i2 == 0 && i3 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup2 = this.f16915;
        if (iArr2 != null) {
            viewGroup2.getLocationInWindow(iArr2);
            i5 = iArr2[0];
            i6 = iArr2[1];
        } else {
            i5 = 0;
            i6 = 0;
        }
        if (iArr == null) {
            int[] iArr4 = this.f16911;
            if (iArr4 == null) {
                iArr4 = new int[2];
                this.f16911 = iArr4;
            }
            iArr3 = iArr4;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (m10164 instanceof zo1) {
            ((zo1) m10164).onNestedPreScroll(viewGroup2, i2, i3, iArr3, i4);
            viewGroup = viewGroup2;
        } else {
            viewGroup = viewGroup2;
            if (i4 == 0) {
                try {
                    m10164.onNestedPreScroll(viewGroup, i2, i3, iArr3);
                } catch (AbstractMethodError unused) {
                    m10164.toString();
                }
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i5;
            iArr2[1] = iArr2[1] - i6;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }
}
