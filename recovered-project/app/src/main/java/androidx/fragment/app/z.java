package androidx.fragment.app;

import android.view.View;
import i.le1;
import i.lr;
import i.sn;
import i.vs1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final LinkedHashSet f1197;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f1198;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList f1199;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f1200;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final v f1201;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f1202;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f1203;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Fragment f1204;

    public z(int i2, int i3, v vVar, sn snVar) {
        if (i2 == 0) {
            throw null;
        }
        if (i3 == 0) {
            throw null;
        }
        Fragment fragment = vVar.f1186;
        fragment.getClass();
        if (i2 == 0) {
            throw null;
        }
        if (i3 == 0) {
            throw null;
        }
        this.f1203 = i2;
        this.f1202 = i3;
        this.f1204 = fragment;
        this.f1199 = new ArrayList();
        this.f1197 = new LinkedHashSet();
        snVar.m9180(new le1(this, 14));
        this.f1201 = vVar;
    }

    public final String toString() {
        StringBuilder m9758 = vs1.m9758("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        int i2 = this.f1203;
        String str = "null";
        m9758.append(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "null" : "INVISIBLE" : "GONE" : "VISIBLE" : "REMOVED");
        m9758.append(" lifecycleImpact = ");
        int i3 = this.f1202;
        if (i3 == 1) {
            str = "NONE";
        } else if (i3 == 2) {
            str = "ADDING";
        } else if (i3 == 3) {
            str = "REMOVING";
        }
        m9758.append(str);
        m9758.append(" fragment = ");
        m9758.append(this.f1204);
        m9758.append('}');
        return m9758.toString();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2345() {
        int i2 = this.f1202;
        v vVar = this.f1201;
        if (i2 != 2) {
            if (i2 == 3) {
                Fragment fragment = vVar.f1186;
                fragment.getClass();
                View requireView = fragment.requireView();
                requireView.getClass();
                if (FragmentManager.isLoggingEnabled(2)) {
                    Objects.toString(requireView.findFocus());
                    requireView.toString();
                    fragment.toString();
                }
                requireView.clearFocus();
                return;
            }
            return;
        }
        Fragment fragment2 = vVar.f1186;
        fragment2.getClass();
        View findFocus = fragment2.mView.findFocus();
        if (findFocus != null) {
            fragment2.setFocusedView(findFocus);
            if (FragmentManager.isLoggingEnabled(2)) {
                findFocus.toString();
                fragment2.toString();
            }
        }
        View requireView2 = this.f1204.requireView();
        requireView2.getClass();
        if (requireView2.getParent() == null) {
            vVar.m2332();
            requireView2.setAlpha(0.0f);
        }
        if (requireView2.getAlpha() == 0.0f && requireView2.getVisibility() == 0) {
            requireView2.setVisibility(4);
        }
        requireView2.setAlpha(fragment2.getPostOnViewCreatedAlpha());
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2346() {
        if (!this.f1200) {
            if (FragmentManager.isLoggingEnabled(2)) {
                toString();
            }
            this.f1200 = true;
            Iterator it = this.f1199.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f1201.m2327();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2347() {
        if (this.f1198) {
            return;
        }
        this.f1198 = true;
        LinkedHashSet linkedHashSet = this.f1197;
        if (linkedHashSet.isEmpty()) {
            m2346();
            return;
        }
        Iterator it = lr.m6852(linkedHashSet).iterator();
        while (it.hasNext()) {
            ((sn) it.next()).m9181();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2348(int i2, int i3) {
        if (i2 == 0) {
            throw null;
        }
        if (i3 == 0) {
            throw null;
        }
        int m9748 = vs1.m9748(i3);
        Fragment fragment = this.f1204;
        if (m9748 == 0) {
            if (this.f1203 != 1) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    Objects.toString(fragment);
                    if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4) {
                        throw null;
                    }
                }
                this.f1203 = i2;
                return;
            }
            return;
        }
        if (m9748 != 1) {
            if (m9748 == 2) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    Objects.toString(fragment);
                }
                this.f1203 = 1;
                this.f1202 = 3;
                return;
            }
            return;
        }
        if (this.f1203 == 1) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(fragment);
            }
            this.f1203 = 2;
            this.f1202 = 2;
        }
    }
}
