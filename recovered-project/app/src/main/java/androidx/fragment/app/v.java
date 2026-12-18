package androidx.fragment.app;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.dropbox.core.oauth.DbxOAuthError;
import com.turbr00t.idm.R;
import i.eo;
import i.f30;
import i.h93;
import i.i63;
import i.jk;
import i.jp0;
import i.kp0;
import i.ng2;
import i.oo0;
import i.po0;
import i.ro0;
import i.u53;
import i.vs1;
import i.x53;
import i.y21;
import i.z63;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final w f1184;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ro0 f1185;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Fragment f1186;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f1183 = false;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f1182 = -1;

    public v(ro0 ro0Var, w wVar, Fragment fragment) {
        this.f1185 = ro0Var;
        this.f1184 = wVar;
        this.f1186 = fragment;
    }

    public v(ro0 ro0Var, w wVar, Fragment fragment, Bundle bundle) {
        this.f1185 = ro0Var;
        this.f1184 = wVar;
        this.f1186 = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }

    public v(ro0 ro0Var, w wVar, ClassLoader classLoader, oo0 oo0Var, Bundle bundle) {
        this.f1185 = ro0Var;
        this.f1184 = wVar;
        Fragment m2290 = ((FragmentState) bundle.getParcelable("state")).m2290(oo0Var, classLoader);
        this.f1186 = m2290;
        m2290.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        m2290.setArguments(bundle2);
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(m2290);
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m2321() {
        Fragment fragment = this.f1186;
        if (fragment.mView != null) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(fragment);
                Objects.toString(fragment.mView);
            }
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            fragment.mView.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                fragment.mSavedViewState = sparseArray;
            }
            Bundle bundle = new Bundle();
            fragment.mViewLifecycleOwner.f1192.m7207(bundle);
            if (bundle.isEmpty()) {
                return;
            }
            fragment.mSavedViewRegistryState = bundle;
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m2322() {
        boolean isLoggingEnabled = FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.f1186;
        if (isLoggingEnabled) {
            Objects.toString(fragment);
        }
        View focusedView = fragment.getFocusedView();
        if (focusedView != null) {
            if (focusedView != fragment.mView) {
                for (ViewParent parent = focusedView.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != fragment.mView) {
                    }
                }
            }
            focusedView.requestFocus();
            if (FragmentManager.isLoggingEnabled(2)) {
                focusedView.toString();
                Objects.toString(fragment);
                Objects.toString(fragment.mView.findFocus());
            }
        }
        fragment.setFocusedView(null);
        fragment.performResume();
        this.f1185.m8859(false);
        this.f1184.m2337(null, fragment.mWho);
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final Bundle m2323() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f1186;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(fragment));
        if (fragment.mState > -1) {
            Bundle bundle3 = new Bundle();
            fragment.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f1185.m8860(false);
            Bundle bundle4 = new Bundle();
            fragment.mSavedStateRegistryController.m7207(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle lambda$attachController$4 = fragment.mChildFragmentManager.lambda$attachController$4();
            if (!lambda$attachController$4.isEmpty()) {
                bundle2.putBundle("childFragmentManager", lambda$attachController$4);
            }
            if (fragment.mView != null) {
                m2321();
            }
            SparseArray<Parcelable> sparseArray = fragment.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = fragment.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = fragment.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2324() {
        Fragment m2340;
        boolean isLoggingEnabled = FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.f1186;
        if (isLoggingEnabled) {
            Objects.toString(fragment);
        }
        boolean z = true;
        boolean z2 = fragment.mRemoving && !fragment.isInBackStack();
        w wVar = this.f1184;
        if (z2 && !fragment.mBeingSaved) {
            wVar.m2337(null, fragment.mWho);
        }
        if (!z2) {
            u uVar = wVar.f1187;
            if (!(!uVar.f1180.containsKey(fragment.mWho) ? true : uVar.f1175 ? uVar.f1176 : !uVar.f1178)) {
                String str = fragment.mTargetWho;
                if (str != null && (m2340 = wVar.m2340(str)) != null && m2340.mRetainInstance) {
                    fragment.mTarget = m2340;
                }
                fragment.mState = 0;
                return;
            }
        }
        po0 po0Var = fragment.mHost;
        if (po0Var instanceof z63) {
            z = wVar.f1187.f1176;
        } else {
            FragmentActivity fragmentActivity = po0Var.f11767;
            if (fragmentActivity != null) {
                z = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if ((z2 && !fragment.mBeingSaved) || z) {
            u uVar2 = wVar.f1187;
            uVar2.getClass();
            if (FragmentManager.isLoggingEnabled(3)) {
                Objects.toString(fragment);
            }
            uVar2.m2316(fragment.mWho, false);
        }
        fragment.performDestroy();
        this.f1185.m8858(false);
        Iterator it = wVar.m2336().iterator();
        while (it.hasNext()) {
            v vVar = (v) it.next();
            if (vVar != null) {
                Fragment fragment2 = vVar.f1186;
                if (fragment.mWho.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
        }
        String str2 = fragment.mTargetWho;
        if (str2 != null) {
            fragment.mTarget = wVar.m2340(str2);
        }
        wVar.m2339(this);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m2325() {
        View view;
        boolean isLoggingEnabled = FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.f1186;
        if (isLoggingEnabled) {
            Objects.toString(fragment);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        fragment.performDestroyView();
        this.f1185.m8853(false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.mo8841(null);
        fragment.mInLayout = false;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2326() {
        String str;
        Fragment fragment = this.f1186;
        if (fragment.mFromLayout) {
            return;
        }
        if (FragmentManager.isLoggingEnabled(3)) {
            Objects.toString(fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater performGetLayoutInflater = fragment.performGetLayoutInflater(bundle2);
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i2 = fragment.mContainerId;
            if (i2 != 0) {
                if (i2 == -1) {
                    jk.m6316(f30.m5291("Cannot create fragment ", fragment, " for a container view with no id"));
                    return;
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.getContainer().mo2311(fragment.mContainerId);
                if (viewGroup == null) {
                    if (!fragment.mRestored) {
                        try {
                            str = fragment.getResources().getResourceName(fragment.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            str = DbxOAuthError.UNKNOWN;
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + str + ") for fragment " + fragment);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    jp0 jp0Var = kp0.f8494;
                    kp0.m6566(new h93(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    kp0.m6567(fragment).getClass();
                }
            }
        }
        fragment.mContainer = viewGroup;
        fragment.performCreateView(performGetLayoutInflater, viewGroup, bundle2);
        if (fragment.mView != null) {
            if (FragmentManager.isLoggingEnabled(3)) {
                Objects.toString(fragment);
            }
            fragment.mView.setSaveFromParentEnabled(false);
            fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
            if (viewGroup != null) {
                m2332();
            }
            if (fragment.mHidden) {
                fragment.mView.setVisibility(8);
            }
            View view = fragment.mView;
            u53 u53Var = i63.f7043;
            boolean isAttachedToWindow = view.isAttachedToWindow();
            View view2 = fragment.mView;
            if (isAttachedToWindow) {
                x53.m9886(view2);
            } else {
                view2.addOnAttachStateChangeListener(new eo(view2, 1));
            }
            fragment.performViewCreated();
            this.f1185.m8852(false);
            int visibility = fragment.mView.getVisibility();
            fragment.setPostOnViewCreatedAlpha(fragment.mView.getAlpha());
            if (fragment.mContainer != null && visibility == 0) {
                View findFocus = fragment.mView.findFocus();
                if (findFocus != null) {
                    fragment.setFocusedView(findFocus);
                    if (FragmentManager.isLoggingEnabled(2)) {
                        findFocus.toString();
                        Objects.toString(fragment);
                    }
                }
                fragment.mView.setAlpha(0.0f);
            }
        }
        fragment.mState = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0177, code lost:
    
        continue;
     */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2327() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z = this.f1183;
        Fragment fragment = this.f1186;
        if (z) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(fragment);
                return;
            }
            return;
        }
        try {
            this.f1183 = true;
            boolean z2 = false;
            while (true) {
                int m2333 = m2333();
                int i2 = fragment.mState;
                w wVar = this.f1184;
                int i3 = 3;
                if (m2333 == i2) {
                    if (!z2 && i2 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !fragment.mBeingSaved) {
                        if (FragmentManager.isLoggingEnabled(3)) {
                            Objects.toString(fragment);
                        }
                        u uVar = wVar.f1187;
                        uVar.getClass();
                        if (FragmentManager.isLoggingEnabled(3)) {
                            Objects.toString(fragment);
                        }
                        uVar.m2316(fragment.mWho, true);
                        wVar.m2339(this);
                        if (FragmentManager.isLoggingEnabled(3)) {
                            Objects.toString(fragment);
                        }
                        fragment.initState();
                    }
                    if (fragment.mHiddenChanged) {
                        if (fragment.mView != null && (viewGroup = fragment.mContainer) != null) {
                            f m2300 = f.m2300(viewGroup, fragment.getParentFragmentManager());
                            if (fragment.mHidden) {
                                if (FragmentManager.isLoggingEnabled(2)) {
                                    Objects.toString(fragment);
                                }
                                m2300.m2307(3, 1, this);
                            } else {
                                if (FragmentManager.isLoggingEnabled(2)) {
                                    Objects.toString(fragment);
                                }
                                m2300.m2307(2, 1, this);
                            }
                        }
                        FragmentManager fragmentManager = fragment.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.invalidateMenuForFragment(fragment);
                        }
                        fragment.mHiddenChanged = false;
                        fragment.onHiddenChanged(fragment.mHidden);
                        fragment.mChildFragmentManager.dispatchOnHiddenChanged();
                    }
                    return;
                }
                ro0 ro0Var = this.f1185;
                if (m2333 <= i2) {
                    switch (i2 - 1) {
                        case -1:
                            m2329();
                            break;
                        case 0:
                            if (fragment.mBeingSaved) {
                                if (((Bundle) wVar.f1190.get(fragment.mWho)) == null) {
                                    wVar.m2337(m2323(), fragment.mWho);
                                }
                            }
                            m2324();
                            break;
                        case 1:
                            m2325();
                            fragment.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                Objects.toString(fragment);
                            }
                            if (fragment.mBeingSaved) {
                                wVar.m2337(m2323(), fragment.mWho);
                            } else if (fragment.mView != null && fragment.mSavedViewState == null) {
                                m2321();
                            }
                            if (fragment.mView != null && (viewGroup2 = fragment.mContainer) != null) {
                                f m23002 = f.m2300(viewGroup2, fragment.getParentFragmentManager());
                                if (FragmentManager.isLoggingEnabled(2)) {
                                    Objects.toString(fragment);
                                }
                                m23002.m2307(1, 3, this);
                            }
                            fragment.mState = 3;
                            break;
                        case 4:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                Objects.toString(fragment);
                            }
                            fragment.performStop();
                            ro0Var.m8855(false);
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                Objects.toString(fragment);
                            }
                            fragment.performPause();
                            ro0Var.m8857(false);
                            break;
                    }
                } else {
                    switch (i2 + 1) {
                        case 0:
                            m2331();
                            break;
                        case 1:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                Objects.toString(fragment);
                            }
                            Bundle bundle = fragment.mSavedFragmentState;
                            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
                            if (!fragment.mIsCreated) {
                                ro0Var.m8862(false);
                                fragment.performCreate(bundle2);
                                ro0Var.m8865(false);
                                break;
                            } else {
                                fragment.mState = 1;
                                fragment.restoreChildFragmentState();
                                break;
                            }
                        case 2:
                            m2330();
                            m2326();
                            break;
                        case 3:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                Objects.toString(fragment);
                            }
                            Bundle bundle3 = fragment.mSavedFragmentState;
                            fragment.performActivityCreated(bundle3 != null ? bundle3.getBundle("savedInstanceState") : null);
                            ro0Var.m8864(false);
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                f m23003 = f.m2300(viewGroup3, fragment.getParentFragmentManager());
                                int visibility = fragment.mView.getVisibility();
                                if (visibility == 0) {
                                    i3 = 2;
                                } else if (visibility == 4) {
                                    i3 = 4;
                                } else if (visibility != 8) {
                                    throw new IllegalArgumentException("Unknown visibility " + visibility);
                                }
                                if (FragmentManager.isLoggingEnabled(2)) {
                                    Objects.toString(fragment);
                                }
                                m23003.m2307(i3, 2, this);
                            }
                            fragment.mState = 4;
                            break;
                        case 5:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                Objects.toString(fragment);
                            }
                            fragment.performStart();
                            ro0Var.m8854(false);
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            m2322();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.f1183 = false;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m2328(ClassLoader classLoader) {
        Fragment fragment = this.f1186;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (fragment.mSavedFragmentState.getBundle("savedInstanceState") == null) {
                fragment.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
            }
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) fragment.mSavedFragmentState.getParcelable("state");
            if (fragmentState != null) {
                fragment.mTargetWho = fragmentState.f1131;
                fragment.mTargetRequestCode = fragmentState.f1133;
                Boolean bool = fragment.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment.mUserVisibleHint = bool.booleanValue();
                    fragment.mSavedUserVisibleHint = null;
                } else {
                    fragment.mUserVisibleHint = fragmentState.f1134;
                }
            }
            if (fragment.mUserVisibleHint) {
                return;
            }
            fragment.mDeferStart = true;
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m2329() {
        boolean isLoggingEnabled = FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.f1186;
        if (isLoggingEnabled) {
            Objects.toString(fragment);
        }
        fragment.performDetach();
        this.f1185.m8856(false);
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (!fragment.mRemoving || fragment.isInBackStack()) {
            u uVar = this.f1184.f1187;
            if (!(uVar.f1180.containsKey(fragment.mWho) ? uVar.f1175 ? uVar.f1176 : true ^ uVar.f1178 : true)) {
                return;
            }
        }
        if (FragmentManager.isLoggingEnabled(3)) {
            Objects.toString(fragment);
        }
        fragment.initState();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m2330() {
        Fragment fragment = this.f1186;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.isLoggingEnabled(3)) {
                Objects.toString(fragment);
            }
            Bundle bundle = fragment.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            fragment.performCreateView(fragment.performGetLayoutInflater(bundle2), null, bundle2);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                fragment.performViewCreated();
                this.f1185.m8852(false);
                fragment.mState = 2;
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2331() {
        boolean isLoggingEnabled = FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.f1186;
        if (isLoggingEnabled) {
            Objects.toString(fragment);
        }
        Fragment fragment2 = fragment.mTarget;
        w wVar = this.f1184;
        v vVar = null;
        if (fragment2 != null) {
            v vVar2 = (v) wVar.f1188.get(fragment2.mWho);
            if (vVar2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(fragment);
                Fragment fragment3 = fragment.mTarget;
                sb.append(" declared target fragment ");
                sb.append(fragment3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            fragment.mTargetWho = fragment.mTarget.mWho;
            fragment.mTarget = null;
            vVar = vVar2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (vVar = (v) wVar.f1188.get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(fragment);
                sb2.append(" declared target fragment ");
                jk.m6318(vs1.m9757(sb2, fragment.mTargetWho, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (vVar != null) {
            vVar.m2327();
        }
        fragment.mHost = fragment.mFragmentManager.getHost();
        fragment.mParentFragment = fragment.mFragmentManager.getParent();
        ro0 ro0Var = this.f1185;
        ro0Var.m8861(false);
        fragment.performAttach();
        ro0Var.m8863(false);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2332() {
        int i2;
        View view;
        View view2;
        Fragment fragment = this.f1186;
        Fragment findViewFragment = FragmentManager.findViewFragment(fragment.mContainer);
        Fragment parentFragment = fragment.getParentFragment();
        if (findViewFragment != null && !findViewFragment.equals(parentFragment)) {
            int i3 = fragment.mContainerId;
            jp0 jp0Var = kp0.f8494;
            StringBuilder sb = new StringBuilder("Attempting to nest fragment ");
            sb.append(fragment);
            sb.append(" within the view of parent fragment ");
            sb.append(findViewFragment);
            sb.append(" via container with ID ");
            kp0.m6566(new h93(fragment, vs1.m9731(sb, i3, " without using parent's childFragmentManager")));
            kp0.m6567(fragment).getClass();
        }
        ArrayList arrayList = this.f1184.f1189;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            int indexOf = arrayList.indexOf(fragment);
            int i4 = indexOf - 1;
            while (true) {
                if (i4 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        Fragment fragment2 = (Fragment) arrayList.get(indexOf);
                        if (fragment2.mContainer == viewGroup && (view = fragment2.mView) != null) {
                            i2 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    Fragment fragment3 = (Fragment) arrayList.get(i4);
                    if (fragment3.mContainer == viewGroup && (view2 = fragment3.mView) != null) {
                        i2 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i4--;
                }
            }
        }
        i2 = -1;
        fragment.mContainer.addView(fragment.mView, i2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m2333() {
        Object obj;
        Fragment fragment = this.f1186;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int i2 = this.f1182;
        int ordinal = fragment.mMaxState.ordinal();
        if (ordinal == 1) {
            i2 = Math.min(i2, 0);
        } else if (ordinal == 2) {
            i2 = Math.min(i2, 1);
        } else if (ordinal == 3) {
            i2 = Math.min(i2, 5);
        } else if (ordinal != 4) {
            i2 = Math.min(i2, -1);
        }
        if (fragment.mFromLayout) {
            boolean z = fragment.mInLayout;
            int i3 = this.f1182;
            if (z) {
                i2 = Math.max(i3, 2);
                View view = fragment.mView;
                if (view != null && view.getParent() == null) {
                    i2 = 2;
                }
            } else {
                i2 = i3 < 4 ? Math.min(i2, fragment.mState) : Math.min(i2, 1);
            }
        }
        if (!fragment.mAdded) {
            i2 = Math.min(i2, 1);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            f m2300 = f.m2300(viewGroup, fragment.getParentFragmentManager());
            z m2303 = m2300.m2303(fragment);
            int i4 = m2303 != null ? m2303.f1202 : 0;
            Iterator it = m2300.f1158.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                z zVar = (z) obj;
                if (y21.m9980(zVar.f1204, fragment) && !zVar.f1198) {
                    break;
                }
            }
            z zVar2 = (z) obj;
            r4 = zVar2 != null ? zVar2.f1202 : 0;
            int i5 = i4 == 0 ? -1 : ng2.f10247[vs1.m9748(i4)];
            if (i5 != -1 && i5 != 1) {
                r4 = i4;
            }
        }
        if (r4 == 2) {
            i2 = Math.min(i2, 6);
        } else if (r4 == 3) {
            i2 = Math.max(i2, 3);
        } else if (fragment.mRemoving) {
            i2 = fragment.isInBackStack() ? Math.min(i2, 1) : Math.min(i2, -1);
        }
        int min = (!fragment.mDeferStart || fragment.mState >= 5) ? i2 : Math.min(i2, 4);
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        return min;
    }
}
