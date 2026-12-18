package androidx.fragment.app;

import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import i.c81;
import i.d81;
import i.gt;
import i.ht;
import i.n81;
import i.no0;
import i.ow;
import i.tt;
import i.wd2;
import i.xa1;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FragmentActivity extends tt {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final n81 mFragmentLifecycleRegistry;
    final no0 mFragments;
    boolean mResumed;
    boolean mStopped;

    public FragmentActivity() {
        this.mFragments = new no0(new m(this));
        this.mFragmentLifecycleRegistry = new n81(this);
        this.mStopped = true;
        init();
    }

    public FragmentActivity(int i2) {
        super(i2);
        this.mFragments = new no0(new m(this));
        this.mFragmentLifecycleRegistry = new n81(this);
        this.mStopped = true;
        init();
    }

    private void init() {
        final int i2 = 1;
        getSavedStateRegistry().m6743(LIFECYCLE_TAG, new gt(this, i2));
        final int i3 = 0;
        addOnConfigurationChangedListener(new ow(this) { // from class: i.ko0

            /* renamed from: ۦۖۨ, reason: contains not printable characters */
            public final /* synthetic */ FragmentActivity f8488;

            {
                this.f8488 = this;
            }

            @Override // i.ow
            public final void accept(Object obj) {
                int i4 = i3;
                FragmentActivity fragmentActivity = this.f8488;
                if (i4 != 0) {
                    fragmentActivity.lambda$init$2((Intent) obj);
                } else {
                    fragmentActivity.lambda$init$1((Configuration) obj);
                }
            }
        });
        addOnNewIntentListener(new ow(this) { // from class: i.ko0

            /* renamed from: ۦۖۨ, reason: contains not printable characters */
            public final /* synthetic */ FragmentActivity f8488;

            {
                this.f8488 = this;
            }

            @Override // i.ow
            public final void accept(Object obj) {
                int i4 = i2;
                FragmentActivity fragmentActivity = this.f8488;
                if (i4 != 0) {
                    fragmentActivity.lambda$init$2((Intent) obj);
                } else {
                    fragmentActivity.lambda$init$1((Configuration) obj);
                }
            }
        });
        addOnContextAvailableListener(new ht(this, 1));
    }

    public /* synthetic */ Bundle lambda$init$0() {
        markFragmentsCreated();
        this.mFragmentLifecycleRegistry.m7516(c81.ON_STOP);
        return new Bundle();
    }

    public /* synthetic */ void lambda$init$1(Configuration configuration) {
        this.mFragments.m7559();
    }

    public /* synthetic */ void lambda$init$2(Intent intent) {
        this.mFragments.m7559();
    }

    public void lambda$init$3(Context context) {
        m mVar = this.mFragments.f10328;
        mVar.f11768.attachController(mVar, mVar, null);
    }

    private static boolean markState(FragmentManager fragmentManager, d81 d81Var) {
        boolean z = false;
        for (Fragment fragment : fragmentManager.getFragments()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    z |= markState(fragment.getChildFragmentManager(), d81Var);
                }
                y yVar = fragment.mViewLifecycleOwner;
                d81 d81Var2 = d81.f4275;
                if (yVar != null) {
                    yVar.m2343();
                    if (yVar.f1191.f10101.compareTo(d81Var2) >= 0) {
                        n81 n81Var = fragment.mViewLifecycleOwner.f1191;
                        n81Var.getClass();
                        d81Var.getClass();
                        n81Var.m7518("setCurrentState");
                        n81Var.m7517(d81Var);
                        z = true;
                    }
                }
                if (fragment.mLifecycleRegistry.f10101.compareTo(d81Var2) >= 0) {
                    n81 n81Var2 = fragment.mLifecycleRegistry;
                    n81Var2.getClass();
                    d81Var.getClass();
                    n81Var2.m7518("setCurrentState");
                    n81Var2.m7517(d81Var);
                    z = true;
                }
            }
        }
        return z;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f10328.f11768.getLayoutInflaterFactory().onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                xa1.m9907(this).m10345(str2, printWriter);
            }
            this.mFragments.f10328.f11768.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.f10328.f11768;
    }

    public xa1 getSupportLoaderManager() {
        return xa1.m9907(this);
    }

    public void markFragmentsCreated() {
        do {
        } while (markState(getSupportFragmentManager(), d81.f4276));
    }

    @Override // i.tt, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        this.mFragments.m7559();
        super.onActivityResult(i2, i3, intent);
    }

    public void onAttachFragment(Fragment fragment) {
    }

    @Override // i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.m7516(c81.ON_CREATE);
        this.mFragments.f10328.f11768.dispatchCreate();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f10328.f11768.dispatchDestroy();
        this.mFragmentLifecycleRegistry.m7516(c81.ON_DESTROY);
    }

    @Override // i.tt, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 6) {
            return this.mFragments.f10328.f11768.dispatchContextItemSelected(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f10328.f11768.dispatchPause();
        this.mFragmentLifecycleRegistry.m7516(c81.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // i.tt, android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        this.mFragments.m7559();
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.m7559();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f10328.f11768.execPendingActions(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.m7516(c81.ON_RESUME);
        this.mFragments.f10328.f11768.dispatchResume();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.m7559();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.f10328.f11768.dispatchActivityCreated();
        }
        this.mFragments.f10328.f11768.execPendingActions(true);
        this.mFragmentLifecycleRegistry.m7516(c81.ON_START);
        this.mFragments.f10328.f11768.dispatchStart();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m7559();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.f10328.f11768.dispatchStop();
        this.mFragmentLifecycleRegistry.m7516(c81.ON_STOP);
    }

    public void setEnterSharedElementCallback(wd2 wd2Var) {
        setEnterSharedElementCallback((SharedElementCallback) null);
    }

    public void setExitSharedElementCallback(wd2 wd2Var) {
        setExitSharedElementCallback((SharedElementCallback) null);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i2) {
        startActivityFromFragment(fragment, intent, i2, (Bundle) null);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i2, Bundle bundle) {
        if (i2 == -1) {
            startActivityForResult(intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i2, bundle);
        }
    }

    public void startIntentSenderFromFragment(Fragment fragment, IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        if (i2 == -1) {
            startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        finishAfterTransition();
    }

    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        postponeEnterTransition();
    }

    public void supportStartPostponedEnterTransition() {
        startPostponedEnterTransition();
    }

    public final void validateRequestPermissionsRequestCode(int i2) {
    }
}
