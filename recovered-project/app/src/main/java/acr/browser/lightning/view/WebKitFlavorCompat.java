package acr.browser.lightning.view;

import android.webkit.WebView;
import i.da3;
import i.fd1;
import i.ga3;
import i.ia3;
import i.ii;
import i.ja3;
import i.ji;
import i.jk;
import i.ka3;
import i.l7;
import i.q41;
import i.r41;
import i.ry1;
import i.rz0;
import i.s41;
import i.vd0;
import i.xy;
import i.yy;
import java.lang.reflect.InvocationHandler;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.OriginMatchedHeaderBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class WebKitFlavorCompat {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class HeaderSnapshot {
        final String name;
        final Set<String> rules;
        final String value;

        public HeaderSnapshot(String str, String str2, Set<String> set) {
            this.name = str;
            this.value = str2;
            this.rules = set;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface JavaScriptCallback {
        void onError(boolean z, Throwable th);

        void onResult(String str);
    }

    private WebKitFlavorCompat() {
    }

    public static void executeJavaScript(r41 r41Var, String str, final JavaScriptCallback javaScriptCallback) {
        ja3 ja3Var = new ja3() { // from class: acr.browser.lightning.view.WebKitFlavorCompat.1
            @Override // i.ja3
            public void onError(q41 q41Var) {
                JavaScriptCallback.this.onError(q41Var.f12018 == 1, q41Var);
            }

            @Override // i.ja3
            public void onResult(String str2) {
                JavaScriptCallback.this.onResult(str2);
            }
        };
        s41 s41Var = (s41) r41Var;
        s41Var.getClass();
        if (!ga3.f6049.mo5105()) {
            throw ga3.m5497();
        }
        s41Var.f13335.executeJavaScript(str, new ii(new yy(s41Var, ja3Var)));
    }

    public static boolean isFrameAndWorldInjectionSupported() {
        return rz0.m9014("JS_INJECTION_IN_FRAME_AND_WORLD");
    }

    public static boolean isProfileCustomHeadersSupported() {
        return rz0.m9014("MULTI_PROFILE") && rz0.m9014("CUSTOM_REQUEST_HEADERS");
    }

    public static void synchronizeRequestedWithHeader(WebView webView, String str, String str2, Set<String> set) {
        WeakHashMap weakHashMap = da3.f4309;
        if (ga3.f6045.mo5105()) {
            ka3 m4801 = da3.m4801(webView);
            fd1 fd1Var = fd1.f5528;
            if (fd1Var == null) {
                fd1Var = new fd1(ia3.f7127.getProfileStore());
                fd1.f5528 = fd1Var;
            }
            ProfileBoundaryInterface profileBoundaryInterface = (ProfileBoundaryInterface) ji.m6273(ProfileBoundaryInterface.class, m4801.f8317.getProfile());
            if (profileBoundaryInterface == null) {
                jk.m6318("WebView returned the name of a non-existent Profile.");
                return;
            }
            ry1 ry1Var = (ry1) ((HashMap) fd1Var.f5531).computeIfAbsent(profileBoundaryInterface.getName(), new vd0(profileBoundaryInterface, 3));
            ry1Var.getClass();
            ProfileBoundaryInterface profileBoundaryInterface2 = ry1Var.f13179;
            if (ga3.f6050.mo5105()) {
                HashSet hashSet = new HashSet();
                Iterator<InvocationHandler> it = profileBoundaryInterface2.getOriginMatchedHeaders(str, null).iterator();
                while (it.hasNext()) {
                    OriginMatchedHeaderBoundaryInterface originMatchedHeaderBoundaryInterface = (OriginMatchedHeaderBoundaryInterface) ji.m6273(OriginMatchedHeaderBoundaryInterface.class, it.next());
                    hashSet.add(new xy(originMatchedHeaderBoundaryInterface.getName(), originMatchedHeaderBoundaryInterface.getValue(), originMatchedHeaderBoundaryInterface.getRules()));
                }
                HashSet hashSet2 = new HashSet(hashSet.size());
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    xy xyVar = (xy) it2.next();
                    hashSet2.add(new HeaderSnapshot(xyVar.f16450, xyVar.f16449, xyVar.f16451));
                }
                if (RequestedWithHeaderPolicy.isProfileStateCurrent(hashSet2, str2)) {
                    return;
                }
                l7 l7Var = ga3.f6050;
                if (l7Var.mo5105()) {
                    profileBoundaryInterface2.clearOriginMatchedHeader(str, null);
                    if (str2 == null) {
                        return;
                    }
                    if (l7Var.mo5105()) {
                        profileBoundaryInterface2.addOriginMatchedHeader(str, str2, set);
                        return;
                    }
                }
            }
        }
        throw ga3.m5497();
    }
}
