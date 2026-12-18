package androidx.fragment.app;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.IntentSenderRequest;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.turbr00t.idm.R;
import i.a42;
import i.ab2;
import i.ap0;
import i.bp0;
import i.cp0;
import i.d81;
import i.ds1;
import i.e3;
import i.e81;
import i.ep0;
import i.es1;
import i.f3;
import i.f30;
import i.fp0;
import i.gs1;
import i.gt;
import i.hp0;
import i.hq;
import i.il1;
import i.iv1;
import i.iy;
import i.jk;
import i.jp0;
import i.k81;
import i.kp0;
import i.ks1;
import i.lb2;
import i.lp0;
import i.lq0;
import i.ls1;
import i.mo0;
import i.mw;
import i.n81;
import i.nn;
import i.nn1;
import i.ob2;
import i.og2;
import i.oo0;
import i.os1;
import i.ow;
import i.p7;
import i.pb1;
import i.po0;
import i.qe;
import i.qo0;
import i.ro0;
import i.to0;
import i.uo0;
import i.ur1;
import i.vk0;
import i.vk1;
import i.vo0;
import i.vs1;
import i.w2;
import i.wo0;
import i.x2;
import i.xo0;
import i.y63;
import i.yo0;
import i.z63;
import i.zh1;
import i.zo0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class FragmentManager {
    private static boolean DEBUG = false;
    private static final String EXTRA_CREATED_FILLIN_INTENT = "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE";
    private static final String FRAGMENT_KEY_PREFIX = "fragment_";
    private static final String FRAGMENT_MANAGER_STATE_KEY = "state";
    public static final int POP_BACK_STACK_INCLUSIVE = 1;
    private static final String RESULT_KEY_PREFIX = "result_";
    private static final String SAVED_STATE_KEY = "android:support:fragments";
    public static final String TAG = "FragmentManager";
    ArrayList<a> mBackStack;
    private ArrayList<bp0> mBackStackChangeListeners;
    private mo0 mContainer;
    private ArrayList<Fragment> mCreatedMenus;
    private boolean mDestroyed;
    private boolean mExecutingActions;
    private boolean mHavePendingDeferredStart;
    private po0 mHost;
    private boolean mNeedMenuInvalidate;
    private u mNonConfig;
    private ds1 mOnBackPressedDispatcher;
    private final ow mOnConfigurationChangedListener;
    private final ow mOnMultiWindowModeChangedListener;
    private final ow mOnPictureInPictureModeChangedListener;
    private final ow mOnTrimMemoryListener;
    private Fragment mParent;
    Fragment mPrimaryNav;
    private x2 mRequestPermissions;
    private x2 mStartActivityForResult;
    private x2 mStartIntentSenderForResult;
    private boolean mStateSaved;
    private boolean mStopped;
    private jp0 mStrictModePolicy;
    private ArrayList<Fragment> mTmpAddedFragments;
    private ArrayList<Boolean> mTmpIsPop;
    private ArrayList<a> mTmpRecords;
    private final ArrayList<cp0> mPendingActions = new ArrayList<>();
    private final w mFragmentStore = new w();
    private final o mLayoutInflaterFactory = new o(this);
    private final ur1 mOnBackPressedCallback = new qe(this);
    private final AtomicInteger mBackStackIndex = new AtomicInteger();
    private final Map<String, BackStackState> mBackStackStates = Collections.synchronizedMap(new HashMap());
    private final Map<String, Bundle> mResults = Collections.synchronizedMap(new HashMap());
    private final Map<String, ap0> mResultListeners = Collections.synchronizedMap(new HashMap());
    private final ro0 mLifecycleCallbacksDispatcher = new ro0(this);
    private final CopyOnWriteArrayList<fp0> mOnAttachListeners = new CopyOnWriteArrayList<>();
    private final il1 mMenuProvider = new to0(this);
    int mCurState = -1;
    private oo0 mFragmentFactory = null;
    private oo0 mHostFragmentFactory = new uo0(this);
    private og2 mSpecialEffectsControllerFactory = null;
    private og2 mDefaultSpecialEffectsControllerFactory = new hq(25);
    ArrayDeque<LaunchedFragmentInfo> mLaunchedFragments = new ArrayDeque<>();
    private Runnable mExecCommit = new zh1(this, 11);

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new Object();

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public String f1113;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public int f1114;

        public LaunchedFragmentInfo(String str, int i2) {
            this.f1113 = str;
            this.f1114 = i2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.f1113);
            parcel.writeInt(this.f1114);
        }
    }

    public FragmentManager() {
        final int i2 = 0;
        this.mOnConfigurationChangedListener = new ow(this) { // from class: i.so0

            /* renamed from: ۦۖۨ, reason: contains not printable characters */
            public final /* synthetic */ FragmentManager f13568;

            {
                this.f13568 = this;
            }

            @Override // i.ow
            public final void accept(Object obj) {
                int i3 = i2;
                FragmentManager fragmentManager = this.f13568;
                if (i3 == 0) {
                    fragmentManager.lambda$new$0((Configuration) obj);
                    return;
                }
                if (i3 == 1) {
                    fragmentManager.lambda$new$1((Integer) obj);
                } else if (i3 != 2) {
                    fragmentManager.lambda$new$3((iv1) obj);
                } else {
                    fragmentManager.lambda$new$2((nn1) obj);
                }
            }
        };
        final int i3 = 1;
        this.mOnTrimMemoryListener = new ow(this) { // from class: i.so0

            /* renamed from: ۦۖۨ, reason: contains not printable characters */
            public final /* synthetic */ FragmentManager f13568;

            {
                this.f13568 = this;
            }

            @Override // i.ow
            public final void accept(Object obj) {
                int i32 = i3;
                FragmentManager fragmentManager = this.f13568;
                if (i32 == 0) {
                    fragmentManager.lambda$new$0((Configuration) obj);
                    return;
                }
                if (i32 == 1) {
                    fragmentManager.lambda$new$1((Integer) obj);
                } else if (i32 != 2) {
                    fragmentManager.lambda$new$3((iv1) obj);
                } else {
                    fragmentManager.lambda$new$2((nn1) obj);
                }
            }
        };
        final int i4 = 2;
        this.mOnMultiWindowModeChangedListener = new ow(this) { // from class: i.so0

            /* renamed from: ۦۖۨ, reason: contains not printable characters */
            public final /* synthetic */ FragmentManager f13568;

            {
                this.f13568 = this;
            }

            @Override // i.ow
            public final void accept(Object obj) {
                int i32 = i4;
                FragmentManager fragmentManager = this.f13568;
                if (i32 == 0) {
                    fragmentManager.lambda$new$0((Configuration) obj);
                    return;
                }
                if (i32 == 1) {
                    fragmentManager.lambda$new$1((Integer) obj);
                } else if (i32 != 2) {
                    fragmentManager.lambda$new$3((iv1) obj);
                } else {
                    fragmentManager.lambda$new$2((nn1) obj);
                }
            }
        };
        final int i5 = 3;
        this.mOnPictureInPictureModeChangedListener = new ow(this) { // from class: i.so0

            /* renamed from: ۦۖۨ, reason: contains not printable characters */
            public final /* synthetic */ FragmentManager f13568;

            {
                this.f13568 = this;
            }

            @Override // i.ow
            public final void accept(Object obj) {
                int i32 = i5;
                FragmentManager fragmentManager = this.f13568;
                if (i32 == 0) {
                    fragmentManager.lambda$new$0((Configuration) obj);
                    return;
                }
                if (i32 == 1) {
                    fragmentManager.lambda$new$1((Integer) obj);
                } else if (i32 != 2) {
                    fragmentManager.lambda$new$3((iv1) obj);
                } else {
                    fragmentManager.lambda$new$2((nn1) obj);
                }
            }
        };
    }

    private void checkStateLoss() {
        if (isStateSaved()) {
            jk.m6318("Can not perform this action after onSaveInstanceState");
        }
    }

    private void cleanupExec() {
        this.mExecutingActions = false;
        this.mTmpIsPop.clear();
        this.mTmpRecords.clear();
    }

    private void clearBackStackStateViewModels() {
        boolean z;
        po0 po0Var = this.mHost;
        if (po0Var instanceof z63) {
            z = this.mFragmentStore.f1187.f1176;
        } else {
            z = po0Var.f11767 != null ? !r0.isChangingConfigurations() : true;
        }
        if (z) {
            Iterator<BackStackState> it = this.mBackStackStates.values().iterator();
            while (it.hasNext()) {
                for (String str : it.next().f1106) {
                    u uVar = this.mFragmentStore.f1187;
                    uVar.getClass();
                    isLoggingEnabled(3);
                    uVar.m2316(str, false);
                }
            }
        }
    }

    private Set<f> collectAllSpecialEffectsController() {
        f fVar;
        HashSet hashSet = new HashSet();
        Iterator it = this.mFragmentStore.m2336().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((v) it.next()).f1186.mContainer;
            if (viewGroup != null) {
                getSpecialEffectsControllerFactory().getClass();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof f) {
                    fVar = (f) tag;
                } else {
                    fVar = new f(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, fVar);
                }
                hashSet.add(fVar);
            }
        }
        return hashSet;
    }

    private Set<f> collectChangedControllers(ArrayList<a> arrayList, int i2, int i3) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i2 < i3) {
            Iterator<lp0> it = arrayList.get(i2).mOps.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f9081;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(f.m2300(viewGroup, this));
                }
            }
            i2++;
        }
        return hashSet;
    }

    private void dispatchParentPrimaryNavigationFragmentChanged(Fragment fragment) {
        if (fragment == null || !fragment.equals(findActiveFragment(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    private void dispatchStateChange(int i2) {
        try {
            this.mExecutingActions = true;
            for (v vVar : this.mFragmentStore.f1188.values()) {
                if (vVar != null) {
                    vVar.f1182 = i2;
                }
            }
            moveToState(i2, false);
            Iterator<f> it = collectAllSpecialEffectsController().iterator();
            while (it.hasNext()) {
                it.next().m2306();
            }
            this.mExecutingActions = false;
            execPendingActions(true);
        } catch (Throwable th) {
            this.mExecutingActions = false;
            throw th;
        }
    }

    private void doPendingDeferredStart() {
        if (this.mHavePendingDeferredStart) {
            this.mHavePendingDeferredStart = false;
            startPendingDeferredFragments();
        }
    }

    public static void enableDebugLogging(boolean z) {
        DEBUG = z;
    }

    private void endAnimatingAwayFragments() {
        Iterator<f> it = collectAllSpecialEffectsController().iterator();
        while (it.hasNext()) {
            it.next().m2306();
        }
    }

    private void ensureExecReady(boolean z) {
        String str;
        if (this.mExecutingActions) {
            str = "FragmentManager is already executing transactions";
        } else if (this.mHost == null) {
            str = this.mDestroyed ? "FragmentManager has been destroyed" : "FragmentManager has not been attached to a host.";
        } else {
            if (Looper.myLooper() == this.mHost.f11769.getLooper()) {
                if (!z) {
                    checkStateLoss();
                }
                if (this.mTmpRecords == null) {
                    this.mTmpRecords = new ArrayList<>();
                    this.mTmpIsPop = new ArrayList<>();
                    return;
                }
                return;
            }
            str = "Must be called from main thread of fragment host";
        }
        jk.m6318(str);
    }

    private static void executeOps(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        while (i2 < i3) {
            a aVar = arrayList.get(i2);
            if (arrayList2.get(i2).booleanValue()) {
                aVar.m2292(-1);
                FragmentManager fragmentManager = aVar.f1143;
                for (int size = aVar.mOps.size() - 1; size >= 0; size--) {
                    lp0 lp0Var = aVar.mOps.get(size);
                    Fragment fragment = lp0Var.f9081;
                    if (fragment != null) {
                        fragment.mBeingSaved = aVar.f1141;
                        fragment.setPopDirection(true);
                        fragment.setNextTransition(reverseTransit(aVar.mTransition));
                        fragment.setSharedElementNames(aVar.mSharedElementTargetNames, aVar.mSharedElementSourceNames);
                    }
                    int i4 = lp0Var.f9082;
                    switch (i4) {
                        case 1:
                            fragment.setAnimations(lp0Var.f9077, lp0Var.f9075, lp0Var.f9076, lp0Var.f9079);
                            fragmentManager.setExitAnimationOrder(fragment, true);
                            fragmentManager.removeFragment(fragment);
                            break;
                        case 2:
                        default:
                            vk0.m9710(i4, "Unknown cmd: ");
                            return;
                        case 3:
                            fragment.setAnimations(lp0Var.f9077, lp0Var.f9075, lp0Var.f9076, lp0Var.f9079);
                            fragmentManager.addFragment(fragment);
                            break;
                        case 4:
                            fragment.setAnimations(lp0Var.f9077, lp0Var.f9075, lp0Var.f9076, lp0Var.f9079);
                            fragmentManager.showFragment(fragment);
                            break;
                        case 5:
                            fragment.setAnimations(lp0Var.f9077, lp0Var.f9075, lp0Var.f9076, lp0Var.f9079);
                            fragmentManager.setExitAnimationOrder(fragment, true);
                            fragmentManager.hideFragment(fragment);
                            break;
                        case 6:
                            fragment.setAnimations(lp0Var.f9077, lp0Var.f9075, lp0Var.f9076, lp0Var.f9079);
                            fragmentManager.attachFragment(fragment);
                            break;
                        case 7:
                            fragment.setAnimations(lp0Var.f9077, lp0Var.f9075, lp0Var.f9076, lp0Var.f9079);
                            fragmentManager.setExitAnimationOrder(fragment, true);
                            fragmentManager.detachFragment(fragment);
                            break;
                        case 8:
                            fragmentManager.setPrimaryNavigationFragment(null);
                            break;
                        case 9:
                            fragmentManager.setPrimaryNavigationFragment(fragment);
                            break;
                        case 10:
                            fragmentManager.setMaxLifecycle(fragment, lp0Var.f9080);
                            break;
                    }
                }
            } else {
                aVar.m2292(1);
                FragmentManager fragmentManager2 = aVar.f1143;
                int size2 = aVar.mOps.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    lp0 lp0Var2 = aVar.mOps.get(i5);
                    Fragment fragment2 = lp0Var2.f9081;
                    if (fragment2 != null) {
                        fragment2.mBeingSaved = aVar.f1141;
                        fragment2.setPopDirection(false);
                        fragment2.setNextTransition(aVar.mTransition);
                        fragment2.setSharedElementNames(aVar.mSharedElementSourceNames, aVar.mSharedElementTargetNames);
                    }
                    int i6 = lp0Var2.f9082;
                    switch (i6) {
                        case 1:
                            fragment2.setAnimations(lp0Var2.f9077, lp0Var2.f9075, lp0Var2.f9076, lp0Var2.f9079);
                            fragmentManager2.setExitAnimationOrder(fragment2, false);
                            fragmentManager2.addFragment(fragment2);
                            break;
                        case 2:
                        default:
                            vk0.m9710(i6, "Unknown cmd: ");
                            return;
                        case 3:
                            fragment2.setAnimations(lp0Var2.f9077, lp0Var2.f9075, lp0Var2.f9076, lp0Var2.f9079);
                            fragmentManager2.removeFragment(fragment2);
                            break;
                        case 4:
                            fragment2.setAnimations(lp0Var2.f9077, lp0Var2.f9075, lp0Var2.f9076, lp0Var2.f9079);
                            fragmentManager2.hideFragment(fragment2);
                            break;
                        case 5:
                            fragment2.setAnimations(lp0Var2.f9077, lp0Var2.f9075, lp0Var2.f9076, lp0Var2.f9079);
                            fragmentManager2.setExitAnimationOrder(fragment2, false);
                            fragmentManager2.showFragment(fragment2);
                            break;
                        case 6:
                            fragment2.setAnimations(lp0Var2.f9077, lp0Var2.f9075, lp0Var2.f9076, lp0Var2.f9079);
                            fragmentManager2.detachFragment(fragment2);
                            break;
                        case 7:
                            fragment2.setAnimations(lp0Var2.f9077, lp0Var2.f9075, lp0Var2.f9076, lp0Var2.f9079);
                            fragmentManager2.setExitAnimationOrder(fragment2, false);
                            fragmentManager2.attachFragment(fragment2);
                            break;
                        case 8:
                            fragmentManager2.setPrimaryNavigationFragment(fragment2);
                            break;
                        case 9:
                            fragmentManager2.setPrimaryNavigationFragment(null);
                            break;
                        case 10:
                            fragmentManager2.setMaxLifecycle(fragment2, lp0Var2.f9078);
                            break;
                    }
                }
            }
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x0257, code lost:
    
        r0 = (androidx.fragment.app.Fragment) r9.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x025d, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void executeOpsTogether(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        int i4;
        ArrayList<Runnable> arrayList3;
        ArrayList<bp0> arrayList4;
        Iterator it;
        boolean z;
        int i5;
        boolean z2;
        boolean z3;
        boolean z4;
        int i6;
        int i7;
        boolean z5;
        Fragment fragment;
        Fragment fragment2;
        boolean z6;
        int i8;
        int i9 = i2;
        boolean z7 = arrayList.get(i9).mReorderingAllowed;
        ArrayList<Fragment> arrayList5 = this.mTmpAddedFragments;
        if (arrayList5 == null) {
            this.mTmpAddedFragments = new ArrayList<>();
        } else {
            arrayList5.clear();
        }
        this.mTmpAddedFragments.addAll(this.mFragmentStore.m2335());
        Fragment primaryNavigationFragment = getPrimaryNavigationFragment();
        int i10 = i9;
        boolean z8 = false;
        while (true) {
            int i11 = 1;
            if (i10 >= i3) {
                boolean z9 = z7;
                boolean z10 = z8;
                ArrayList<Runnable> arrayList6 = null;
                int i12 = -1;
                this.mTmpAddedFragments.clear();
                if (!z9 && this.mCurState >= 1) {
                    for (int i13 = i9; i13 < i3; i13++) {
                        Iterator<lp0> it2 = arrayList.get(i13).mOps.iterator();
                        while (it2.hasNext()) {
                            Fragment fragment3 = it2.next().f9081;
                            if (fragment3 != null && fragment3.mFragmentManager != null) {
                                this.mFragmentStore.m2338(createOrGetFragmentStateManager(fragment3));
                            }
                        }
                    }
                }
                executeOps(arrayList, arrayList2, i2, i3);
                boolean booleanValue = arrayList2.get(i3 - 1).booleanValue();
                if (z10 && (arrayList4 = this.mBackStackChangeListeners) != null && !arrayList4.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator<a> it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        linkedHashSet.addAll(fragmentsFromRecord(it3.next()));
                    }
                    Iterator<bp0> it4 = this.mBackStackChangeListeners.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            Iterator<bp0> it5 = this.mBackStackChangeListeners.iterator();
                            while (it5.hasNext()) {
                                if (it5.next() == null) {
                                    it = linkedHashSet.iterator();
                                    if (!it.hasNext()) {
                                    }
                                }
                            }
                        } else if (it4.next() == null) {
                            it = linkedHashSet.iterator();
                            if (!it.hasNext()) {
                            }
                        }
                    }
                    mw.m7332();
                    return;
                }
                for (int i14 = i9; i14 < i3; i14++) {
                    a aVar = arrayList.get(i14);
                    if (booleanValue) {
                        for (int size = aVar.mOps.size() - 1; size >= 0; size--) {
                            Fragment fragment4 = aVar.mOps.get(size).f9081;
                            if (fragment4 != null) {
                                createOrGetFragmentStateManager(fragment4).m2327();
                            }
                        }
                    } else {
                        Iterator<lp0> it6 = aVar.mOps.iterator();
                        while (it6.hasNext()) {
                            Fragment fragment5 = it6.next().f9081;
                            if (fragment5 != null) {
                                createOrGetFragmentStateManager(fragment5).m2327();
                            }
                        }
                    }
                }
                moveToState(this.mCurState, true);
                for (f fVar : collectChangedControllers(arrayList, i9, i3)) {
                    fVar.f1155 = booleanValue;
                    fVar.m2305();
                    fVar.m2304();
                }
                while (i9 < i3) {
                    a aVar2 = arrayList.get(i9);
                    if (!arrayList2.get(i9).booleanValue() || aVar2.f1144 < 0) {
                        i4 = i12;
                    } else {
                        i4 = i12;
                        aVar2.f1144 = i4;
                    }
                    if (aVar2.mCommitRunnables != null) {
                        for (int i15 = 0; i15 < aVar2.mCommitRunnables.size(); i15++) {
                            aVar2.mCommitRunnables.get(i15).run();
                        }
                        arrayList3 = arrayList6;
                        aVar2.mCommitRunnables = arrayList3;
                    } else {
                        arrayList3 = arrayList6;
                    }
                    i9++;
                    i12 = i4;
                    arrayList6 = arrayList3;
                }
                if (z10) {
                    reportBackStackChanged();
                    return;
                }
                return;
            }
            a aVar3 = arrayList.get(i10);
            boolean booleanValue2 = arrayList2.get(i10).booleanValue();
            ArrayList<Fragment> arrayList7 = this.mTmpAddedFragments;
            int i16 = 3;
            if (booleanValue2) {
                z = z7;
                i5 = i10;
                z2 = z8;
                int i17 = 1;
                z3 = false;
                int size2 = aVar3.mOps.size() - 1;
                while (size2 >= 0) {
                    lp0 lp0Var = aVar3.mOps.get(size2);
                    int i18 = lp0Var.f9082;
                    if (i18 != i17) {
                        if (i18 != 3) {
                            switch (i18) {
                                case 8:
                                    primaryNavigationFragment = null;
                                    break;
                                case 9:
                                    primaryNavigationFragment = lp0Var.f9081;
                                    break;
                                case 10:
                                    lp0Var.f9078 = lp0Var.f9080;
                                    break;
                            }
                            size2--;
                            i17 = 1;
                        }
                        arrayList7.add(lp0Var.f9081);
                        size2--;
                        i17 = 1;
                    }
                    arrayList7.remove(lp0Var.f9081);
                    size2--;
                    i17 = 1;
                }
            } else {
                int i19 = 0;
                while (i19 < aVar3.mOps.size()) {
                    lp0 lp0Var2 = aVar3.mOps.get(i19);
                    int i20 = lp0Var2.f9082;
                    if (i20 != i11) {
                        z4 = z7;
                        if (i20 != 2) {
                            if (i20 == i16 || i20 == 6) {
                                arrayList7.remove(lp0Var2.f9081);
                                Fragment fragment6 = lp0Var2.f9081;
                                if (fragment6 == primaryNavigationFragment) {
                                    aVar3.mOps.add(i19, new lp0(9, fragment6));
                                    i19++;
                                    primaryNavigationFragment = null;
                                }
                            } else if (i20 == 7) {
                                i6 = 1;
                            } else if (i20 == 8) {
                                aVar3.mOps.add(i19, new lp0(primaryNavigationFragment, 9, 0));
                                lp0Var2.f9083 = true;
                                i19++;
                                primaryNavigationFragment = lp0Var2.f9081;
                            }
                            i7 = i10;
                            z5 = z8;
                        } else {
                            Fragment fragment7 = lp0Var2.f9081;
                            int i21 = fragment7.mContainerId;
                            int size3 = arrayList7.size() - 1;
                            boolean z11 = false;
                            while (size3 >= 0) {
                                Fragment fragment8 = arrayList7.get(size3);
                                int i22 = i10;
                                if (fragment8.mContainerId != i21) {
                                    fragment2 = fragment7;
                                    z6 = z8;
                                } else if (fragment8 == fragment7) {
                                    fragment2 = fragment7;
                                    z6 = z8;
                                    z11 = true;
                                } else {
                                    if (fragment8 == primaryNavigationFragment) {
                                        fragment2 = fragment7;
                                        z6 = z8;
                                        i8 = 0;
                                        aVar3.mOps.add(i19, new lp0(fragment8, 9, 0));
                                        i19++;
                                        primaryNavigationFragment = null;
                                    } else {
                                        fragment2 = fragment7;
                                        z6 = z8;
                                        i8 = 0;
                                    }
                                    lp0 lp0Var3 = new lp0(fragment8, 3, i8);
                                    lp0Var3.f9077 = lp0Var2.f9077;
                                    lp0Var3.f9076 = lp0Var2.f9076;
                                    lp0Var3.f9075 = lp0Var2.f9075;
                                    lp0Var3.f9079 = lp0Var2.f9079;
                                    aVar3.mOps.add(i19, lp0Var3);
                                    arrayList7.remove(fragment8);
                                    i19++;
                                }
                                size3--;
                                z8 = z6;
                                i10 = i22;
                                fragment7 = fragment2;
                            }
                            Fragment fragment9 = fragment7;
                            i7 = i10;
                            z5 = z8;
                            if (z11) {
                                aVar3.mOps.remove(i19);
                                i19--;
                            } else {
                                i6 = 1;
                                lp0Var2.f9082 = 1;
                                lp0Var2.f9083 = true;
                                fragment = fragment9;
                                arrayList7.add(fragment);
                                i19 += i6;
                                i11 = i6;
                                z8 = z5;
                                z7 = z4;
                                i10 = i7;
                                i16 = 3;
                            }
                        }
                        i6 = 1;
                        i19 += i6;
                        i11 = i6;
                        z8 = z5;
                        z7 = z4;
                        i10 = i7;
                        i16 = 3;
                    } else {
                        z4 = z7;
                        i6 = i11;
                    }
                    i7 = i10;
                    z5 = z8;
                    fragment = lp0Var2.f9081;
                    arrayList7.add(fragment);
                    i19 += i6;
                    i11 = i6;
                    z8 = z5;
                    z7 = z4;
                    i10 = i7;
                    i16 = 3;
                }
                z = z7;
                i5 = i10;
                z2 = z8;
                z3 = false;
            }
            z8 = (z2 || aVar3.mAddToBackStack) ? true : z3;
            i10 = i5 + 1;
            z7 = z;
        }
    }

    private int findBackStackIndex(String str, int i2, boolean z) {
        ArrayList<a> arrayList = this.mBackStack;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i2 < 0) {
            if (z) {
                return 0;
            }
            return (-1) + this.mBackStack.size();
        }
        int size = this.mBackStack.size() - 1;
        while (size >= 0) {
            a aVar = this.mBackStack.get(size);
            if ((str != null && str.equals(aVar.mName)) || (i2 >= 0 && i2 == aVar.f1144)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z) {
            if (size != this.mBackStack.size() - 1) {
                return size + 1;
            }
            return -1;
        }
        while (true) {
            int i3 = size;
            if (i3 <= 0) {
                return i3;
            }
            size = i3 - 1;
            a aVar2 = this.mBackStack.get(size);
            if (str == null || !str.equals(aVar2.mName)) {
                if (i2 < 0 || i2 != aVar2.f1144) {
                    return i3;
                }
            }
        }
    }

    public static <F extends Fragment> F findFragment(View view) {
        F f = (F) findViewFragment(view);
        if (f != null) {
            return f;
        }
        mw.m7325(view, "View ", " does not have a Fragment set");
        return null;
    }

    public static FragmentManager findFragmentManager(View view) {
        FragmentActivity fragmentActivity;
        Fragment findViewFragment = findViewFragment(view);
        if (findViewFragment != null) {
            if (findViewFragment.isAdded()) {
                return findViewFragment.getChildFragmentManager();
            }
            vk0.m9709(findViewFragment, " that owns View ", view, " has already been destroyed. Nested fragments should always use the child FragmentManager.", "The Fragment ");
            return null;
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                fragmentActivity = null;
                break;
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (fragmentActivity != null) {
            return fragmentActivity.getSupportFragmentManager();
        }
        mw.m7325(view, "View ", " is not within a subclass of FragmentActivity.");
        return null;
    }

    public static Fragment findViewFragment(View view) {
        while (view != null) {
            Fragment viewFragment = getViewFragment(view);
            if (viewFragment != null) {
                return viewFragment;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void forcePostponedTransactions() {
        for (f fVar : collectAllSpecialEffectsController()) {
            if (fVar.f1154) {
                isLoggingEnabled(2);
                fVar.f1154 = false;
                fVar.m2304();
            }
        }
    }

    private Set<Fragment> fragmentsFromRecord(a aVar) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < aVar.mOps.size(); i2++) {
            Fragment fragment = aVar.mOps.get(i2).f9081;
            if (fragment != null && aVar.mAddToBackStack) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    private boolean generateOpsForPendingActions(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.mPendingActions) {
            int i2 = 0;
            if (this.mPendingActions.isEmpty()) {
                return false;
            }
            try {
                int size = this.mPendingActions.size();
                boolean z = false;
                while (true) {
                    ArrayList<cp0> arrayList3 = this.mPendingActions;
                    if (i2 >= size) {
                        arrayList3.clear();
                        this.mHost.f11769.removeCallbacks(this.mExecCommit);
                        return z;
                    }
                    z |= arrayList3.get(i2).mo2293(arrayList, arrayList2);
                    i2++;
                }
            } catch (Throwable th) {
                this.mPendingActions.clear();
                this.mHost.f11769.removeCallbacks(this.mExecCommit);
                throw th;
            }
        }
    }

    private u getChildNonConfig(Fragment fragment) {
        u uVar = this.mNonConfig;
        HashMap hashMap = uVar.f1181;
        u uVar2 = (u) hashMap.get(fragment.mWho);
        if (uVar2 != null) {
            return uVar2;
        }
        u uVar3 = new u(uVar.f1175);
        hashMap.put(fragment.mWho, uVar3);
        return uVar3;
    }

    private ViewGroup getFragmentContainer(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.mContainer.mo2312()) {
            View mo2311 = this.mContainer.mo2311(fragment.mContainerId);
            if (mo2311 instanceof ViewGroup) {
                return (ViewGroup) mo2311;
            }
        }
        return null;
    }

    public static Fragment getViewFragment(View view) {
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean isLoggingEnabled(int i2) {
        return DEBUG || Log.isLoggable(TAG, i2);
    }

    private boolean isMenuAvailable(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.checkForMenus();
    }

    private boolean isParentAdded() {
        Fragment fragment = this.mParent;
        if (fragment != null) {
            return fragment.isAdded() && this.mParent.getParentFragmentManager().isParentAdded();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Configuration configuration) {
        if (isParentAdded()) {
            dispatchConfigurationChanged(configuration, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(Integer num) {
        if (isParentAdded() && num.intValue() == 80) {
            dispatchLowMemory(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$2(nn1 nn1Var) {
        if (isParentAdded()) {
            dispatchMultiWindowModeChanged(nn1Var.f10318, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$3(iv1 iv1Var) {
        if (isParentAdded()) {
            dispatchPictureInPictureModeChanged(iv1Var.f7442, false);
        }
    }

    private boolean popBackStackImmediate(String str, int i2, int i3) {
        execPendingActions(false);
        ensureExecReady(true);
        Fragment fragment = this.mPrimaryNav;
        if (fragment != null && i2 < 0 && str == null && fragment.getChildFragmentManager().popBackStackImmediate()) {
            return true;
        }
        boolean popBackStackState = popBackStackState(this.mTmpRecords, this.mTmpIsPop, str, i2, i3);
        if (popBackStackState) {
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                cleanupExec();
            }
        }
        updateOnBackPressedCallbackEnabled();
        doPendingDeferredStart();
        this.mFragmentStore.f1188.values().removeAll(Collections.singleton(null));
        return popBackStackState;
    }

    private void removeRedundantOperationsAndExecute(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            jk.m6318("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            if (!arrayList.get(i2).mReorderingAllowed) {
                if (i3 != i2) {
                    executeOpsTogether(arrayList, arrayList2, i3, i2);
                }
                i3 = i2 + 1;
                if (arrayList2.get(i2).booleanValue()) {
                    while (i3 < size && arrayList2.get(i3).booleanValue() && !arrayList.get(i3).mReorderingAllowed) {
                        i3++;
                    }
                }
                executeOpsTogether(arrayList, arrayList2, i2, i3);
                i2 = i3 - 1;
            }
            i2++;
        }
        if (i3 != size) {
            executeOpsTogether(arrayList, arrayList2, i3, size);
        }
    }

    private void reportBackStackChanged() {
        ArrayList<bp0> arrayList = this.mBackStackChangeListeners;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        this.mBackStackChangeListeners.get(0).getClass();
        mw.m7332();
    }

    public static int reverseTransit(int i2) {
        int i3 = FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
        if (i2 == 4097) {
            return FragmentTransaction.TRANSIT_FRAGMENT_CLOSE;
        }
        if (i2 != 8194) {
            i3 = FragmentTransaction.TRANSIT_FRAGMENT_MATCH_ACTIVITY_CLOSE;
            if (i2 == 8197) {
                return FragmentTransaction.TRANSIT_FRAGMENT_MATCH_ACTIVITY_OPEN;
            }
            if (i2 == 4099) {
                return FragmentTransaction.TRANSIT_FRAGMENT_FADE;
            }
            if (i2 != 4100) {
                return 0;
            }
        }
        return i3;
    }

    private void setVisibleRemovingFragment(Fragment fragment) {
        ViewGroup fragmentContainer = getFragmentContainer(fragment);
        if (fragmentContainer != null) {
            if (fragment.getPopExitAnim() + fragment.getPopEnterAnim() + fragment.getExitAnim() + fragment.getEnterAnim() > 0) {
                if (fragmentContainer.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    fragmentContainer.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                ((Fragment) fragmentContainer.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
            }
        }
    }

    private void startPendingDeferredFragments() {
        Iterator it = this.mFragmentStore.m2336().iterator();
        while (it.hasNext()) {
            performPendingDeferredStart((v) it.next());
        }
    }

    private void throwException(RuntimeException runtimeException) {
        runtimeException.getMessage();
        PrintWriter printWriter = new PrintWriter(new pb1());
        po0 po0Var = this.mHost;
        try {
            if (po0Var != null) {
                ((m) po0Var).f1163.dump("  ", null, printWriter, new String[0]);
            } else {
                dump("  ", null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception unused) {
            throw runtimeException;
        }
    }

    private void updateOnBackPressedCallbackEnabled() {
        synchronized (this.mPendingActions) {
            if (!this.mPendingActions.isEmpty()) {
                ur1 ur1Var = this.mOnBackPressedCallback;
                ur1Var.f14830 = true;
                lq0 lq0Var = ur1Var.f14831;
                if (lq0Var != null) {
                    lq0Var.invoke();
                }
                return;
            }
            ur1 ur1Var2 = this.mOnBackPressedCallback;
            ur1Var2.f14830 = getBackStackEntryCount() > 0 && isPrimaryNavigation(this.mParent);
            lq0 lq0Var2 = ur1Var2.f14831;
            if (lq0Var2 != null) {
                lq0Var2.invoke();
            }
        }
    }

    public void addBackStackState(a aVar) {
        ArrayList<a> arrayList = this.mBackStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.mBackStack = arrayList;
        }
        arrayList.add(aVar);
    }

    public v addFragment(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            kp0.m6568(fragment, str);
        }
        if (isLoggingEnabled(2)) {
            fragment.toString();
        }
        v createOrGetFragmentStateManager = createOrGetFragmentStateManager(fragment);
        fragment.mFragmentManager = this;
        this.mFragmentStore.m2338(createOrGetFragmentStateManager);
        if (!fragment.mDetached) {
            this.mFragmentStore.m2341(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
        }
        return createOrGetFragmentStateManager;
    }

    public void addFragmentOnAttachListener(fp0 fp0Var) {
        this.mOnAttachListeners.add(fp0Var);
    }

    public void addOnBackStackChangedListener(bp0 bp0Var) {
        ArrayList<bp0> arrayList = this.mBackStackChangeListeners;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.mBackStackChangeListeners = arrayList;
        }
        arrayList.add(bp0Var);
    }

    public void addRetainedFragment(Fragment fragment) {
        this.mNonConfig.m2315(fragment);
    }

    public int allocBackStackIndex() {
        return this.mBackStackIndex.getAndIncrement();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void attachController(po0 po0Var, mo0 mo0Var, Fragment fragment) {
        fp0 fp0Var;
        u uVar;
        Object obj;
        int i2;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Bundle m6742;
        if (this.mHost != null) {
            jk.m6318("Already attached");
            return;
        }
        this.mHost = po0Var;
        this.mContainer = mo0Var;
        this.mParent = fragment;
        if (fragment == null) {
            if (po0Var instanceof fp0) {
                fp0Var = (fp0) po0Var;
            }
            if (this.mParent != null) {
                updateOnBackPressedCallbackEnabled();
            }
            if (po0Var instanceof es1) {
                es1 es1Var = (es1) po0Var;
                ds1 onBackPressedDispatcher = es1Var.getOnBackPressedDispatcher();
                this.mOnBackPressedDispatcher = onBackPressedDispatcher;
                k81 k81Var = es1Var;
                if (fragment != null) {
                    k81Var = fragment;
                }
                onBackPressedDispatcher.m4913(k81Var, this.mOnBackPressedCallback);
            }
            int i3 = 0;
            if (fragment == null) {
                uVar = fragment.mFragmentManager.getChildNonConfig(fragment);
            } else if (po0Var instanceof z63) {
                y63 viewModelStore = ((z63) po0Var).getViewModelStore();
                viewModelStore.getClass();
                iy iyVar = iy.f7456;
                iyVar.getClass();
                p7 p7Var = new p7(viewModelStore, u.f1174, iyVar);
                KClass orCreateKotlinClass = a42.f2510.getOrCreateKotlinClass(u.class);
                orCreateKotlinClass.getClass();
                String qualifiedName = orCreateKotlinClass.getQualifiedName();
                if (qualifiedName == null) {
                    jk.m6316("Local and anonymous classes can not be ViewModels");
                    return;
                }
                uVar = (u) p7Var.m8105(orCreateKotlinClass, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
            } else {
                uVar = new u(false);
            }
            this.mNonConfig = uVar;
            uVar.f1179 = isStateSaved();
            this.mFragmentStore.f1187 = this.mNonConfig;
            obj = this.mHost;
            i2 = 2;
            if ((obj instanceof ob2) && fragment == null) {
                lb2 savedStateRegistry = ((ob2) obj).getSavedStateRegistry();
                savedStateRegistry.m6743(SAVED_STATE_KEY, new gt(this, i2));
                m6742 = savedStateRegistry.m6742(SAVED_STATE_KEY);
                if (m6742 != null) {
                    restoreSaveStateInternal(m6742);
                }
            }
            obj2 = this.mHost;
            if (obj2 instanceof f3) {
                e3 activityResultRegistry = ((f3) obj2).getActivityResultRegistry();
                String concat = "FragmentManager:".concat(fragment != null ? vs1.m9757(new StringBuilder(), fragment.mWho, ":") : "");
                this.mStartActivityForResult = activityResultRegistry.m5069(concat.concat("StartActivityForResult"), new w2(1), new q(this));
                this.mStartIntentSenderForResult = activityResultRegistry.m5069(concat.concat("StartIntentSenderForResult"), new w2(i2), new r(this));
                this.mRequestPermissions = activityResultRegistry.m5069(concat.concat("RequestPermissions"), new w2(i3), new p(this));
            }
            obj3 = this.mHost;
            if (obj3 instanceof gs1) {
                ((gs1) obj3).addOnConfigurationChangedListener(this.mOnConfigurationChangedListener);
            }
            obj4 = this.mHost;
            if (obj4 instanceof os1) {
                ((os1) obj4).addOnTrimMemoryListener(this.mOnTrimMemoryListener);
            }
            obj5 = this.mHost;
            if (obj5 instanceof ks1) {
                ((ks1) obj5).addOnMultiWindowModeChangedListener(this.mOnMultiWindowModeChangedListener);
            }
            obj6 = this.mHost;
            if (obj6 instanceof ls1) {
                ((ls1) obj6).addOnPictureInPictureModeChangedListener(this.mOnPictureInPictureModeChangedListener);
            }
            obj7 = this.mHost;
            if ((obj7 instanceof vk1) || fragment != null) {
            }
            ((vk1) obj7).addMenuProvider(this.mMenuProvider);
            return;
        }
        fp0Var = new wo0(fragment);
        addFragmentOnAttachListener(fp0Var);
        if (this.mParent != null) {
        }
        if (po0Var instanceof es1) {
        }
        int i32 = 0;
        if (fragment == null) {
        }
        this.mNonConfig = uVar;
        uVar.f1179 = isStateSaved();
        this.mFragmentStore.f1187 = this.mNonConfig;
        obj = this.mHost;
        i2 = 2;
        if (obj instanceof ob2) {
            lb2 savedStateRegistry2 = ((ob2) obj).getSavedStateRegistry();
            savedStateRegistry2.m6743(SAVED_STATE_KEY, new gt(this, i2));
            m6742 = savedStateRegistry2.m6742(SAVED_STATE_KEY);
            if (m6742 != null) {
            }
        }
        obj2 = this.mHost;
        if (obj2 instanceof f3) {
        }
        obj3 = this.mHost;
        if (obj3 instanceof gs1) {
        }
        obj4 = this.mHost;
        if (obj4 instanceof os1) {
        }
        obj5 = this.mHost;
        if (obj5 instanceof ks1) {
        }
        obj6 = this.mHost;
        if (obj6 instanceof ls1) {
        }
        obj7 = this.mHost;
        if (obj7 instanceof vk1) {
        }
    }

    public void attachFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.mFragmentStore.m2341(fragment);
            if (isLoggingEnabled(2)) {
                fragment.toString();
            }
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
        }
    }

    public FragmentTransaction beginTransaction() {
        return new a(this);
    }

    public boolean checkForMenus() {
        Iterator it = this.mFragmentStore.m2334().iterator();
        boolean z = false;
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null) {
                z = isMenuAvailable(fragment);
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public void clearBackStack(String str) {
        enqueueAction(new yo0(this, str, 0), false);
    }

    public boolean clearBackStackState(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, String str) {
        if (restoreBackStackState(arrayList, arrayList2, str)) {
            return popBackStackState(arrayList, arrayList2, str, -1, 1);
        }
        return false;
    }

    public final void clearFragmentResult(String str) {
        this.mResults.remove(str);
        isLoggingEnabled(2);
    }

    public final void clearFragmentResultListener(String str) {
        ap0 remove = this.mResultListeners.remove(str);
        if (remove != null) {
            remove.f2810.mo5098(remove.f2811);
        }
        isLoggingEnabled(2);
    }

    public v createOrGetFragmentStateManager(Fragment fragment) {
        w wVar = this.mFragmentStore;
        v vVar = (v) wVar.f1188.get(fragment.mWho);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment);
        vVar2.m2328(this.mHost.f11767.getClassLoader());
        vVar2.f1182 = this.mCurState;
        return vVar2;
    }

    public void detachFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (isLoggingEnabled(2)) {
                fragment.toString();
            }
            w wVar = this.mFragmentStore;
            synchronized (wVar.f1189) {
                wVar.f1189.remove(fragment);
            }
            fragment.mAdded = false;
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
            setVisibleRemovingFragment(fragment);
        }
    }

    public void dispatchActivityCreated() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f1179 = false;
        dispatchStateChange(4);
    }

    public void dispatchAttach() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f1179 = false;
        dispatchStateChange(0);
    }

    public void dispatchConfigurationChanged(Configuration configuration, boolean z) {
        if (z && (this.mHost instanceof gs1)) {
            throwException(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.mFragmentStore.m2335()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z) {
                    fragment.mChildFragmentManager.dispatchConfigurationChanged(configuration, true);
                }
            }
        }
    }

    public boolean dispatchContextItemSelected(MenuItem menuItem) {
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.m2335()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void dispatchCreate() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f1179 = false;
        dispatchStateChange(1);
    }

    public boolean dispatchCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (this.mCurState < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.mFragmentStore.m2335()) {
            if (fragment != null && isParentMenuVisible(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.mCreatedMenus != null) {
            for (int i2 = 0; i2 < this.mCreatedMenus.size(); i2++) {
                Fragment fragment2 = this.mCreatedMenus.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.mCreatedMenus = arrayList;
        return z;
    }

    public void dispatchDestroy() {
        this.mDestroyed = true;
        execPendingActions(true);
        endAnimatingAwayFragments();
        clearBackStackStateViewModels();
        dispatchStateChange(-1);
        Object obj = this.mHost;
        if (obj instanceof os1) {
            ((os1) obj).removeOnTrimMemoryListener(this.mOnTrimMemoryListener);
        }
        Object obj2 = this.mHost;
        if (obj2 instanceof gs1) {
            ((gs1) obj2).removeOnConfigurationChangedListener(this.mOnConfigurationChangedListener);
        }
        Object obj3 = this.mHost;
        if (obj3 instanceof ks1) {
            ((ks1) obj3).removeOnMultiWindowModeChangedListener(this.mOnMultiWindowModeChangedListener);
        }
        Object obj4 = this.mHost;
        if (obj4 instanceof ls1) {
            ((ls1) obj4).removeOnPictureInPictureModeChangedListener(this.mOnPictureInPictureModeChangedListener);
        }
        Object obj5 = this.mHost;
        if ((obj5 instanceof vk1) && this.mParent == null) {
            ((vk1) obj5).removeMenuProvider(this.mMenuProvider);
        }
        this.mHost = null;
        this.mContainer = null;
        this.mParent = null;
        if (this.mOnBackPressedDispatcher != null) {
            Iterator it = this.mOnBackPressedCallback.f14829.iterator();
            while (it.hasNext()) {
                ((nn) it.next()).cancel();
            }
            this.mOnBackPressedDispatcher = null;
        }
        x2 x2Var = this.mStartActivityForResult;
        if (x2Var != null) {
            x2Var.mo4194();
            this.mStartIntentSenderForResult.mo4194();
            this.mRequestPermissions.mo4194();
        }
    }

    public void dispatchDestroyView() {
        dispatchStateChange(1);
    }

    public void dispatchLowMemory(boolean z) {
        if (z && (this.mHost instanceof os1)) {
            throwException(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.mFragmentStore.m2335()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z) {
                    fragment.mChildFragmentManager.dispatchLowMemory(true);
                }
            }
        }
    }

    public void dispatchMultiWindowModeChanged(boolean z, boolean z2) {
        if (z2 && (this.mHost instanceof ks1)) {
            throwException(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.mFragmentStore.m2335()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.dispatchMultiWindowModeChanged(z, true);
                }
            }
        }
    }

    public void dispatchOnAttachFragment(Fragment fragment) {
        Iterator<fp0> it = this.mOnAttachListeners.iterator();
        while (it.hasNext()) {
            it.next().mo2313(fragment);
        }
    }

    public void dispatchOnHiddenChanged() {
        Iterator it = this.mFragmentStore.m2334().iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.dispatchOnHiddenChanged();
            }
        }
    }

    public boolean dispatchOptionsItemSelected(MenuItem menuItem) {
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.m2335()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void dispatchOptionsMenuClosed(Menu menu) {
        if (this.mCurState >= 1) {
            for (Fragment fragment : this.mFragmentStore.m2335()) {
                if (fragment != null) {
                    fragment.performOptionsMenuClosed(menu);
                }
            }
        }
    }

    public void dispatchPause() {
        dispatchStateChange(5);
    }

    public void dispatchPictureInPictureModeChanged(boolean z, boolean z2) {
        if (z2 && (this.mHost instanceof ls1)) {
            throwException(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.mFragmentStore.m2335()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.dispatchPictureInPictureModeChanged(z, true);
                }
            }
        }
    }

    public boolean dispatchPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        if (this.mCurState >= 1) {
            for (Fragment fragment : this.mFragmentStore.m2335()) {
                if (fragment != null && isParentMenuVisible(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                    z = true;
                }
            }
        }
        return z;
    }

    public void dispatchPrimaryNavigationFragmentChanged() {
        updateOnBackPressedCallbackEnabled();
        dispatchParentPrimaryNavigationFragmentChanged(this.mPrimaryNav);
    }

    public void dispatchResume() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f1179 = false;
        dispatchStateChange(7);
    }

    public void dispatchStart() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f1179 = false;
        dispatchStateChange(5);
    }

    public void dispatchStop() {
        this.mStopped = true;
        this.mNonConfig.f1179 = true;
        dispatchStateChange(4);
    }

    public void dispatchViewCreated() {
        dispatchStateChange(2);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String m9737 = vs1.m9737(str, "    ");
        w wVar = this.mFragmentStore;
        ArrayList arrayList = wVar.f1189;
        String m97372 = vs1.m9737(str, "    ");
        HashMap hashMap = wVar.f1188;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (v vVar : hashMap.values()) {
                printWriter.print(str);
                if (vVar != null) {
                    Fragment fragment = vVar.f1186;
                    printWriter.println(fragment);
                    fragment.dump(m97372, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size3; i2++) {
                Fragment fragment2 = (Fragment) arrayList.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList<Fragment> arrayList2 = this.mCreatedMenus;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size2; i3++) {
                Fragment fragment3 = this.mCreatedMenus.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        ArrayList<a> arrayList3 = this.mBackStack;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size; i4++) {
                a aVar = this.mBackStack.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.m2291(m9737, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.mBackStackIndex.get());
        synchronized (this.mPendingActions) {
            int size4 = this.mPendingActions.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i5 = 0; i5 < size4; i5++) {
                    Object obj = (cp0) this.mPendingActions.get(i5);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i5);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.mHost);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.mContainer);
        if (this.mParent != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.mParent);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.mCurState);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.mStateSaved);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.mDestroyed);
        if (this.mNeedMenuInvalidate) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.mNeedMenuInvalidate);
        }
    }

    public void enqueueAction(cp0 cp0Var, boolean z) {
        if (!z) {
            if (this.mHost == null) {
                jk.m6318(this.mDestroyed ? "FragmentManager has been destroyed" : "FragmentManager has not been attached to a host.");
                return;
            }
            checkStateLoss();
        }
        synchronized (this.mPendingActions) {
            if (this.mHost != null) {
                this.mPendingActions.add(cp0Var);
                scheduleCommit();
            } else if (!z) {
                throw new IllegalStateException("Activity has been destroyed");
            }
        }
    }

    public boolean execPendingActions(boolean z) {
        ensureExecReady(z);
        boolean z2 = false;
        while (generateOpsForPendingActions(this.mTmpRecords, this.mTmpIsPop)) {
            z2 = true;
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                cleanupExec();
            }
        }
        updateOnBackPressedCallbackEnabled();
        doPendingDeferredStart();
        this.mFragmentStore.f1188.values().removeAll(Collections.singleton(null));
        return z2;
    }

    public void execSingleAction(cp0 cp0Var, boolean z) {
        if (z && (this.mHost == null || this.mDestroyed)) {
            return;
        }
        ensureExecReady(z);
        if (cp0Var.mo2293(this.mTmpRecords, this.mTmpIsPop)) {
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                cleanupExec();
            }
        }
        updateOnBackPressedCallbackEnabled();
        doPendingDeferredStart();
        this.mFragmentStore.f1188.values().removeAll(Collections.singleton(null));
    }

    public boolean executePendingTransactions() {
        boolean execPendingActions = execPendingActions(true);
        forcePostponedTransactions();
        return execPendingActions;
    }

    public Fragment findActiveFragment(String str) {
        return this.mFragmentStore.m2340(str);
    }

    public Fragment findFragmentById(int i2) {
        w wVar = this.mFragmentStore;
        ArrayList arrayList = wVar.f1189;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && fragment.mFragmentId == i2) {
                return fragment;
            }
        }
        for (v vVar : wVar.f1188.values()) {
            if (vVar != null) {
                Fragment fragment2 = vVar.f1186;
                if (fragment2.mFragmentId == i2) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public Fragment findFragmentByTag(String str) {
        w wVar = this.mFragmentStore;
        ArrayList arrayList = wVar.f1189;
        if (str != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) arrayList.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str != null) {
            for (v vVar : wVar.f1188.values()) {
                if (vVar != null) {
                    Fragment fragment2 = vVar.f1186;
                    if (str.equals(fragment2.mTag)) {
                        return fragment2;
                    }
                }
            }
        }
        return null;
    }

    public Fragment findFragmentByWho(String str) {
        return this.mFragmentStore.m2342(str);
    }

    public int getActiveFragmentCount() {
        return this.mFragmentStore.f1188.size();
    }

    public List<Fragment> getActiveFragments() {
        return this.mFragmentStore.m2334();
    }

    public xo0 getBackStackEntryAt(int i2) {
        return this.mBackStack.get(i2);
    }

    public int getBackStackEntryCount() {
        ArrayList<a> arrayList = this.mBackStack;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public mo0 getContainer() {
        return this.mContainer;
    }

    public Fragment getFragment(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment findActiveFragment = findActiveFragment(string);
        if (findActiveFragment == null) {
            throwException(new IllegalStateException(ab2.AnonymousClass0.m("Fragment no longer exists for key ", str, ": unique id ", string)));
        }
        return findActiveFragment;
    }

    public oo0 getFragmentFactory() {
        oo0 oo0Var = this.mFragmentFactory;
        if (oo0Var != null) {
            return oo0Var;
        }
        Fragment fragment = this.mParent;
        return fragment != null ? fragment.mFragmentManager.getFragmentFactory() : this.mHostFragmentFactory;
    }

    public w getFragmentStore() {
        return this.mFragmentStore;
    }

    public List<Fragment> getFragments() {
        return this.mFragmentStore.m2335();
    }

    public po0 getHost() {
        return this.mHost;
    }

    public LayoutInflater.Factory2 getLayoutInflaterFactory() {
        return this.mLayoutInflaterFactory;
    }

    public ro0 getLifecycleCallbacksDispatcher() {
        return this.mLifecycleCallbacksDispatcher;
    }

    public Fragment getParent() {
        return this.mParent;
    }

    public Fragment getPrimaryNavigationFragment() {
        return this.mPrimaryNav;
    }

    public og2 getSpecialEffectsControllerFactory() {
        og2 og2Var = this.mSpecialEffectsControllerFactory;
        if (og2Var != null) {
            return og2Var;
        }
        Fragment fragment = this.mParent;
        return fragment != null ? fragment.mFragmentManager.getSpecialEffectsControllerFactory() : this.mDefaultSpecialEffectsControllerFactory;
    }

    public jp0 getStrictModePolicy() {
        return this.mStrictModePolicy;
    }

    public y63 getViewModelStore(Fragment fragment) {
        HashMap hashMap = this.mNonConfig.f1177;
        y63 y63Var = (y63) hashMap.get(fragment.mWho);
        if (y63Var != null) {
            return y63Var;
        }
        y63 y63Var2 = new y63();
        hashMap.put(fragment.mWho, y63Var2);
        return y63Var2;
    }

    public void handleOnBackPressed() {
        execPendingActions(true);
        if (this.mOnBackPressedCallback.f14830) {
            popBackStackImmediate();
        } else {
            this.mOnBackPressedDispatcher.m4914();
        }
    }

    public void hideFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = !fragment.mHiddenChanged;
        setVisibleRemovingFragment(fragment);
    }

    public void invalidateMenuForFragment(Fragment fragment) {
        if (fragment.mAdded && isMenuAvailable(fragment)) {
            this.mNeedMenuInvalidate = true;
        }
    }

    public boolean isDestroyed() {
        return this.mDestroyed;
    }

    public boolean isParentHidden(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    public boolean isParentMenuVisible(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    public boolean isPrimaryNavigation(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.getPrimaryNavigationFragment()) && isPrimaryNavigation(fragmentManager.mParent);
    }

    public boolean isStateAtLeast(int i2) {
        return this.mCurState >= i2;
    }

    public boolean isStateSaved() {
        return this.mStateSaved || this.mStopped;
    }

    public void launchRequestPermissions(Fragment fragment, String[] strArr, int i2) {
        if (this.mRequestPermissions == null) {
            this.mHost.getClass();
            return;
        }
        this.mLaunchedFragments.addLast(new LaunchedFragmentInfo(fragment.mWho, i2));
        this.mRequestPermissions.mo4195(strArr);
    }

    public void launchStartActivityForResult(Fragment fragment, Intent intent, int i2, Bundle bundle) {
        if (this.mStartActivityForResult != null) {
            this.mLaunchedFragments.addLast(new LaunchedFragmentInfo(fragment.mWho, i2));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            this.mStartActivityForResult.mo4195(intent);
            return;
        }
        po0 po0Var = this.mHost;
        if (i2 == -1) {
            ContextCompat.startActivity(po0Var.f11767, intent, bundle);
        } else {
            po0Var.getClass();
            jk.m6318("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public void launchStartIntentSenderForResult(Fragment fragment, IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        if (this.mStartIntentSenderForResult == null) {
            po0 po0Var = this.mHost;
            if (i2 == -1) {
                po0Var.f11766.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
                return;
            } else {
                po0Var.getClass();
                jk.m6318("Starting intent sender with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra(EXTRA_CREATED_FILLIN_INTENT, true);
            }
            if (isLoggingEnabled(2)) {
                bundle.toString();
                intent.toString();
                Objects.toString(fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        intentSender.getClass();
        IntentSenderRequest intentSenderRequest = new IntentSenderRequest(intentSender, intent, i3, i4);
        this.mLaunchedFragments.addLast(new LaunchedFragmentInfo(fragment.mWho, i2));
        if (isLoggingEnabled(2)) {
            fragment.toString();
        }
        this.mStartIntentSenderForResult.mo4195(intentSenderRequest);
    }

    public void moveToState(int i2, boolean z) {
        po0 po0Var;
        if (this.mHost == null && i2 != -1) {
            jk.m6318("No activity");
            return;
        }
        if (z || i2 != this.mCurState) {
            this.mCurState = i2;
            w wVar = this.mFragmentStore;
            HashMap hashMap = wVar.f1188;
            Iterator it = wVar.f1189.iterator();
            while (it.hasNext()) {
                v vVar = (v) hashMap.get(((Fragment) it.next()).mWho);
                if (vVar != null) {
                    vVar.m2327();
                }
            }
            for (v vVar2 : hashMap.values()) {
                if (vVar2 != null) {
                    vVar2.m2327();
                    Fragment fragment = vVar2.f1186;
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        if (fragment.mBeingSaved && !wVar.f1190.containsKey(fragment.mWho)) {
                            wVar.m2337(vVar2.m2323(), fragment.mWho);
                        }
                        wVar.m2339(vVar2);
                    }
                }
            }
            startPendingDeferredFragments();
            if (this.mNeedMenuInvalidate && (po0Var = this.mHost) != null && this.mCurState == 7) {
                ((m) po0Var).f1163.invalidateMenu();
                this.mNeedMenuInvalidate = false;
            }
        }
    }

    public void noteStateNotSaved() {
        if (this.mHost != null) {
            this.mStateSaved = false;
            this.mStopped = false;
            this.mNonConfig.f1179 = false;
            for (Fragment fragment : this.mFragmentStore.m2335()) {
                if (fragment != null) {
                    fragment.noteStateNotSaved();
                }
            }
        }
    }

    public void onContainerAvailable(FragmentContainerView fragmentContainerView) {
        View view;
        Iterator it = this.mFragmentStore.m2336().iterator();
        while (it.hasNext()) {
            v vVar = (v) it.next();
            Fragment fragment = vVar.f1186;
            if (fragment.mContainerId == fragmentContainerView.getId() && (view = fragment.mView) != null && view.getParent() == null) {
                fragment.mContainer = fragmentContainerView;
                vVar.m2332();
            }
        }
    }

    public FragmentTransaction openTransaction() {
        return beginTransaction();
    }

    public void performPendingDeferredStart(v vVar) {
        Fragment fragment = vVar.f1186;
        if (fragment.mDeferStart) {
            if (this.mExecutingActions) {
                this.mHavePendingDeferredStart = true;
            } else {
                fragment.mDeferStart = false;
                vVar.m2327();
            }
        }
    }

    public void popBackStack() {
        enqueueAction(new t(this, null, -1, 0), false);
    }

    public void popBackStack(int i2, int i3) {
        popBackStack(i2, i3, false);
    }

    public void popBackStack(int i2, int i3, boolean z) {
        if (i2 >= 0) {
            enqueueAction(new t(this, null, i2, i3), z);
        } else {
            jk.m6316(f30.m5276(i2, "Bad id: "));
        }
    }

    public void popBackStack(String str, int i2) {
        enqueueAction(new t(this, str, -1, i2), false);
    }

    public boolean popBackStackImmediate() {
        return popBackStackImmediate(null, -1, 0);
    }

    public boolean popBackStackImmediate(int i2, int i3) {
        if (i2 >= 0) {
            return popBackStackImmediate(null, i2, i3);
        }
        jk.m6316(f30.m5276(i2, "Bad id: "));
        return false;
    }

    public boolean popBackStackImmediate(String str, int i2) {
        return popBackStackImmediate(str, -1, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean popBackStackState(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, String str, int i2, int i3) {
        int findBackStackIndex = findBackStackIndex(str, i2, i3 & 1);
        if (findBackStackIndex < 0) {
            return false;
        }
        for (int size = this.mBackStack.size() - 1; size >= findBackStackIndex; size--) {
            arrayList.add(this.mBackStack.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public void putFragment(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            throwException(new IllegalStateException(f30.m5291("Fragment ", fragment, " is not currently in the FragmentManager")));
        }
        bundle.putString(str, fragment.mWho);
    }

    public void registerFragmentLifecycleCallbacks(zo0 zo0Var, boolean z) {
        this.mLifecycleCallbacksDispatcher.f12988.add(new qo0(z));
    }

    public void removeFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
            int i2 = fragment.mBackStackNesting;
        }
        boolean isInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && isInBackStack) {
            return;
        }
        w wVar = this.mFragmentStore;
        synchronized (wVar.f1189) {
            wVar.f1189.remove(fragment);
        }
        fragment.mAdded = false;
        if (isMenuAvailable(fragment)) {
            this.mNeedMenuInvalidate = true;
        }
        fragment.mRemoving = true;
        setVisibleRemovingFragment(fragment);
    }

    public void removeFragmentOnAttachListener(fp0 fp0Var) {
        this.mOnAttachListeners.remove(fp0Var);
    }

    public void removeOnBackStackChangedListener(bp0 bp0Var) {
        ArrayList<bp0> arrayList = this.mBackStackChangeListeners;
        if (arrayList != null) {
            arrayList.remove(bp0Var);
        }
    }

    public void removeRetainedFragment(Fragment fragment) {
        this.mNonConfig.m2320(fragment);
    }

    public void restoreAllState(Parcelable parcelable, ep0 ep0Var) {
        if (this.mHost instanceof z63) {
            throwException(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
        }
        this.mNonConfig.m2318(ep0Var);
        restoreSaveStateInternal(parcelable);
    }

    public void restoreBackStack(String str) {
        enqueueAction(new yo0(this, str, 1), false);
    }

    public boolean restoreBackStackState(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, String str) {
        BackStackState remove = this.mBackStackStates.remove(str);
        boolean z = false;
        if (remove != null) {
            HashMap hashMap = new HashMap();
            Iterator<a> it = arrayList.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.f1141) {
                    Iterator<lp0> it2 = next.mOps.iterator();
                    while (it2.hasNext()) {
                        Fragment fragment = it2.next().f9081;
                        if (fragment != null) {
                            hashMap.put(fragment.mWho, fragment);
                        }
                    }
                }
            }
            ArrayList<String> arrayList3 = remove.f1106;
            HashMap hashMap2 = new HashMap(arrayList3.size());
            for (String str2 : arrayList3) {
                Fragment fragment2 = (Fragment) hashMap.get(str2);
                if (fragment2 != null) {
                    hashMap2.put(fragment2.mWho, fragment2);
                } else {
                    Bundle m2337 = getFragmentStore().m2337(null, str2);
                    if (m2337 != null) {
                        ClassLoader classLoader = getHost().f11767.getClassLoader();
                        Fragment m2290 = ((FragmentState) m2337.getParcelable(FRAGMENT_MANAGER_STATE_KEY)).m2290(getFragmentFactory(), classLoader);
                        m2290.mSavedFragmentState = m2337;
                        if (m2337.getBundle("savedInstanceState") == null) {
                            m2290.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
                        }
                        Bundle bundle = m2337.getBundle("arguments");
                        if (bundle != null) {
                            bundle.setClassLoader(classLoader);
                        }
                        m2290.setArguments(bundle);
                        hashMap2.put(m2290.mWho, m2290);
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (BackStackRecordState backStackRecordState : remove.f1107) {
                ArrayList arrayList5 = backStackRecordState.f1096;
                a aVar = new a(this);
                backStackRecordState.m2278(aVar);
                for (int i2 = 0; i2 < arrayList5.size(); i2++) {
                    String str3 = (String) arrayList5.get(i2);
                    if (str3 != null) {
                        Fragment fragment3 = (Fragment) hashMap2.get(str3);
                        if (fragment3 == null) {
                            throw new IllegalStateException("Restoring FragmentTransaction " + backStackRecordState.f1093 + " failed due to missing saved state for Fragment (" + str3 + ")");
                        }
                        aVar.mOps.get(i2).f9081 = fragment3;
                    }
                }
                arrayList4.add(aVar);
            }
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                ((a) it3.next()).mo2293(arrayList, arrayList2);
                z = true;
            }
        }
        return z;
    }

    public void restoreSaveState(Parcelable parcelable) {
        if (this.mHost instanceof ob2) {
            throwException(new IllegalStateException("You cannot use restoreSaveState when your FragmentHostCallback implements SavedStateRegistryOwner."));
        }
        restoreSaveStateInternal(parcelable);
    }

    public void restoreSaveStateInternal(Parcelable parcelable) {
        v vVar;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable != null) {
            Bundle bundle3 = (Bundle) parcelable;
            for (String str : bundle3.keySet()) {
                if (str.startsWith(RESULT_KEY_PREFIX) && (bundle2 = bundle3.getBundle(str)) != null) {
                    bundle2.setClassLoader(this.mHost.f11767.getClassLoader());
                    this.mResults.put(str.substring(7), bundle2);
                }
            }
            HashMap hashMap = new HashMap();
            for (String str2 : bundle3.keySet()) {
                if (str2.startsWith(FRAGMENT_KEY_PREFIX) && (bundle = bundle3.getBundle(str2)) != null) {
                    bundle.setClassLoader(this.mHost.f11767.getClassLoader());
                    hashMap.put(str2.substring(9), bundle);
                }
            }
            HashMap hashMap2 = this.mFragmentStore.f1190;
            hashMap2.clear();
            hashMap2.putAll(hashMap);
            FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable(FRAGMENT_MANAGER_STATE_KEY);
            if (fragmentManagerState != null) {
                this.mFragmentStore.f1188.clear();
                Iterator it = fragmentManagerState.f1118.iterator();
                while (it.hasNext()) {
                    Bundle m2337 = this.mFragmentStore.m2337(null, (String) it.next());
                    if (m2337 != null) {
                        Fragment fragment = (Fragment) this.mNonConfig.f1180.get(((FragmentState) m2337.getParcelable(FRAGMENT_MANAGER_STATE_KEY)).f1127);
                        if (fragment != null) {
                            if (isLoggingEnabled(2)) {
                                fragment.toString();
                            }
                            vVar = new v(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment, m2337);
                        } else {
                            vVar = new v(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, this.mHost.f11767.getClassLoader(), getFragmentFactory(), m2337);
                        }
                        Fragment fragment2 = vVar.f1186;
                        fragment2.mSavedFragmentState = m2337;
                        fragment2.mFragmentManager = this;
                        if (isLoggingEnabled(2)) {
                            fragment2.toString();
                        }
                        vVar.m2328(this.mHost.f11767.getClassLoader());
                        this.mFragmentStore.m2338(vVar);
                        vVar.f1182 = this.mCurState;
                    }
                }
                u uVar = this.mNonConfig;
                uVar.getClass();
                Iterator it2 = new ArrayList(uVar.f1180.values()).iterator();
                while (it2.hasNext()) {
                    Fragment fragment3 = (Fragment) it2.next();
                    if (this.mFragmentStore.f1188.get(fragment3.mWho) == null) {
                        if (isLoggingEnabled(2)) {
                            fragment3.toString();
                            Objects.toString(fragmentManagerState.f1118);
                        }
                        this.mNonConfig.m2320(fragment3);
                        fragment3.mFragmentManager = this;
                        v vVar2 = new v(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment3);
                        vVar2.f1182 = 1;
                        vVar2.m2327();
                        fragment3.mRemoving = true;
                        vVar2.m2327();
                    }
                }
                w wVar = this.mFragmentStore;
                ArrayList<String> arrayList = fragmentManagerState.f1119;
                wVar.f1189.clear();
                if (arrayList != null) {
                    for (String str3 : arrayList) {
                        Fragment m2340 = wVar.m2340(str3);
                        if (m2340 == null) {
                            jk.m6318(f30.m5288("No instantiated fragment for (", str3, ")"));
                            return;
                        } else {
                            if (isLoggingEnabled(2)) {
                                m2340.toString();
                            }
                            wVar.m2341(m2340);
                        }
                    }
                }
                if (fragmentManagerState.f1121 != null) {
                    this.mBackStack = new ArrayList<>(fragmentManagerState.f1121.length);
                    int i2 = 0;
                    while (true) {
                        BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f1121;
                        if (i2 >= backStackRecordStateArr.length) {
                            break;
                        }
                        BackStackRecordState backStackRecordState = backStackRecordStateArr[i2];
                        ArrayList arrayList2 = backStackRecordState.f1096;
                        a aVar = new a(this);
                        backStackRecordState.m2278(aVar);
                        aVar.f1144 = backStackRecordState.f1094;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            String str4 = (String) arrayList2.get(i3);
                            if (str4 != null) {
                                aVar.mOps.get(i3).f9081 = findActiveFragment(str4);
                            }
                        }
                        aVar.m2292(1);
                        if (isLoggingEnabled(2)) {
                            aVar.toString();
                            PrintWriter printWriter = new PrintWriter(new pb1());
                            aVar.m2291("  ", printWriter, false);
                            printWriter.close();
                        }
                        this.mBackStack.add(aVar);
                        i2++;
                    }
                } else {
                    this.mBackStack = null;
                }
                this.mBackStackIndex.set(fragmentManagerState.f1120);
                String str5 = fragmentManagerState.f1115;
                if (str5 != null) {
                    Fragment findActiveFragment = findActiveFragment(str5);
                    this.mPrimaryNav = findActiveFragment;
                    dispatchParentPrimaryNavigationFragmentChanged(findActiveFragment);
                }
                ArrayList arrayList3 = fragmentManagerState.f1116;
                if (arrayList3 != null) {
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        this.mBackStackStates.put((String) arrayList3.get(i4), (BackStackState) fragmentManagerState.f1117.get(i4));
                    }
                }
                this.mLaunchedFragments = new ArrayDeque<>(fragmentManagerState.f1122);
            }
        }
    }

    public ep0 retainNonConfig() {
        if (this.mHost instanceof z63) {
            throwException(new IllegalStateException("You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner."));
        }
        return this.mNonConfig.m2319();
    }

    public Parcelable saveAllState() {
        if (this.mHost instanceof ob2) {
            throwException(new IllegalStateException("You cannot use saveAllState when your FragmentHostCallback implements SavedStateRegistryOwner."));
        }
        Bundle lambda$attachController$4 = lambda$attachController$4();
        if (lambda$attachController$4.isEmpty()) {
            return null;
        }
        return lambda$attachController$4;
    }

    /* renamed from: saveAllStateInternal, reason: merged with bridge method [inline-methods] */
    public Bundle lambda$attachController$4() {
        BackStackRecordState[] backStackRecordStateArr;
        ArrayList arrayList;
        int size;
        Bundle bundle = new Bundle();
        forcePostponedTransactions();
        endAnimatingAwayFragments();
        execPendingActions(true);
        this.mStateSaved = true;
        this.mNonConfig.f1179 = true;
        w wVar = this.mFragmentStore;
        wVar.getClass();
        HashMap hashMap = wVar.f1188;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        for (v vVar : hashMap.values()) {
            if (vVar != null) {
                Fragment fragment = vVar.f1186;
                wVar.m2337(vVar.m2323(), fragment.mWho);
                arrayList2.add(fragment.mWho);
                if (isLoggingEnabled(2)) {
                    fragment.toString();
                    Objects.toString(fragment.mSavedFragmentState);
                }
            }
        }
        HashMap hashMap2 = this.mFragmentStore.f1190;
        if (hashMap2.isEmpty()) {
            isLoggingEnabled(2);
            return bundle;
        }
        w wVar2 = this.mFragmentStore;
        synchronized (wVar2.f1189) {
            backStackRecordStateArr = null;
            if (wVar2.f1189.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(wVar2.f1189.size());
                Iterator it = wVar2.f1189.iterator();
                while (it.hasNext()) {
                    Fragment fragment2 = (Fragment) it.next();
                    arrayList.add(fragment2.mWho);
                    if (isLoggingEnabled(2)) {
                        fragment2.toString();
                    }
                }
            }
        }
        ArrayList<a> arrayList3 = this.mBackStack;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            backStackRecordStateArr = new BackStackRecordState[size];
            for (int i2 = 0; i2 < size; i2++) {
                backStackRecordStateArr[i2] = new BackStackRecordState(this.mBackStack.get(i2));
                if (isLoggingEnabled(2)) {
                    Objects.toString(this.mBackStack.get(i2));
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f1118 = arrayList2;
        fragmentManagerState.f1119 = arrayList;
        fragmentManagerState.f1121 = backStackRecordStateArr;
        fragmentManagerState.f1120 = this.mBackStackIndex.get();
        Fragment fragment3 = this.mPrimaryNav;
        if (fragment3 != null) {
            fragmentManagerState.f1115 = fragment3.mWho;
        }
        fragmentManagerState.f1116.addAll(this.mBackStackStates.keySet());
        fragmentManagerState.f1117.addAll(this.mBackStackStates.values());
        fragmentManagerState.f1122 = new ArrayList(this.mLaunchedFragments);
        bundle.putParcelable(FRAGMENT_MANAGER_STATE_KEY, fragmentManagerState);
        for (String str : this.mResults.keySet()) {
            bundle.putBundle(f30.m5292(RESULT_KEY_PREFIX, str), this.mResults.get(str));
        }
        for (String str2 : hashMap2.keySet()) {
            bundle.putBundle(f30.m5292(FRAGMENT_KEY_PREFIX, str2), (Bundle) hashMap2.get(str2));
        }
        return bundle;
    }

    public void saveBackStack(String str) {
        enqueueAction(new yo0(this, str, 2), false);
    }

    public boolean saveBackStackState(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, String str) {
        int i2;
        StringBuilder sb;
        int i3;
        char c = 65535;
        int findBackStackIndex = findBackStackIndex(str, -1, true);
        if (findBackStackIndex < 0) {
            return false;
        }
        for (int i4 = findBackStackIndex; i4 < this.mBackStack.size(); i4++) {
            a aVar = this.mBackStack.get(i4);
            if (!aVar.mReorderingAllowed) {
                throwException(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + aVar + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        int i5 = findBackStackIndex;
        while (true) {
            i2 = 8;
            if (i5 >= this.mBackStack.size()) {
                break;
            }
            a aVar2 = this.mBackStack.get(i5);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            Iterator<lp0> it = aVar2.mOps.iterator();
            while (it.hasNext()) {
                lp0 next = it.next();
                char c2 = c;
                Fragment fragment = next.f9081;
                if (fragment != null) {
                    if (!next.f9083 || (i3 = next.f9082) == 1 || i3 == 2 || i3 == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i6 = next.f9082;
                    if (i6 == 1 || i6 == 2) {
                        hashSet3.add(fragment);
                    }
                }
                c = c2;
            }
            char c3 = c;
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder m9758 = vs1.m9758("saveBackStack(\"", str, "\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                if (hashSet2.size() == 1) {
                    sb = new StringBuilder(" ");
                    sb.append(hashSet2.iterator().next());
                } else {
                    sb = new StringBuilder("s ");
                    sb.append(hashSet2);
                }
                m9758.append(sb.toString());
                m9758.append(" in ");
                m9758.append(aVar2);
                m9758.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                throwException(new IllegalArgumentException(m9758.toString()));
            }
            i5++;
            c = c3;
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.mRetainInstance) {
                StringBuilder m97582 = vs1.m9758("saveBackStack(\"", str, "\") must not contain retained fragments. Found ");
                m97582.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                m97582.append("fragment ");
                m97582.append(fragment2);
                throwException(new IllegalArgumentException(m97582.toString()));
            }
            for (Fragment fragment3 : fragment2.mChildFragmentManager.getActiveFragments()) {
                if (fragment3 != null) {
                    arrayDeque.addLast(fragment3);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((Fragment) it2.next()).mWho);
        }
        ArrayList arrayList4 = new ArrayList(this.mBackStack.size() - findBackStackIndex);
        for (int i7 = findBackStackIndex; i7 < this.mBackStack.size(); i7++) {
            arrayList4.add(null);
        }
        BackStackState backStackState = new BackStackState(arrayList3, arrayList4);
        int size = this.mBackStack.size() - 1;
        while (size >= findBackStackIndex) {
            a remove = this.mBackStack.remove(size);
            a aVar3 = new a(remove);
            int size2 = aVar3.mOps.size() - 1;
            while (size2 >= 0) {
                lp0 lp0Var = aVar3.mOps.get(size2);
                if (lp0Var.f9083) {
                    if (lp0Var.f9082 == i2) {
                        lp0Var.f9083 = false;
                        size2--;
                        aVar3.mOps.remove(size2);
                    } else {
                        int i8 = lp0Var.f9081.mContainerId;
                        lp0Var.f9082 = 2;
                        lp0Var.f9083 = false;
                        for (int i9 = size2 - 1; i9 >= 0; i9--) {
                            lp0 lp0Var2 = aVar3.mOps.get(i9);
                            if (lp0Var2.f9083 && lp0Var2.f9081.mContainerId == i8) {
                                aVar3.mOps.remove(i9);
                                size2--;
                            }
                        }
                    }
                }
                size2--;
                i2 = 8;
            }
            arrayList4.set(size - findBackStackIndex, new BackStackRecordState(aVar3));
            remove.f1141 = true;
            arrayList.add(remove);
            arrayList2.add(Boolean.TRUE);
            size--;
            i2 = 8;
        }
        this.mBackStackStates.put(str, backStackState);
        return true;
    }

    public Fragment.SavedState saveFragmentInstanceState(Fragment fragment) {
        w wVar = this.mFragmentStore;
        v vVar = (v) wVar.f1188.get(fragment.mWho);
        if (vVar == null || !vVar.f1186.equals(fragment)) {
            throwException(new IllegalStateException(f30.m5291("Fragment ", fragment, " is not currently in the FragmentManager")));
        }
        if (vVar.f1186.mState > -1) {
            return new Fragment.SavedState(vVar.m2323());
        }
        return null;
    }

    public void scheduleCommit() {
        synchronized (this.mPendingActions) {
            if (this.mPendingActions.size() == 1) {
                this.mHost.f11769.removeCallbacks(this.mExecCommit);
                this.mHost.f11769.post(this.mExecCommit);
                updateOnBackPressedCallbackEnabled();
            }
        }
    }

    public void setExitAnimationOrder(Fragment fragment, boolean z) {
        ViewGroup fragmentContainer = getFragmentContainer(fragment);
        if (fragmentContainer == null || !(fragmentContainer instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) fragmentContainer).setDrawDisappearingViewsLast(!z);
    }

    public void setFragmentFactory(oo0 oo0Var) {
        this.mFragmentFactory = oo0Var;
    }

    public final void setFragmentResult(String str, Bundle bundle) {
        ap0 ap0Var = this.mResultListeners.get(str);
        if (ap0Var == null || ((n81) ap0Var.f2810).f10101.compareTo(d81.f4275) < 0) {
            this.mResults.put(str, bundle);
        } else {
            ap0Var.m3542(bundle, str);
        }
        if (isLoggingEnabled(2)) {
            Objects.toString(bundle);
        }
    }

    public final void setFragmentResultListener(String str, k81 k81Var, hp0 hp0Var) {
        e81 lifecycle = k81Var.getLifecycle();
        if (((n81) lifecycle).f10101 != d81.f4273) {
            vo0 vo0Var = new vo0(this, str, hp0Var, lifecycle);
            ap0 put = this.mResultListeners.put(str, new ap0(lifecycle, hp0Var, vo0Var));
            if (put != null) {
                put.f2810.mo5098(put.f2811);
            }
            if (isLoggingEnabled(2)) {
                lifecycle.toString();
                Objects.toString(hp0Var);
            }
            lifecycle.mo5099(vo0Var);
        }
    }

    public void setMaxLifecycle(Fragment fragment, d81 d81Var) {
        if (fragment.equals(findActiveFragment(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = d81Var;
        } else {
            mw.m7328("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
        }
    }

    public void setPrimaryNavigationFragment(Fragment fragment) {
        if (fragment != null && (!fragment.equals(findActiveFragment(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this))) {
            mw.m7328("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
            return;
        }
        Fragment fragment2 = this.mPrimaryNav;
        this.mPrimaryNav = fragment;
        dispatchParentPrimaryNavigationFragmentChanged(fragment2);
        dispatchParentPrimaryNavigationFragmentChanged(this.mPrimaryNav);
    }

    public void setSpecialEffectsControllerFactory(og2 og2Var) {
        this.mSpecialEffectsControllerFactory = og2Var;
    }

    public void setStrictModePolicy(jp0 jp0Var) {
        this.mStrictModePolicy = jp0Var;
    }

    public void showFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    public String toString() {
        String str;
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.mParent;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            obj = this.mParent;
        } else {
            po0 po0Var = this.mHost;
            if (po0Var == null) {
                str = "null";
                sb.append(str);
                sb.append("}}");
                return sb.toString();
            }
            sb.append(po0Var.getClass().getSimpleName());
            sb.append("{");
            obj = this.mHost;
        }
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        str = "}";
        sb.append(str);
        sb.append("}}");
        return sb.toString();
    }

    public void unregisterFragmentLifecycleCallbacks(zo0 zo0Var) {
        ro0 ro0Var = this.mLifecycleCallbacksDispatcher;
        synchronized (ro0Var.f12988) {
            if (ro0Var.f12988.size() > 0) {
                ((qo0) ro0Var.f12988.get(0)).getClass();
                ro0Var.f12988.remove(0);
            }
        }
    }
}
