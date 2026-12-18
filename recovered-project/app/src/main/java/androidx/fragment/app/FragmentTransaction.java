package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import i.ab2;
import i.d81;
import i.f30;
import i.i63;
import i.jk;
import i.kp0;
import i.lp0;
import i.mp0;
import i.oo0;
import i.tp0;
import i.u53;
import i.vk0;
import i.z53;
import i.zw1;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class FragmentTransaction {
    static final int OP_ADD = 1;
    static final int OP_ATTACH = 7;
    static final int OP_DETACH = 6;
    static final int OP_HIDE = 4;
    static final int OP_NULL = 0;
    static final int OP_REMOVE = 3;
    static final int OP_REPLACE = 2;
    static final int OP_SET_MAX_LIFECYCLE = 10;
    static final int OP_SET_PRIMARY_NAV = 8;
    static final int OP_SHOW = 5;
    static final int OP_UNSET_PRIMARY_NAV = 9;
    public static final int TRANSIT_ENTER_MASK = 4096;
    public static final int TRANSIT_EXIT_MASK = 8192;
    public static final int TRANSIT_FRAGMENT_CLOSE = 8194;
    public static final int TRANSIT_FRAGMENT_FADE = 4099;
    public static final int TRANSIT_FRAGMENT_MATCH_ACTIVITY_CLOSE = 8197;
    public static final int TRANSIT_FRAGMENT_MATCH_ACTIVITY_OPEN = 4100;
    public static final int TRANSIT_FRAGMENT_OPEN = 4097;
    public static final int TRANSIT_NONE = 0;
    public static final int TRANSIT_UNSET = -1;
    boolean mAddToBackStack;
    boolean mAllowAddToBackStack;
    int mBreadCrumbShortTitleRes;
    CharSequence mBreadCrumbShortTitleText;
    int mBreadCrumbTitleRes;
    CharSequence mBreadCrumbTitleText;
    private final ClassLoader mClassLoader;
    ArrayList<Runnable> mCommitRunnables;
    int mEnterAnim;
    int mExitAnim;
    private final oo0 mFragmentFactory;
    String mName;
    ArrayList<lp0> mOps;
    int mPopEnterAnim;
    int mPopExitAnim;
    boolean mReorderingAllowed;
    ArrayList<String> mSharedElementSourceNames;
    ArrayList<String> mSharedElementTargetNames;
    int mTransition;

    public FragmentTransaction() {
        this.mOps = new ArrayList<>();
        this.mAllowAddToBackStack = true;
        this.mReorderingAllowed = false;
        this.mFragmentFactory = null;
        this.mClassLoader = null;
    }

    public FragmentTransaction(oo0 oo0Var, ClassLoader classLoader) {
        this.mOps = new ArrayList<>();
        this.mAllowAddToBackStack = true;
        this.mReorderingAllowed = false;
        this.mFragmentFactory = oo0Var;
        this.mClassLoader = classLoader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [i.lp0, java.lang.Object] */
    public FragmentTransaction(oo0 oo0Var, ClassLoader classLoader, FragmentTransaction fragmentTransaction) {
        this(oo0Var, classLoader);
        Iterator<lp0> it = fragmentTransaction.mOps.iterator();
        while (it.hasNext()) {
            lp0 next = it.next();
            ArrayList<lp0> arrayList = this.mOps;
            ?? obj = new Object();
            obj.f9082 = next.f9082;
            obj.f9081 = next.f9081;
            obj.f9083 = next.f9083;
            obj.f9077 = next.f9077;
            obj.f9075 = next.f9075;
            obj.f9076 = next.f9076;
            obj.f9079 = next.f9079;
            obj.f9080 = next.f9080;
            obj.f9078 = next.f9078;
            arrayList.add(obj);
        }
        this.mEnterAnim = fragmentTransaction.mEnterAnim;
        this.mExitAnim = fragmentTransaction.mExitAnim;
        this.mPopEnterAnim = fragmentTransaction.mPopEnterAnim;
        this.mPopExitAnim = fragmentTransaction.mPopExitAnim;
        this.mTransition = fragmentTransaction.mTransition;
        this.mAddToBackStack = fragmentTransaction.mAddToBackStack;
        this.mAllowAddToBackStack = fragmentTransaction.mAllowAddToBackStack;
        this.mName = fragmentTransaction.mName;
        this.mBreadCrumbShortTitleRes = fragmentTransaction.mBreadCrumbShortTitleRes;
        this.mBreadCrumbShortTitleText = fragmentTransaction.mBreadCrumbShortTitleText;
        this.mBreadCrumbTitleRes = fragmentTransaction.mBreadCrumbTitleRes;
        this.mBreadCrumbTitleText = fragmentTransaction.mBreadCrumbTitleText;
        if (fragmentTransaction.mSharedElementSourceNames != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.mSharedElementSourceNames = arrayList2;
            arrayList2.addAll(fragmentTransaction.mSharedElementSourceNames);
        }
        if (fragmentTransaction.mSharedElementTargetNames != null) {
            ArrayList<String> arrayList3 = new ArrayList<>();
            this.mSharedElementTargetNames = arrayList3;
            arrayList3.addAll(fragmentTransaction.mSharedElementTargetNames);
        }
        this.mReorderingAllowed = fragmentTransaction.mReorderingAllowed;
    }

    private Fragment createFragment(Class<? extends Fragment> cls, Bundle bundle) {
        String str;
        oo0 oo0Var = this.mFragmentFactory;
        if (oo0Var == null) {
            str = "Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()";
        } else {
            if (this.mClassLoader != null) {
                Fragment mo7743 = oo0Var.mo7743(cls.getName());
                if (bundle == null) {
                    return mo7743;
                }
                mo7743.setArguments(bundle);
                return mo7743;
            }
            str = "The FragmentManager must be attached to itshost to create a Fragment";
        }
        jk.m6318(str);
        return null;
    }

    public FragmentTransaction add(int i2, Fragment fragment) {
        doAddOp(i2, fragment, null, 1);
        return this;
    }

    public FragmentTransaction add(int i2, Fragment fragment, String str) {
        doAddOp(i2, fragment, str, 1);
        return this;
    }

    public final FragmentTransaction add(int i2, Class<? extends Fragment> cls, Bundle bundle) {
        return add(i2, createFragment(cls, bundle));
    }

    public final FragmentTransaction add(int i2, Class<? extends Fragment> cls, Bundle bundle, String str) {
        return add(i2, createFragment(cls, bundle), str);
    }

    public FragmentTransaction add(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        return add(viewGroup.getId(), fragment, str);
    }

    public FragmentTransaction add(Fragment fragment, String str) {
        doAddOp(0, fragment, str, 1);
        return this;
    }

    public final FragmentTransaction add(Class<? extends Fragment> cls, Bundle bundle, String str) {
        return add(createFragment(cls, bundle), str);
    }

    public void addOp(lp0 lp0Var) {
        this.mOps.add(lp0Var);
        lp0Var.f9077 = this.mEnterAnim;
        lp0Var.f9075 = this.mExitAnim;
        lp0Var.f9076 = this.mPopEnterAnim;
        lp0Var.f9079 = this.mPopExitAnim;
    }

    public FragmentTransaction addSharedElement(View view, String str) {
        String str2;
        tp0 tp0Var = mp0.f9741;
        u53 u53Var = i63.f7043;
        String m10322 = z53.m10322(view);
        if (m10322 != null) {
            if (this.mSharedElementSourceNames == null) {
                this.mSharedElementSourceNames = new ArrayList<>();
                this.mSharedElementTargetNames = new ArrayList<>();
            } else if (this.mSharedElementTargetNames.contains(str)) {
                str2 = f30.m5288("A shared element with the target name '", str, "' has already been added to the transaction.");
            } else if (this.mSharedElementSourceNames.contains(m10322)) {
                str2 = f30.m5288("A shared element with the source name '", m10322, "' has already been added to the transaction.");
            }
            this.mSharedElementSourceNames.add(m10322);
            this.mSharedElementTargetNames.add(str);
            return this;
        }
        str2 = "Unique transitionNames are required for all sharedElements";
        jk.m6316(str2);
        return null;
    }

    public FragmentTransaction addToBackStack(String str) {
        if (!this.mAllowAddToBackStack) {
            jk.m6318("This FragmentTransaction is not allowed to be added to the back stack.");
            return null;
        }
        this.mAddToBackStack = true;
        this.mName = str;
        return this;
    }

    public FragmentTransaction attach(Fragment fragment) {
        addOp(new lp0(7, fragment));
        return this;
    }

    public abstract int commit();

    public abstract int commitAllowingStateLoss();

    public abstract void commitNow();

    public abstract void commitNowAllowingStateLoss();

    public FragmentTransaction detach(Fragment fragment) {
        addOp(new lp0(6, fragment));
        return this;
    }

    public FragmentTransaction disallowAddToBackStack() {
        if (this.mAddToBackStack) {
            jk.m6318("This transaction is already being added to the back stack");
            return null;
        }
        this.mAllowAddToBackStack = false;
        return this;
    }

    public void doAddOp(int i2, Fragment fragment, String str, int i3) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            kp0.m6568(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException(ab2.AnonymousClass0.m("Fragment ", cls.getCanonicalName(), " must be a public static class to be  properly recreated from instance state."));
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(fragment);
                sb.append(": was ");
                jk.m6318(zw1.m10438(sb, fragment.mTag, " now ", str));
                return;
            }
            fragment.mTag = str;
        }
        if (i2 != 0) {
            if (i2 == -1) {
                vk0.m9706(fragment, " with tag ", str, " to container view with no id", "Can't add fragment ");
                return;
            }
            int i4 = fragment.mFragmentId;
            if (i4 != 0 && i4 != i2) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(fragment);
                int i5 = fragment.mFragmentId;
                sb2.append(": was ");
                sb2.append(i5);
                sb2.append(" now ");
                sb2.append(i2);
                throw new IllegalStateException(sb2.toString());
            }
            fragment.mFragmentId = i2;
            fragment.mContainerId = i2;
        }
        addOp(new lp0(i3, fragment));
    }

    public FragmentTransaction hide(Fragment fragment) {
        addOp(new lp0(4, fragment));
        return this;
    }

    public boolean isAddToBackStackAllowed() {
        return this.mAllowAddToBackStack;
    }

    public boolean isEmpty() {
        return this.mOps.isEmpty();
    }

    public FragmentTransaction remove(Fragment fragment) {
        addOp(new lp0(3, fragment));
        return this;
    }

    public FragmentTransaction replace(int i2, Fragment fragment) {
        return replace(i2, fragment, (String) null);
    }

    public FragmentTransaction replace(int i2, Fragment fragment, String str) {
        if (i2 != 0) {
            doAddOp(i2, fragment, str, 2);
            return this;
        }
        jk.m6316("Must use non-zero containerViewId");
        return null;
    }

    public final FragmentTransaction replace(int i2, Class<? extends Fragment> cls, Bundle bundle) {
        return replace(i2, cls, bundle, null);
    }

    public final FragmentTransaction replace(int i2, Class<? extends Fragment> cls, Bundle bundle, String str) {
        return replace(i2, createFragment(cls, bundle), str);
    }

    public FragmentTransaction runOnCommit(Runnable runnable) {
        disallowAddToBackStack();
        ArrayList<Runnable> arrayList = this.mCommitRunnables;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.mCommitRunnables = arrayList;
        }
        arrayList.add(runnable);
        return this;
    }

    public FragmentTransaction setAllowOptimization(boolean z) {
        return setReorderingAllowed(z);
    }

    public FragmentTransaction setBreadCrumbShortTitle(int i2) {
        this.mBreadCrumbShortTitleRes = i2;
        this.mBreadCrumbShortTitleText = null;
        return this;
    }

    public FragmentTransaction setBreadCrumbShortTitle(CharSequence charSequence) {
        this.mBreadCrumbShortTitleRes = 0;
        this.mBreadCrumbShortTitleText = charSequence;
        return this;
    }

    public FragmentTransaction setBreadCrumbTitle(int i2) {
        this.mBreadCrumbTitleRes = i2;
        this.mBreadCrumbTitleText = null;
        return this;
    }

    public FragmentTransaction setBreadCrumbTitle(CharSequence charSequence) {
        this.mBreadCrumbTitleRes = 0;
        this.mBreadCrumbTitleText = charSequence;
        return this;
    }

    public FragmentTransaction setCustomAnimations(int i2, int i3) {
        return setCustomAnimations(i2, i3, 0, 0);
    }

    public FragmentTransaction setCustomAnimations(int i2, int i3, int i4, int i5) {
        this.mEnterAnim = i2;
        this.mExitAnim = i3;
        this.mPopEnterAnim = i4;
        this.mPopExitAnim = i5;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [i.lp0, java.lang.Object] */
    public FragmentTransaction setMaxLifecycle(Fragment fragment, d81 d81Var) {
        ?? obj = new Object();
        obj.f9082 = 10;
        obj.f9081 = fragment;
        obj.f9083 = false;
        obj.f9080 = fragment.mMaxState;
        obj.f9078 = d81Var;
        addOp(obj);
        return this;
    }

    public FragmentTransaction setPrimaryNavigationFragment(Fragment fragment) {
        addOp(new lp0(8, fragment));
        return this;
    }

    public FragmentTransaction setReorderingAllowed(boolean z) {
        this.mReorderingAllowed = z;
        return this;
    }

    public FragmentTransaction setTransition(int i2) {
        this.mTransition = i2;
        return this;
    }

    public FragmentTransaction setTransitionStyle(int i2) {
        return this;
    }

    public FragmentTransaction show(Fragment fragment) {
        addOp(new lp0(5, fragment));
        return this;
    }
}
