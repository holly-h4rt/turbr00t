package i;

import java.io.FileDescriptor;
import java.io.FileInputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e52 extends h52 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ak1 f4859;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ FileDescriptor f4860;

    public e52(FileDescriptor fileDescriptor, ak1 ak1Var) {
        this.f4859 = ak1Var;
        this.f4860 = fileDescriptor;
    }

    @Override // i.h52
    public final ak1 contentType() {
        return this.f4859;
    }

    @Override // i.h52
    public final void writeTo(jl jlVar) {
        FileInputStream fileInputStream = new FileInputStream(this.f4860);
        try {
            ((a22) jlVar).f2493.mo3320(lt2.m6904(fileInputStream));
            fileInputStream.close();
        } finally {
        }
    }
}
