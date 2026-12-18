package acr.browser.lightning.view;

import android.webkit.JsResult;
import i.li1;
import i.m30;
import i.mi1;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class v implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f560;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ LightningChromeClient f561;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f562;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ JsResult f563;

    public /* synthetic */ v(LightningChromeClient lightningChromeClient, JsResult jsResult, AtomicBoolean atomicBoolean, int i2) {
        this.f560 = i2;
        this.f561 = lightningChromeClient;
        this.f563 = jsResult;
        this.f562 = atomicBoolean;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f560;
        AtomicBoolean atomicBoolean = this.f562;
        JsResult jsResult = this.f563;
        LightningChromeClient lightningChromeClient = this.f561;
        if (i2 != 0) {
            lightningChromeClient.lambda$onJsConfirm$3(jsResult, atomicBoolean, mi1Var, m30Var);
        } else {
            lightningChromeClient.lambda$onJsAlert$6(jsResult, atomicBoolean, mi1Var, m30Var);
        }
    }
}
