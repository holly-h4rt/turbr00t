package i;

import acr.browser.lightning.search.SuggestionsManager;
import acr.browser.lightning.view.JSInterface;
import android.content.Context;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class x31 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f16049;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f16050;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16051 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f16052;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f16053;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f16054;

    public /* synthetic */ x31(JSInterface jSInterface, String str, boolean z, String str2, String str3) {
        this.f16053 = jSInterface;
        this.f16052 = str;
        this.f16054 = z;
        this.f16049 = str2;
        this.f16050 = str3;
    }

    public /* synthetic */ x31(String str, Context context, SuggestionsManager.Source source, boolean z, n9 n9Var) {
        this.f16052 = str;
        this.f16053 = context;
        this.f16049 = source;
        this.f16054 = z;
        this.f16050 = n9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f16051;
        Object obj = this.f16050;
        boolean z = this.f16054;
        Object obj2 = this.f16049;
        Object obj3 = this.f16053;
        String str = this.f16052;
        if (i2 != 0) {
            SuggestionsManager.m1684(str, (Context) obj3, (SuggestionsManager.Source) obj2, z, (n9) obj);
        } else {
            ((JSInterface) obj3).lambda$showHtml$11(str, z, (String) obj2, (String) obj);
        }
    }
}
