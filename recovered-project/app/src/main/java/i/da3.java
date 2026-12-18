package i;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class da3 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final WeakHashMap f4309;

    static {
        Uri.parse("*");
        Uri.parse("");
        f4309 = new WeakHashMap();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static PackageInfo m4800() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static ka3 m4801(WebView webView) {
        if (!ga3.f6046.mo5105()) {
            return new ka3(ia3.f7127.createWebView(webView));
        }
        WeakHashMap weakHashMap = f4309;
        ka3 ka3Var = (ka3) weakHashMap.get(webView);
        if (ka3Var != null) {
            return ka3Var;
        }
        ka3 ka3Var2 = new ka3(ia3.f7127.createWebView(webView));
        weakHashMap.put(webView, ka3Var2);
        return ka3Var2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static PackageInfo m4802(Context context) {
        PackageInfo m4806 = m4806();
        if (m4806 != null) {
            return m4806;
        }
        try {
            String str = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", null).invoke(null, null);
            if (str != null) {
                return context.getPackageManager().getPackageInfo(str, 0);
            }
            return null;
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m4803(WebView webView, String str) {
        if (!ga3.f6057.mo5105()) {
            throw ga3.m5497();
        }
        m4801(webView).f8317.removeWebMessageListener(str);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m4804(WebView webView, String str, Set set, ca3 ca3Var) {
        if (!ga3.f6057.mo5105()) {
            throw ga3.m5497();
        }
        ka3 m4801 = m4801(webView);
        m4801.f8317.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new ii(new y93(ca3Var, 0)));
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static ed1 m4805(WebView webView, String str, Set set) {
        if (!ga3.f6054.mo5105()) {
            throw ga3.m5497();
        }
        ka3 m4801 = m4801(webView);
        return new ed1((ScriptHandlerBoundaryInterface) ji.m6273(ScriptHandlerBoundaryInterface.class, m4801.f8317.addDocumentStartJavaScript(str, (String[]) set.toArray(new String[0]))), 17);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static PackageInfo m4806() {
        return pe2.m8191();
    }
}
