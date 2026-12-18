package i;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rs0 implements fg2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final CRC32 f13052;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public byte f13053;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final b22 f13054;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final z11 f13055;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Inflater f13056;

    public rs0(kl klVar) {
        klVar.getClass();
        b22 b22Var = new b22(klVar);
        this.f13054 = b22Var;
        Inflater inflater = new Inflater(true);
        this.f13056 = inflater;
        this.f13055 = new z11(b22Var, inflater);
        this.f13052 = new CRC32();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m8896(int i2, int i3, String str) {
        if (i3 == i2) {
            return;
        }
        StringBuilder m5294 = f30.m5294(str, ": actual 0x");
        m5294.append(cj2.m3982(lt2.m6899(i3)));
        m5294.append(" != expected 0x");
        m5294.append(cj2.m3982(lt2.m6899(i2)));
        throw new IOException(m5294.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f13055.close();
    }

    @Override // i.fg2
    public final dn2 timeout() {
        return this.f13054.f2954.timeout();
    }

    @Override // i.fg2
    /* renamed from: ۦۖۙ */
    public final long mo3602(zk zkVar, long j) {
        byte b;
        rs0 rs0Var = this;
        zkVar.getClass();
        if (j < 0) {
            jk.m6317(f30.m5270(j, "byteCount < 0: "));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        byte b2 = rs0Var.f13053;
        CRC32 crc32 = rs0Var.f13052;
        b22 b22Var = rs0Var.f13054;
        if (b2 == 0) {
            b22Var.mo3612(10L);
            zk zkVar2 = b22Var.f2955;
            byte m10394 = zkVar2.m10394(3L);
            boolean z = ((m10394 >> 1) & 1) == 1;
            if (z) {
                rs0Var.m8897(zkVar2, 0L, 10L);
            }
            m8896(8075, b22Var.readShort(), "ID1ID2");
            b22Var.skip(8L);
            if (((m10394 >> 2) & 1) == 1) {
                b22Var.mo3612(2L);
                if (z) {
                    m8897(zkVar2, 0L, 2L);
                }
                long m10403 = zkVar2.m10403() & 65535;
                b22Var.mo3612(m10403);
                if (z) {
                    m8897(zkVar2, 0L, m10403);
                }
                b22Var.skip(m10403);
            }
            if (((m10394 >> 3) & 1) == 1) {
                long m3606 = b22Var.m3606((byte) 0, 0L, Long.MAX_VALUE);
                if (m3606 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    b = 1;
                    m8897(zkVar2, 0L, m3606 + 1);
                } else {
                    b = 1;
                }
                b22Var.skip(m3606 + 1);
            } else {
                b = 1;
            }
            if (((m10394 >> 4) & 1) == b) {
                byte b3 = b;
                long m36062 = b22Var.m3606((byte) 0, 0L, Long.MAX_VALUE);
                if (m36062 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    b = b3;
                    rs0Var = this;
                    rs0Var.m8897(zkVar2, 0L, m36062 + 1);
                } else {
                    b = b3;
                    rs0Var = this;
                }
                b22Var.skip(m36062 + 1);
            } else {
                rs0Var = this;
            }
            if (z) {
                m8896(b22Var.m3601(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            rs0Var.f13053 = b;
            b2 = b;
        } else {
            b = 1;
        }
        if (b2 == b) {
            long j2 = zkVar.f17356;
            long mo3602 = rs0Var.f13055.mo3602(zkVar, j);
            if (mo3602 != -1) {
                rs0Var.m8897(zkVar, j2, mo3602);
                return mo3602;
            }
            rs0Var.f13053 = (byte) 2;
            b2 = 2;
        }
        if (b2 == 2) {
            m8896(b22Var.m3604(), (int) crc32.getValue(), "CRC");
            m8896(b22Var.m3604(), (int) rs0Var.f13056.getBytesWritten(), "ISIZE");
            rs0Var.f13053 = (byte) 3;
            if (!b22Var.m3607()) {
                vk0.m9708("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m8897(zk zkVar, long j, long j2) {
        pc2 pc2Var = zkVar.f17355;
        pc2Var.getClass();
        while (true) {
            long j3 = pc2Var.f11639 - pc2Var.f11637;
            if (j < j3) {
                break;
            }
            j -= j3;
            pc2Var = pc2Var.f11634;
            pc2Var.getClass();
        }
        while (j2 > 0) {
            int min = (int) Math.min(pc2Var.f11639 - r6, j2);
            this.f13052.update(pc2Var.f11638, (int) (pc2Var.f11637 + j), min);
            j2 -= min;
            pc2Var = pc2Var.f11634;
            pc2Var.getClass();
            j = 0;
        }
    }
}
