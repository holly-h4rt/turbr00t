package acr.browser.lightning.activity;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.app.IDMContextWrapper;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.preference.PreferenceActivity;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import i.b2;
import i.b8;
import i.c01;
import i.d43;
import i.ik2;
import i.n8;
import i.o01;
import i.rz0;
import i.vw0;
import i.y2;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class AppCompatPreferenceActivity extends PreferenceActivity implements vw0, c01, o01 {
    private static final AtomicBoolean animating = new AtomicBoolean(false);
    static final Class<?>[] constructorSignature = {Context.class, AttributeSet.class};
    private y2 activityResultListener;
    private Boolean darkTheme;
    private b8 mDelegate;
    private final AtomicBoolean disableFinishAnimation = new AtomicBoolean(false);
    protected final AtomicBoolean disableBackPress = new AtomicBoolean(false);
    private boolean destroyed = false;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public class ColorFix implements LayoutInflater.Factory {
        public ColorFix() {
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            Locale locale;
            Object newInstance;
            View view = null;
            try {
                locale = Locale.ROOT;
            } catch (Throwable unused) {
            }
            if (!str.toLowerCase(locale).startsWith("com.rengwuxian.materialedittext")) {
                if (str.toLowerCase(locale).endsWith("textview")) {
                    if (d43.m4567(AppCompatPreferenceActivity.this.getApplicationContext()).m7879(null) != null) {
                        newInstance = context.getClassLoader().loadClass("com.rengwuxian.materialedittext.ETextView").asSubclass(ETextView.class).getConstructor(AppCompatPreferenceActivity.constructorSignature).newInstance(context, attributeSet);
                        view = (View) newInstance;
                    }
                } else if (str.toLowerCase(locale).endsWith("imageview") && d43.m4567(AppCompatPreferenceActivity.this.getApplicationContext()).m7856(null) != null) {
                    newInstance = context.getClassLoader().loadClass("com.rengwuxian.materialedittext.EImageView").asSubclass(EImageView.class).getConstructor(AppCompatPreferenceActivity.constructorSignature).newInstance(context, attributeSet);
                    view = (View) newInstance;
                }
                return view;
            }
            return view;
        }
    }

    private b8 getDelegate() {
        b8 b8Var = this.mDelegate;
        if (b8Var != null) {
            return b8Var;
        }
        Boolean bool = b8.f3054;
        n8 n8Var = new n8(this, null, null, this);
        this.mDelegate = n8Var;
        return n8Var;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().mo3705(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(IDMContextWrapper.wrap(context, d43.m4567(context).f11010));
    }

    @Override // i.c01
    public void close() {
        finish();
    }

    @Override // i.c01
    public Activity getActivity2() {
        return this;
    }

    public y2 getActivityResultListener() {
        return this.activityResultListener;
    }

    public int getActivityTheme(Context context) {
        return isDarkTheme() ? R.style.AppThemeDark : R.style.AppTheme;
    }

    @Override // i.c01
    public View getAnchorView() {
        return findViewById(android.R.id.content);
    }

    public Integer getColorFromAttr(int i2) {
        try {
            TypedValue typedValue = new TypedValue();
            getTheme().resolveAttribute(i2, typedValue, true);
            return Integer.valueOf(typedValue.data);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // i.c01
    public View getDecorView() {
        return getWindow().getDecorView();
    }

    @Override // i.c01
    public View getElevatedAnchorView() {
        return null;
    }

    @Override // i.c01
    public Fragment getFragment() {
        return null;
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

    public Integer getPrimaryColorDark() {
        try {
            return getColorFromAttr(android.R.attr.colorPrimaryDark);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public b2 getSupportActionBar() {
        n8 n8Var = (n8) getDelegate();
        n8Var.m7504();
        return n8Var.f10060;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().mo3706();
    }

    @Override // i.c01
    public boolean isActivityDestroyed() {
        return this.destroyed;
    }

    @Override // i.c01, i.o01
    public boolean isDarkTheme() {
        Boolean bool = this.darkTheme;
        if (bool == null) {
            bool = Boolean.valueOf(d43.m4567(this).m7921());
            this.darkTheme = bool;
        }
        return bool.booleanValue();
    }

    public boolean isDisableBackPress() {
        return this.disableBackPress.get();
    }

    @Override // android.preference.PreferenceActivity
    public void loadHeadersFromResource(int i2, List<PreferenceActivity.Header> list) {
        int i3;
        super.loadHeadersFromResource(i2, list);
        try {
            Integer m7879 = d43.m4567(getApplicationContext()).m7879(null);
            if (m7879 == null && isDarkTheme()) {
                m7879 = Integer.valueOf(ContextCompat.getColor(this, R.color.white));
            }
            if (m7879 != null) {
                for (PreferenceActivity.Header header : list) {
                    if (TextUtils.isEmpty(header.title) && (i3 = header.titleRes) != 0) {
                        header.title = d43.m4384(m7879.intValue(), getString(i3));
                        header.titleRes = 0;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        y2 y2Var = this.activityResultListener;
        if (y2Var != null) {
            y2Var.onActivityResult(i2, i3, intent);
        }
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onBackPressed() {
        if (this.disableBackPress.get()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getDelegate().mo3699(configuration);
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Integer m7872;
        Integer m7883;
        Integer m7857;
        rz0.m9050();
        this.destroyed = false;
        BrowserApp.initApp(getApplication(), getApplicationContext());
        int activityTheme = getActivityTheme(this);
        if (activityTheme != 0) {
            setTheme(activityTheme);
        }
        try {
            this.disableFinishAnimation.set(false);
            Context applicationContext = getApplicationContext();
            if (d43.m4567(applicationContext).m7879(null) != null || d43.m4567(applicationContext).m7861(null) != null || d43.m4567(applicationContext).m7844(null) != null) {
                getLayoutInflater().setFactory(new ColorFix());
            }
        } catch (Exception unused) {
        }
        try {
            Integer m7838 = d43.m4567(getApplicationContext()).m7838(null);
            if (m7838 != null) {
                getWindow().getDecorView().setBackgroundColor(m7838.intValue());
                getListView().setBackgroundColor(m7838.intValue());
            }
        } catch (Throwable unused2) {
        }
        try {
            if (d43.m4567(getApplicationContext()).f11000) {
                getWindow().addFlags(128);
            }
        } catch (Throwable unused3) {
        }
        try {
            m7872 = d43.m4567(getApplicationContext()).m7872(null);
            m7883 = d43.m4567(getApplicationContext()).m7883(null);
            m7857 = d43.m4567(getApplicationContext()).m7857(null);
        } catch (Throwable unused4) {
        }
        if ((m7883 == null || m7883.intValue() == 0) && m7872 == null) {
            Integer primaryColorDark = getPrimaryColorDark();
            int statusBarColor = getWindow().getStatusBarColor();
            if (statusBarColor == 0 && primaryColorDark != null && primaryColorDark.intValue() != 0) {
                statusBarColor = primaryColorDark.intValue();
            }
            m7872 = Integer.valueOf(statusBarColor);
        } else if (m7883 != null && m7883.intValue() != 0) {
            rz0.m9078(this, null, m7883, m7857, true);
            getDelegate().mo3704();
            getDelegate().mo3700();
            super.onCreate(bundle);
        }
        rz0.m9078(this, null, m7872, m7857, true);
        getDelegate().mo3704();
        getDelegate().mo3700();
        super.onCreate(bundle);
    }

    @Override // android.preference.PreferenceActivity, android.app.ListActivity, android.app.Activity
    public void onDestroy() {
        this.destroyed = true;
        super.onDestroy();
        getDelegate().mo3703();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        if (!isFinishing() || this.disableFinishAnimation.get()) {
            return;
        }
        AtomicBoolean atomicBoolean = animating;
        if (atomicBoolean.get()) {
            atomicBoolean.set(false);
        } else {
            if (d43.m4567(getApplicationContext()).f11145 || isTaskRoot()) {
                return;
            }
            overridePendingTransition(R.anim.push_right_in, R.anim.push_right_out);
        }
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((n8) getDelegate()).m7512();
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        n8 n8Var = (n8) getDelegate();
        n8Var.m7504();
        b2 b2Var = n8Var.f10060;
        if (b2Var != null) {
            b2Var.mo3429(true);
        }
    }

    @Override // android.preference.PreferenceActivity, android.app.ListActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        try {
            super.onRestoreInstanceState(bundle);
        } catch (Throwable unused) {
        }
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        try {
            super.onSaveInstanceState(bundle);
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        animating.set(false);
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        n8 n8Var = (n8) getDelegate();
        n8Var.m7504();
        b2 b2Var = n8Var.f10060;
        if (b2Var != null) {
            b2Var.mo3429(false);
        }
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i2) {
        super.onTitleChanged(charSequence, i2);
        getDelegate().mo3695(charSequence);
    }

    @Override // i.vw0
    public void setActivityResultListener(y2 y2Var) {
        this.activityResultListener = y2Var;
    }

    @Override // android.app.Activity
    public void setContentView(int i2) {
        getDelegate().mo3702(i2);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        getDelegate().mo3696(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().mo3697(view, layoutParams);
    }

    @Override // i.c01
    public void setDisableBackPress(boolean z) {
        this.disableBackPress.set(z);
    }

    public void setDisableFinishAnimation(boolean z) {
        this.disableFinishAnimation.set(z);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        getDelegate().mo3694(toolbar);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        super.startActivityForResult(intent, i2, bundle);
        if (d43.m4567(getApplicationContext()).f11145) {
            return;
        }
        animating.set(true);
        overridePendingTransition(R.anim.push_left_in, R.anim.push_left_out);
    }
}
