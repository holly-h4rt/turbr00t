package i;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h22 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ConcurrentLinkedQueue f6421;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final l70 f6422;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final long f6423;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f6424;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final dm2 f6425;

    public h22(em2 em2Var, int i2) {
        em2Var.getClass();
        TimeUnit.MINUTES.getClass();
        this.f6424 = i2;
        this.f6423 = 300000000000L;
        this.f6425 = em2Var.m5177();
        this.f6422 = new l70(vs1.m9757(new StringBuilder(), ve3.f15212, " ConnectionPool connection closer"), 1, this);
        this.f6421 = new ConcurrentLinkedQueue();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m5713(g22 g22Var, long j) {
        String str = ve3.f15212;
        ArrayList arrayList = g22Var.f5889;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i2);
            if (reference.get() != null) {
                i2++;
            } else {
                String str2 = "A connection to " + g22Var.f5899.f5426.f16060 + " was leaked. Did you forget to close a response body?";
                Logger logger = lv1.f9168;
                lv1.f9169.mo6919(((d22) reference).f4019, str2);
                arrayList.remove(i2);
                if (arrayList.isEmpty()) {
                    g22Var.f5884 = j - this.f6423;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
