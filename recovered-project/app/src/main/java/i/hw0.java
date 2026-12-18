package i;

import com.dropbox.core.util.IOUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hw0 implements Closeable {

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static final ud2 f6870;
    public final xl0 O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f6871;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f6872;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final em2 f6873;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ew0 f6874;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final LinkedHashMap f6875 = new LinkedHashMap();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f6876;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f6877;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final gw0 f6878;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final LinkedHashSet f6879;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public long f6880;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public long f6881;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public ud2 f6882;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final iu2 f6883;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final t80 f6884;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final qw0 f6885;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final p12 f6886;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public long f6887;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final dm2 f6888;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public long f6889;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final ud2 f6890;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public long f6891;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public long f6892;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final dm2 f6893;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final dm2 f6894;

    static {
        ud2 ud2Var = new ud2();
        ud2Var.m9478(4, 65535);
        ud2Var.m9478(5, IOUtil.DEFAULT_COPY_BUFFER_SIZE);
        f6870 = ud2Var;
    }

    public hw0(rr rrVar) {
        this.f6874 = (ew0) rrVar.f13006;
        String str = (String) rrVar.f13007;
        if (str == null) {
            y21.m10008("connectionName");
            throw null;
        }
        this.f6877 = str;
        this.f6871 = 3;
        em2 em2Var = (em2) rrVar.f13004;
        this.f6873 = em2Var;
        this.f6893 = em2Var.m5177();
        this.f6894 = em2Var.m5177();
        this.f6888 = em2Var.m5177();
        this.f6886 = p12.f11454;
        this.O = (xl0) rrVar.f13003;
        ud2 ud2Var = new ud2();
        ud2Var.m9478(4, 16777216);
        this.f6890 = ud2Var;
        this.f6882 = f6870;
        this.f6883 = new iu2(0);
        this.f6881 = r0.m9479();
        t80 t80Var = (t80) rrVar.f13005;
        if (t80Var == null) {
            y21.m10008("socket");
            throw null;
        }
        this.f6884 = t80Var;
        this.f6885 = new qw0((a22) t80Var.f13864);
        this.f6878 = new gw0(this, new lw0((b22) t80Var.f13865));
        this.f6879 = new LinkedHashSet();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m5950(vg0.NO_ERROR, vg0.CANCEL, null);
    }

    public final void flush() {
        this.f6885.flush();
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m5946(long j) {
        synchronized (this) {
            iu2.m6158(this.f6883, j, 0L, 2);
            long m6159 = this.f6883.m6159();
            if (m6159 >= this.f6890.m9479() / 2) {
                m5952(0, m6159);
                iu2.m6158(this.f6883, 0L, m6159, 1);
            }
            xl0 xl0Var = this.O;
            iu2 iu2Var = this.f6883;
            xl0Var.getClass();
            iu2Var.getClass();
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final pw0 m5947(int i2) {
        pw0 pw0Var;
        synchronized (this) {
            pw0Var = (pw0) this.f6875.remove(Integer.valueOf(i2));
            notifyAll();
        }
        return pw0Var;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m5948(vg0 vg0Var) {
        synchronized (this.f6885) {
            synchronized (this) {
                if (!this.f6872) {
                    this.f6872 = true;
                    this.f6885.m8709(this.f6876, vg0Var, te3.f14049);
                }
            }
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final pw0 m5949(int i2) {
        pw0 pw0Var;
        synchronized (this) {
            pw0Var = (pw0) this.f6875.get(Integer.valueOf(i2));
        }
        return pw0Var;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m5950(vg0 vg0Var, vg0 vg0Var2, IOException iOException) {
        int i2;
        Object[] objArr;
        String str = ve3.f15212;
        try {
            m5948(vg0Var);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.f6875.isEmpty()) {
                objArr = null;
            } else {
                objArr = this.f6875.values().toArray(new pw0[0]);
                this.f6875.clear();
            }
        }
        pw0[] pw0VarArr = (pw0[]) objArr;
        if (pw0VarArr != null) {
            for (pw0 pw0Var : pw0VarArr) {
                try {
                    pw0Var.m8271(vg0Var2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f6885.close();
        } catch (IOException unused3) {
        }
        try {
            ((Socket) ((p7) this.f6884.f13863).f11547).close();
        } catch (IOException unused4) {
        }
        this.f6893.m4865();
        this.f6894.m4865();
        this.f6888.m4865();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0033, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.f6885.f12556);
        r6 = r2;
        r8.f6880 += r6;
     */
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5951(int i2, boolean z, zk zkVar, long j) {
        int min;
        long j2;
        if (j == 0) {
            this.f6885.m8710(z, i2, zkVar, 0);
            return;
        }
        loop0: while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        long j3 = this.f6880;
                        long j4 = this.f6881;
                        if (j3 < j4) {
                            break;
                        } else if (!this.f6875.containsKey(Integer.valueOf(i2))) {
                            break loop0;
                        } else {
                            wait();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
            }
            j -= j2;
            this.f6885.m8710(z && j == 0, i2, zkVar, min);
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final void m5952(final int i2, final long j) {
        dm2.m4862(this.f6893, this.f6877 + '[' + i2 + "] windowUpdate", new lq0() { // from class: i.zv0
            @Override // i.lq0
            public final Object invoke() {
                hw0 hw0Var = hw0.this;
                try {
                    hw0Var.f6885.m8713(i2, j);
                } catch (IOException e) {
                    vg0 vg0Var = vg0.PROTOCOL_ERROR;
                    hw0Var.m5950(vg0Var, vg0Var, e);
                }
                return zw2.f17509;
            }
        });
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m5953(int i2, vg0 vg0Var) {
        dm2.m4862(this.f6893, this.f6877 + '[' + i2 + "] writeSynReset", new bw0(this, i2, vg0Var, 2));
    }
}
