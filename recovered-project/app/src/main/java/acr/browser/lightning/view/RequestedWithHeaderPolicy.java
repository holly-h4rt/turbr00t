package acr.browser.lightning.view;

import acr.browser.lightning.view.WebKitFlavorCompat;
import android.text.TextUtils;
import android.webkit.WebView;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import i.d43;
import i.ox0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class RequestedWithHeaderPolicy {
    private static final Set<String> ALL_ORIGINS = Collections.singleton("*");
    public static final String HEADER_REQUESTED_WITH = "X-Requested-With";
    public static final String HEADER_REQUESTED_WITH_XMLHTTPREQUEST = "XMLHttpRequest";

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum ProviderMode {
        PROFILE_CUSTOM_HEADERS,
        NAVIGATION_ONLY_UNSUPPORTED
    }

    private RequestedWithHeaderPolicy() {
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d4 -> B:17:0x00d5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void applyForNavigation(Map<String, String> map, String str, ox0 ox0Var) {
        boolean z;
        boolean z2;
        String m4516;
        String m45162;
        ox0Var.getClass();
        boolean z3 = true;
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        if (m4679 != null) {
            if (m4679.getRemoveIdentifyingHeader() == 1) {
                z = true;
            } else if (m4679.getRemoveIdentifyingHeader() == 0) {
                z = false;
            }
            if (z) {
                try {
                    m45162 = d43.m4516(str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (!TextUtils.isEmpty(m45162)) {
                    HashMap hashMap = d43.f4150;
                    if (hashMap.size() != 0) {
                        String m4356 = d43.m4356(str);
                        String m4221 = d43.m4221(m45162);
                        for (Map.Entry entry : hashMap.entrySet()) {
                            if (d43.m4379(m4356, m45162, m4221, (String) entry.getKey(), (String) entry.getValue())) {
                                break;
                            }
                        }
                    } else if (!m45162.equals("kissanime.ru")) {
                        if (m45162.contains(".kissanime.ru")) {
                        }
                    }
                    applyForNavigation(map, false, false, z3, ox0Var.f11392);
                    return;
                }
                z3 = false;
                applyForNavigation(map, false, false, z3, ox0Var.f11392);
                return;
            }
            try {
                m4516 = d43.m4516(str);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (!TextUtils.isEmpty(m4516)) {
                HashMap hashMap2 = d43.f4151;
                if (hashMap2.size() != 0) {
                    String m43562 = d43.m4356(str);
                    String m42212 = d43.m4221(m4516);
                    for (Map.Entry entry2 : hashMap2.entrySet()) {
                        if (d43.m4379(m43562, m4516, m42212, (String) entry2.getKey(), (String) entry2.getValue())) {
                        }
                    }
                } else if (!m4516.startsWith("sport5.co.")) {
                    if (m4516.contains(".sport5.co.")) {
                    }
                }
                z2 = true;
                applyForNavigation(map, true, z2, false, ox0Var.f11392);
                return;
            }
            z2 = false;
            applyForNavigation(map, true, z2, false, ox0Var.f11392);
            return;
        }
        z = ox0Var.f11265;
        if (z) {
        }
    }

    public static void applyForNavigation(Map<String, String> map, boolean z, boolean z2, boolean z3, String str) {
        if (z) {
            if (z2) {
                putConfiguredIdentityOrRemove(map, str);
                return;
            }
        } else if (!z3) {
            return;
        }
        map.put(HEADER_REQUESTED_WITH, "");
    }

    public static void applyGlobal(Map<String, String> map, ox0 ox0Var) {
        applyGlobal(map, ox0Var.f11265, ox0Var.f11392);
    }

    public static void applyGlobal(Map<String, String> map, boolean z, String str) {
        if (z) {
            map.put(HEADER_REQUESTED_WITH, "");
        } else {
            putConfiguredIdentityOrRemove(map, str);
        }
    }

    public static ProviderMode getProviderMode() {
        return WebKitFlavorCompat.isProfileCustomHeadersSupported() ? ProviderMode.PROFILE_CUSTOM_HEADERS : ProviderMode.NAVIGATION_ONLY_UNSUPPORTED;
    }

    public static ProviderMode getProviderMode(boolean z, boolean z2) {
        return (z && z2) ? ProviderMode.PROFILE_CUSTOM_HEADERS : ProviderMode.NAVIGATION_ONLY_UNSUPPORTED;
    }

    public static boolean isProfileStateCurrent(Set<WebKitFlavorCompat.HeaderSnapshot> set, String str) {
        if (str == null) {
            return set.isEmpty();
        }
        if (set.size() == 1) {
            WebKitFlavorCompat.HeaderSnapshot next = set.iterator().next();
            if (HEADER_REQUESTED_WITH.equalsIgnoreCase(next.name) && str.equals(next.value) && ALL_ORIGINS.equals(next.rules)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isProfileSynchronizationSupported() {
        return getProviderMode() == ProviderMode.PROFILE_CUSTOM_HEADERS;
    }

    private static void putConfiguredIdentityOrRemove(Map<String, String> map, String str) {
        if (str == null || str.isEmpty()) {
            map.remove(HEADER_REQUESTED_WITH);
        } else {
            map.put(HEADER_REQUESTED_WITH, str);
        }
    }

    public static ProviderMode synchronize(WebView webView, Map<String, String> map) {
        ProviderMode providerMode = getProviderMode();
        ProviderMode providerMode2 = ProviderMode.NAVIGATION_ONLY_UNSUPPORTED;
        if (providerMode == providerMode2) {
            return providerMode2;
        }
        WebKitFlavorCompat.synchronizeRequestedWithHeader(webView, HEADER_REQUESTED_WITH, map.containsKey(HEADER_REQUESTED_WITH) ? map.get(HEADER_REQUESTED_WITH) : null, ALL_ORIGINS);
        return providerMode;
    }
}
