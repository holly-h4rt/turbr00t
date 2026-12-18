package i;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fp extends uk2 implements oq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f5696;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5697;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f5698;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f5699;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f5700;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp(l00 l00Var, bx bxVar) {
        super(2, bxVar);
        this.f5697 = 2;
        this.f5696 = l00Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fp(Object obj, Object obj2, bx bxVar, int i2) {
        super(2, bxVar);
        this.f5697 = i2;
        this.f5699 = obj;
        this.f5696 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fp(Object obj, Object obj2, Object obj3, bx bxVar, int i2) {
        super(2, bxVar);
        this.f5697 = i2;
        this.f5700 = obj;
        this.f5699 = obj2;
        this.f5696 = obj3;
    }

    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [int, i.bx] */
    /* JADX WARN: Type inference failed for: r10v6 */
    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        Object obj2;
        Object obj3;
        ?? r10;
        fp fpVar;
        Object obj4;
        Object obj5;
        Object obj6;
        int i2;
        int i3 = this.f5697;
        Object obj7 = this.f5696;
        switch (i3) {
            case 0:
                obj2 = (wl0) this.f5699;
                obj3 = (gp) obj7;
                r10 = 0;
                fpVar = new fp(obj2, obj3, r10, r10);
                fpVar.f5700 = obj;
                break;
            case 1:
                fpVar = new fp((z32) this.f5699, (hw1) obj7, bxVar, 1);
                break;
            case 2:
                fpVar = new fp((l00) obj7, bxVar);
                fpVar.f5700 = obj;
                break;
            case 3:
                obj2 = (l00) this.f5699;
                obj3 = (oq0) obj7;
                r10 = 3;
                fpVar = new fp(obj2, obj3, r10, r10);
                fpVar.f5700 = obj;
                break;
            case 4:
                obj2 = (oq0) this.f5699;
                obj3 = (fn) obj7;
                r10 = 4;
                fpVar = new fp(obj2, obj3, r10, r10);
                fpVar.f5700 = obj;
                break;
            case 5:
                obj2 = (gw) this.f5699;
                obj3 = (kp1) obj7;
                r10 = 5;
                fpVar = new fp(obj2, obj3, r10, r10);
                fpVar.f5700 = obj;
                break;
            case 6:
                obj2 = (xs) this.f5699;
                obj3 = (oq0) obj7;
                r10 = 6;
                fpVar = new fp(obj2, obj3, r10, r10);
                fpVar.f5700 = obj;
                break;
            case 7:
                obj4 = (em) this.f5700;
                obj5 = (jd3) this.f5699;
                obj6 = (hs1) obj7;
                i2 = 7;
                fpVar = new fp(obj4, obj5, obj6, bxVar, i2);
                break;
            default:
                obj4 = (de3) this.f5700;
                obj5 = (sa1) this.f5699;
                obj6 = (wc3) obj7;
                i2 = 8;
                fpVar = new fp(obj4, obj5, obj6, bxVar, i2);
                break;
        }
        return fpVar;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5697;
        return ((fp) create(i2 != 2 ? i2 != 5 ? (tx) obj : (qy1) obj : (wl0) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x02c2, code lost:
    
        i.qk0.m8597(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x02c7, code lost:
    
        return r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02c0, code lost:
    
        if (r4 == 1) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0340, code lost:
    
        if (r9 == 3) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x042b, code lost:
    
        i.qk0.m8597(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0374, code lost:
    
        if (r10 != r8) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0429, code lost:
    
        if (r4 == 1) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        if (r3 != r2) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0080, code lost:
    
        if (r3 == 1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f6, code lost:
    
        i.qk0.m8597(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009e, code lost:
    
        if (r3.mo3458(r4, r16) == r2) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f4, code lost:
    
        if (r0 == 1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if (r3 == 2) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x026b, code lost:
    
        if (i.bd3.m3751(r9, r2, r16) != r8) goto L197;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e1  */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.lang.Object, i.w32] */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zw2 zw2Var;
        Object m5956;
        z32 z32Var;
        ux uxVar;
        wl0 wl0Var;
        Object m8536;
        wh2 wh2Var;
        String str;
        wl0 wl0Var2;
        wh2 wh2Var2;
        Object obj2;
        Object invoke;
        jw jwVar;
        lq0 iuVar;
        int i2;
        xs xsVar;
        xs xsVar2;
        Object invoke2;
        Throwable m3675;
        int i3 = 3;
        int i4 = 0;
        int i5 = 2;
        int i6 = 1;
        bx bxVar = null;
        switch (this.f5697) {
            case 0:
                zw2Var = zw2.f17509;
                ux uxVar2 = ux.f14912;
                int i7 = this.f5698;
                if (i7 == 0) {
                    qk0.m8597(obj);
                    tx txVar = (tx) this.f5700;
                    wl0 wl0Var3 = (wl0) this.f5699;
                    gp gpVar = (gp) this.f5696;
                    kx kxVar = gpVar.f6267;
                    int i8 = gpVar.f6268;
                    if (i8 == -3) {
                        i8 = -2;
                    }
                    al alVar = gpVar.f6269;
                    wx wxVar = wx.f15929;
                    oq0 xbVar = new xb(gpVar, bxVar, i5);
                    gl m5033 = e10.m5033(i8, alVar, 4);
                    kx m6887 = lt2.m6887(txVar.mo5326(), kxVar, true);
                    e20 e20Var = u70.f14475;
                    if (m6887 != e20Var && m6887.mo5993(p12.f11452) == null) {
                        m6887 = m6887.mo5989(e20Var);
                    }
                    qy1 qy1Var = new qy1(m6887, m5033);
                    qy1Var.m9411(wxVar, qy1Var, xbVar);
                    this.f5698 = 1;
                    Object m6861 = lt2.m6861(wl0Var3, qy1Var, true, this);
                    if (m6861 != uxVar2) {
                        m6861 = zw2Var;
                    }
                    return m6861 == uxVar2 ? uxVar2 : zw2Var;
                }
                break;
            case 1:
                ux uxVar3 = ux.f14912;
                int i9 = this.f5698;
                if (i9 != 0) {
                    if (i9 == 1) {
                        z32Var = (z32) this.f5700;
                        qk0.m8597(obj);
                        m5956 = obj;
                    }
                    str = "call to 'resume' before 'invoke' with coroutine";
                    jk.m6318(str);
                    return null;
                }
                qk0.m8597(obj);
                z32 z32Var2 = (z32) this.f5699;
                hw1 hw1Var = (hw1) this.f5696;
                this.f5700 = z32Var2;
                this.f5698 = 1;
                m5956 = hw1Var.m5956(this);
                if (m5956 == uxVar3) {
                    return uxVar3;
                }
                z32Var = z32Var2;
                z32Var.f17119 = m5956;
                return zw2.f17509;
            case 2:
                zw2Var = zw2.f17509;
                l00 l00Var = (l00) this.f5696;
                uxVar = ux.f14912;
                int i10 = this.f5698;
                if (i10 == 0) {
                    qk0.m8597(obj);
                    wl0Var = (wl0) this.f5700;
                    this.f5700 = wl0Var;
                    this.f5698 = 1;
                    m8536 = qe3.m8536(l00Var.f8732.mo5326(), new vz(l00Var, bxVar, i5), this);
                    break;
                } else if (i10 == 1) {
                    wl0Var = (wl0) this.f5700;
                    qk0.m8597(obj);
                    m8536 = obj;
                } else if (i10 == 2) {
                    wh2Var2 = (lz) this.f5699;
                    wl0Var2 = (wl0) this.f5700;
                    qk0.m8597(obj);
                    wl0 wl0Var4 = wl0Var2;
                    wh2Var = wh2Var2;
                    wl0Var = wl0Var4;
                    cm0 cm0Var = new cm0(new yv(new em0(2, new em0(3, new em0(0, new vz(l00Var, bxVar, i4), l00Var.f8729.f9282), new aw(i5, bxVar)), new wz(wh2Var, bxVar, i4)), 1), new xz(l00Var, (bx) null));
                    this.f5700 = null;
                    this.f5699 = null;
                    this.f5698 = 3;
                    if (wl0Var instanceof wm2) {
                        throw ((wm2) wl0Var).f15837;
                    }
                    Object mo3458 = cm0Var.mo3458(wl0Var, this);
                    if (mo3458 != uxVar) {
                        mo3458 = zw2Var;
                    }
                    if (mo3458 != uxVar) {
                        return zw2Var;
                    }
                    return uxVar;
                }
                wh2Var = (wh2) m8536;
                if (wh2Var instanceof lz) {
                    lz lzVar = (lz) wh2Var;
                    Object obj3 = lzVar.f9200;
                    this.f5700 = wl0Var;
                    this.f5699 = lzVar;
                    this.f5698 = 2;
                    if (wl0Var.mo3371(obj3, this) != uxVar) {
                        wl0Var2 = wl0Var;
                        wh2Var2 = wh2Var;
                        wl0 wl0Var42 = wl0Var2;
                        wh2Var = wh2Var2;
                        wl0Var = wl0Var42;
                        cm0 cm0Var2 = new cm0(new yv(new em0(2, new em0(3, new em0(0, new vz(l00Var, bxVar, i4), l00Var.f8729.f9282), new aw(i5, bxVar)), new wz(wh2Var, bxVar, i4)), 1), new xz(l00Var, (bx) null));
                        this.f5700 = null;
                        this.f5699 = null;
                        this.f5698 = 3;
                        if (wl0Var instanceof wm2) {
                        }
                    }
                    return uxVar;
                }
                if (wh2Var instanceof qw2) {
                    str = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542";
                    jk.m6318(str);
                    return null;
                }
                if (wh2Var instanceof r12) {
                    throw ((r12) wh2Var).f12666;
                }
                if (wh2Var instanceof ek0) {
                    return zw2Var;
                }
                cm0 cm0Var22 = new cm0(new yv(new em0(2, new em0(3, new em0(0, new vz(l00Var, bxVar, i4), l00Var.f8729.f9282), new aw(i5, bxVar)), new wz(wh2Var, bxVar, i4)), 1), new xz(l00Var, (bx) null));
                this.f5700 = null;
                this.f5699 = null;
                this.f5698 = 3;
                if (wl0Var instanceof wm2) {
                }
                break;
            case 3:
                l00 l00Var2 = (l00) this.f5699;
                obj2 = ux.f14912;
                int i11 = this.f5698;
                if (i11 == 0) {
                    qk0.m8597(obj);
                    tx txVar2 = (tx) this.f5700;
                    xs m6279 = ji.m6279();
                    nl1 nl1Var = new nl1((oq0) this.f5696, m6279, l00Var2.f8729.m7145(), txVar2.mo5326());
                    p7 p7Var = l00Var2.f8722;
                    Object mo5659 = ((gl) p7Var.f11548).mo5659(nl1Var);
                    if (mo5659 instanceof ip) {
                        Throwable th = ((ip) mo5659).f7378;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (mo5659 instanceof jp) {
                        str = "Check failed.";
                        jk.m6318(str);
                        return null;
                    }
                    if (((AtomicInteger) ((mz) p7Var.f11545).f9939).getAndIncrement() == 0) {
                        qe3.m8504((tx) p7Var.f11547, null, null, new xb(p7Var, bxVar, 10), 3);
                    }
                    this.f5698 = 1;
                    Object m9942 = m6279.m9942(this);
                    if (m9942 != obj2) {
                        return m9942;
                    }
                    return obj2;
                }
                break;
            case 4:
                fn fnVar = (fn) this.f5696;
                ux uxVar4 = ux.f14912;
                int i12 = this.f5698;
                try {
                    if (i12 != 0) {
                        if (i12 == 1) {
                            qk0.m8597(obj);
                            invoke = obj;
                        }
                        str = "call to 'resume' before 'invoke' with coroutine";
                        jk.m6318(str);
                        return null;
                    }
                    qk0.m8597(obj);
                    tx txVar3 = (tx) this.f5700;
                    oq0 oq0Var = (oq0) this.f5699;
                    this.f5698 = 1;
                    invoke = oq0Var.invoke(txVar3, this);
                    if (invoke == uxVar4) {
                        return uxVar4;
                    }
                    fnVar.m5400(invoke);
                } catch (CancellationException unused) {
                    fnVar.f5675 = true;
                    in inVar = fnVar.f5676;
                    if (inVar != null && inVar.f7343.cancel(true)) {
                        fnVar.f5677 = null;
                        fnVar.f5676 = null;
                        fnVar.f5678 = null;
                    }
                } catch (Throwable th2) {
                    fnVar.m5399(th2);
                }
                return zw2.f17509;
            case 5:
                uxVar = ux.f14912;
                int i13 = this.f5698;
                if (i13 == 0) {
                    qk0.m8597(obj);
                    qy1 qy1Var2 = (qy1) this.f5700;
                    NetworkRequest m5703 = ((gw) this.f5699).m5703();
                    if (m5703 == null) {
                        op1 op1Var = ((gw) this.f5699).f6359;
                        op1Var.getClass();
                        if (op1Var == op1.f10838) {
                            m5703 = null;
                        } else {
                            NetworkRequest.Builder removeCapability = new NetworkRequest.Builder().addCapability(12).addCapability(16).removeCapability(15).removeCapability(13);
                            if (Build.VERSION.SDK_INT < 30 || op1Var != op1.f10836) {
                                int ordinal = op1Var.ordinal();
                                if (ordinal == 2) {
                                    i2 = 11;
                                } else if (ordinal != 3) {
                                    if (ordinal == 4) {
                                        removeCapability = removeCapability.addTransportType(0);
                                    }
                                    m5703 = removeCapability.build();
                                } else {
                                    i2 = 18;
                                }
                                removeCapability = removeCapability.addCapability(i2);
                                m5703 = removeCapability.build();
                            } else {
                                m5703 = removeCapability.addCapability(25).build();
                            }
                        }
                    }
                    if (m5703 == null) {
                        qy1Var2.getClass();
                        qy1Var2.f12598.m5651(false, null);
                    } else {
                        z20 z20Var = new z20(i3, qe3.m8504(qy1Var2, null, null, new xb((kp1) this.f5696, qy1Var2, bxVar, 9), 3), qy1Var2);
                        if (Build.VERSION.SDK_INT >= 30) {
                            ce2 ce2Var = ce2.f3691;
                            ConnectivityManager connectivityManager = ((kp1) this.f5696).f8495;
                            ce2Var.getClass();
                            synchronized (ce2.f3690) {
                                LinkedHashMap linkedHashMap = ce2.f3692;
                                if (linkedHashMap.isEmpty()) {
                                    qb1 m8390 = qb1.m8390();
                                    String str2 = oc3.f10659;
                                    m8390.getClass();
                                    try {
                                        connectivityManager.registerDefaultNetworkCallback(ce2Var);
                                    } catch (SecurityException e) {
                                        qb1.m8390().m8393(oc3.f10659, "NetworkRequestConstraintController couldn't register callback", e);
                                        z20Var.invoke(new jw(7));
                                        iuVar = new qb(8);
                                    }
                                } else if (ce2.f3687 && ce2.f3688 != null) {
                                    qb1 m83902 = qb1.m8390();
                                    String str3 = oc3.f10659;
                                    m83902.getClass();
                                    z20Var.invoke(ce2.m3958(m5703, ce2.f3689) ? iw.f7444 : new jw(7));
                                }
                            }
                            iuVar = new jg(6, z20Var, connectivityManager);
                        } else {
                            int i14 = w11.f15520;
                            ConnectivityManager connectivityManager2 = ((kp1) this.f5696).f8495;
                            w11 w11Var = new w11(z20Var);
                            ?? obj4 = new Object();
                            try {
                                qb1 m83903 = qb1.m8390();
                                String str4 = oc3.f10659;
                                m83903.getClass();
                                connectivityManager2.registerNetworkCallback(m5703, w11Var);
                                obj4.f15545 = true;
                            } catch (SecurityException e2) {
                                qb1.m8390().m8393(oc3.f10659, "NetworkRequestConstraintController couldn't register callback", e2);
                                jwVar = new jw(7);
                                z20Var.invoke(jwVar);
                                iuVar = new iu(obj4, connectivityManager2, w11Var, i6);
                                vs0 vs0Var = new vs0(iuVar, 1);
                                this.f5698 = 1;
                                break;
                            } catch (RuntimeException e3) {
                                if (!jj2.m6306(e3.getClass().getName(), "TooManyRequestsException", false)) {
                                    throw e3;
                                }
                                qb1 m83904 = qb1.m8390();
                                String str5 = oc3.f10659;
                                m83904.getClass();
                                jwVar = new jw(7);
                                z20Var.invoke(jwVar);
                                iuVar = new iu(obj4, connectivityManager2, w11Var, i6);
                                vs0 vs0Var2 = new vs0(iuVar, 1);
                                this.f5698 = 1;
                            }
                            iuVar = new iu(obj4, connectivityManager2, w11Var, i6);
                        }
                        vs0 vs0Var22 = new vs0(iuVar, 1);
                        this.f5698 = 1;
                    }
                    return zw2.f17509;
                }
                break;
            case 6:
                ux uxVar5 = ux.f14912;
                int i15 = this.f5698;
                if (i15 != 0) {
                    if (i15 == 1) {
                        xsVar2 = (xs) this.f5700;
                        try {
                            qk0.m8597(obj);
                            xsVar = xsVar2;
                            invoke2 = obj;
                        } catch (Throwable th3) {
                            th = th3;
                            xsVar = xsVar2;
                            invoke2 = new a62(th);
                            m3675 = b62.m3675(invoke2);
                            if (m3675 != null) {
                            }
                            xsVar.m5996(invoke2);
                            return zw2.f17509;
                        }
                    }
                    str = "call to 'resume' before 'invoke' with coroutine";
                    jk.m6318(str);
                    return null;
                }
                qk0.m8597(obj);
                tx txVar4 = (tx) this.f5700;
                xsVar = (xs) this.f5699;
                oq0 oq0Var2 = (oq0) this.f5696;
                try {
                    this.f5700 = xsVar;
                    this.f5698 = 1;
                    invoke2 = oq0Var2.invoke(txVar4, this);
                    if (invoke2 == uxVar5) {
                        return uxVar5;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    xsVar2 = xsVar;
                    xsVar = xsVar2;
                    invoke2 = new a62(th);
                    m3675 = b62.m3675(invoke2);
                    if (m3675 != null) {
                    }
                    xsVar.m5996(invoke2);
                    return zw2.f17509;
                }
                m3675 = b62.m3675(invoke2);
                if (m3675 != null) {
                    xsVar.getClass();
                    invoke2 = new at(false, m3675);
                }
                xsVar.m5996(invoke2);
                return zw2.f17509;
            case 7:
                jd3 jd3Var = (jd3) this.f5699;
                obj2 = ux.f14912;
                int i16 = this.f5698;
                if (i16 == 0) {
                    qk0.m8597(obj);
                    ul0 m5165 = ((em) this.f5700).m5165(jd3Var);
                    mm0 mm0Var = new mm0(2, (hs1) this.f5696, jd3Var);
                    this.f5698 = 1;
                    break;
                }
                break;
            default:
                sa1 sa1Var = (sa1) this.f5699;
                de3 de3Var = (de3) this.f5700;
                obj2 = ux.f14912;
                int i17 = this.f5698;
                if (i17 == 0) {
                    qk0.m8597(obj);
                    Context context = de3Var.f4411;
                    jd3 jd3Var2 = de3Var.f4412;
                    wc3 wc3Var = (wc3) this.f5696;
                    rr rrVar = de3Var.f4406;
                    this.f5698 = 1;
                    int i18 = uc3.f14582;
                    Object obj5 = zw2.f17509;
                    if (jd3Var2.f7699 && Build.VERSION.SDK_INT < 31) {
                        mh mhVar = (mh) rrVar.f13003;
                        mhVar.getClass();
                        Object m85362 = qe3.m8536(bd3.m3764(mhVar), new tv(sa1Var, jd3Var2, wc3Var, context, null, 3), this);
                        if (m85362 == obj2) {
                            obj5 = m85362;
                            break;
                        }
                    }
                } else if (i17 == 1) {
                    qk0.m8597(obj);
                }
                String str6 = fe3.f5581;
                qb1.m8390().getClass();
                in mo2599 = sa1Var.mo2599();
                this.f5698 = 2;
                Object m5372 = fe3.m5372(mo2599, sa1Var, this);
                if (m5372 != obj2) {
                    return m5372;
                }
                return obj2;
        }
    }
}
