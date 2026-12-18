package acr.browser.lightning.view;

import android.webkit.JsResult;
import i.li1;
import i.m30;
import i.mi1;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class u implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f557;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ JsResult f558;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f559;

    public /* synthetic */ u(JsResult jsResult, AtomicBoolean atomicBoolean, int i2) {
        this.f557 = i2;
        this.f558 = jsResult;
        this.f559 = atomicBoolean;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f557;
        AtomicBoolean atomicBoolean = this.f559;
        JsResult jsResult = this.f558;
        if (i2 == 0) {
            LightningChromeClient.lambda$onJsAlert$5(jsResult, atomicBoolean, mi1Var, m30Var);
        } else if (i2 != 1) {
            LightningChromeClient.lambda$onJsConfirm$2(jsResult, atomicBoolean, mi1Var, m30Var);
        } else {
            LightningChromeClient.lambda$onJsConfirm$1(jsResult, atomicBoolean, mi1Var, m30Var);
        }
    }
}
