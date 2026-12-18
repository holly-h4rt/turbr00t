package i;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class b8 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final z7 f3057 = new z7((a8) new Object());

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final int f3058 = -100;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static fb1 f3060 = null;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static fb1 f3059 = null;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static Boolean f3054 = null;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static boolean f3055 = false;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final ca f3056 = new ca(0);

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final Object f3061 = new Object();

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final Object f3062 = new Object();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static boolean m3692(Context context) {
        if (f3054 == null) {
            try {
                int i2 = u8.f14482;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) u8.class), 640).metaData;
                if (bundle != null) {
                    f3054 = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f3054 = Boolean.FALSE;
            }
        }
        return f3054.booleanValue();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m3693(n8 n8Var) {
        synchronized (f3061) {
            ca caVar = f3056;
            caVar.getClass();
            w9 w9Var = new w9(caVar);
            while (w9Var.hasNext()) {
                b8 b8Var = (b8) ((WeakReference) w9Var.next()).get();
                if (b8Var == n8Var || b8Var == null) {
                    w9Var.remove();
                }
            }
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public abstract void mo3694(Toolbar toolbar);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public abstract void mo3695(CharSequence charSequence);

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public abstract void mo3696(View view);

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public abstract void mo3697(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public abstract j2 mo3698(i2 i2Var);

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public abstract void mo3699(Configuration configuration);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public abstract void mo3700();

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public abstract boolean mo3701(int i2);

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public abstract void mo3702(int i2);

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public abstract void mo3703();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public abstract void mo3704();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public abstract void mo3705(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public abstract void mo3706();
}
