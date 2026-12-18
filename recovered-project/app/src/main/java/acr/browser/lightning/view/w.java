package acr.browser.lightning.view;

import android.view.View;
import i.di1;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class w implements di1, li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f564;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ LightningChromeClient f565;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f566;

    public /* synthetic */ w(int i2, LightningChromeClient lightningChromeClient, String str) {
        this.f564 = i2;
        this.f565 = lightningChromeClient;
        this.f566 = str;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        this.f565.lambda$handleDRMRequest$10(this.f566, mi1Var, m30Var);
    }

    @Override // i.di1
    /* renamed from: ۦۖۧ */
    public void mo2112(mi1 mi1Var, View view) {
        int i2 = this.f564;
        String str = this.f566;
        LightningChromeClient lightningChromeClient = this.f565;
        if (i2 == 0) {
            lightningChromeClient.lambda$handleCameraRequest$18(str, mi1Var, view);
        } else if (i2 != 1) {
            lightningChromeClient.lambda$handleMicrophoneRequest$13(str, mi1Var, view);
        } else {
            lightningChromeClient.lambda$onGeolocationPermissionsShowPrompt$23(str, mi1Var, view);
        }
    }
}
