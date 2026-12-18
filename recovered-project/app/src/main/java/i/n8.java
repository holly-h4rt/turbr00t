package i;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.DecorContentParent;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.ViewUtils;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n8 extends b8 implements rk1, LayoutInflater.Factory2 {
    public ik2 O;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public boolean f10048;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public c8 f10049;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public d8 f10051;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public j2 f10052;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public DecorContentParent f10053;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public d8 f10054;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public ActionBarContextView f10055;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public PopupWindow f10056;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final Context f10057;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public Window f10058;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final Object f10059;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public b2 f10060;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public CharSequence f10061;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public h8 f10062;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final x7 f10063;

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public Configuration f10064;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public final int f10065;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public boolean f10066;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public boolean f10067;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public boolean f10068;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public m8[] f10069;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public boolean f10070;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public boolean f10071;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public m8 f10072;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public boolean f10073;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public boolean f10074;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public boolean f10075;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public boolean f10076;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public boolean f10077;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public boolean f10078;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public boolean f10079;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public TextView f10080;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public ViewGroup f10081;

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public g8 f10082;

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public boolean f10084;

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public s8 f10085;

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public OnBackInvokedDispatcher f10086;

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public Rect f10087;

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public Rect f10088;

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public i8 f10089;

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public boolean f10090;

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public i8 f10091;

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public boolean f10092;

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public int f10093;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public int f10094;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public int f10095;

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public static final df2 f10046 = new df2(0);

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public static final int[] f10047 = {R.attr.windowBackground};

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public static final boolean f10045 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public x73 f10050 = null;

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final c8 f10083 = new c8(this, 0);

    public n8(Context context, Window window, x7 x7Var, Object obj) {
        v7 v7Var = null;
        this.f10065 = -100;
        this.f10057 = context;
        this.f10063 = x7Var;
        this.f10059 = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof v7)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        v7Var = (v7) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (v7Var != null) {
                this.f10065 = ((n8) v7Var.getDelegate()).f10065;
            }
        }
        if (this.f10065 == -100) {
            String name = this.f10059.getClass().getName();
            df2 df2Var = f10046;
            Integer num = (Integer) df2Var.get(name);
            if (num != null) {
                this.f10065 = num.intValue();
                df2Var.remove(this.f10059.getClass().getName());
            }
        }
        if (window != null) {
            m7496(window);
        }
        AppCompatDrawableManager.preload();
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static fb1 m7494(Context context) {
        fb1 fb1Var;
        fb1 fb1Var2;
        if (Build.VERSION.SDK_INT >= 33 || (fb1Var = b8.f3060) == null) {
            return null;
        }
        gb1 gb1Var = fb1Var.f5483;
        fb1 m5332 = fb1.m5332(context.getApplicationContext().getResources().getConfiguration().getLocales().toLanguageTags());
        if (gb1Var.f6089.isEmpty()) {
            fb1Var2 = fb1.f5482;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i2 = 0;
            while (i2 < m5332.f5483.f6089.size() + gb1Var.f6089.size()) {
                int size = gb1Var.f6089.size();
                LocaleList localeList = gb1Var.f6089;
                Locale locale = i2 < size ? localeList.get(i2) : m5332.f5483.f6089.get(i2 - localeList.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i2++;
            }
            fb1Var2 = new fb1(new gb1(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return !fb1Var2.f5483.f6089.isEmpty() ? fb1Var2 : m5332;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static Configuration m7495(Context context, int i2, fb1 fb1Var, Configuration configuration, boolean z) {
        int i3 = i2 != 1 ? i2 != 2 ? z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        if (fb1Var != null) {
            configuration2.setLocales(LocaleList.forLanguageTags(fb1Var.f5483.f6089.toLanguageTags()));
        }
        return configuration2;
    }

    public final k8 O(Context context) {
        i8 i8Var = this.f10091;
        if (i8Var == null) {
            t80 t80Var = t80.f13861;
            if (t80Var == null) {
                Context applicationContext = context.getApplicationContext();
                t80Var = new t80(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                t80.f13861 = t80Var;
            }
            i8Var = new i8(this, t80Var);
            this.f10091 = i8Var;
        }
        return i8Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        s8 s8Var = this.f10085;
        if (s8Var == null) {
            int[] iArr = t02.f13741;
            Context context2 = this.f10057;
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = obtainStyledAttributes.getString(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_viewInflaterClass);
            obtainStyledAttributes.recycle();
            if (string == null) {
                s8Var = new s8();
            } else {
                try {
                    s8Var = (s8) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.f10085 = s8Var;
                } catch (Throwable unused) {
                    s8Var = new s8();
                }
            }
            this.f10085 = s8Var;
        }
        return s8Var.createView(view, str, context, attributeSet, false, false, true, false);
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // i.rk1
    public final boolean onMenuItemSelected(tk1 tk1Var, MenuItem menuItem) {
        m8 m8Var;
        Window.Callback callback = this.f10058.getCallback();
        if (callback == null || this.f10067) {
            return false;
        }
        tk1 rootMenu = tk1Var.getRootMenu();
        m8[] m8VarArr = this.f10069;
        int length = m8VarArr != null ? m8VarArr.length : 0;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                m8Var = m8VarArr[i2];
                if (m8Var != null && m8Var.f9476 == rootMenu) {
                    break;
                }
                i2++;
            } else {
                m8Var = null;
                break;
            }
        }
        if (m8Var != null) {
            return callback.onMenuItemSelected(m8Var.f9478, menuItem);
        }
        return false;
    }

    @Override // i.rk1
    public final void onMenuModeChange(tk1 tk1Var) {
        DecorContentParent decorContentParent = this.f10053;
        if (decorContentParent == null || !decorContentParent.canShowOverflowMenu() || (ViewConfiguration.get(this.f10057).hasPermanentMenuKey() && !this.f10053.isOverflowMenuShowPending())) {
            m8 m7511 = m7511(0);
            m7511.f9465 = true;
            m7515(m7511, false);
            m7506(m7511, null);
            return;
        }
        Window.Callback callback = this.f10058.getCallback();
        if (this.f10053.isOverflowMenuShowing()) {
            this.f10053.hideOverflowMenu();
            if (this.f10067) {
                return;
            }
            callback.onPanelClosed(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, m7511(0).f9476);
            return;
        }
        if (callback == null || this.f10067) {
            return;
        }
        if (this.f10092 && (this.f10093 & 1) != 0) {
            View decorView = this.f10058.getDecorView();
            c8 c8Var = this.f10083;
            decorView.removeCallbacks(c8Var);
            c8Var.run();
        }
        m8 m75112 = m7511(0);
        tk1 tk1Var2 = m75112.f9476;
        if (tk1Var2 == null || m75112.f9469 || !callback.onPreparePanel(0, m75112.f9475, tk1Var2)) {
            return;
        }
        callback.onMenuOpened(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, m75112.f9476);
        this.f10053.showOverflowMenu();
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m7496(Window window) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        g8 g8Var;
        if (this.f10058 == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof h8)) {
                h8 h8Var = new h8(this, callback);
                this.f10062 = h8Var;
                window.setCallback(h8Var);
                TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(this.f10057, (AttributeSet) null, f10047);
                Drawable drawableIfKnown = obtainStyledAttributes.getDrawableIfKnown(0);
                if (drawableIfKnown != null) {
                    window.setBackgroundDrawable(drawableIfKnown);
                }
                obtainStyledAttributes.recycle();
                this.f10058 = window;
                if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f10086) != null) {
                    return;
                }
                if (onBackInvokedDispatcher != null && (g8Var = this.f10082) != null) {
                    c1.m3881(onBackInvokedDispatcher, g8Var);
                    this.f10082 = null;
                }
                Object obj = this.f10059;
                if (obj instanceof Activity) {
                    Activity activity = (Activity) obj;
                    if (activity.getWindow() != null) {
                        this.f10086 = c1.m3891(activity);
                        m7499();
                        return;
                    }
                }
                this.f10086 = null;
                m7499();
                return;
            }
        }
        jk.m6318("AppCompat has already installed itself into the Window");
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m7497(int i2, m8 m8Var, tk1 tk1Var) {
        if (tk1Var == null) {
            if (m8Var == null && i2 >= 0) {
                m8[] m8VarArr = this.f10069;
                if (i2 < m8VarArr.length) {
                    m8Var = m8VarArr[i2];
                }
            }
            if (m8Var != null) {
                tk1Var = m8Var.f9476;
            }
        }
        if ((m8Var == null || m8Var.f9464) && !this.f10067) {
            h8 h8Var = this.f10062;
            Window.Callback callback = this.f10058.getCallback();
            h8Var.getClass();
            try {
                h8Var.f6503 = true;
                callback.onPanelClosed(i2, tk1Var);
            } finally {
                h8Var.f6503 = false;
            }
        }
    }

    @Override // i.b8
    /* renamed from: ۦۖۘ */
    public final void mo3694(Toolbar toolbar) {
        Object obj = this.f10059;
        if (obj instanceof Activity) {
            m7504();
            b2 b2Var = this.f10060;
            if (b2Var instanceof ab3) {
                jk.m6318("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
                return;
            }
            this.O = null;
            if (b2Var != null) {
                b2Var.mo3598();
            }
            this.f10060 = null;
            if (toolbar != null) {
                qq2 qq2Var = new qq2(toolbar, ((Activity) obj).getTitle(), this.f10062);
                this.f10060 = qq2Var;
                this.f10062.f6506 = qq2Var.f12436;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f10062.f6506 = null;
            }
            mo3706();
        }
    }

    @Override // i.b8
    /* renamed from: ۦۖۙ */
    public final void mo3695(CharSequence charSequence) {
        this.f10061 = charSequence;
        DecorContentParent decorContentParent = this.f10053;
        if (decorContentParent != null) {
            decorContentParent.setWindowTitle(charSequence);
            return;
        }
        b2 b2Var = this.f10060;
        if (b2Var != null) {
            b2Var.mo3428(charSequence);
            return;
        }
        TextView textView = this.f10080;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // i.b8
    /* renamed from: ۦۖۚ */
    public final void mo3696(View view) {
        m7512();
        ViewGroup viewGroup = (ViewGroup) this.f10081.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f10062.m5740(this.f10058.getCallback());
    }

    @Override // i.b8
    /* renamed from: ۦۖۛ */
    public final void mo3697(View view, ViewGroup.LayoutParams layoutParams) {
        m7512();
        ViewGroup viewGroup = (ViewGroup) this.f10081.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f10062.m5740(this.f10058.getCallback());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01af  */
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m7498(boolean z, boolean z2) {
        int i2;
        Configuration configuration;
        fb1 m5332;
        int i3;
        boolean z3;
        boolean z4;
        Configuration configuration2;
        int i4;
        Activity activity;
        Activity activity2;
        if (this.f10067) {
            return false;
        }
        int i5 = this.f10065;
        if (i5 == -100) {
            i5 = b8.f3058;
        }
        Context context = this.f10057;
        int m7502 = m7502(context, i5);
        fb1 m7494 = Build.VERSION.SDK_INT < 33 ? m7494(context) : null;
        if (!z2 && m7494 != null) {
            m7494 = fb1.m5332(context.getResources().getConfiguration().getLocales().toLanguageTags());
        }
        Configuration m7495 = m7495(context, m7502, m7494, null, false);
        boolean z5 = this.f10090;
        Object obj = this.f10059;
        if (!z5 && (obj instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i2 = 0;
                configuration = this.f10064;
                if (configuration == null) {
                    configuration = context.getResources().getConfiguration();
                }
                int i6 = configuration.uiMode & 48;
                int i7 = m7495.uiMode & 48;
                fb1 m53322 = fb1.m5332(configuration.getLocales().toLanguageTags());
                m5332 = m7494 != null ? null : fb1.m5332(m7495.getLocales().toLanguageTags());
                i3 = i6 == i7 ? 512 : 0;
                if (m5332 != null && !m53322.equals(m5332)) {
                    i3 |= 8196;
                }
                if (((~i2) & i3) != 0 && z && this.f10071 && ((f10045 || this.f10066) && (obj instanceof Activity))) {
                    activity2 = (Activity) obj;
                    if (!activity2.isChild()) {
                        if (Build.VERSION.SDK_INT >= 31 && (i3 & 8192) != 0) {
                            activity2.getWindow().getDecorView().setLayoutDirection(m7495.getLayoutDirection());
                        }
                        activity2.recreate();
                        z3 = true;
                        if (!z3 && i3 != 0) {
                            z4 = (i2 & i3) != i3;
                            Resources resources = context.getResources();
                            configuration2 = new Configuration(resources.getConfiguration());
                            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i7;
                            if (m5332 != null) {
                                configuration2.setLocales(LocaleList.forLanguageTags(m5332.f5483.f6089.toLanguageTags()));
                            }
                            resources.updateConfiguration(configuration2, null);
                            i4 = this.f10094;
                            if (i4 != 0) {
                                context.setTheme(i4);
                                context.getTheme().applyStyle(this.f10094, true);
                            }
                            if (z4 && (obj instanceof Activity)) {
                                activity = (Activity) obj;
                                if ((activity instanceof k81) ? !(!this.f10066 || this.f10067) : ((n81) ((k81) activity).getLifecycle()).f10101.compareTo(d81.f4276) >= 0) {
                                    activity.onConfigurationChanged(configuration2);
                                    this.f10058.getDecorView().dispatchConfigurationChanged(configuration2);
                                }
                            }
                            z3 = true;
                        }
                        if (z3 && (obj instanceof v7)) {
                            if ((i3 & 512) != 0) {
                                ((v7) obj).onNightModeChanged(m7502);
                            }
                            if ((i3 & 4) != 0) {
                                ((v7) obj).onLocalesChanged(m7494);
                            }
                        }
                        if (m5332 != null) {
                            LocaleList.setDefault(LocaleList.forLanguageTags(fb1.m5332(context.getResources().getConfiguration().getLocales().toLanguageTags()).f5483.f6089.toLanguageTags()));
                        }
                        if (i5 == 0) {
                            O(context).m6483();
                        } else {
                            i8 i8Var = this.f10091;
                            if (i8Var != null) {
                                i8Var.m6484();
                            }
                        }
                        i8 i8Var2 = this.f10089;
                        if (i5 != 3) {
                            if (i8Var2 == null) {
                                return z3;
                            }
                            i8Var2.m6484();
                            return z3;
                        }
                        if (i8Var2 == null) {
                            i8Var2 = new i8(this, context);
                            this.f10089 = i8Var2;
                        }
                        i8Var2.m6483();
                        return z3;
                    }
                }
                z3 = false;
                if (!z3) {
                    if ((i2 & i3) != i3) {
                    }
                    Resources resources2 = context.getResources();
                    configuration2 = new Configuration(resources2.getConfiguration());
                    configuration2.uiMode = (resources2.getConfiguration().uiMode & (-49)) | i7;
                    if (m5332 != null) {
                    }
                    resources2.updateConfiguration(configuration2, null);
                    i4 = this.f10094;
                    if (i4 != 0) {
                    }
                    if (z4) {
                        activity = (Activity) obj;
                        if (activity instanceof k81) {
                            activity.onConfigurationChanged(configuration2);
                            this.f10058.getDecorView().dispatchConfigurationChanged(configuration2);
                        }
                    }
                    z3 = true;
                }
                if (z3) {
                    if ((i3 & 512) != 0) {
                    }
                    if ((i3 & 4) != 0) {
                    }
                }
                if (m5332 != null) {
                }
                if (i5 == 0) {
                }
                i8 i8Var22 = this.f10089;
                if (i5 != 3) {
                }
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), 269221888);
                    if (activityInfo != null) {
                        this.f10095 = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    this.f10095 = 0;
                }
            }
        }
        this.f10090 = true;
        i2 = this.f10095;
        configuration = this.f10064;
        if (configuration == null) {
        }
        int i62 = configuration.uiMode & 48;
        int i72 = m7495.uiMode & 48;
        fb1 m533222 = fb1.m5332(configuration.getLocales().toLanguageTags());
        if (m7494 != null) {
        }
        if (i62 == i72) {
        }
        if (m5332 != null) {
            i3 |= 8196;
        }
        if (((~i2) & i3) != 0) {
            activity2 = (Activity) obj;
            if (!activity2.isChild()) {
            }
        }
        z3 = false;
        if (!z3) {
        }
        if (z3) {
        }
        if (m5332 != null) {
        }
        if (i5 == 0) {
        }
        i8 i8Var222 = this.f10089;
        if (i5 != 3) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0049  */
    /* JADX WARN: Type inference failed for: r9v11, types: [i.ih2, java.lang.Object, i.rk1, i.j2] */
    @Override // i.b8
    /* renamed from: ۦۖ۟ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j2 mo3698(i2 i2Var) {
        j2 j2Var;
        ViewGroup viewGroup;
        j2 j2Var2;
        if (i2Var == null) {
            jk.m6316("ActionMode callback can not be null.");
            return null;
        }
        j2 j2Var3 = this.f10052;
        if (j2Var3 != null) {
            j2Var3.mo6122();
        }
        yy yyVar = new yy(this, i2Var);
        m7504();
        b2 b2Var = this.f10060;
        x7 x7Var = this.f10063;
        if (b2Var != null) {
            j2 mo3432 = b2Var.mo3432(yyVar);
            this.f10052 = mo3432;
            if (mo3432 != null && x7Var != null) {
                x7Var.onSupportActionModeStarted(mo3432);
            }
        }
        if (this.f10052 == null) {
            x73 x73Var = this.f10050;
            if (x73Var != null) {
                x73Var.m9900();
            }
            j2 j2Var4 = this.f10052;
            if (j2Var4 != null) {
                j2Var4.mo6122();
            }
            if (x7Var != null && !this.f10067) {
                try {
                    j2Var = x7Var.onWindowStartingSupportActionMode(yyVar);
                } catch (AbstractMethodError unused) {
                }
                if (j2Var == null) {
                    this.f10052 = j2Var;
                } else {
                    int i2 = 1;
                    if (this.f10055 == null) {
                        if (this.f10078) {
                            TypedValue typedValue = new TypedValue();
                            Context context = this.f10057;
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.turbr00t.idm.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                Resources.Theme newTheme = context.getResources().newTheme();
                                newTheme.setTo(theme);
                                newTheme.applyStyle(typedValue.resourceId, true);
                                ax axVar = new ax(context, 0);
                                axVar.getTheme().setTo(newTheme);
                                context = axVar;
                            }
                            this.f10055 = new ActionBarContextView(context);
                            PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, com.turbr00t.idm.R.attr.actionModePopupWindowStyle);
                            this.f10056 = popupWindow;
                            popupWindow.setWindowLayoutType(2);
                            this.f10056.setContentView(this.f10055);
                            this.f10056.setWidth(-1);
                            context.getTheme().resolveAttribute(com.turbr00t.idm.R.attr.actionBarSize, typedValue, true);
                            this.f10055.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                            this.f10056.setHeight(-2);
                            this.f10049 = new c8(this, i2);
                        } else {
                            ViewStubCompat viewStubCompat = (ViewStubCompat) this.f10081.findViewById(com.turbr00t.idm.R.id.action_mode_bar_stub);
                            if (viewStubCompat != null) {
                                viewStubCompat.setLayoutInflater(LayoutInflater.from(m7510()));
                                this.f10055 = (ActionBarContextView) viewStubCompat.inflate();
                            }
                        }
                    }
                    if (this.f10055 != null) {
                        x73 x73Var2 = this.f10050;
                        if (x73Var2 != null) {
                            x73Var2.m9900();
                        }
                        this.f10055.killMode();
                        Context context2 = this.f10055.getContext();
                        ActionBarContextView actionBarContextView = this.f10055;
                        ?? obj = new Object();
                        obj.f7268 = context2;
                        obj.f7267 = actionBarContextView;
                        obj.f7264 = yyVar;
                        tk1 defaultShowAsAction = new tk1(actionBarContextView.getContext()).setDefaultShowAsAction(1);
                        obj.f7269 = defaultShowAsAction;
                        defaultShowAsAction.setCallback(obj);
                        if (((i2) yyVar.f17017).mo5973(obj, defaultShowAsAction)) {
                            obj.mo6119();
                            this.f10055.initForMode(obj);
                            this.f10052 = obj;
                            boolean z = this.f10048 && (viewGroup = this.f10081) != null && viewGroup.isLaidOut();
                            ActionBarContextView actionBarContextView2 = this.f10055;
                            if (z) {
                                actionBarContextView2.setAlpha(0.0f);
                                x73 m6039 = i63.m6039(this.f10055);
                                m6039.m9901(1.0f);
                                this.f10050 = m6039;
                                m6039.m9895(new f8(this, i2));
                            } else {
                                actionBarContextView2.setAlpha(1.0f);
                                this.f10055.setVisibility(0);
                                if (this.f10055.getParent() instanceof View) {
                                    View view = (View) this.f10055.getParent();
                                    u53 u53Var = i63.f7043;
                                    x53.m9886(view);
                                }
                            }
                            if (this.f10056 != null) {
                                this.f10058.getDecorView().post(this.f10049);
                            }
                        } else {
                            this.f10052 = null;
                        }
                    }
                }
                j2Var2 = this.f10052;
                if (j2Var2 != null && x7Var != null) {
                    x7Var.onSupportActionModeStarted(j2Var2);
                }
                m7499();
                this.f10052 = this.f10052;
            }
            j2Var = null;
            if (j2Var == null) {
            }
            j2Var2 = this.f10052;
            if (j2Var2 != null) {
                x7Var.onSupportActionModeStarted(j2Var2);
            }
            m7499();
            this.f10052 = this.f10052;
        }
        m7499();
        return this.f10052;
    }

    @Override // i.b8
    /* renamed from: ۦۖ۠ */
    public final void mo3699(Configuration configuration) {
        if (this.f10074 && this.f10048) {
            m7504();
            b2 b2Var = this.f10060;
            if (b2Var != null) {
                b2Var.mo3423();
            }
        }
        AppCompatDrawableManager appCompatDrawableManager = AppCompatDrawableManager.get();
        Context context = this.f10057;
        appCompatDrawableManager.onConfigurationChanged(context);
        this.f10064 = new Configuration(context.getResources().getConfiguration());
        m7498(false, false);
    }

    @Override // i.b8
    /* renamed from: ۦۖۡ */
    public final void mo3700() {
        String str;
        this.f10071 = true;
        m7498(false, true);
        m7513();
        Object obj = this.f10059;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    str = qk0.m8572(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                b2 b2Var = this.f10060;
                if (b2Var == null) {
                    this.f10084 = true;
                } else {
                    b2Var.mo3416(true);
                }
            }
            synchronized (b8.f3061) {
                b8.m3693(this);
                b8.f3056.add(new WeakReference(this));
            }
        }
        this.f10064 = new Configuration(this.f10057.getResources().getConfiguration());
        this.f10066 = true;
    }

    @Override // i.b8
    /* renamed from: ۦۖۤ */
    public final boolean mo3701(int i2) {
        if (i2 == 8) {
            i2 = 108;
        } else if (i2 == 9) {
            i2 = 109;
        }
        if (this.f10070 && i2 == 108) {
            return false;
        }
        if (this.f10074 && i2 == 1) {
            this.f10074 = false;
        }
        if (i2 == 1) {
            m7501();
            this.f10070 = true;
        } else if (i2 == 2) {
            m7501();
            this.f10075 = true;
        } else if (i2 == 5) {
            m7501();
            this.f10076 = true;
        } else if (i2 == 10) {
            m7501();
            this.f10077 = true;
        } else if (i2 == 108) {
            m7501();
            this.f10074 = true;
        } else {
            if (i2 != 109) {
                return this.f10058.requestFeature(i2);
            }
            m7501();
            this.f10079 = true;
        }
        return true;
    }

    @Override // i.b8
    /* renamed from: ۦۖۥ */
    public final void mo3702(int i2) {
        m7512();
        ViewGroup viewGroup = (ViewGroup) this.f10081.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f10057).inflate(i2, viewGroup);
        this.f10062.m5740(this.f10058.getCallback());
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // i.b8
    /* renamed from: ۦۖۦ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3703() {
        b2 b2Var;
        i8 i8Var;
        i8 i8Var2;
        if (this.f10059 instanceof Activity) {
            synchronized (b8.f3061) {
                b8.m3693(this);
            }
        }
        if (this.f10092) {
            this.f10058.getDecorView().removeCallbacks(this.f10083);
        }
        this.f10067 = true;
        if (this.f10065 != -100) {
            Object obj = this.f10059;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f10046.put(this.f10059.getClass().getName(), Integer.valueOf(this.f10065));
                b2Var = this.f10060;
                if (b2Var != null) {
                    b2Var.mo3598();
                }
                i8Var = this.f10091;
                if (i8Var != null) {
                    i8Var.m6484();
                }
                i8Var2 = this.f10089;
                if (i8Var2 == null) {
                    i8Var2.m6484();
                    return;
                }
                return;
            }
        }
        f10046.remove(this.f10059.getClass().getName());
        b2Var = this.f10060;
        if (b2Var != null) {
        }
        i8Var = this.f10091;
        if (i8Var != null) {
        }
        i8Var2 = this.f10089;
        if (i8Var2 == null) {
        }
    }

    @Override // i.b8
    /* renamed from: ۦۖۨ */
    public final void mo3704() {
        LayoutInflater from = LayoutInflater.from(this.f10057);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else {
            from.getFactory2();
        }
    }

    @Override // i.b8
    /* renamed from: ۦۖ۫ */
    public final void mo3705(View view, ViewGroup.LayoutParams layoutParams) {
        m7512();
        ((ViewGroup) this.f10081.findViewById(R.id.content)).addView(view, layoutParams);
        this.f10062.m5740(this.f10058.getCallback());
    }

    @Override // i.b8
    /* renamed from: ۦۖ۬ */
    public final void mo3706() {
        if (this.f10060 != null) {
            m7504();
            if (this.f10060.mo3599()) {
                return;
            }
            m7505(0);
        }
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final void m7499() {
        g8 g8Var;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.f10086 != null && (m7511(0).f9464 || this.f10052 != null)) {
                z = true;
            }
            g8 g8Var2 = this.f10082;
            if (z) {
                if (g8Var2 != null) {
                    return;
                } else {
                    g8Var = c1.m3882(this.f10086, this);
                }
            } else {
                if (g8Var2 == null) {
                    return;
                }
                c1.m3881(this.f10086, g8Var2);
                g8Var = null;
            }
            this.f10082 = g8Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0048, code lost:
    
        if (r13.f9469 != false) goto L57;
     */
    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m7500(m8 m8Var, KeyEvent keyEvent) {
        Resources.Theme theme;
        DecorContentParent decorContentParent;
        DecorContentParent decorContentParent2;
        DecorContentParent decorContentParent3;
        DecorContentParent decorContentParent4;
        if (this.f10067) {
            return false;
        }
        boolean z = m8Var.f9466;
        int i2 = m8Var.f9478;
        if (!z) {
            m8 m8Var2 = this.f10072;
            if (m8Var2 != null && m8Var2 != m8Var) {
                m7515(m8Var2, false);
            }
            Window.Callback callback = this.f10058.getCallback();
            if (callback != null) {
                m8Var.f9475 = callback.onCreatePanelView(i2);
            }
            boolean z2 = i2 == 0 || i2 == 108;
            if (z2 && (decorContentParent4 = this.f10053) != null) {
                decorContentParent4.setMenuPrepared();
            }
            if (m8Var.f9475 == null && (!z2 || !(this.f10060 instanceof qq2))) {
                if (m8Var.f9476 == null) {
                    Context context = this.f10057;
                    if ((i2 == 0 || i2 == 108) && this.f10053 != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme2 = context.getTheme();
                        theme2.resolveAttribute(com.turbr00t.idm.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            theme = context.getResources().newTheme();
                            theme.setTo(theme2);
                            theme.applyStyle(typedValue.resourceId, true);
                            theme.resolveAttribute(com.turbr00t.idm.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme2.resolveAttribute(com.turbr00t.idm.R.attr.actionBarWidgetTheme, typedValue, true);
                            theme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (theme == null) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                            }
                            theme.applyStyle(typedValue.resourceId, true);
                        }
                        if (theme != null) {
                            ax axVar = new ax(context, 0);
                            axVar.getTheme().setTo(theme);
                            context = axVar;
                        }
                    }
                    tk1 tk1Var = new tk1(context);
                    tk1Var.setCallback(this);
                    tk1 tk1Var2 = m8Var.f9476;
                    if (tk1Var != tk1Var2) {
                        if (tk1Var2 != null) {
                            tk1Var2.removeMenuPresenter(m8Var.f9473);
                        }
                        m8Var.f9476 = tk1Var;
                        ja1 ja1Var = m8Var.f9473;
                        if (ja1Var != null) {
                            tk1Var.addMenuPresenter(ja1Var);
                        }
                    }
                    if (m8Var.f9476 == null) {
                        return false;
                    }
                }
                if (z2 && (decorContentParent2 = this.f10053) != null) {
                    d8 d8Var = this.f10054;
                    if (d8Var == null) {
                        d8Var = new d8(this, 2);
                        this.f10054 = d8Var;
                    }
                    decorContentParent2.setMenu(m8Var.f9476, d8Var);
                }
                m8Var.f9476.stopDispatchingItemsChanged();
                if (!callback.onCreatePanelMenu(i2, m8Var.f9476)) {
                    tk1 tk1Var3 = m8Var.f9476;
                    if (tk1Var3 != null) {
                        tk1Var3.removeMenuPresenter(m8Var.f9473);
                        m8Var.f9476 = null;
                    }
                    if (!z2 || (decorContentParent = this.f10053) == null) {
                        return false;
                    }
                    decorContentParent.setMenu(null, this.f10054);
                    return false;
                }
                m8Var.f9469 = false;
                m8Var.f9476.stopDispatchingItemsChanged();
                Bundle bundle = m8Var.f9468;
                if (bundle != null) {
                    m8Var.f9476.restoreActionViewStates(bundle);
                    m8Var.f9468 = null;
                }
                if (!callback.onPreparePanel(0, m8Var.f9475, m8Var.f9476)) {
                    if (z2 && (decorContentParent3 = this.f10053) != null) {
                        decorContentParent3.setMenu(null, this.f10054);
                    }
                    m8Var.f9476.startDispatchingItemsChanged();
                    return false;
                }
                m8Var.f9476.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                m8Var.f9476.startDispatchingItemsChanged();
            }
            m8Var.f9466 = true;
            m8Var.f9467 = false;
            this.f10072 = m8Var;
        }
        return true;
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final void m7501() {
        if (this.f10048) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final int m7502(Context context, int i2) {
        if (i2 != -100) {
            if (i2 == -1) {
                return i2;
            }
            if (i2 != 0) {
                if (i2 == 1 || i2 == 2) {
                    return i2;
                }
                if (i2 != 3) {
                    jk.m6318("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    return 0;
                }
                i8 i8Var = this.f10089;
                if (i8Var == null) {
                    i8Var = new i8(this, context);
                    this.f10089 = i8Var;
                }
                return i8Var.mo6075();
            }
            if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                return O(context).mo6075();
            }
        }
        return -1;
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final boolean m7503() {
        boolean z = this.f10073;
        this.f10073 = false;
        m8 m7511 = m7511(0);
        if (!m7511.f9464) {
            j2 j2Var = this.f10052;
            if (j2Var != null) {
                j2Var.mo6122();
            } else {
                m7504();
                b2 b2Var = this.f10060;
                if (b2Var == null || !b2Var.mo3424()) {
                    return false;
                }
            }
        } else if (!z) {
            m7515(m7511, true);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7504() {
        b2 b2Var;
        m7512();
        if (!this.f10074 || (b2Var = this.f10060) != null) {
            return;
        }
        Object obj = this.f10059;
        if (!(obj instanceof Activity)) {
            if (obj instanceof Dialog) {
                b2Var = new ab3((Dialog) obj);
            }
            if (b2Var == null) {
                b2Var.mo3416(this.f10084);
                return;
            }
            return;
        }
        b2Var = new ab3((Activity) obj, this.f10079);
        this.f10060 = b2Var;
        if (b2Var == null) {
        }
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final void m7505(int i2) {
        this.f10093 = (1 << i2) | this.f10093;
        if (this.f10092) {
            return;
        }
        View decorView = this.f10058.getDecorView();
        u53 u53Var = i63.f7043;
        decorView.postOnAnimation(this.f10083);
        this.f10092 = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0147, code lost:
    
        if (r5.getCount() > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x012c, code lost:
    
        if (r14 != null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0068, code lost:
    
        if (r14.width == (-1)) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7506(m8 m8Var, KeyEvent keyEvent) {
        int i2;
        boolean z = m8Var.f9464;
        int i3 = m8Var.f9478;
        if (z || this.f10067) {
            return;
        }
        Context context = this.f10057;
        if (i3 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f10058.getCallback();
        if (callback != null && !callback.onMenuOpened(i3, m8Var.f9476)) {
            m7515(m8Var, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !m7500(m8Var, keyEvent)) {
            return;
        }
        l8 l8Var = m8Var.f9470;
        if (l8Var != null) {
            boolean z2 = m8Var.f9465;
            if (!z2) {
                View view = m8Var.f9475;
                if (view != null && (r14 = view.getLayoutParams()) != null) {
                    i2 = -1;
                }
                i2 = -2;
                m8Var.f9467 = false;
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
                layoutParams.gravity = m8Var.f9479;
                layoutParams.windowAnimations = m8Var.f9472;
                windowManager.addView(m8Var.f9470, layoutParams);
                m8Var.f9464 = true;
                if (i3 != 0) {
                    m7499();
                    return;
                }
                return;
            }
            if (z2 && l8Var.getChildCount() > 0) {
                m8Var.f9470.removeAllViews();
            }
        } else {
            Context m7510 = m7510();
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = m7510.getResources().newTheme();
            newTheme.setTo(m7510.getTheme());
            newTheme.resolveAttribute(com.turbr00t.idm.R.attr.actionBarPopupTheme, typedValue, true);
            int i4 = typedValue.resourceId;
            if (i4 != 0) {
                newTheme.applyStyle(i4, true);
            }
            newTheme.resolveAttribute(com.turbr00t.idm.R.attr.panelMenuListTheme, typedValue, true);
            int i5 = typedValue.resourceId;
            if (i5 == 0) {
                i5 = 2132017885;
            }
            newTheme.applyStyle(i5, true);
            ax axVar = new ax(m7510, 0);
            axVar.getTheme().setTo(newTheme);
            m8Var.f9474 = axVar;
            TypedArray obtainStyledAttributes = axVar.obtainStyledAttributes(t02.f13741);
            m8Var.f9477 = obtainStyledAttributes.getResourceId(86, 0);
            m8Var.f9472 = obtainStyledAttributes.getResourceId(1, 0);
            obtainStyledAttributes.recycle();
            m8Var.f9470 = new l8(this, m8Var.f9474);
            m8Var.f9479 = 81;
        }
        View view2 = m8Var.f9475;
        if (view2 == null) {
            if (m8Var.f9476 != null) {
                d8 d8Var = this.f10051;
                if (d8Var == null) {
                    d8Var = new d8(this, 3);
                    this.f10051 = d8Var;
                }
                if (m8Var.f9473 == null) {
                    ja1 ja1Var = new ja1(m8Var.f9474);
                    m8Var.f9473 = ja1Var;
                    ja1Var.f7654 = d8Var;
                    m8Var.f9476.addMenuPresenter(ja1Var);
                }
                ja1 ja1Var2 = m8Var.f9473;
                l8 l8Var2 = m8Var.f9470;
                if (ja1Var2.f7658 == null) {
                    ja1Var2.f7658 = (ExpandedMenuView) ja1Var2.f7657.inflate(com.turbr00t.idm.R.layout.abc_expanded_menu_layout, (ViewGroup) l8Var2, false);
                    ia1 ia1Var = ja1Var2.f7655;
                    if (ia1Var == null) {
                        ia1Var = new ia1(ja1Var2);
                        ja1Var2.f7655 = ia1Var;
                    }
                    ja1Var2.f7658.setAdapter((ListAdapter) ia1Var);
                    ja1Var2.f7658.setOnItemClickListener(ja1Var2);
                }
                ExpandedMenuView expandedMenuView = ja1Var2.f7658;
                m8Var.f9471 = expandedMenuView;
            }
            m8Var.f9465 = true;
        }
        m8Var.f9471 = view2;
        if (m8Var.f9471 != null) {
            if (m8Var.f9475 == null) {
                ja1 ja1Var3 = m8Var.f9473;
                ia1 ia1Var2 = ja1Var3.f7655;
                if (ia1Var2 == null) {
                    ia1Var2 = new ia1(ja1Var3);
                    ja1Var3.f7655 = ia1Var2;
                }
            }
            ViewGroup.LayoutParams layoutParams2 = m8Var.f9471.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
            }
            m8Var.f9470.setBackgroundResource(m8Var.f9477);
            ViewParent parent = m8Var.f9471.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(m8Var.f9471);
            }
            m8Var.f9470.addView(m8Var.f9471, layoutParams2);
            if (!m8Var.f9471.hasFocus()) {
                m8Var.f9471.requestFocus();
            }
            i2 = -2;
            m8Var.f9467 = false;
            WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
            layoutParams3.gravity = m8Var.f9479;
            layoutParams3.windowAnimations = m8Var.f9472;
            windowManager.addView(m8Var.f9470, layoutParams3);
            m8Var.f9464 = true;
            if (i3 != 0) {
            }
        }
        m8Var.f9465 = true;
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final boolean m7507(m8 m8Var, int i2, KeyEvent keyEvent) {
        tk1 tk1Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((m8Var.f9466 || m7500(m8Var, keyEvent)) && (tk1Var = m8Var.f9476) != null) {
            return tk1Var.performShortcut(i2, keyEvent, 1);
        }
        return false;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final boolean m7508(KeyEvent keyEvent) {
        View decorView;
        boolean z;
        boolean z2;
        AudioManager audioManager;
        Object obj = this.f10059;
        if (((obj instanceof d71) || (obj instanceof p8)) && (decorView = this.f10058.getDecorView()) != null && e10.m5025(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82) {
            h8 h8Var = this.f10062;
            Window.Callback callback = this.f10058.getCallback();
            h8Var.getClass();
            try {
                h8Var.f6507 = true;
                if (callback.dispatchKeyEvent(keyEvent)) {
                    return true;
                }
            } finally {
                h8Var.f6507 = false;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.f10073 = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                m8 m7511 = m7511(0);
                if (m7511.f9464) {
                    return true;
                }
                m7500(m7511, keyEvent);
                return true;
            }
        } else if (keyCode != 4) {
            if (keyCode == 82) {
                if (this.f10052 != null) {
                    return true;
                }
                m8 m75112 = m7511(0);
                DecorContentParent decorContentParent = this.f10053;
                Context context = this.f10057;
                if (decorContentParent == null || !decorContentParent.canShowOverflowMenu() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    boolean z3 = m75112.f9464;
                    if (z3 || m75112.f9467) {
                        m7515(m75112, true);
                        z = z3;
                    } else {
                        if (m75112.f9466) {
                            if (m75112.f9469) {
                                m75112.f9466 = false;
                                z2 = m7500(m75112, keyEvent);
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                m7506(m75112, keyEvent);
                                z = true;
                            }
                        }
                        z = false;
                    }
                } else if (this.f10053.isOverflowMenuShowing()) {
                    z = this.f10053.hideOverflowMenu();
                } else {
                    if (!this.f10067 && m7500(m75112, keyEvent)) {
                        z = this.f10053.showOverflowMenu();
                    }
                    z = false;
                }
                if (!z || (audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio")) == null) {
                    return true;
                }
                audioManager.playSoundEffect(0);
                return true;
            }
        } else if (m7503()) {
            return true;
        }
        return false;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m7509(int i2) {
        m8 m7511 = m7511(i2);
        if (m7511.f9476 != null) {
            Bundle bundle = new Bundle();
            m7511.f9476.saveActionViewStates(bundle);
            if (bundle.size() > 0) {
                m7511.f9468 = bundle;
            }
            m7511.f9476.stopDispatchingItemsChanged();
            m7511.f9476.clear();
        }
        m7511.f9469 = true;
        m7511.f9465 = true;
        if ((i2 == 108 || i2 == 0) && this.f10053 != null) {
            m8 m75112 = m7511(0);
            m75112.f9466 = false;
            m7500(m75112, null);
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final Context m7510() {
        m7504();
        b2 b2Var = this.f10060;
        Context mo3420 = b2Var != null ? b2Var.mo3420() : null;
        return mo3420 == null ? this.f10057 : mo3420;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0006, code lost:
    
        if (r2 <= r5) goto L6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [i.m8, java.lang.Object] */
    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m8 m7511(int i2) {
        Object[] objArr;
        m8[] m8VarArr = this.f10069;
        if (m8VarArr != null) {
            int length = m8VarArr.length;
            objArr = m8VarArr;
        }
        m8[] m8VarArr2 = new m8[i2 + 1];
        if (m8VarArr != null) {
            System.arraycopy(m8VarArr, 0, m8VarArr2, 0, m8VarArr.length);
        }
        this.f10069 = m8VarArr2;
        objArr = m8VarArr2;
        m8 m8Var = objArr[i2];
        if (m8Var != 0) {
            return m8Var;
        }
        ?? obj = new Object();
        obj.f9478 = i2;
        obj.f9465 = false;
        objArr[i2] = obj;
        return obj;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m7512() {
        ViewGroup viewGroup;
        if (this.f10048) {
            return;
        }
        Context context = this.f10057;
        int[] iArr = t02.f13741;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBar)) {
            obtainStyledAttributes.recycle();
            jk.m6318("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        int i2 = 0;
        if (obtainStyledAttributes.getBoolean(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowNoTitle, false)) {
            mo3701(1);
        } else if (obtainStyledAttributes.getBoolean(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBar, false)) {
            mo3701(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle);
        }
        if (obtainStyledAttributes.getBoolean(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            mo3701(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu);
        }
        if (obtainStyledAttributes.getBoolean(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            mo3701(10);
        }
        this.f10078 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        m7513();
        this.f10058.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        if (this.f10070) {
            viewGroup = (ViewGroup) from.inflate(this.f10077 ? com.turbr00t.idm.R.layout.abc_screen_simple_overlay_action_mode : com.turbr00t.idm.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f10078) {
            viewGroup = (ViewGroup) from.inflate(com.turbr00t.idm.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f10079 = false;
            this.f10074 = false;
        } else if (this.f10074) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.turbr00t.idm.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new ax(context, typedValue.resourceId) : context).inflate(com.turbr00t.idm.R.layout.abc_screen_toolbar, (ViewGroup) null);
            DecorContentParent decorContentParent = (DecorContentParent) viewGroup.findViewById(com.turbr00t.idm.R.id.decor_content_parent);
            this.f10053 = decorContentParent;
            decorContentParent.setWindowCallback(this.f10058.getCallback());
            if (this.f10079) {
                this.f10053.initFeature(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu);
            }
            if (this.f10075) {
                this.f10053.initFeature(2);
            }
            if (this.f10076) {
                this.f10053.initFeature(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f10074 + ", windowActionBarOverlay: " + this.f10079 + ", android:windowIsFloating: " + this.f10078 + ", windowActionModeOverlay: " + this.f10077 + ", windowNoTitle: " + this.f10070 + " }");
        }
        d8 d8Var = new d8(this, i2);
        u53 u53Var = i63.f7043;
        z53.m10315(viewGroup, d8Var);
        if (this.f10053 == null) {
            this.f10080 = (TextView) viewGroup.findViewById(com.turbr00t.idm.R.id.title);
        }
        ViewUtils.makeOptionalFitsSystemWindows(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.turbr00t.idm.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f10058.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f10058.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new e8(this));
        this.f10081 = viewGroup;
        Object obj = this.f10059;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f10061;
        if (!TextUtils.isEmpty(title)) {
            DecorContentParent decorContentParent2 = this.f10053;
            if (decorContentParent2 != null) {
                decorContentParent2.setWindowTitle(title);
            } else {
                b2 b2Var = this.f10060;
                if (b2Var != null) {
                    b2Var.mo3428(title);
                } else {
                    TextView textView = this.f10080;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f10081.findViewById(R.id.content);
        View decorView = this.f10058.getDecorView();
        contentFrameLayout2.setDecorPadding(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMajor)) {
            obtainStyledAttributes2.getValue(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor)) {
            obtainStyledAttributes2.getValue(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor)) {
            obtainStyledAttributes2.getValue(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor)) {
            obtainStyledAttributes2.getValue(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f10048 = true;
        m8 m7511 = m7511(0);
        if (this.f10067 || m7511.f9476 != null) {
            return;
        }
        m7505(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle);
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final void m7513() {
        if (this.f10058 == null) {
            Object obj = this.f10059;
            if (obj instanceof Activity) {
                m7496(((Activity) obj).getWindow());
            }
        }
        if (this.f10058 == null) {
            jk.m6318("We have not been given a Window");
        }
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m7514(tk1 tk1Var) {
        if (this.f10068) {
            return;
        }
        this.f10068 = true;
        this.f10053.dismissPopups();
        Window.Callback callback = this.f10058.getCallback();
        if (callback != null && !this.f10067) {
            callback.onPanelClosed(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, tk1Var);
        }
        this.f10068 = false;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void m7515(m8 m8Var, boolean z) {
        l8 l8Var;
        DecorContentParent decorContentParent;
        if (z && m8Var.f9478 == 0 && (decorContentParent = this.f10053) != null && decorContentParent.isOverflowMenuShowing()) {
            m7514(m8Var.f9476);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f10057.getSystemService("window");
        if (windowManager != null && m8Var.f9464 && (l8Var = m8Var.f9470) != null) {
            windowManager.removeView(l8Var);
            if (z) {
                m7497(m8Var.f9478, m8Var, null);
            }
        }
        m8Var.f9466 = false;
        m8Var.f9467 = false;
        m8Var.f9464 = false;
        m8Var.f9471 = null;
        m8Var.f9465 = true;
        if (this.f10072 == m8Var) {
            this.f10072 = null;
        }
        if (m8Var.f9478 == 0) {
            m7499();
        }
    }
}
