package i;

import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.LightningView;
import android.webkit.WebView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class z81 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17184;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f17185;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f17186;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f17187;

    public /* synthetic */ z81(MediaController mediaController, LightningView lightningView, EWebView eWebView) {
        this.f17184 = 7;
        this.f17187 = mediaController;
        this.f17185 = lightningView;
        this.f17186 = eWebView;
    }

    public /* synthetic */ z81(PreviewBottomSheet previewBottomSheet, WebView webView, String str) {
        this.f17184 = 9;
        this.f17185 = previewBottomSheet;
        this.f17186 = str;
        this.f17187 = webView;
    }

    public /* synthetic */ z81(lz2 lz2Var, Object obj, String str, int i2) {
        this.f17184 = i2;
        this.f17186 = lz2Var;
        this.f17185 = obj;
        this.f17187 = str;
    }

    public /* synthetic */ z81(Object obj, Object obj2, Object obj3, int i2) {
        this.f17184 = i2;
        this.f17185 = obj;
        this.f17187 = obj2;
        this.f17186 = obj3;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            Method dump skipped, instructions count: 1304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i.z81.run():void");
    }
}
