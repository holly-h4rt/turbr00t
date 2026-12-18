package androidx.core.view.insets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.turbr00t.idm.R;
import i.dl2;
import i.fd1;
import i.j21;
import i.jk;
import i.lz1;
import i.mz1;
import i.nz1;
import i.ym0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ProtectionLayout extends FrameLayout {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final Object f1039 = new Object();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f1040;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public nz1 f1041;

    public ProtectionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2, 0);
        this.f1040 = new ArrayList();
    }

    private dl2 getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof dl2) {
            return (dl2) tag;
        }
        dl2 dl2Var = new dl2(viewGroup);
        viewGroup.setTag(R.id.tag_system_bar_state_monitor, dl2Var);
        return dl2Var;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != f1039) {
            nz1 nz1Var = this.f1041;
            int childCount = getChildCount() - (nz1Var != null ? nz1Var.f10466.size() : 0);
            if (i2 > childCount || i2 < 0) {
                i2 = childCount;
            }
        }
        super.addView(view, i2, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f1041 != null) {
            m2252();
        }
        m2253();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2252();
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof dl2) {
            dl2 dl2Var = (dl2) tag;
            if (dl2Var.f4520.isEmpty()) {
                dl2Var.f4521.post(new ym0(dl2Var, 25));
                viewGroup.setTag(R.id.tag_system_bar_state_monitor, null);
            }
        }
    }

    public void setProtections(List<mz1> list) {
        ArrayList arrayList = this.f1040;
        arrayList.clear();
        arrayList.addAll(list);
        if (isAttachedToWindow()) {
            m2252();
            m2253();
            requestApplyInsets();
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2252() {
        nz1 nz1Var;
        if (this.f1041 != null) {
            removeViews(getChildCount() - this.f1041.f10466.size(), this.f1041.f10466.size());
            int size = this.f1041.f10466.size();
            int i2 = 0;
            while (true) {
                nz1Var = this.f1041;
                if (i2 >= size) {
                    break;
                }
                ((mz1) nz1Var.f10466.get(i2)).f9942.f9206 = null;
                i2++;
            }
            ArrayList arrayList = nz1Var.f10466;
            if (!nz1Var.f10463) {
                nz1Var.f10463 = true;
                nz1Var.f10465.f4520.remove(nz1Var);
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ((mz1) arrayList.get(size2)).f9940 = null;
                }
                arrayList.clear();
            }
            this.f1041 = null;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2253() {
        ArrayList arrayList = this.f1040;
        if (arrayList.isEmpty()) {
            return;
        }
        this.f1041 = new nz1(getOrInstallSystemBarStateMonitor(), arrayList);
        int childCount = getChildCount();
        int size = this.f1041.f10466.size();
        for (int i2 = 0; i2 < size; i2++) {
            mz1 mz1Var = (mz1) this.f1041.f10466.get(i2);
            Context context = getContext();
            int i3 = i2 + childCount;
            lz1 lz1Var = mz1Var.f9942;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, lz1Var.f9208, 80);
            j21 j21Var = lz1Var.f9207;
            layoutParams.leftMargin = j21Var.f7524;
            layoutParams.topMargin = j21Var.f7523;
            layoutParams.rightMargin = j21Var.f7525;
            layoutParams.bottomMargin = j21Var.f7522;
            View view = new View(context);
            view.setTag(f1039);
            view.setTranslationX(lz1Var.f9202);
            view.setTranslationY(lz1Var.f9203);
            view.setAlpha(lz1Var.f9205);
            view.setVisibility(lz1Var.f9209 ? 0 : 4);
            view.setBackground(lz1Var.f9204);
            fd1 fd1Var = new fd1(layoutParams, view, false, 10);
            if (lz1Var.f9206 != null) {
                jk.m6318("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
                return;
            } else {
                lz1Var.f9206 = fd1Var;
                addView(view, i3, layoutParams);
            }
        }
    }
}
