package acr.browser.lightning.activity;

import acr.browser.lightning.activity.MediaController;
import android.webkit.ValueCallback;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class l0 implements ValueCallback {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ String f135;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ String f136;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ long f137;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ MediaController f138;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f139;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ MediaController.MediaRequest f140;

    public /* synthetic */ l0(int i2, long j, MediaController.MediaRequest mediaRequest, MediaController mediaController, String str, String str2) {
        this.f139 = i2;
        this.f138 = mediaController;
        this.f140 = mediaRequest;
        this.f137 = j;
        this.f135 = str;
        this.f136 = str2;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i2 = this.f139;
        String str = this.f136;
        String str2 = (String) obj;
        MediaController mediaController = this.f138;
        MediaController.MediaRequest mediaRequest = this.f140;
        long j = this.f137;
        String str3 = this.f135;
        if (i2 != 0) {
            MediaController.m631(mediaController, mediaRequest, j, str3, str, str2);
        } else {
            MediaController.m623(mediaController, mediaRequest, j, str3, str, str2);
        }
    }
}
