package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import i.dw;
import i.kt0;
import i.kv;
import i.m02;
import i.xz1;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f868;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public String f869;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public String f870;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int[] f871;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f872;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public kt0 f873;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Context f874;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public View[] f875;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public HashMap f876;

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f871 = new int[32];
        this.f868 = false;
        this.f875 = null;
        this.f876 = new HashMap();
        this.f874 = context;
        mo2130(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f871 = new int[32];
        this.f868 = false;
        this.f875 = null;
        this.f876 = new HashMap();
        this.f874 = context;
        mo2130(attributeSet);
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f871, this.f872);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f869;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f870;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        if (this.f868) {
            super.onMeasure(i2, i3);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setIds(String str) {
        this.f869 = str;
        if (str == null) {
            return;
        }
        int i2 = 0;
        this.f872 = 0;
        while (true) {
            int indexOf = str.indexOf(44, i2);
            if (indexOf == -1) {
                m2198(str.substring(i2));
                return;
            } else {
                m2198(str.substring(i2, indexOf));
                i2 = indexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f870 = str;
        if (str == null) {
            return;
        }
        int i2 = 0;
        this.f872 = 0;
        while (true) {
            int indexOf = str.indexOf(44, i2);
            if (indexOf == -1) {
                m2194(str.substring(i2));
                return;
            } else {
                m2194(str.substring(i2, indexOf));
                i2 = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f869 = null;
        this.f872 = 0;
        for (int i2 : iArr) {
            m2199(i2);
        }
    }

    @Override // android.view.View
    public final void setTag(int i2, Object obj) {
        super.setTag(i2, obj);
        if (obj == null && this.f869 == null) {
            m2199(i2);
        }
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m2191() {
        if (this.f873 != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).f935 = this.f873;
            }
        }
    }

    /* renamed from: ۦۖۘ */
    public void mo2133(dw dwVar, boolean z) {
    }

    /* renamed from: ۦۖۙ */
    public void mo2148() {
    }

    /* renamed from: ۦۖۚ */
    public void mo2130(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m02.f9301);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 35) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f869 = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f870 = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: ۦۖۛ */
    public void mo2134(d dVar, kt0 kt0Var, Constraints.LayoutParams layoutParams, SparseArray sparseArray) {
        kv kvVar = dVar.f978;
        int[] iArr = kvVar.f8681;
        int i2 = 0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = kvVar.f8682;
            if (str != null) {
                if (str.length() > 0) {
                    String[] split = kvVar.f8682.split(",");
                    int length = split.length;
                    int[] iArr2 = new int[length];
                    int i3 = 0;
                    for (String str2 : split) {
                        int m2195 = m2195(str2.trim());
                        if (m2195 != 0) {
                            iArr2[i3] = m2195;
                            i3++;
                        }
                    }
                    if (i3 != length) {
                        iArr2 = Arrays.copyOf(iArr2, i3);
                    }
                    kvVar.f8681 = iArr2;
                } else {
                    kvVar.f8681 = null;
                }
            }
        }
        kt0Var.f8571 = 0;
        Arrays.fill(kt0Var.f8570, (Object) null);
        if (kvVar.f8681 == null) {
            return;
        }
        while (true) {
            int[] iArr3 = kvVar.f8681;
            if (i2 >= iArr3.length) {
                return;
            }
            dw dwVar = (dw) sparseArray.get(iArr3[i2]);
            if (dwVar != null) {
                kt0Var.m6627(dwVar);
            }
            i2++;
        }
    }

    /* renamed from: ۦۖۜ */
    public void mo2154(kt0 kt0Var, SparseArray sparseArray) {
        kt0Var.f8571 = 0;
        Arrays.fill(kt0Var.f8570, (Object) null);
        for (int i2 = 0; i2 < this.f872; i2++) {
            kt0Var.m6627((dw) sparseArray.get(this.f871[i2]));
        }
    }

    /* renamed from: ۦۖ۟ */
    public void mo2149(ConstraintLayout constraintLayout) {
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2192() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m2193((ConstraintLayout) parent);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m2193(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i2 = 0; i2 < this.f872; i2++) {
            View viewById = constraintLayout.getViewById(this.f871[i2]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2194(String str) {
        if (str.length() == 0 || this.f874 == null) {
            return;
        }
        String trim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout != null) {
            int childCount = constraintLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = constraintLayout.getChildAt(i2);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && trim.equals(((ConstraintLayout.LayoutParams) layoutParams).f923) && childAt.getId() != -1) {
                    m2199(childAt.getId());
                }
            }
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int m2195(String str) {
        Context context = this.f874;
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i2 = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                i2 = ((Integer) designInformation).intValue();
            }
        }
        if (i2 == 0 && constraintLayout != null) {
            i2 = m2197(constraintLayout, str);
        }
        if (i2 == 0) {
            try {
                i2 = xz1.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i2 == 0 ? context.getResources().getIdentifier(str, "id", context.getPackageName()) : i2;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final View[] m2196(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f875;
        if (viewArr == null || viewArr.length != this.f872) {
            this.f875 = new View[this.f872];
        }
        for (int i2 = 0; i2 < this.f872; i2++) {
            this.f875[i2] = constraintLayout.getViewById(this.f871[i2]);
        }
        return this.f875;
    }

    /* renamed from: ۦۖۦ */
    public void mo2150(ConstraintLayout constraintLayout) {
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int m2197(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str == null || (resources = this.f874.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            if (childAt.getId() != -1) {
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    str2 = null;
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2198(String str) {
        String trim;
        int m2195;
        if (str.length() == 0 || this.f874 == null || (m2195 = m2195((trim = str.trim()))) == 0) {
            return;
        }
        this.f876.put(Integer.valueOf(m2195), trim);
        m2199(m2195);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2199(int i2) {
        if (i2 != getId()) {
            int i3 = this.f872 + 1;
            int[] iArr = this.f871;
            int length = iArr.length;
            if (i3 > length) {
                iArr = Arrays.copyOf(iArr, length << 1);
                this.f871 = iArr;
            }
            int i4 = this.f872;
            iArr[i4] = i2;
            this.f872 = i4 + 1;
        }
    }
}
