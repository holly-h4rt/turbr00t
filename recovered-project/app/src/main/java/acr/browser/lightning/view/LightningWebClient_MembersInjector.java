package acr.browser.lightning.view;

import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.ProxyUtils;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class LightningWebClient_MembersInjector implements pk1 {
    private final rz1 mAdBlockProvider;
    private final rz1 mProxyUtilsProvider;

    private LightningWebClient_MembersInjector(rz1 rz1Var, rz1 rz1Var2) {
        this.mProxyUtilsProvider = rz1Var;
        this.mAdBlockProvider = rz1Var2;
    }

    public static pk1 create(rz1 rz1Var, rz1 rz1Var2) {
        return new LightningWebClient_MembersInjector(rz1Var, rz1Var2);
    }

    public static void injectMAdBlock(LightningWebClient lightningWebClient, AdBlock adBlock) {
        lightningWebClient.mAdBlock = adBlock;
    }

    public static void injectMProxyUtils(LightningWebClient lightningWebClient, ProxyUtils proxyUtils) {
        lightningWebClient.mProxyUtils = proxyUtils;
    }

    public void injectMembers(LightningWebClient lightningWebClient) {
        injectMProxyUtils(lightningWebClient, (ProxyUtils) this.mProxyUtilsProvider.get());
        injectMAdBlock(lightningWebClient, (AdBlock) this.mAdBlockProvider.get());
    }
}
