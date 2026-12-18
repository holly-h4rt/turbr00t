package i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.internal.ViewUtils;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class v7 extends FragmentActivity implements x7 {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private b8 mDelegate;
    private Resources mResources;

    public v7() {
        getSavedStateRegistry().m6743(DELEGATE_TAG, new t7(this));
        addOnContextAvailableListener(new u7(this));
    }

    @Override // i.tt, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        getDelegate().mo3705(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        n8 n8Var = (n8) getDelegate();
        n8Var.f10071 = true;
        int i2 = n8Var.f10065;
        if (i2 == -100) {
            i2 = b8.f3058;
        }
        int m7502 = n8Var.m7502(context, i2);
        int i3 = 0;
        if (b8.m3692(context) && b8.m3692(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (b8.f3062) {
                    fb1 fb1Var = b8.f3060;
                    if (fb1Var == null) {
                        fb1 fb1Var2 = b8.f3059;
                        if (fb1Var2 == null) {
                            fb1Var2 = fb1.m5332(e10.m5043(context));
                            b8.f3059 = fb1Var2;
                        }
                        if (!fb1Var2.f5483.f6089.isEmpty()) {
                            b8.f3060 = b8.f3059;
                        }
                    } else if (!fb1Var.equals(b8.f3059)) {
                        fb1 fb1Var3 = b8.f3060;
                        b8.f3059 = fb1Var3;
                        e10.m5038(context, fb1Var3.f5483.f6089.toLanguageTags());
                    }
                }
            } else if (!b8.f3055) {
                b8.f3057.execute(new y7(context, i3));
            }
        }
        fb1 m7494 = n8.m7494(context);
        Configuration configuration = null;
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(n8.m7495(context, m7502, m7494, null, false));
            } catch (IllegalStateException unused) {
            }
            super.attachBaseContext(context);
        }
        if (context instanceof ax) {
            try {
                ((ax) context).m3558(n8.m7495(context, m7502, m7494, null, false));
            } catch (IllegalStateException unused2) {
            }
            super.attachBaseContext(context);
        }
        if (n8.f10045) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (!configuration3.equals(configuration4)) {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configuration3.diff(configuration4) != 0) {
                    float f = configuration3.fontScale;
                    float f2 = configuration4.fontScale;
                    if (f != f2) {
                        configuration.fontScale = f2;
                    }
                    int i4 = configuration3.mcc;
                    int i5 = configuration4.mcc;
                    if (i4 != i5) {
                        configuration.mcc = i5;
                    }
                    int i6 = configuration3.mnc;
                    int i7 = configuration4.mnc;
                    if (i6 != i7) {
                        configuration.mnc = i7;
                    }
                    LocaleList locales = configuration3.getLocales();
                    LocaleList locales2 = configuration4.getLocales();
                    if (!locales.equals(locales2)) {
                        configuration.setLocales(locales2);
                        configuration.locale = configuration4.locale;
                    }
                    int i8 = configuration3.touchscreen;
                    int i9 = configuration4.touchscreen;
                    if (i8 != i9) {
                        configuration.touchscreen = i9;
                    }
                    int i10 = configuration3.keyboard;
                    int i11 = configuration4.keyboard;
                    if (i10 != i11) {
                        configuration.keyboard = i11;
                    }
                    int i12 = configuration3.keyboardHidden;
                    int i13 = configuration4.keyboardHidden;
                    if (i12 != i13) {
                        configuration.keyboardHidden = i13;
                    }
                    int i14 = configuration3.navigation;
                    int i15 = configuration4.navigation;
                    if (i14 != i15) {
                        configuration.navigation = i15;
                    }
                    int i16 = configuration3.navigationHidden;
                    int i17 = configuration4.navigationHidden;
                    if (i16 != i17) {
                        configuration.navigationHidden = i17;
                    }
                    int i18 = configuration3.orientation;
                    int i19 = configuration4.orientation;
                    if (i18 != i19) {
                        configuration.orientation = i19;
                    }
                    int i20 = configuration3.screenLayout & 15;
                    int i21 = configuration4.screenLayout & 15;
                    if (i20 != i21) {
                        configuration.screenLayout |= i21;
                    }
                    int i22 = configuration3.screenLayout & 192;
                    int i23 = configuration4.screenLayout & 192;
                    if (i22 != i23) {
                        configuration.screenLayout |= i23;
                    }
                    int i24 = configuration3.screenLayout & 48;
                    int i25 = configuration4.screenLayout & 48;
                    if (i24 != i25) {
                        configuration.screenLayout |= i25;
                    }
                    int i26 = configuration3.screenLayout & ViewUtils.EDGE_TO_EDGE_FLAGS;
                    int i27 = configuration4.screenLayout & ViewUtils.EDGE_TO_EDGE_FLAGS;
                    if (i26 != i27) {
                        configuration.screenLayout |= i27;
                    }
                    pe2.m8193(configuration3, configuration4, configuration);
                    int i28 = configuration3.uiMode & 15;
                    int i29 = configuration4.uiMode & 15;
                    if (i28 != i29) {
                        configuration.uiMode |= i29;
                    }
                    int i30 = configuration3.uiMode & 48;
                    int i31 = configuration4.uiMode & 48;
                    if (i30 != i31) {
                        configuration.uiMode |= i31;
                    }
                    int i32 = configuration3.screenWidthDp;
                    int i33 = configuration4.screenWidthDp;
                    if (i32 != i33) {
                        configuration.screenWidthDp = i33;
                    }
                    int i34 = configuration3.screenHeightDp;
                    int i35 = configuration4.screenHeightDp;
                    if (i34 != i35) {
                        configuration.screenHeightDp = i35;
                    }
                    int i36 = configuration3.smallestScreenWidthDp;
                    int i37 = configuration4.smallestScreenWidthDp;
                    if (i36 != i37) {
                        configuration.smallestScreenWidthDp = i37;
                    }
                    int i38 = configuration3.densityDpi;
                    int i39 = configuration4.densityDpi;
                    if (i38 != i39) {
                        configuration.densityDpi = i39;
                    }
                }
            }
            Configuration m7495 = n8.m7495(context, m7502, m7494, configuration, true);
            ax axVar = new ax(context, 2132017897);
            axVar.m3558(m7495);
            try {
                if (context.getTheme() != null) {
                    n7.m7475(axVar.getTheme());
                }
            } catch (NullPointerException unused3) {
            }
            context = axVar;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        b2 supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.mo3600()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // i.st, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        b2 supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.mo3596(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i2) {
        n8 n8Var = (n8) getDelegate();
        n8Var.m7512();
        return (T) n8Var.f10058.findViewById(i2);
    }

    public b8 getDelegate() {
        b8 b8Var = this.mDelegate;
        if (b8Var != null) {
            return b8Var;
        }
        Boolean bool = b8.f3054;
        n8 n8Var = new n8(this, null, this, this);
        this.mDelegate = n8Var;
        return n8Var;
    }

    public d2 getDrawerToggleDelegate() {
        n8 n8Var = (n8) getDelegate();
        n8Var.getClass();
        return new d8(n8Var, 1);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        n8 n8Var = (n8) getDelegate();
        ik2 ik2Var = n8Var.O;
        if (ik2Var == null) {
            n8Var.m7504();
            b2 b2Var = n8Var.f10060;
            ik2Var = new ik2(b2Var != null ? b2Var.mo3420() : n8Var.f10057);
            n8Var.O = ik2Var;
        }
        return ik2Var;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = this.mResources;
        return resources == null ? super.getResources() : resources;
    }

    public b2 getSupportActionBar() {
        n8 n8Var = (n8) getDelegate();
        n8Var.m7504();
        return n8Var.f10060;
    }

    public Intent getSupportParentActivityIntent() {
        return qk0.m8573(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().mo3706();
    }

    @Override // i.tt, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getDelegate().mo3699(configuration);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(fm2 fm2Var) {
        ArrayList arrayList = fm2Var.f5673;
        v7 v7Var = fm2Var.f5674;
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = qk0.m8573(this);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(v7Var.getPackageManager());
            }
            int size = arrayList.size();
            try {
                for (Intent m8571 = qk0.m8571(v7Var, component); m8571 != null; m8571 = qk0.m8571(v7Var, m8571.getComponent())) {
                    arrayList.add(size, m8571);
                }
                arrayList.add(supportParentActivityIntent);
            } catch (PackageManager.NameNotFoundException e) {
                throw new IllegalArgumentException(e);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getDelegate().mo3703();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        return super.onKeyDown(i2, keyEvent);
    }

    public void onLocalesChanged(fb1 fb1Var) {
    }

    @Override // androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        b2 supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.mo3419() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i2, Menu menu) {
        return super.onMenuOpened(i2, menu);
    }

    public void onNightModeChanged(int i2) {
    }

    @Override // i.tt, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i2, Menu menu) {
        super.onPanelClosed(i2, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((n8) getDelegate()).m7512();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        n8 n8Var = (n8) getDelegate();
        n8Var.m7504();
        b2 b2Var = n8Var.f10060;
        if (b2Var != null) {
            b2Var.mo3429(true);
        }
    }

    public void onPrepareSupportNavigateUpTaskStack(fm2 fm2Var) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ((n8) getDelegate()).m7498(true, false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        n8 n8Var = (n8) getDelegate();
        n8Var.m7504();
        b2 b2Var = n8Var.f10060;
        if (b2Var != null) {
            b2Var.mo3429(false);
        }
    }

    @Override // i.x7
    public void onSupportActionModeFinished(j2 j2Var) {
    }

    @Override // i.x7
    public void onSupportActionModeStarted(j2 j2Var) {
    }

    public void onSupportContentChanged() {
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (supportShouldUpRecreateTask(supportParentActivityIntent)) {
            fm2 fm2Var = new fm2(this);
            onCreateSupportNavigateUpTaskStack(fm2Var);
            onPrepareSupportNavigateUpTaskStack(fm2Var);
            ArrayList arrayList = fm2Var.f5673;
            if (arrayList.isEmpty()) {
                jk.m6318("No intents added to TaskStackBuilder; cannot startActivities");
                return false;
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            v7 v7Var = fm2Var.f5674;
            if (!ContextCompat.startActivities(v7Var, intentArr, null)) {
                Intent intent = new Intent(intentArr[intentArr.length - 1]);
                intent.addFlags(268435456);
                v7Var.startActivity(intent);
            }
            try {
                finishAffinity();
            } catch (IllegalStateException unused) {
                finish();
            }
        } else {
            supportNavigateUpTo(supportParentActivityIntent);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i2) {
        super.onTitleChanged(charSequence, i2);
        getDelegate().mo3695(charSequence);
    }

    @Override // i.x7
    public j2 onWindowStartingSupportActionMode(i2 i2Var) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        b2 supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.mo3597()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // i.tt, android.app.Activity
    public void setContentView(int i2) {
        initializeViewTreeOwners();
        getDelegate().mo3702(i2);
    }

    @Override // i.tt, android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        getDelegate().mo3696(view);
    }

    @Override // i.tt, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        getDelegate().mo3697(view, layoutParams);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        getDelegate().mo3694(toolbar);
    }

    public void setSupportProgress(int i2) {
    }

    public void setSupportProgressBarIndeterminate(boolean z) {
    }

    public void setSupportProgressBarIndeterminateVisibility(boolean z) {
    }

    public void setSupportProgressBarVisibility(boolean z) {
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i2) {
        super.setTheme(i2);
        ((n8) getDelegate()).f10094 = i2;
    }

    public j2 startSupportActionMode(i2 i2Var) {
        return getDelegate().mo3698(i2Var);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void supportInvalidateOptionsMenu() {
        getDelegate().mo3706();
    }

    public void supportNavigateUpTo(Intent intent) {
        navigateUpTo(intent);
    }

    public boolean supportRequestWindowFeature(int i2) {
        return getDelegate().mo3701(i2);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return shouldUpRecreateTask(intent);
    }
}
