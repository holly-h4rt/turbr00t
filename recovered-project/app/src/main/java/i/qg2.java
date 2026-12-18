package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qg2 implements Iterable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ String f12317;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ct f12318;

    public qg2(ct ctVar, String str) {
        this.f12317 = str;
        this.f12318 = ctVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ct ctVar = this.f12318;
        return ((rg2) ctVar.f3842).mo6761(ctVar, this.f12317);
    }

    public final String toString() {
        ne0 ne0Var = new ne0(", ", 4);
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        ne0Var.m7540(sb, iterator());
        sb.append(']');
        return sb.toString();
    }
}
