package i;

import java.io.File;
import java.io.FileInputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b52 extends h52 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ak1 f2993;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ File f2994;

    public b52(ak1 ak1Var, File file) {
        this.f2993 = ak1Var;
        this.f2994 = file;
    }

    @Override // i.h52
    public final long contentLength() {
        return this.f2994.length();
    }

    @Override // i.h52
    public final ak1 contentType() {
        return this.f2993;
    }

    @Override // i.h52
    public final void writeTo(jl jlVar) {
        File file = this.f2994;
        file.getClass();
        i21 i21Var = new i21(new FileInputStream(file), dn2.f4547);
        try {
            ((a22) jlVar).mo3320(i21Var);
            i21Var.close();
        } finally {
        }
    }
}
