package acr.browser.lightning.view;

import android.webkit.PermissionRequest;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class y implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f571;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ LightningChromeClient f572;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f573;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ PermissionRequest f574;

    public /* synthetic */ y(LightningChromeClient lightningChromeClient, PermissionRequest permissionRequest, String str, int i2) {
        this.f571 = i2;
        this.f572 = lightningChromeClient;
        this.f574 = permissionRequest;
        this.f573 = str;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f571;
        String str = this.f573;
        PermissionRequest permissionRequest = this.f574;
        LightningChromeClient lightningChromeClient = this.f572;
        if (i2 == 0) {
            lightningChromeClient.lambda$handleCameraRequest$20(permissionRequest, str, mi1Var, m30Var);
            return;
        }
        if (i2 == 1) {
            lightningChromeClient.lambda$handleCameraRequest$22(permissionRequest, str, mi1Var, m30Var);
        } else if (i2 != 2) {
            lightningChromeClient.lambda$handleMicrophoneRequest$17(permissionRequest, str, mi1Var, m30Var);
        } else {
            lightningChromeClient.lambda$handleMicrophoneRequest$15(permissionRequest, str, mi1Var, m30Var);
        }
    }
}
