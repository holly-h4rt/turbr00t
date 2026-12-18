package acr.browser.lightning.utils;

import acr.browser.lightning.utils.PageTranslator;
import android.content.Context;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f425;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PageTranslator.Session f426;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f427;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f428;

    public /* synthetic */ c(PageTranslator.Session session, String str, boolean z) {
        this.f425 = 1;
        this.f426 = session;
        this.f428 = z;
        this.f427 = str;
    }

    public /* synthetic */ c(Object obj, PageTranslator.Session session, boolean z, int i2) {
        this.f425 = i2;
        this.f427 = obj;
        this.f426 = session;
        this.f428 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f425;
        boolean z = this.f428;
        PageTranslator.Session session = this.f426;
        Object obj = this.f427;
        if (i2 == 0) {
            PageTranslator.m1743(session, (String) obj, z);
        } else if (i2 != 1) {
            PageTranslator.m1737((Context) obj, session, z);
        } else {
            PageTranslator.m1738(session, (String) obj, z);
        }
    }
}
