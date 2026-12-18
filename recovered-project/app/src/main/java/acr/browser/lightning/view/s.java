package acr.browser.lightning.view;

import android.view.View;
import i.di1;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class s implements di1, li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f552;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ LightningChromeClient f553;

    public /* synthetic */ s(LightningChromeClient lightningChromeClient, int i2) {
        this.f552 = i2;
        this.f553 = lightningChromeClient;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f552;
        LightningChromeClient lightningChromeClient = this.f553;
        if (i2 == 1) {
            lightningChromeClient.lambda$handleCameraRequest$21(mi1Var, m30Var);
        } else if (i2 != 2) {
            lightningChromeClient.lambda$handleMicrophoneRequest$16(mi1Var, m30Var);
        } else {
            lightningChromeClient.lambda$onGeolocationPermissionsShowPrompt$26(mi1Var, m30Var);
        }
    }

    @Override // i.di1
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public void mo2112(mi1 mi1Var, View view) {
        this.f553.lambda$handleDRMRequest$7(mi1Var, view);
    }
}
