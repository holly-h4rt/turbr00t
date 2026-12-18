package i;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kw0 implements fg2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f8685;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f8686;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final kl f8687;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f8688;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f8689;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f8690;

    public kw0(kl klVar) {
        klVar.getClass();
        this.f8687 = klVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // i.fg2
    public final dn2 timeout() {
        return this.f8687.timeout();
    }

    @Override // i.fg2
    /* renamed from: ۦۖۙ */
    public final long mo3602(zk zkVar, long j) {
        int i2;
        int readInt;
        zkVar.getClass();
        do {
            int i3 = this.f8685;
            kl klVar = this.f8687;
            if (i3 != 0) {
                long mo3602 = klVar.mo3602(zkVar, Math.min(j, i3));
                if (mo3602 == -1) {
                    return -1L;
                }
                this.f8685 -= (int) mo3602;
                return mo3602;
            }
            klVar.skip(this.f8686);
            this.f8686 = 0;
            if ((this.f8690 & 4) != 0) {
                return -1L;
            }
            i2 = this.f8689;
            int m9309 = te3.m9309(klVar);
            this.f8685 = m9309;
            this.f8688 = m9309;
            int readByte = klVar.readByte() & 255;
            this.f8690 = klVar.readByte() & 255;
            Logger logger = lw0.f9172;
            Level level = Level.FINE;
            readInt = klVar.readInt() & Integer.MAX_VALUE;
            this.f8689 = readInt;
            if (readByte != 9) {
                throw new IOException(readByte + " != TYPE_CONTINUATION");
            }
        } while (readInt == i2);
        vk0.m9708("TYPE_CONTINUATION streamId changed");
        return 0L;
    }
}
