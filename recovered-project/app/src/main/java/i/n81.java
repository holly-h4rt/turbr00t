package i;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n81 extends e81 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f10098;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f10099;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ed1 f10100;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public d81 f10101;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final zh2 f10102;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f10103;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final ArrayList f10104;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f10105;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public t80 f10106;

    public n81(k81 k81Var) {
        this.f4920 = new mz(7, (byte) 0);
        this.f10105 = true;
        this.f10106 = new t80(12);
        this.f10100 = new ed1(k81Var);
        this.f10104 = new ArrayList();
        d81 d81Var = d81.f4274;
        this.f10101 = d81Var;
        this.f10102 = new zh2(d81Var);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m7516(c81 c81Var) {
        c81Var.getClass();
        m7518("handleLifecycleEvent");
        m7517(c81Var.m3932());
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m7517(d81 d81Var) {
        if (this.f10101 != d81Var) {
            k81 k81Var = (k81) ((WeakReference) this.f10100.f4996).get();
            d81 d81Var2 = this.f10101;
            d81 d81Var3 = d81.f4274;
            d81 d81Var4 = d81.f4273;
            if (d81Var2 == d81Var3 && d81Var == d81Var4) {
                throw new IllegalStateException(("State must be at least '" + d81.f4276 + "' to be moved to '" + d81Var + "' in component " + k81Var).toString());
            }
            if (d81Var2 == d81Var4 && d81Var2 != d81Var) {
                throw new IllegalStateException(("State is '" + d81Var4 + "' and cannot be moved to `" + d81Var + "` in component " + k81Var).toString());
            }
            this.f10101 = d81Var;
            if (this.f10099 || this.f10098 != 0) {
                this.f10103 = true;
                return;
            }
            this.f10099 = true;
            m7519();
            this.f10099 = false;
            if (this.f10101 == d81Var4) {
                this.f10106 = new t80(12);
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m7518(String str) {
        if (this.f10105) {
            y8.m10053().f16627.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(f30.m5288("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m7519() {
        Object obj = ((WeakReference) this.f10100.f4996).get();
        if (obj == null) {
            jk.m6318("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        final k81 k81Var = (k81) obj;
        while (true) {
            t80 t80Var = this.f10106;
            final int i2 = 0;
            if (((yn1) t80Var.f13863).f16898 == 0) {
                break;
            }
            pi0 pi0Var = (pi0) t80Var.f13865;
            if (pi0Var == null) {
                throw new NoSuchElementException("Collection is empty.");
            }
            d81 d81Var = pi0Var.f11706.f9484;
            pi0 pi0Var2 = (pi0) t80Var.f13864;
            if (pi0Var2 == null) {
                throw new NoSuchElementException("Collection is empty.");
            }
            d81 d81Var2 = pi0Var2.f11706.f9484;
            if (d81Var == d81Var2 && this.f10101 == d81Var2) {
                break;
            }
            this.f10103 = false;
            if (this.f10101.compareTo(d81Var) < 0) {
                t80 t80Var2 = this.f10106;
                mq0 mq0Var = new mq0(this) { // from class: i.l81

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ n81 f8866;

                    {
                        this.f8866 = this;
                    }

                    @Override // i.mq0
                    public final Object invoke(Object obj2) {
                        m81 m81Var;
                        String str;
                        int i3 = i2;
                        zw2 zw2Var = zw2.f17509;
                        k81 k81Var2 = k81Var;
                        n81 n81Var = this.f8866;
                        Map.Entry entry = (Map.Entry) obj2;
                        entry.getClass();
                        if (i3 != 0) {
                            j81 j81Var = (j81) entry.getKey();
                            m81Var = (m81) entry.getValue();
                            while (true) {
                                d81 d81Var3 = m81Var.f9484;
                                d81 d81Var4 = n81Var.f10101;
                                ArrayList arrayList = n81Var.f10104;
                                if (d81Var3.compareTo(d81Var4) >= 0 || n81Var.f10103) {
                                    return zw2Var;
                                }
                                t80 t80Var3 = n81Var.f10106;
                                t80Var3.getClass();
                                j81Var.getClass();
                                if (!((yn1) t80Var3.f13863).m10162(j81Var)) {
                                    return zw2Var;
                                }
                                arrayList.add(m81Var.f9484);
                                a81 a81Var = c81.Companion;
                                d81 d81Var5 = m81Var.f9484;
                                a81Var.getClass();
                                d81Var5.getClass();
                                int ordinal = d81Var5.ordinal();
                                c81 c81Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : c81.ON_RESUME : c81.ON_START : c81.ON_CREATE;
                                if (c81Var == null) {
                                    str = "no event up from ";
                                    break;
                                }
                                m81Var.m7195(k81Var2, c81Var);
                                lr.m6840(arrayList);
                            }
                        } else {
                            j81 j81Var2 = (j81) entry.getKey();
                            m81Var = (m81) entry.getValue();
                            while (true) {
                                d81 d81Var6 = m81Var.f9484;
                                d81 d81Var7 = n81Var.f10101;
                                ArrayList arrayList2 = n81Var.f10104;
                                if (d81Var6.compareTo(d81Var7) <= 0 || n81Var.f10103) {
                                    return zw2Var;
                                }
                                t80 t80Var4 = n81Var.f10106;
                                t80Var4.getClass();
                                j81Var2.getClass();
                                if (!((yn1) t80Var4.f13863).m10162(j81Var2)) {
                                    return zw2Var;
                                }
                                a81 a81Var2 = c81.Companion;
                                d81 d81Var8 = m81Var.f9484;
                                a81Var2.getClass();
                                d81Var8.getClass();
                                int ordinal2 = d81Var8.ordinal();
                                c81 c81Var2 = ordinal2 != 2 ? ordinal2 != 3 ? ordinal2 != 4 ? null : c81.ON_PAUSE : c81.ON_STOP : c81.ON_DESTROY;
                                if (c81Var2 == null) {
                                    str = "no event down from ";
                                    break;
                                }
                                arrayList2.add(c81Var2.m3932());
                                m81Var.m7195(k81Var2, c81Var2);
                                lr.m6840(arrayList2);
                            }
                        }
                        ao1.m3527(m81Var.f9484, str);
                        return null;
                    }
                };
                t80Var2.getClass();
                for (pi0 pi0Var3 = (pi0) t80Var2.f13864; pi0Var3 != null; pi0Var3 = pi0Var3.f11707) {
                    if (!pi0Var3.f11704) {
                        mq0Var.invoke(pi0Var3);
                    }
                }
            }
            pi0 pi0Var4 = (pi0) this.f10106.f13864;
            if (!this.f10103 && pi0Var4 != null && this.f10101.compareTo(pi0Var4.f11706.f9484) > 0) {
                t80 t80Var3 = this.f10106;
                final int i3 = 1;
                mq0 mq0Var2 = new mq0(this) { // from class: i.l81

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ n81 f8866;

                    {
                        this.f8866 = this;
                    }

                    @Override // i.mq0
                    public final Object invoke(Object obj2) {
                        m81 m81Var;
                        String str;
                        int i32 = i3;
                        zw2 zw2Var = zw2.f17509;
                        k81 k81Var2 = k81Var;
                        n81 n81Var = this.f8866;
                        Map.Entry entry = (Map.Entry) obj2;
                        entry.getClass();
                        if (i32 != 0) {
                            j81 j81Var = (j81) entry.getKey();
                            m81Var = (m81) entry.getValue();
                            while (true) {
                                d81 d81Var3 = m81Var.f9484;
                                d81 d81Var4 = n81Var.f10101;
                                ArrayList arrayList = n81Var.f10104;
                                if (d81Var3.compareTo(d81Var4) >= 0 || n81Var.f10103) {
                                    return zw2Var;
                                }
                                t80 t80Var32 = n81Var.f10106;
                                t80Var32.getClass();
                                j81Var.getClass();
                                if (!((yn1) t80Var32.f13863).m10162(j81Var)) {
                                    return zw2Var;
                                }
                                arrayList.add(m81Var.f9484);
                                a81 a81Var = c81.Companion;
                                d81 d81Var5 = m81Var.f9484;
                                a81Var.getClass();
                                d81Var5.getClass();
                                int ordinal = d81Var5.ordinal();
                                c81 c81Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : c81.ON_RESUME : c81.ON_START : c81.ON_CREATE;
                                if (c81Var == null) {
                                    str = "no event up from ";
                                    break;
                                }
                                m81Var.m7195(k81Var2, c81Var);
                                lr.m6840(arrayList);
                            }
                        } else {
                            j81 j81Var2 = (j81) entry.getKey();
                            m81Var = (m81) entry.getValue();
                            while (true) {
                                d81 d81Var6 = m81Var.f9484;
                                d81 d81Var7 = n81Var.f10101;
                                ArrayList arrayList2 = n81Var.f10104;
                                if (d81Var6.compareTo(d81Var7) <= 0 || n81Var.f10103) {
                                    return zw2Var;
                                }
                                t80 t80Var4 = n81Var.f10106;
                                t80Var4.getClass();
                                j81Var2.getClass();
                                if (!((yn1) t80Var4.f13863).m10162(j81Var2)) {
                                    return zw2Var;
                                }
                                a81 a81Var2 = c81.Companion;
                                d81 d81Var8 = m81Var.f9484;
                                a81Var2.getClass();
                                d81Var8.getClass();
                                int ordinal2 = d81Var8.ordinal();
                                c81 c81Var2 = ordinal2 != 2 ? ordinal2 != 3 ? ordinal2 != 4 ? null : c81.ON_PAUSE : c81.ON_STOP : c81.ON_DESTROY;
                                if (c81Var2 == null) {
                                    str = "no event down from ";
                                    break;
                                }
                                arrayList2.add(c81Var2.m3932());
                                m81Var.m7195(k81Var2, c81Var2);
                                lr.m6840(arrayList2);
                            }
                        }
                        ao1.m3527(m81Var.f9484, str);
                        return null;
                    }
                };
                t80Var3.getClass();
                for (pi0 pi0Var5 = (pi0) t80Var3.f13865; pi0Var5 != null; pi0Var5 = pi0Var5.f11708) {
                    if (!pi0Var5.f11704) {
                        mq0Var2.invoke(pi0Var5);
                    }
                }
            }
        }
        this.f10103 = false;
        Object obj2 = this.f10101;
        zh2 zh2Var = this.f10102;
        zh2Var.getClass();
        if (obj2 == null) {
            obj2 = uv2.f14893;
        }
        zh2Var.m10366(null, obj2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
    
        r10 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // i.e81
    /* renamed from: ۦۖۨ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo5098(j81 j81Var) {
        int i2;
        j81Var.getClass();
        m7518("removeObserver");
        t80 t80Var = this.f10106;
        t80Var.getClass();
        yn1 yn1Var = (yn1) t80Var.f13863;
        yn1Var.getClass();
        int hashCode = j81Var.hashCode() * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 & 127;
        int i5 = yn1Var.f16900;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = yn1Var.f16902;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j2 = (i4 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i2 = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i5;
                if (y21.m9980(yn1Var.f16901[i2], j81Var)) {
                    break loop0;
                } else {
                    j3 &= j3 - 1;
                }
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        pi0 pi0Var = null;
        if (i2 >= 0) {
            yn1Var.f16898--;
            long[] jArr2 = yn1Var.f16902;
            int i10 = yn1Var.f16900;
            int i11 = i2 >> 3;
            int i12 = (i2 & 7) << 3;
            long j4 = (jArr2[i11] & (~(255 << i12))) | (254 << i12);
            jArr2[i11] = j4;
            jArr2[(((i2 - 7) & i10) + (i10 & 7)) >> 3] = j4;
            yn1Var.f16901[i2] = null;
            ?? r1 = yn1Var.f16903;
            ?? r3 = r1[i2];
            r1[i2] = 0;
            pi0Var = r3;
        }
        pi0 pi0Var2 = pi0Var;
        if (pi0Var2 != null) {
            pi0 pi0Var3 = pi0Var2.f11707;
            pi0 pi0Var4 = pi0Var2.f11708;
            if (pi0Var3 == null) {
                t80Var.f13865 = pi0Var4;
            } else {
                pi0Var3.f11708 = pi0Var4;
            }
            pi0 pi0Var5 = pi0Var2.f11708;
            if (pi0Var5 == null) {
                t80Var.f13864 = pi0Var3;
            } else {
                pi0Var5.f11707 = pi0Var3;
            }
            pi0Var2.f11704 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0258, code lost:
    
        r7[r5] = ((r15 & 127) << r6) | (r37 & (~(255 << r6)));
        r5 = r9[r27];
        r9[r27] = r9[r26];
        r9[r26] = r5;
        r5 = r14[r27];
        r14[r27] = r14[r26];
        r14[r26] = r5;
        r5 = r26 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01da, code lost:
    
        r15 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0283, code lost:
    
        r36 = r6;
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x028d, code lost:
    
        r5 = r4.f16900;
        r6 = i.rb2.f12851;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0293, code lost:
    
        if (r5 == 7) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0295, code lost:
    
        r21 = r5 - (r5 / 8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0299, code lost:
    
        r4.f16899 = r21 - r4.f16898;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x032c, code lost:
    
        r7 = r4.m10161(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0336, code lost:
    
        r4.f16898++;
        r5 = r4.f16899;
        r6 = r4.f16902;
        r8 = r7 >> 3;
        r11 = r6[r8];
        r9 = (r7 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x034e, code lost:
    
        if (((r11 >> r9) & 255) != r29) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0350, code lost:
    
        r13 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0355, code lost:
    
        r4.f16899 = r5 - r13;
        r5 = r4.f16900;
        r11 = (r11 & (~(255 << r9))) | (r34 << r9);
        r6[r8] = r11;
        r6[(((r7 - 7) & r5) + (r5 & 7)) >> 3] = r11;
        r5 = ~r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0353, code lost:
    
        r13 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02a4, code lost:
    
        r34 = r5;
        r5 = r4.f16900;
        r6 = i.rb2.f12851;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x02ac, code lost:
    
        if (r5 == 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x02ae, code lost:
    
        r21 = (r5 << 1) + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x02b2, code lost:
    
        r7 = r4.f16902;
        r8 = r4.f16901;
        r9 = r4.f16903;
        r4.m10160(r21);
        r6 = r4.f16902;
        r11 = r4.f16901;
        r12 = r4.f16903;
        r14 = r4.f16900;
        r15 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02c7, code lost:
    
        if (r15 >= r5) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02d7, code lost:
    
        if (((r7[r15 >> 3] >> ((r15 & 7) << 3)) & 255) >= r29) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02d9, code lost:
    
        r21 = r8[r15];
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02db, code lost:
    
        if (r21 == null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02dd, code lost:
    
        r24 = r21.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02e4, code lost:
    
        r24 = r24 * (-862048943);
        r24 = r24 ^ (r24 << 16);
        r26 = r5;
        r5 = r4.m10161(r24 >>> 7);
        r5 = r24 & 127;
        r24 = r6;
        r28 = r5 >> 3;
        r31 = (r5 & 7) << 3;
        r36 = (r24[r28] & (~(255 << r31))) | (r5 << r31);
        r24[r28] = r36;
        r24[(((r5 - 7) & r14) + (r14 & 7)) >> 3] = r36;
        r11[r5] = r21;
        r12[r5] = r9[r15];
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0325, code lost:
    
        r15 = r15 + 1;
        r6 = r24;
        r5 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02e2, code lost:
    
        r24 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0321, code lost:
    
        r26 = r5;
        r24 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02a1, code lost:
    
        r10 = r9;
        r29 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0331, code lost:
    
        r34 = r5;
        r10 = r9;
        r29 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0120, code lost:
    
        r27 = r10;
        r21 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012e, code lost:
    
        if (((r7 & ((~r7) << 6)) & r27) == 0) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0130, code lost:
    
        r7 = r4.m10161(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0138, code lost:
    
        if (r4.f16899 != 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x014c, code lost:
    
        if (((r4.f16902[r7 >> 3] >> ((r7 & 7) << 3)) & 255) == 254) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x014e, code lost:
    
        r7 = r4.f16900;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0150, code lost:
    
        if (r7 <= 8) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0152, code lost:
    
        r29 = 128;
        r10 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x016b, code lost:
    
        if (java.lang.Long.compare((r4.f16898 << 5) ^ Long.MIN_VALUE, (r7 * 25) ^ Long.MIN_VALUE) > 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x016d, code lost:
    
        r7 = r4.f16902;
        r8 = r4.f16900;
        r9 = r4.f16901;
        r14 = r4.f16903;
        r15 = (r8 + 7) >> 3;
        r12 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x017d, code lost:
    
        if (r12 >= r15) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017f, code lost:
    
        r26 = r12;
        r11 = r7[r12] & r27;
        r7[r26] = ((~r11) + (r11 >>> 7)) & (-72340172838076674L);
        r12 = r26 + 1;
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x019a, code lost:
    
        r34 = r5;
        r7.getClass();
        r5 = r7.length;
        r6 = r5 - 1;
        r5 = r5 - 2;
        r7[r5] = (r7[r5] & 72057594037927935L) | (-72057594037927936L);
        r7[r6] = r7[r20];
        r5 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01bb, code lost:
    
        if (r5 == r8) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01bd, code lost:
    
        r11 = r5 >> 3;
        r12 = (r5 & 7) << 3;
        r26 = (r7[r11] >> r12) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01cb, code lost:
    
        if (r26 == 128) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01cf, code lost:
    
        if (r26 != 254) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01d1, code lost:
    
        r15 = r9[r5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d3, code lost:
    
        if (r15 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d5, code lost:
    
        r15 = r15.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01dc, code lost:
    
        r15 = r15 * (-862048943);
        r26 = r5;
        r5 = (r15 ^ (r15 << 16)) >>> 7;
        r27 = r4.m10161(r5);
        r5 = r5 & r8;
        r36 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01fb, code lost:
    
        if ((((r27 - r5) & r8) / 8) != (((r26 - r5) & r8) / 8)) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01fd, code lost:
    
        r7[r11] = (r7[r11] & (~(255 << r12))) | ((r15 & 127) << r12);
        r7[r36] = r7[r20];
        r5 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0280, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0289, code lost:
    
        r6 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0216, code lost:
    
        r5 = r27 >> 3;
        r37 = r7[r5];
        r6 = (r27 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0224, code lost:
    
        if (((r37 >> r6) & 255) != 128) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0226, code lost:
    
        r7[r5] = (r37 & (~(255 << r6))) | ((r15 & 127) << r6);
        r7[r11] = (r7[r11] & (~(255 << r12))) | (128 << r12);
        r9[r27] = r9[r26];
        r9[r26] = null;
        r14[r27] = r14[r26];
        r14[r26] = null;
        r5 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x027c, code lost:
    
        r7[r36] = r7[r20];
     */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, i.m81] */
    @Override // i.e81
    /* renamed from: ۦۖ۫ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo5099(j81 j81Var) {
        i81 c20Var;
        c81 c81Var;
        int i2;
        int i3;
        int i4;
        pi0 pi0Var;
        int i5;
        m81 m81Var;
        k81 k81Var;
        int i6;
        c81 c81Var2;
        j81Var.getClass();
        m7518("addObserver");
        d81 d81Var = this.f10101;
        d81 d81Var2 = d81.f4273;
        if (d81Var != d81Var2) {
            d81Var2 = d81.f4274;
        }
        ?? obj = new Object();
        obj.f9484 = d81Var2;
        HashMap hashMap = o81.f10607;
        boolean z = j81Var instanceof i81;
        boolean z2 = j81Var instanceof a20;
        int i7 = 2;
        int i8 = 1;
        int i9 = 0;
        if (z && z2) {
            c20Var = new c20((a20) j81Var, (i81) j81Var);
        } else if (z2) {
            c20Var = new c20((a20) j81Var, (i81) null);
        } else if (z) {
            c20Var = (i81) j81Var;
        } else {
            Class<?> cls = j81Var.getClass();
            if (o81.m7632(cls) == 2) {
                Object obj2 = o81.f10607.get(cls);
                obj2.getClass();
                List list = (List) obj2;
                if (list.size() != 1) {
                    int size = list.size();
                    br0[] br0VarArr = new br0[size];
                    if (size <= 0) {
                        c20Var = new v22(br0VarArr, i7);
                    }
                }
                o81.m7633((Constructor) list.get(0), j81Var);
                throw null;
            }
            c20Var = new c20(j81Var);
        }
        obj.f9483 = c20Var;
        t80 t80Var = this.f10106;
        t80Var.getClass();
        yn1 yn1Var = (yn1) t80Var.f13863;
        pi0 pi0Var2 = (pi0) yn1Var.m10163(j81Var);
        int i10 = 3;
        if (pi0Var2 != null) {
            m81Var = pi0Var2.f11706;
            i3 = 1;
            c81Var = null;
            i2 = 0;
            i4 = 3;
        } else {
            pi0 pi0Var3 = new pi0(j81Var, obj);
            int hashCode = j81Var.hashCode() * (-862048943);
            int i11 = hashCode ^ (hashCode << 16);
            int i12 = i11 >>> 7;
            int i13 = i11 & 127;
            int i14 = yn1Var.f16900;
            int i15 = i12 & i14;
            c81Var = null;
            int i16 = 0;
            loop1: while (true) {
                long[] jArr = yn1Var.f16902;
                int i17 = i15 >> 3;
                i2 = i9;
                int i18 = (i15 & 7) << 3;
                long j = (jArr[i17] >>> i18) | ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63));
                i3 = i8;
                long j2 = i13;
                i4 = i10;
                int i19 = i13;
                long j3 = j ^ (j2 * 72340172838076673L);
                long j4 = (j3 - 72340172838076673L) & (~j3);
                long j5 = -9187201950435737472L;
                long j6 = j4 & (-9187201950435737472L);
                while (true) {
                    if (j6 == 0) {
                        break;
                    }
                    int numberOfTrailingZeros = (i15 + (Long.numberOfTrailingZeros(j6) >> 3)) & i14;
                    long j7 = j5;
                    if (y21.m9980(yn1Var.f16901[numberOfTrailingZeros], j81Var)) {
                        pi0Var = pi0Var3;
                        i5 = numberOfTrailingZeros;
                        break loop1;
                    } else {
                        j6 &= j6 - 1;
                        j5 = j7;
                    }
                }
                i8 = i3;
                i16 += 8;
                i15 = (i15 + i16) & i14;
                i10 = i4;
                pi0Var3 = pi0Var3;
                i9 = i2;
                i13 = i19;
            }
            if (i5 < 0) {
                i5 = ~i5;
            }
            yn1Var.f16901[i5] = j81Var;
            yn1Var.f16903[i5] = pi0Var;
            pi0 pi0Var4 = (pi0) t80Var.f13864;
            if (pi0Var4 == null) {
                t80Var.f13865 = pi0Var;
            } else {
                pi0Var4.f11708 = pi0Var;
                pi0Var.f11707 = pi0Var4;
            }
            t80Var.f13864 = pi0Var;
            m81Var = null;
        }
        if (m81Var != null || (k81Var = (k81) ((WeakReference) this.f10100.f4996).get()) == null) {
            return;
        }
        int i20 = (this.f10098 != 0 || this.f10099) ? i3 : i2;
        d81 m7520 = m7520(j81Var);
        this.f10098++;
        while (obj.f9484.compareTo(m7520) < 0) {
            t80 t80Var2 = this.f10106;
            t80Var2.getClass();
            if (!((yn1) t80Var2.f13863).m10162(j81Var)) {
                break;
            }
            d81 d81Var3 = obj.f9484;
            ArrayList arrayList = this.f10104;
            arrayList.add(d81Var3);
            a81 a81Var = c81.Companion;
            d81 d81Var4 = obj.f9484;
            a81Var.getClass();
            d81Var4.getClass();
            int ordinal = d81Var4.ordinal();
            int i21 = i3;
            if (ordinal != i21) {
                i6 = i4;
                c81Var2 = ordinal != 2 ? ordinal != i6 ? c81Var : c81.ON_RESUME : c81.ON_START;
            } else {
                i6 = i4;
                c81Var2 = c81.ON_CREATE;
            }
            if (c81Var2 == null) {
                jw0.m6357(obj.f9484, "no event up from ");
                return;
            }
            obj.m7195(k81Var, c81Var2);
            lr.m6840(arrayList);
            m7520 = m7520(j81Var);
            i3 = i21;
            i4 = i6;
        }
        if (i20 == 0) {
            m7519();
        }
        this.f10098--;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final d81 m7520(j81 j81Var) {
        t80 t80Var = this.f10106;
        t80Var.getClass();
        j81Var.getClass();
        pi0 pi0Var = (pi0) ((yn1) t80Var.f13863).m10163(j81Var);
        pi0 pi0Var2 = pi0Var != null ? pi0Var.f11707 : null;
        d81 d81Var = pi0Var2 != null ? pi0Var2.f11706.f9484 : null;
        ArrayList arrayList = this.f10104;
        d81 d81Var2 = arrayList.isEmpty() ? null : (d81) vs1.m9742(1, arrayList);
        d81 d81Var3 = this.f10101;
        if (d81Var == null || d81Var.compareTo(d81Var3) >= 0) {
            d81Var = d81Var3;
        }
        return (d81Var2 == null || d81Var2.compareTo(d81Var) >= 0) ? d81Var : d81Var2;
    }
}
