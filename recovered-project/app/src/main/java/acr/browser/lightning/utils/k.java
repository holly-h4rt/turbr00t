package acr.browser.lightning.utils;

import acr.browser.lightning.utils.PageTranslator;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f447;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PageTranslator.Collection f448;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ List f449;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ long f450;

    public /* synthetic */ k(PageTranslator.Collection collection, List list, long j, int i2) {
        this.f447 = i2;
        this.f448 = collection;
        this.f449 = list;
        this.f450 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f447;
        long j = this.f450;
        List list = this.f449;
        PageTranslator.Collection collection = this.f448;
        if (i2 != 0) {
            collection.lambda$accept$5((ArrayList) list, j);
        } else {
            collection.lambda$accept$4(list, j);
        }
    }
}
