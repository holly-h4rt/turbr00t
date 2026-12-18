package i;

import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a11 implements i52 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final bk1 f2488;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final byte[] f2489;

    public a11(bk1 bk1Var, byte[] bArr) {
        this.f2488 = bk1Var;
        this.f2489 = bArr;
    }

    @Override // i.i52
    public final long contentLength() {
        if (this.f2489 == null) {
            return 0L;
        }
        return r2.length;
    }

    @Override // i.i52
    public final List getAdditionalContent() {
        return null;
    }

    @Override // i.i52
    public final byte[] getContent() {
        return this.f2489;
    }

    @Override // i.i52
    public final bk1 getContentType() {
        return this.f2488;
    }
}
