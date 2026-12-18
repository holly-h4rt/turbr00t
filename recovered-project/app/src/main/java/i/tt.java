package i;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.turbr00t.idm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class tt extends st implements z63, zs0, ob2, es1, f3, gs1, os1, ks1, ls1, vk1 {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final lt Companion = new Object();
    private y63 _viewModelStore;
    private final e3 activityResultRegistry;
    private int contentLayoutId;
    private final xw contextAwareHelper;
    private final s71 defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;
    private final s71 fullyDrawnReporter$delegate;
    private final yk1 menuHostHelper;
    private final AtomicInteger nextLocalRequestCode;
    private final s71 onBackPressedDispatcher$delegate;
    private final CopyOnWriteArrayList<ow> onConfigurationChangedListeners;
    private final CopyOnWriteArrayList<ow> onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<ow> onNewIntentListeners;
    private final CopyOnWriteArrayList<ow> onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<ow> onTrimMemoryListeners;
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;
    private final ot reportFullyDrawnExecutor;
    private final mb2 savedStateRegistryController;

    public tt() {
        this.contextAwareHelper = new xw();
        int i2 = 0;
        this.menuHostHelper = new yk1(new et(this, i2));
        nb2 nb2Var = new nb2(this, new ga(this, 10));
        this.savedStateRegistryController = new mb2(nb2Var);
        this.reportFullyDrawnExecutor = new pt(this);
        this.fullyDrawnReporter$delegate = new al2(new rt(this, 2));
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new qt(this);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        if (getLifecycle() == null) {
            jk.m6318("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        getLifecycle().mo5099(new ft(this, i2));
        int i3 = 1;
        getLifecycle().mo5099(new ft(this, i3));
        getLifecycle().mo5099(new v22(this, i3));
        nb2Var.m7526();
        qk0.m8557(this);
        getSavedStateRegistry().m6743(ACTIVITY_RESULT_TAG, new gt(this, i2));
        addOnContextAvailableListener(new ht(this, i2));
        this.defaultViewModelProviderFactory$delegate = new al2(new rt(this, i2));
        this.onBackPressedDispatcher$delegate = new al2(new rt(this, 3));
    }

    public tt(int i2) {
        this();
        this.contentLayoutId = i2;
    }

    public static final void access$ensureViewModelStore(tt ttVar) {
        if (ttVar._viewModelStore == null) {
            nt ntVar = (nt) ttVar.getLastNonConfigurationInstance();
            if (ntVar != null) {
                ttVar._viewModelStore = ntVar.f10358;
            }
            if (ttVar._viewModelStore == null) {
                ttVar._viewModelStore = new y63();
            }
        }
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m9388(tt ttVar, k81 k81Var, c81 c81Var) {
        if (c81Var == c81.ON_DESTROY) {
            ttVar.contextAwareHelper.f16422 = null;
            if (!ttVar.isChangingConfigurations()) {
                ttVar.getViewModelStore().m10052();
            }
            pt ptVar = (pt) ttVar.reportFullyDrawnExecutor;
            tt ttVar2 = ptVar.f11815;
            ttVar2.getWindow().getDecorView().removeCallbacks(ptVar);
            ttVar2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(ptVar);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9389(tt ttVar, Context context) {
        context.getClass();
        Bundle m6742 = ttVar.getSavedStateRegistry().m6742(ACTIVITY_RESULT_TAG);
        if (m6742 != null) {
            e3 e3Var = ttVar.activityResultRegistry;
            LinkedHashMap linkedHashMap = e3Var.f4816;
            LinkedHashMap linkedHashMap2 = e3Var.f4817;
            Bundle bundle = e3Var.f4815;
            ArrayList<Integer> integerArrayList = m6742.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = m6742.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = m6742.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                e3Var.f4814.addAll(stringArrayList2);
            }
            Bundle bundle2 = m6742.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                String str = stringArrayList.get(i2);
                if (linkedHashMap.containsKey(str)) {
                    Integer num = (Integer) linkedHashMap.remove(str);
                    if (bundle.containsKey(str)) {
                        continue;
                    } else {
                        if (linkedHashMap2 instanceof t61) {
                            uv2.m9590(linkedHashMap2, "kotlin.collections.MutableMap");
                            throw null;
                        }
                        linkedHashMap2.remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i2);
                num2.getClass();
                int intValue = num2.intValue();
                String str2 = stringArrayList.get(i2);
                str2.getClass();
                String str3 = str2;
                linkedHashMap2.put(Integer.valueOf(intValue), str3);
                e3Var.f4816.put(str3, Integer.valueOf(intValue));
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static Bundle m9390(tt ttVar) {
        Bundle bundle = new Bundle();
        e3 e3Var = ttVar.activityResultRegistry;
        e3Var.getClass();
        LinkedHashMap linkedHashMap = e3Var.f4816;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(e3Var.f4814));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(e3Var.f4815));
        return bundle;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        ot otVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((pt) otVar).m8246(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // i.vk1
    public void addMenuProvider(il1 il1Var) {
        il1Var.getClass();
        yk1 yk1Var = this.menuHostHelper;
        yk1Var.f16820.add(il1Var);
        yk1Var.f16821.run();
    }

    public void addMenuProvider(il1 il1Var, k81 k81Var) {
        il1Var.getClass();
        k81Var.getClass();
        this.menuHostHelper.m10146(il1Var, k81Var);
    }

    public void addMenuProvider(il1 il1Var, k81 k81Var, d81 d81Var) {
        il1Var.getClass();
        k81Var.getClass();
        d81Var.getClass();
        this.menuHostHelper.m10145(il1Var, k81Var, d81Var);
    }

    @Override // i.gs1
    public final void addOnConfigurationChangedListener(ow owVar) {
        owVar.getClass();
        this.onConfigurationChangedListeners.add(owVar);
    }

    public final void addOnContextAvailableListener(is1 is1Var) {
        is1Var.getClass();
        xw xwVar = this.contextAwareHelper;
        xwVar.getClass();
        tt ttVar = xwVar.f16422;
        if (ttVar != null) {
            is1Var.mo5929(ttVar);
        }
        xwVar.f16423.add(is1Var);
    }

    @Override // i.ks1
    public final void addOnMultiWindowModeChangedListener(ow owVar) {
        owVar.getClass();
        this.onMultiWindowModeChangedListeners.add(owVar);
    }

    public final void addOnNewIntentListener(ow owVar) {
        owVar.getClass();
        this.onNewIntentListeners.add(owVar);
    }

    @Override // i.ls1
    public final void addOnPictureInPictureModeChangedListener(ow owVar) {
        owVar.getClass();
        this.onPictureInPictureModeChangedListeners.add(owVar);
    }

    @Override // i.os1
    public final void addOnTrimMemoryListener(ow owVar) {
        owVar.getClass();
        this.onTrimMemoryListeners.add(owVar);
    }

    public final void addOnUserLeaveHintListener(Runnable runnable) {
        runnable.getClass();
        this.onUserLeaveHintListeners.add(runnable);
    }

    @Override // i.f3
    public final e3 getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // i.zs0
    public jy getDefaultViewModelCreationExtras() {
        on1 on1Var = new on1(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = on1Var.f8038;
        if (application != null) {
            Application application2 = getApplication();
            application2.getClass();
            linkedHashMap.put(v63.f15030, application2);
        }
        linkedHashMap.put(qk0.f12351, this);
        linkedHashMap.put(qk0.f12352, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(qk0.f12347, extras);
        }
        return on1Var;
    }

    @Override // i.zs0
    public w63 getDefaultViewModelProviderFactory() {
        return (w63) this.defaultViewModelProviderFactory$delegate.getValue();
    }

    public kq0 getFullyDrawnReporter() {
        return (kq0) this.fullyDrawnReporter$delegate.getValue();
    }

    public Object getLastCustomNonConfigurationInstance() {
        nt ntVar = (nt) getLastNonConfigurationInstance();
        if (ntVar != null) {
            return ntVar.f10359;
        }
        return null;
    }

    @Override // i.st, i.k81
    public e81 getLifecycle() {
        return super.getLifecycle();
    }

    @Override // i.es1
    public final ds1 getOnBackPressedDispatcher() {
        return (ds1) this.onBackPressedDispatcher$delegate.getValue();
    }

    @Override // i.ob2
    public final lb2 getSavedStateRegistry() {
        return this.savedStateRegistryController.f9543;
    }

    @Override // i.z63
    public y63 getViewModelStore() {
        if (getApplication() == null) {
            jk.m6318("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        y63 y63Var = this._viewModelStore;
        if (y63Var != null) {
            return y63Var;
        }
        nt ntVar = (nt) getLastNonConfigurationInstance();
        if (ntVar != null) {
            this._viewModelStore = ntVar.f10358;
        }
        y63 y63Var2 = this._viewModelStore;
        if (y63Var2 != null) {
            return y63Var2;
        }
        y63 y63Var3 = new y63();
        this._viewModelStore = y63Var3;
        return y63Var3;
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        if (this.activityResultRegistry.m5068(i2, i3, intent)) {
            return;
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        getOnBackPressedDispatcher().m4914();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator<ow> it = this.onConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.m7208(bundle);
        xw xwVar = this.contextAwareHelper;
        xwVar.getClass();
        xwVar.f16422 = this;
        Iterator it = xwVar.f16423.iterator();
        while (it.hasNext()) {
            ((is1) it.next()).mo5929(this);
        }
        super.onCreate(bundle);
        int i2 = x42.f16085;
        v42.m9607(this);
        int i3 = this.contentLayoutId;
        if (i3 != 0) {
            setContentView(i3);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i2, Menu menu) {
        menu.getClass();
        if (i2 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i2, menu);
        yk1 yk1Var = this.menuHostHelper;
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = yk1Var.f16820.iterator();
        while (it.hasNext()) {
            ((to0) ((il1) it.next())).f14201.dispatchCreateOptionsMenu(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 0) {
            return this.menuHostHelper.m10147(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<ow> it = this.onMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new nn1(z));
        }
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<ow> it = this.onMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new nn1(z));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator<ow> it = this.onNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i2, Menu menu) {
        menu.getClass();
        Iterator it = this.menuHostHelper.f16820.iterator();
        while (it.hasNext()) {
            ((to0) ((il1) it.next())).f14201.dispatchOptionsMenuClosed(menu);
        }
        super.onPanelClosed(i2, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<ow> it = this.onPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new iv1(z));
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<ow> it = this.onPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new iv1(z));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i2, View view, Menu menu) {
        menu.getClass();
        if (i2 != 0) {
            return true;
        }
        super.onPreparePanel(i2, view, menu);
        Iterator it = this.menuHostHelper.f16820.iterator();
        while (it.hasNext()) {
            ((to0) ((il1) it.next())).f14201.dispatchPrepareOptionsMenu(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.activityResultRegistry.m5068(i2, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, i.nt] */
    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        nt ntVar;
        Object onRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        y63 y63Var = this._viewModelStore;
        if (y63Var == null && (ntVar = (nt) getLastNonConfigurationInstance()) != null) {
            y63Var = ntVar.f10358;
        }
        if (y63Var == null && onRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        ?? obj = new Object();
        obj.f10359 = onRetainCustomNonConfigurationInstance;
        obj.f10358 = y63Var;
        return obj;
    }

    @Override // i.st, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        if (getLifecycle() instanceof n81) {
            e81 lifecycle = getLifecycle();
            lifecycle.getClass();
            n81 n81Var = (n81) lifecycle;
            n81Var.m7518("setCurrentState");
            n81Var.m7517(d81.f4276);
        }
        super.onSaveInstanceState(bundle);
        this.savedStateRegistryController.m7207(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        Iterator<ow> it = this.onTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i2));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.f16422;
    }

    public final <I, O> x2 registerForActivityResult(v2 v2Var, e3 e3Var, u2 u2Var) {
        v2Var.getClass();
        e3Var.getClass();
        u2Var.getClass();
        return e3Var.m5066("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, v2Var, u2Var);
    }

    public final <I, O> x2 registerForActivityResult(v2 v2Var, u2 u2Var) {
        v2Var.getClass();
        u2Var.getClass();
        return registerForActivityResult(v2Var, this.activityResultRegistry, u2Var);
    }

    @Override // i.vk1
    public void removeMenuProvider(il1 il1Var) {
        il1Var.getClass();
        this.menuHostHelper.m10144(il1Var);
    }

    @Override // i.gs1
    public final void removeOnConfigurationChangedListener(ow owVar) {
        owVar.getClass();
        this.onConfigurationChangedListeners.remove(owVar);
    }

    public final void removeOnContextAvailableListener(is1 is1Var) {
        is1Var.getClass();
        xw xwVar = this.contextAwareHelper;
        xwVar.getClass();
        xwVar.f16423.remove(is1Var);
    }

    @Override // i.ks1
    public final void removeOnMultiWindowModeChangedListener(ow owVar) {
        owVar.getClass();
        this.onMultiWindowModeChangedListeners.remove(owVar);
    }

    public final void removeOnNewIntentListener(ow owVar) {
        owVar.getClass();
        this.onNewIntentListeners.remove(owVar);
    }

    @Override // i.ls1
    public final void removeOnPictureInPictureModeChangedListener(ow owVar) {
        owVar.getClass();
        this.onPictureInPictureModeChangedListeners.remove(owVar);
    }

    @Override // i.os1
    public final void removeOnTrimMemoryListener(ow owVar) {
        owVar.getClass();
        this.onTrimMemoryListeners.remove(owVar);
    }

    public final void removeOnUserLeaveHintListener(Runnable runnable) {
        runnable.getClass();
        this.onUserLeaveHintListeners.remove(runnable);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (ji.m6290()) {
                Trace.beginSection(ji.m6280("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            kq0 fullyDrawnReporter = getFullyDrawnReporter();
            synchronized (fullyDrawnReporter.f8508) {
                fullyDrawnReporter.f8507 = true;
                Iterator it = fullyDrawnReporter.f8509.iterator();
                while (it.hasNext()) {
                    ((lq0) it.next()).invoke();
                }
                fullyDrawnReporter.f8509.clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i2) {
        initializeViewTreeOwners();
        ot otVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((pt) otVar).m8246(decorView);
        super.setContentView(i2);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        ot otVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((pt) otVar).m8246(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        ot otVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((pt) otVar).m8246(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i2) {
        intent.getClass();
        super.startActivityForResult(intent, i2);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i2, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }
}
