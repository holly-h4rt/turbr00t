package androidx.fragment.app;

import i.c5;
import i.cp0;
import i.d81;
import i.jk;
import i.jw0;
import i.lp0;
import i.pb1;
import i.vk0;
import i.xo0;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class a extends FragmentTransaction implements xo0, cp0 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f1141;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f1142;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final FragmentManager f1143;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f1144;

    public a(FragmentManager fragmentManager) {
        super(fragmentManager.getFragmentFactory(), fragmentManager.getHost() != null ? fragmentManager.getHost().f11767.getClassLoader() : null);
        this.f1144 = -1;
        this.f1141 = false;
        this.f1143 = fragmentManager;
    }

    public a(a aVar) {
        super(aVar.f1143.getFragmentFactory(), aVar.f1143.getHost() != null ? aVar.f1143.getHost().f11767.getClassLoader() : null, aVar);
        this.f1144 = -1;
        this.f1141 = false;
        this.f1143 = aVar.f1143;
        this.f1142 = aVar.f1142;
        this.f1144 = aVar.f1144;
        this.f1141 = aVar.f1141;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final int commit() {
        return m2294(false);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final int commitAllowingStateLoss() {
        return m2294(true);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void commitNow() {
        disallowAddToBackStack();
        this.f1143.execSingleAction(this, false);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void commitNowAllowingStateLoss() {
        disallowAddToBackStack();
        this.f1143.execSingleAction(this, true);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction detach(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f1143) {
            return super.detach(fragment);
        }
        c5.m3916(fragment, "Cannot detach Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void doAddOp(int i2, Fragment fragment, String str, int i3) {
        super.doAddOp(i2, fragment, str, i3);
        fragment.mFragmentManager = this.f1143;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction hide(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f1143) {
            return super.hide(fragment);
        }
        c5.m3916(fragment, "Cannot hide Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final boolean isEmpty() {
        return this.mOps.isEmpty();
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction remove(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f1143) {
            return super.remove(fragment);
        }
        c5.m3916(fragment, "Cannot remove Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction setMaxLifecycle(Fragment fragment, d81 d81Var) {
        String str;
        FragmentManager fragmentManager = fragment.mFragmentManager;
        FragmentManager fragmentManager2 = this.f1143;
        if (fragmentManager != fragmentManager2) {
            vk0.m9707(fragmentManager2, "Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
            return null;
        }
        if (d81Var == d81.f4274 && fragment.mState > -1) {
            str = " after the Fragment has been created";
        } else {
            if (d81Var != d81.f4273) {
                return super.setMaxLifecycle(fragment, d81Var);
            }
            str = ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.";
        }
        jw0.m6366(d81Var, "Cannot set maximum Lifecycle to ", str);
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction setPrimaryNavigationFragment(Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.mFragmentManager) == null || fragmentManager == this.f1143) {
            return super.setPrimaryNavigationFragment(fragment);
        }
        c5.m3916(fragment, "Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction show(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f1143) {
            return super.show(fragment);
        }
        c5.m3916(fragment, "Cannot show Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f1144 >= 0) {
            sb.append(" #");
            sb.append(this.f1144);
        }
        if (this.mName != null) {
            sb.append(" ");
            sb.append(this.mName);
        }
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2291(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.mName);
            printWriter.print(" mIndex=");
            printWriter.print(this.f1144);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f1142);
            if (this.mTransition != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.mTransition));
            }
            if (this.mEnterAnim != 0 || this.mExitAnim != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.mEnterAnim));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.mExitAnim));
            }
            if (this.mPopEnterAnim != 0 || this.mPopExitAnim != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.mPopEnterAnim));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.mPopExitAnim));
            }
            if (this.mBreadCrumbTitleRes != 0 || this.mBreadCrumbTitleText != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.mBreadCrumbTitleRes));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.mBreadCrumbTitleText);
            }
            if (this.mBreadCrumbShortTitleRes != 0 || this.mBreadCrumbShortTitleText != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.mBreadCrumbShortTitleRes));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.mBreadCrumbShortTitleText);
            }
        }
        if (this.mOps.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.mOps.size();
        for (int i2 = 0; i2 < size; i2++) {
            lp0 lp0Var = this.mOps.get(i2);
            switch (lp0Var.f9082) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + lp0Var.f9082;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i2);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(lp0Var.f9081);
            if (z) {
                if (lp0Var.f9077 != 0 || lp0Var.f9075 != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(lp0Var.f9077));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(lp0Var.f9075));
                }
                if (lp0Var.f9076 != 0 || lp0Var.f9079 != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(lp0Var.f9076));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(lp0Var.f9079));
                }
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2292(int i2) {
        if (this.mAddToBackStack) {
            if (FragmentManager.isLoggingEnabled(2)) {
                toString();
            }
            int size = this.mOps.size();
            for (int i3 = 0; i3 < size; i3++) {
                lp0 lp0Var = this.mOps.get(i3);
                Fragment fragment = lp0Var.f9081;
                if (fragment != null) {
                    fragment.mBackStackNesting += i2;
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Objects.toString(lp0Var.f9081);
                        int i4 = lp0Var.f9081.mBackStackNesting;
                    }
                }
            }
        }
    }

    @Override // i.cp0
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean mo2293(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.isLoggingEnabled(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.mAddToBackStack) {
            return true;
        }
        this.f1143.addBackStackState(this);
        return true;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m2294(boolean z) {
        if (this.f1142) {
            jk.m6318("commit already called");
            return 0;
        }
        if (FragmentManager.isLoggingEnabled(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new pb1());
            m2291("  ", printWriter, true);
            printWriter.close();
        }
        this.f1142 = true;
        boolean z2 = this.mAddToBackStack;
        FragmentManager fragmentManager = this.f1143;
        this.f1144 = z2 ? fragmentManager.allocBackStackIndex() : -1;
        fragmentManager.enqueueAction(this, z);
        return this.f1144;
    }
}
