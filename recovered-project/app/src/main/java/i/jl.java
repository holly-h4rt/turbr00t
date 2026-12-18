package i;

import java.nio.channels.WritableByteChannel;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface jl extends nf2, WritableByteChannel {
    @Override // i.nf2, java.io.Flushable
    void flush();

    jl write(byte[] bArr);

    jl writeByte(int i2);

    jl writeInt(int i2);

    jl writeShort(int i2);

    /* renamed from: ۦۗۜ */
    jl mo3319(String str);

    /* renamed from: ۦۗ۠ */
    long mo3320(fg2 fg2Var);

    /* renamed from: ۦۘۙ */
    jl mo3321(long j);

    /* renamed from: ۦۘۥ */
    jl mo3322(xl xlVar);
}
