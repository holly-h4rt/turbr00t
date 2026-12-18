package i;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k70 implements Closeable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f8229;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final long f8230;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ n70 f8231;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ArrayList f8232;

    public k70(n70 n70Var, String str, long j, ArrayList arrayList, long[] jArr) {
        str.getClass();
        jArr.getClass();
        this.f8231 = n70Var;
        this.f8229 = str;
        this.f8230 = j;
        this.f8232 = arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.f8232.iterator();
        while (it.hasNext()) {
            te3.m9321((fg2) it.next());
        }
    }
}
