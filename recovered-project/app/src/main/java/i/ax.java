package i;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ax extends ContextWrapper {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static Configuration f2883;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Resources f2884;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Configuration f2885;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Resources.Theme f2886;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f2887;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public LayoutInflater f2888;

    public ax(Context context, int i2) {
        super(context);
        this.f2887 = i2;
    }

    public ax(Context context, Resources.Theme theme) {
        super(context);
        this.f2886 = theme;
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resources = this.f2884;
        if (resources == null) {
            Configuration configuration = this.f2885;
            if (configuration != null) {
                Configuration configuration2 = f2883;
                if (configuration2 == null) {
                    configuration2 = new Configuration();
                    configuration2.fontScale = 0.0f;
                    f2883 = configuration2;
                }
                if (!configuration.equals(configuration2)) {
                    resources = createConfigurationContext(this.f2885).getResources();
                    this.f2884 = resources;
                }
            }
            resources = super.getResources();
            this.f2884 = resources;
        }
        return resources;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        LayoutInflater layoutInflater = this.f2888;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater cloneInContext = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        this.f2888 = cloneInContext;
        return cloneInContext;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f2886;
        if (theme != null) {
            return theme;
        }
        if (this.f2887 == 0) {
            this.f2887 = 2132017898;
        }
        m3557();
        return this.f2886;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i2) {
        if (this.f2887 != i2) {
            this.f2887 = i2;
            m3557();
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m3557() {
        if (this.f2886 == null) {
            this.f2886 = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f2886.setTo(theme);
            }
        }
        this.f2886.applyStyle(this.f2887, true);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3558(Configuration configuration) {
        String str;
        if (this.f2884 != null) {
            str = "getResources() or getAssets() has already been called";
        } else {
            if (this.f2885 == null) {
                this.f2885 = new Configuration(configuration);
                return;
            }
            str = "Override configuration has already been set";
        }
        jk.m6318(str);
    }
}
