package i;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hw1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f6895;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final yu[] f6896;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f6897;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final wc2 f6898;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final lq f6899;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final lq0 f6900;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f6901;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ReentrantLock f6902 = new ReentrantLock();

    /* JADX WARN: Type inference failed for: r4v4, types: [i.vc2, i.wc2] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, i.lq] */
    public hw1(lq0 lq0Var, int i2) {
        this.f6901 = i2;
        this.f6900 = lq0Var;
        this.f6896 = new yu[i2];
        ne0 ne0Var = xc2.f16198;
        this.f6898 = new vc2(i2);
        ?? obj = new Object();
        if (i2 < 1) {
            jk.m6316("capacity must be >= 1");
            throw null;
        }
        if (i2 > 1073741824) {
            jk.m6316("capacity must be <= 2^30");
            throw null;
        }
        i2 = Integer.bitCount(i2) != 1 ? Integer.highestOneBit(i2 - 1) << 1 : i2;
        obj.f9092 = i2 - 1;
        obj.f9089 = new Object[i2];
        this.f6899 = obj;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m5954(yu yuVar) {
        yuVar.getClass();
        ReentrantLock reentrantLock = this.f6902;
        reentrantLock.lock();
        try {
            this.f6899.m6802(yuVar);
            reentrantLock.unlock();
            this.f6898.m9660();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5955() {
        ReentrantLock reentrantLock = this.f6902;
        reentrantLock.lock();
        try {
            this.f6895 = true;
            for (yu yuVar : this.f6896) {
                if (yuVar != null) {
                    yuVar.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0062, code lost:
    
        r0.mo3808(r5, r8.f15165);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008e A[Catch: all -> 0x00dd, TryCatch #2 {all -> 0x00dd, blocks: (B:13:0x008a, B:15:0x008e, B:17:0x0094, B:19:0x009a, B:20:0x00b4, B:22:0x00ba, B:26:0x00cf, B:27:0x00d4, B:28:0x00d5, B:29:0x00dc), top: B:12:0x008a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d5 A[Catch: all -> 0x00dd, TryCatch #2 {all -> 0x00dd, blocks: (B:13:0x008a, B:15:0x008e, B:17:0x0094, B:19:0x009a, B:20:0x00b4, B:22:0x00ba, B:26:0x00cf, B:27:0x00d4, B:28:0x00d5, B:29:0x00dc), top: B:12:0x008a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5956(cx cxVar) {
        gw1 gw1Var;
        int i2;
        int andDecrement;
        ReentrantLock reentrantLock;
        try {
            try {
                if (cxVar instanceof gw1) {
                    gw1Var = (gw1) cxVar;
                    int i3 = gw1Var.f6365;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        gw1Var.f6365 = i3 - Integer.MIN_VALUE;
                        Object obj = gw1Var.f6364;
                        i2 = gw1Var.f6365;
                        if (i2 != 0) {
                            qk0.m8597(obj);
                            gw1Var.f6363 = this;
                            gw1Var.f6365 = 1;
                            wc2 wc2Var = this.f6898;
                            wc2Var.getClass();
                            int i4 = wc2Var.f15164;
                            do {
                                andDecrement = vc2.f15159.getAndDecrement(wc2Var);
                            } while (andDecrement > i4);
                            Object obj2 = zw2.f17509;
                            Object obj3 = ux.f14912;
                            if (andDecrement <= 0) {
                                qn m3765 = bd3.m3765(y21.m9996(gw1Var));
                                try {
                                    if (!wc2Var.m9661(m3765)) {
                                        while (true) {
                                            int andDecrement2 = vc2.f15159.getAndDecrement(wc2Var);
                                            if (andDecrement2 <= i4) {
                                                if (andDecrement2 <= 0) {
                                                    if (wc2Var.m9661(m3765)) {
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    Object m8664 = m3765.m8664();
                                    Object obj4 = m8664;
                                    if (m8664 != obj3) {
                                        obj4 = obj2;
                                    }
                                    if (obj4 == obj3) {
                                        obj2 = obj4;
                                    }
                                } catch (Throwable th) {
                                    m3765.O();
                                    throw th;
                                }
                            }
                            if (obj2 == obj3) {
                                return obj3;
                            }
                        } else {
                            if (i2 != 1) {
                                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            this = gw1Var.f6363;
                            qk0.m8597(obj);
                        }
                        reentrantLock = this.f6902;
                        lq lqVar = this.f6899;
                        reentrantLock.lock();
                        if (!this.f6895) {
                            uv2.m9594(21, "Connection pool is closed");
                            throw null;
                        }
                        if (lqVar.f9091 == lqVar.f9090 && this.f6897 < this.f6901) {
                            yu yuVar = new yu((n72) this.f6900.invoke());
                            yu[] yuVarArr = this.f6896;
                            int i5 = this.f6897;
                            this.f6897 = i5 + 1;
                            yuVarArr[i5] = yuVar;
                            lqVar.m6802(yuVar);
                        }
                        int i6 = lqVar.f9091;
                        if (i6 == lqVar.f9090) {
                            throw new ArrayIndexOutOfBoundsException();
                        }
                        Object[] objArr = (Object[]) lqVar.f9089;
                        Object obj5 = objArr[i6];
                        objArr[i6] = null;
                        lqVar.f9091 = (i6 + 1) & lqVar.f9092;
                        return (yu) obj5;
                    }
                }
                if (!this.f6895) {
                }
            } finally {
                reentrantLock.unlock();
            }
            reentrantLock = this.f6902;
            lq lqVar2 = this.f6899;
            reentrantLock.lock();
        } catch (Throwable th2) {
            this.f6898.m9660();
            throw th2;
        }
        gw1Var = new gw1(this, cxVar);
        Object obj6 = gw1Var.f6364;
        i2 = gw1Var.f6365;
        if (i2 != 0) {
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5957(StringBuilder sb) {
        lq lqVar = this.f6899;
        ReentrantLock reentrantLock = this.f6902;
        reentrantLock.lock();
        try {
            da1 m8490 = qe3.m8490();
            int i2 = (lqVar.f9090 - lqVar.f9091) & lqVar.f9092;
            for (int i3 = 0; i3 < i2; i3++) {
                if (i3 >= 0) {
                    int i4 = lqVar.f9090;
                    int i5 = lqVar.f9091;
                    int i6 = lqVar.f9092;
                    if (i3 < ((i4 - i5) & i6)) {
                        Object obj = ((Object[]) lqVar.f9089)[(i5 + i3) & i6];
                        obj.getClass();
                        m8490.add(obj);
                    }
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            da1 m8497 = qe3.m8497(m8490);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.f6901 + ", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("permits=");
            wc2 wc2Var = this.f6898;
            wc2Var.getClass();
            sb2.append(Math.max(vc2.f15159.get(wc2Var), 0));
            sb2.append(", ");
            sb.append(sb2.toString());
            sb.append("queue=(size=" + m8497.mo3951() + ")[" + lr.m6817(m8497, null, null, null, null, 63) + "], ");
            sb.append(")");
            sb.append('\n');
            yu[] yuVarArr = this.f6896;
            int length = yuVarArr.length;
            int i7 = 0;
            for (int i8 = 0; i8 < length; i8++) {
                yu yuVar = yuVarArr[i8];
                i7++;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("\t\t[");
                sb3.append(i7);
                sb3.append("] - ");
                sb3.append(yuVar != null ? yuVar.f16986.toString() : null);
                sb.append(sb3.toString());
                sb.append('\n');
                if (yuVar != null) {
                    yuVar.m10221(sb);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
