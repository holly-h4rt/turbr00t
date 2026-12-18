package i;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lw0 implements Closeable {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final Logger f9172;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final kl f9173;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final kw0 f9174;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final nu0 f9175;

    static {
        Logger logger = Logger.getLogger(yv0.class.getName());
        logger.getClass();
        f9172 = logger;
    }

    public lw0(b22 b22Var) {
        b22Var.getClass();
        this.f9173 = b22Var;
        kw0 kw0Var = new kw0(b22Var);
        this.f9174 = kw0Var;
        this.f9175 = new nu0(kw0Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f9173.close();
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m6920(gw0 gw0Var, int i2, int i3, int i4) {
        int i5;
        if (i4 == 0) {
            vk0.m9708("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        if ((i3 & 8) != 0) {
            byte readByte = this.f9173.readByte();
            byte[] bArr = te3.f14049;
            i5 = readByte & 255;
        } else {
            i5 = 0;
        }
        int readInt = this.f9173.readInt() & Integer.MAX_VALUE;
        List m6921 = m6921(lt2.m6880(i2 - 4, i3, i5), i5, i3, i4);
        hw0 hw0Var = gw0Var.f6362;
        synchronized (hw0Var) {
            if (hw0Var.f6879.contains(Integer.valueOf(readInt))) {
                hw0Var.m5953(readInt, vg0.PROTOCOL_ERROR);
            } else {
                hw0Var.f6879.add(Integer.valueOf(readInt));
                dm2.m4862(hw0Var.f6894, hw0Var.f6877 + '[' + readInt + "] onRequest", new bw0(hw0Var, readInt, m6921, 0));
            }
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final List m6921(int i2, int i3, int i4, int i5) {
        String str;
        bt0 bt0Var;
        bt0 bt0Var2;
        bt0 bt0Var3;
        kw0 kw0Var = this.f9174;
        kw0Var.f8685 = i2;
        kw0Var.f8688 = i2;
        kw0Var.f8686 = i3;
        kw0Var.f8690 = i4;
        kw0Var.f8689 = i5;
        nu0 nu0Var = this.f9175;
        b22 b22Var = nu0Var.f10376;
        ArrayList arrayList = nu0Var.f10374;
        while (!b22Var.m3607()) {
            byte readByte = b22Var.readByte();
            byte[] bArr = te3.f14049;
            int i6 = readByte & 255;
            if (i6 == 128) {
                str = "index == 0";
            } else if ((readByte & 128) == 128) {
                int m7570 = nu0Var.m7570(i6, 127);
                int i7 = m7570 - 1;
                if (i7 >= 0) {
                    bt0[] bt0VarArr = pu0.f11857;
                    if (i7 <= bt0VarArr.length - 1) {
                        bt0Var = bt0VarArr[i7];
                        arrayList.add(bt0Var);
                    }
                }
                int length = nu0Var.f10370 + 1 + (i7 - pu0.f11857.length);
                if (length >= 0) {
                    bt0[] bt0VarArr2 = nu0Var.f10372;
                    if (length < bt0VarArr2.length) {
                        bt0Var = bt0VarArr2[length];
                        bt0Var.getClass();
                        arrayList.add(bt0Var);
                    }
                }
                str = f30.m5276(m7570, "Header index too large ");
            } else {
                if (i6 == 64) {
                    Map map = pu0.f11856;
                    xl m7571 = nu0Var.m7571();
                    pu0.m8260(m7571);
                    bt0Var2 = new bt0(m7571, nu0Var.m7571());
                } else if ((readByte & 64) == 64) {
                    bt0Var2 = new bt0(nu0Var.m7572(nu0Var.m7570(i6, 63) - 1), nu0Var.m7571());
                } else if ((readByte & 32) == 32) {
                    int m75702 = nu0Var.m7570(i6, 31);
                    nu0Var.f10375 = m75702;
                    if (m75702 < 0 || m75702 > 4096) {
                        jw0.m6368(m75702, "Invalid dynamic table size update ");
                        return null;
                    }
                    int i8 = nu0Var.f10373;
                    if (m75702 < i8) {
                        if (m75702 == 0) {
                            ja.m6210(r6, null, 0, nu0Var.f10372.length);
                            nu0Var.f10370 = nu0Var.f10372.length - 1;
                            nu0Var.f10371 = 0;
                            nu0Var.f10373 = 0;
                        } else {
                            nu0Var.m7573(i8 - m75702);
                        }
                    }
                } else {
                    if (i6 == 16 || i6 == 0) {
                        Map map2 = pu0.f11856;
                        xl m75712 = nu0Var.m7571();
                        pu0.m8260(m75712);
                        bt0Var3 = new bt0(m75712, nu0Var.m7571());
                    } else {
                        bt0Var3 = new bt0(nu0Var.m7572(nu0Var.m7570(i6, 15) - 1), nu0Var.m7571());
                    }
                    arrayList.add(bt0Var3);
                }
                nu0Var.m7574(bt0Var2);
            }
            vk0.m9708(str);
            return null;
        }
        List m6836 = lr.m6836(arrayList);
        arrayList.clear();
        return m6836;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m6922(gw0 gw0Var, int i2, int i3, int i4) {
        int i5;
        if (i4 == 0) {
            vk0.m9708("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = i3 & 1;
        boolean z2 = false;
        if ((i3 & 8) != 0) {
            byte readByte = this.f9173.readByte();
            byte[] bArr = te3.f14049;
            i5 = readByte & 255;
        } else {
            i5 = 0;
        }
        if ((i3 & 32) != 0) {
            kl klVar = this.f9173;
            klVar.readInt();
            klVar.readByte();
            byte[] bArr2 = te3.f14049;
            i2 -= 5;
        }
        List m6921 = m6921(lt2.m6880(i2, i3, i5), i5, i3, i4);
        hw0 hw0Var = gw0Var.f6362;
        if (i4 != 0 && (i4 & 1) == 0) {
            z2 = true;
        }
        if (z2) {
            dm2.m4862(hw0Var.f6894, hw0Var.f6877 + '[' + i4 + "] onHeaders", new bw0(hw0Var, i4, m6921, z));
            return;
        }
        synchronized (hw0Var) {
            pw0 m5949 = hw0Var.m5949(i4);
            if (m5949 != null) {
                m5949.m8266(ve3.m9668(m6921), z);
                return;
            }
            if (!hw0Var.f6872 && i4 > hw0Var.f6876 && i4 % 2 != hw0Var.f6871 % 2) {
                pw0 pw0Var = new pw0(i4, hw0Var, false, z, ve3.m9668(m6921));
                hw0Var.f6876 = i4;
                hw0Var.f6875.put(Integer.valueOf(i4), pw0Var);
                dm2.m4862(hw0Var.f6873.m5177(), hw0Var.f6877 + '[' + i4 + "] onStream", new jg(3, hw0Var, pw0Var));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [i.zk, java.lang.Object] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m6923(gw0 gw0Var, int i2, int i3, final int i4) {
        String str;
        int i5;
        boolean z;
        boolean z2;
        boolean z3;
        if (i4 != 0) {
            final boolean z4 = i3 & 1;
            if ((i3 & 32) == 0) {
                if ((i3 & 8) != 0) {
                    byte readByte = this.f9173.readByte();
                    byte[] bArr = te3.f14049;
                    i5 = readByte & 255;
                } else {
                    i5 = 0;
                }
                final int m6880 = lt2.m6880(i2, i3, i5);
                kl klVar = this.f9173;
                klVar.getClass();
                final hw0 hw0Var = gw0Var.f6362;
                if (i4 == 0 || (i4 & 1) != 0) {
                    pw0 m5949 = hw0Var.m5949(i4);
                    if (m5949 == null) {
                        gw0Var.f6362.m5953(i4, vg0.PROTOCOL_ERROR);
                        long j = m6880;
                        gw0Var.f6362.m5946(j);
                        klVar.skip(j);
                    } else {
                        String str2 = ve3.f15212;
                        nw0 nw0Var = m5949.f11877;
                        long j2 = m6880;
                        nw0Var.getClass();
                        long j3 = j2;
                        boolean z5 = z4;
                        while (true) {
                            pw0 pw0Var = nw0Var.f10398;
                            if (j3 <= 0) {
                                z = z5;
                                String str3 = ve3.f15212;
                                pw0Var.f11870.m5946(j2);
                                nw0Var.f10398.f11870.O.getClass();
                                break;
                            }
                            synchronized (pw0Var) {
                                z2 = nw0Var.f10400;
                                z = z5;
                                z3 = nw0Var.f10401.f17356 + j3 > nw0Var.f10399;
                            }
                            if (z3) {
                                klVar.skip(j3);
                                nw0Var.f10398.m8263(vg0.FLOW_CONTROL_ERROR);
                                break;
                            }
                            if (z2) {
                                klVar.skip(j3);
                                break;
                            }
                            long mo3602 = klVar.mo3602(nw0Var.f10402, j3);
                            if (mo3602 == -1) {
                                throw new EOFException();
                            }
                            j3 -= mo3602;
                            pw0 pw0Var2 = nw0Var.f10398;
                            synchronized (pw0Var2) {
                                if (nw0Var.f10397) {
                                    zk zkVar = nw0Var.f10402;
                                    zkVar.skip(zkVar.f17356);
                                } else {
                                    zk zkVar2 = nw0Var.f10401;
                                    boolean z6 = zkVar2.f17356 == 0;
                                    zkVar2.mo3320(nw0Var.f10402);
                                    if (z6) {
                                        pw0Var2.notifyAll();
                                    }
                                }
                            }
                            z5 = z;
                        }
                        if (z) {
                            m5949.m8266(it0.f7416, true);
                        }
                    }
                } else {
                    final ?? obj = new Object();
                    long j4 = m6880;
                    klVar.mo3612(j4);
                    klVar.mo3602(obj, j4);
                    dm2.m4862(hw0Var.f6894, hw0Var.f6877 + '[' + i4 + "] onData", new lq0(i4, obj, m6880, z4) { // from class: i.aw0

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ int f2872;

                        /* renamed from: ۦۖۜ, reason: contains not printable characters */
                        public final /* synthetic */ int f2873;

                        /* renamed from: ۦۖ۟, reason: contains not printable characters */
                        public final /* synthetic */ zk f2874;

                        @Override // i.lq0
                        public final Object invoke() {
                            hw0 hw0Var2 = hw0.this;
                            int i6 = this.f2872;
                            zk zkVar3 = this.f2874;
                            int i7 = this.f2873;
                            try {
                                hw0Var2.f6886.getClass();
                                zkVar3.skip(i7);
                                hw0Var2.f6885.m8714(i6, vg0.CANCEL);
                                synchronized (hw0Var2) {
                                    hw0Var2.f6879.remove(Integer.valueOf(i6));
                                }
                            } catch (IOException unused) {
                            }
                            return zw2.f17509;
                        }
                    });
                }
                this.f9173.skip(i5);
                return;
            }
            str = "PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA";
        } else {
            str = "PROTOCOL_ERROR: TYPE_DATA streamId == 0";
        }
        vk0.m9708(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x007e, code lost:
    
        if (r9 > 0) goto L32;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0045. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01fa A[LOOP:2: B:130:0x01c4->B:142:0x01fa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01fc A[SYNTHETIC] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m6924(boolean z, gw0 gw0Var) {
        String str;
        String m5276;
        String str2;
        String str3;
        int readInt;
        Object[] array;
        pw0 pw0Var;
        pw0 pw0Var2;
        try {
            this.f9173.mo3612(9L);
            int m9309 = te3.m9309(this.f9173);
            if (m9309 <= 16384) {
                int readByte = this.f9173.readByte() & 255;
                byte readByte2 = this.f9173.readByte();
                int i2 = readByte2 & 255;
                int readInt2 = this.f9173.readInt();
                final int i3 = Integer.MAX_VALUE & readInt2;
                if (readByte != 8) {
                    Level level = Level.FINE;
                }
                int i4 = 4;
                if (z && readByte != 4) {
                    hb1.m5790(yv0.m10223(readByte), "Expected a SETTINGS frame but was ");
                    return false;
                }
                final vg0 vg0Var = null;
                switch (readByte) {
                    case 0:
                        m6923(gw0Var, m9309, i2, i3);
                        return true;
                    case 1:
                        m6922(gw0Var, m9309, i2, i3);
                        return true;
                    case 2:
                        if (m9309 != 5) {
                            str2 = "TYPE_PRIORITY length: ";
                            str3 = " != 5";
                            m5276 = f30.m5269(m9309, str2, str3);
                            vk0.m9708(m5276);
                            return false;
                        }
                        if (i3 == 0) {
                            m5276 = "TYPE_PRIORITY streamId == 0";
                            vk0.m9708(m5276);
                            return false;
                        }
                        kl klVar = this.f9173;
                        klVar.readInt();
                        klVar.readByte();
                        return true;
                    case 3:
                        if (m9309 != 4) {
                            str2 = "TYPE_RST_STREAM length: ";
                            str3 = " != 4";
                            m5276 = f30.m5269(m9309, str2, str3);
                            vk0.m9708(m5276);
                            return false;
                        }
                        if (i3 != 0) {
                            int readInt3 = this.f9173.readInt();
                            vg0.f15245.getClass();
                            vg0[] values = vg0.values();
                            int length = values.length;
                            int i5 = 0;
                            while (true) {
                                if (i5 < length) {
                                    vg0 vg0Var2 = values[i5];
                                    if (vg0Var2.f15250 == readInt3) {
                                        vg0Var = vg0Var2;
                                    } else {
                                        i5++;
                                    }
                                }
                            }
                            if (vg0Var != null) {
                                final hw0 hw0Var = gw0Var.f6362;
                                if (i3 == 0 || (readInt2 & 1) != 0) {
                                    pw0 m5947 = hw0Var.m5947(i3);
                                    if (m5947 != null) {
                                        synchronized (m5947) {
                                            if (m5947.m8264() == null) {
                                                m5947.f11874 = vg0Var;
                                                m5947.notifyAll();
                                            }
                                        }
                                    }
                                } else {
                                    dm2.m4862(hw0Var.f6894, hw0Var.f6877 + '[' + i3 + "] onReset", new lq0(i3, vg0Var) { // from class: i.cw0

                                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                                        public final /* synthetic */ int f3903;

                                        @Override // i.lq0
                                        public final Object invoke() {
                                            hw0 hw0Var2 = hw0.this;
                                            int i6 = this.f3903;
                                            hw0Var2.f6886.getClass();
                                            synchronized (hw0Var2) {
                                                hw0Var2.f6879.remove(Integer.valueOf(i6));
                                            }
                                            return zw2.f17509;
                                        }
                                    });
                                }
                                return true;
                            }
                            m5276 = f30.m5276(readInt3, "TYPE_RST_STREAM unexpected error code: ");
                        } else {
                            m5276 = "TYPE_RST_STREAM streamId == 0";
                        }
                        vk0.m9708(m5276);
                        return false;
                    case 4:
                        kl klVar2 = this.f9173;
                        if (i3 != 0) {
                            m5276 = "TYPE_SETTINGS streamId != 0";
                        } else {
                            if ((readByte2 & 1) != 0) {
                                if (m9309 != 0) {
                                    m5276 = "FRAME_SIZE_ERROR ack frame should be empty!";
                                }
                                return true;
                            }
                            if (m9309 % 6 == 0) {
                                ud2 ud2Var = new ud2();
                                p21 m3651 = b23.m3651(b23.m3648(0, m9309), 6);
                                int i6 = m3651.f11475;
                                int i7 = m3651.f11476;
                                int i8 = m3651.f11477;
                                if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                                    while (true) {
                                        short readShort = klVar2.readShort();
                                        byte[] bArr = te3.f14049;
                                        int i9 = readShort & 65535;
                                        readInt = klVar2.readInt();
                                        if (i9 == 2) {
                                            if (readInt != 0 && readInt != 1) {
                                                m5276 = "PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1";
                                            }
                                            ud2Var.m9478(i9, readInt);
                                            if (i6 != i7) {
                                            }
                                        } else if (i9 != 4) {
                                            if (i9 == 5 && (readInt < 16384 || readInt > 16777215)) {
                                            }
                                            ud2Var.m9478(i9, readInt);
                                            if (i6 != i7) {
                                                i6 += i8;
                                            }
                                        } else {
                                            if (readInt < 0) {
                                                m5276 = "PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1";
                                            }
                                            ud2Var.m9478(i9, readInt);
                                            if (i6 != i7) {
                                            }
                                        }
                                    }
                                    m5276 = f30.m5276(readInt, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ");
                                }
                                hw0 hw0Var2 = gw0Var.f6362;
                                dm2.m4862(hw0Var2.f6893, vs1.m9757(new StringBuilder(), hw0Var2.f6877, " applyAndAckSettings"), new jg(i4, gw0Var, ud2Var));
                                return true;
                            }
                            str = "TYPE_SETTINGS length % 6 != 0: ";
                            break;
                        }
                        vk0.m9708(m5276);
                        return false;
                    case 5:
                        m6920(gw0Var, m9309, i2, i3);
                        return true;
                    case 6:
                        if (m9309 == 8) {
                            if (i3 != 0) {
                                m5276 = "TYPE_PING streamId != 0";
                                vk0.m9708(m5276);
                                return false;
                            }
                            final int readInt4 = this.f9173.readInt();
                            final int readInt5 = this.f9173.readInt();
                            int i10 = readByte2 & 1;
                            hw0 hw0Var3 = gw0Var.f6362;
                            if (i10 != 0) {
                                synchronized (hw0Var3) {
                                    if (readInt4 == 1) {
                                        hw0Var3.f6887++;
                                    } else if (readInt4 == 2) {
                                        hw0Var3.f6892++;
                                    } else if (readInt4 == 3) {
                                        hw0Var3.notifyAll();
                                    }
                                }
                            } else {
                                dm2 dm2Var = hw0Var3.f6893;
                                String m9757 = vs1.m9757(new StringBuilder(), gw0Var.f6362.f6877, " ping");
                                final hw0 hw0Var4 = gw0Var.f6362;
                                dm2.m4862(dm2Var, m9757, new lq0() { // from class: i.fw0
                                    @Override // i.lq0
                                    public final Object invoke() {
                                        hw0 hw0Var5 = hw0.this;
                                        try {
                                            hw0Var5.f6885.m8712(readInt4, readInt5, true);
                                        } catch (IOException e) {
                                            vg0 vg0Var3 = vg0.PROTOCOL_ERROR;
                                            hw0Var5.m5950(vg0Var3, vg0Var3, e);
                                        }
                                        return zw2.f17509;
                                    }
                                });
                            }
                            return true;
                        }
                        str = "TYPE_PING length != 8: ";
                        break;
                    case 7:
                        if (m9309 >= 8) {
                            if (i3 == 0) {
                                int readInt6 = this.f9173.readInt();
                                int readInt7 = this.f9173.readInt();
                                int i11 = m9309 - 8;
                                vg0.f15245.getClass();
                                vg0[] values2 = vg0.values();
                                int length2 = values2.length;
                                int i12 = 0;
                                while (true) {
                                    if (i12 < length2) {
                                        vg0 vg0Var3 = values2[i12];
                                        if (vg0Var3.f15250 == readInt7) {
                                            vg0Var = vg0Var3;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                                if (vg0Var != null) {
                                    xl xlVar = xl.f16322;
                                    if (i11 > 0) {
                                        xlVar = this.f9173.mo3603(i11);
                                    }
                                    xlVar.getClass();
                                    xlVar.mo9134();
                                    hw0 hw0Var5 = gw0Var.f6362;
                                    synchronized (hw0Var5) {
                                        array = hw0Var5.f6875.values().toArray(new pw0[0]);
                                        hw0Var5.f6872 = true;
                                    }
                                    for (pw0 pw0Var3 : (pw0[]) array) {
                                        if (pw0Var3.f11869 > readInt6 && pw0Var3.m8267()) {
                                            vg0 vg0Var4 = vg0.REFUSED_STREAM;
                                            synchronized (pw0Var3) {
                                                if (pw0Var3.m8264() == null) {
                                                    pw0Var3.f11874 = vg0Var4;
                                                    pw0Var3.notifyAll();
                                                }
                                            }
                                            gw0Var.f6362.m5947(pw0Var3.f11869);
                                        }
                                    }
                                    return true;
                                }
                                m5276 = f30.m5276(readInt7, "TYPE_GOAWAY unexpected error code: ");
                            } else {
                                m5276 = "TYPE_GOAWAY streamId != 0";
                            }
                            vk0.m9708(m5276);
                            return false;
                        }
                        str = "TYPE_GOAWAY length < 8: ";
                        break;
                        break;
                    case 8:
                        try {
                            if (m9309 != 4) {
                                throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + m9309);
                            }
                            long readInt8 = this.f9173.readInt() & 2147483647L;
                            if (readInt8 == 0) {
                                throw new IOException("windowSizeIncrement was 0");
                            }
                            Level level2 = Level.FINE;
                            hw0 hw0Var6 = gw0Var.f6362;
                            if (i3 != 0) {
                                pw0 m5949 = hw0Var6.m5949(i3);
                                if (m5949 != null) {
                                    synchronized (m5949) {
                                        m5949.f11866 += readInt8;
                                        pw0Var2 = m5949;
                                        pw0Var = m5949;
                                        break;
                                    }
                                }
                                return true;
                            }
                            synchronized (hw0Var6) {
                                hw0Var6.f6881 += readInt8;
                                pw0Var2 = hw0Var6;
                            }
                            pw0Var2.notifyAll();
                            pw0Var = pw0Var2;
                            return true;
                        } catch (Exception e) {
                            Logger logger = f9172;
                            yv0.m10222(i3, m9309, 8, i2, true);
                            logger.getClass();
                            throw e;
                        }
                    default:
                        this.f9173.skip(m9309);
                        return true;
                }
            } else {
                str = "FRAME_SIZE_ERROR: ";
            }
            m5276 = f30.m5276(m9309, str);
            vk0.m9708(m5276);
            return false;
        } catch (EOFException unused) {
            return false;
        }
    }
}
