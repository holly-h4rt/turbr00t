package i;

import android.net.Uri;
import android.webkit.WebView;
import idm.internet.download.manager.WebsiteDownloadLimit;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class y93 implements WebMessageListenerBoundaryInterface, la3, li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16661;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f16662;

    public /* synthetic */ y93() {
        this.f16661 = 1;
    }

    public /* synthetic */ y93(Object obj, int i2) {
        this.f16661 = i2;
        this.f16662 = obj;
    }

    @Override // i.la3
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) ji.m6273(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f16662).createWebView(webView));
    }

    @Override // i.la3
    public ProfileStoreBoundaryInterface getProfileStore() {
        return (ProfileStoreBoundaryInterface) ji.m6273(ProfileStoreBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f16662).getProfileStore());
    }

    @Override // i.la3
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) ji.m6273(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f16662).getStatics());
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // i.la3
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) ji.m6273(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f16662).getWebkitToCompatConverter());
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        WebsiteDownloadLimit websiteDownloadLimit;
        int i2 = this.f16661;
        Object obj = this.f16662;
        if (i2 != 5) {
            sa3 sa3Var = ((ra3) obj).f12842;
            try {
                new d60((WebsiteDownloadLimit) sa3Var.f13418.f9625, new sf(sa3Var.f13417)).execute();
                return;
            } catch (Exception e) {
                e = e;
                websiteDownloadLimit = (WebsiteDownloadLimit) sa3Var.f13418.f9625;
            }
        } else {
            websiteDownloadLimit = (WebsiteDownloadLimit) obj;
            try {
                new d60(websiteDownloadLimit, new c53(15)).execute();
                return;
            } catch (Exception e2) {
                e = e2;
            }
        }
        d43.m4315(websiteDownloadLimit.getApplicationContext(), e.getMessage(), 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        x93 x93Var;
        x93 x93Var2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) ji.m6273(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        int length = ports.length;
        y93[] y93VarArr = new y93[length];
        for (int i2 = 0; i2 < length; i2++) {
            InvocationHandler invocationHandler3 = ports[i2];
            y93 y93Var = new y93();
            y93Var.f16662 = (WebMessagePortBoundaryInterface) ji.m6273(WebMessagePortBoundaryInterface.class, invocationHandler3);
            y93VarArr[i2] = y93Var;
        }
        if (ga3.f6053.mo5105()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) ji.m6273(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                x93Var = new x93(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    x93Var2 = null;
                    if (x93Var2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) ji.m6273(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((ca3) this.f16662).mo3952(webView, x93Var2, uri, z, (s41) jsReplyProxyBoundaryInterface.getOrCreatePeer(new xk0(jsReplyProxyBoundaryInterface, 1)));
                        return;
                    }
                    return;
                }
                x93Var = new x93(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            x93Var = new x93(webMessageBoundaryInterface.getData());
        }
        x93Var2 = x93Var;
        if (x93Var2 == null) {
        }
    }

    /* renamed from: ۦۖ۠ */
    public void mo3393(int i2) {
        ((WebSettingsBoundaryInterface) this.f16662).setForceDark(i2);
    }

    /* renamed from: ۦۖۡ */
    public void mo3394(boolean z) {
        ((WebSettingsBoundaryInterface) this.f16662).setSafeBrowsingEnabled(z);
    }

    /* renamed from: ۦۖۢ */
    public void mo3395(boolean z) {
        ((WebSettingsBoundaryInterface) this.f16662).setAlgorithmicDarkeningAllowed(z);
    }

    /* renamed from: ۦۖۦ */
    public void mo3396(cy2 cy2Var) {
        String[][] strArr;
        WebSettingsBoundaryInterface webSettingsBoundaryInterface = (WebSettingsBoundaryInterface) this.f16662;
        HashMap hashMap = new HashMap();
        List list = cy2Var.f3938;
        String[] strArr2 = null;
        if (list == null || list.isEmpty()) {
            strArr = null;
        } else {
            strArr = (String[][]) Array.newInstance((Class<?>) String.class, list.size(), 3);
            for (int i2 = 0; i2 < list.size(); i2++) {
                strArr[i2][0] = ((by2) list.get(i2)).f3495;
                strArr[i2][1] = ((by2) list.get(i2)).f3494;
                strArr[i2][2] = ((by2) list.get(i2)).f3496;
            }
        }
        hashMap.put("BRAND_VERSION_LIST", strArr);
        hashMap.put("FULL_VERSION", cy2Var.f3937);
        hashMap.put("PLATFORM", cy2Var.f3939);
        hashMap.put("PLATFORM_VERSION", cy2Var.f3932);
        hashMap.put("ARCHITECTURE", cy2Var.f3930);
        hashMap.put("MODEL", cy2Var.f3931);
        hashMap.put("MOBILE", Boolean.valueOf(cy2Var.f3935));
        hashMap.put("BITNESS", Integer.valueOf(cy2Var.f3936));
        hashMap.put("WOW64", Boolean.valueOf(cy2Var.f3933));
        if (ga3.f6048.mo5105()) {
            ArrayList arrayList = cy2Var.f3934;
            if (!arrayList.isEmpty()) {
                strArr2 = new String[arrayList.size()];
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    strArr2[i3] = (String) arrayList.get(i3);
                }
            }
            hashMap.put("FORM_FACTORS", strArr2);
        }
        webSettingsBoundaryInterface.setUserAgentMetadataFromMap(hashMap);
    }

    @Override // i.la3
    /* renamed from: ۦۖۨ */
    public String[] mo6723() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f16662).getSupportedFeatures();
    }

    /* renamed from: ۦۖ۫ */
    public int mo3397() {
        return ((WebSettingsBoundaryInterface) this.f16662).getForceDark();
    }

    /* renamed from: ۦۖ۬ */
    public boolean mo3398() {
        return ((WebSettingsBoundaryInterface) this.f16662).isAlgorithmicDarkeningAllowed();
    }
}
