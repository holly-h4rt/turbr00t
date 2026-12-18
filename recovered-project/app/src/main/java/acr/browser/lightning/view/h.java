package acr.browser.lightning.view;

import acr.browser.lightning.view.IDMDownloadListener;
import acr.browser.lightning.view.JSInterface;
import android.view.View;
import i.ji1;
import i.ki1;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements ki1, JSInterface.BlobOperation, ji1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f510;

    public /* synthetic */ h(int i2) {
        this.f510 = i2;
    }

    @Override // acr.browser.lightning.view.JSInterface.BlobOperation
    public boolean run() {
        boolean lambda$cancelAndWait$0;
        lambda$cancelAndWait$0 = JSInterface.BlobExecutor.BlobQueue.lambda$cancelAndWait$0();
        return lambda$cancelAndWait$0;
    }

    @Override // i.ji1
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean mo2111(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        boolean lambda$onJsAlert$4;
        boolean lambda$onJsConfirm$0;
        boolean lambda$handleCameraRequest$19;
        boolean lambda$onGeolocationPermissionsShowPrompt$24;
        boolean lambda$handleMicrophoneRequest$14;
        switch (this.f510) {
            case 7:
                lambda$onJsAlert$4 = LightningChromeClient.lambda$onJsAlert$4(mi1Var, numArr, charSequenceArr);
                return lambda$onJsAlert$4;
            case 8:
                lambda$onJsConfirm$0 = LightningChromeClient.lambda$onJsConfirm$0(mi1Var, numArr, charSequenceArr);
                return lambda$onJsConfirm$0;
            case 9:
                lambda$handleCameraRequest$19 = LightningChromeClient.lambda$handleCameraRequest$19(mi1Var, numArr, charSequenceArr);
                return lambda$handleCameraRequest$19;
            case 10:
                lambda$onGeolocationPermissionsShowPrompt$24 = LightningChromeClient.lambda$onGeolocationPermissionsShowPrompt$24(mi1Var, numArr, charSequenceArr);
                return lambda$onGeolocationPermissionsShowPrompt$24;
            default:
                lambda$handleMicrophoneRequest$14 = LightningChromeClient.lambda$handleMicrophoneRequest$14(mi1Var, numArr, charSequenceArr);
                return lambda$handleMicrophoneRequest$14;
        }
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$onPostExecute$5;
        boolean lambda$onPostExecute$7;
        boolean lambda$onPostExecute$0;
        boolean lambda$onPostExecute$52;
        boolean lambda$onPostExecute$72;
        boolean lambda$onPostExecute$1;
        int i3 = this.f510;
        if (i3 == 0) {
            lambda$onPostExecute$5 = IDMDownloadListener.AnonymousClass10.AnonymousClass1.lambda$onPostExecute$5(mi1Var, view, i2, charSequence);
            return lambda$onPostExecute$5;
        }
        if (i3 == 1) {
            lambda$onPostExecute$7 = IDMDownloadListener.AnonymousClass10.AnonymousClass1.lambda$onPostExecute$7(mi1Var, view, i2, charSequence);
            return lambda$onPostExecute$7;
        }
        if (i3 == 2) {
            lambda$onPostExecute$0 = IDMDownloadListener.AnonymousClass11.AnonymousClass1.lambda$onPostExecute$0(mi1Var, view, i2, charSequence);
            return lambda$onPostExecute$0;
        }
        if (i3 == 3) {
            lambda$onPostExecute$52 = IDMDownloadListener.AnonymousClass11.AnonymousClass2.lambda$onPostExecute$5(mi1Var, view, i2, charSequence);
            return lambda$onPostExecute$52;
        }
        if (i3 != 4) {
            lambda$onPostExecute$1 = IDMDownloadListener.Connect.lambda$onPostExecute$1(mi1Var, view, i2, charSequence);
            return lambda$onPostExecute$1;
        }
        lambda$onPostExecute$72 = IDMDownloadListener.AnonymousClass11.AnonymousClass2.lambda$onPostExecute$7(mi1Var, view, i2, charSequence);
        return lambda$onPostExecute$72;
    }
}
