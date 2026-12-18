package i;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xb extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16172;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f16173;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f16174;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f16175;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb(Object obj, bx bxVar, int i2) {
        super(2, bxVar);
        this.f16172 = i2;
        this.f16174 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb(Object obj, Object obj2, bx bxVar, int i2) {
        super(2, bxVar);
        this.f16172 = i2;
        this.f16175 = obj;
        this.f16174 = obj2;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        xb xbVar;
        int i2 = this.f16172;
        Object obj2 = this.f16174;
        switch (i2) {
            case 0:
                return new xb((zb) this.f16175, (fh) obj2, bxVar, 0);
            case 1:
                xbVar = new xb((lg) obj2, bxVar, 1);
                break;
            case 2:
                xbVar = new xb((gp) obj2, bxVar, 2);
                break;
            case 3:
                xbVar = new xb((hp) obj2, bxVar, 3);
                break;
            case 4:
                return new xb((oq0) this.f16175, (qw1) obj2, bxVar, 4);
            case 5:
                return new xb((oq0) this.f16175, (z32) obj2, bxVar, 5);
            case 6:
                xbVar = new xb((List) obj2, bxVar, 6);
                break;
            case 7:
                return new xb((oq0) this.f16175, (lz) obj2, bxVar, 7);
            case 8:
                xbVar = new xb((l00) obj2, bxVar, 8);
                break;
            case 9:
                return new xb((kp1) this.f16175, (qy1) obj2, bxVar, 9);
            case 10:
                return new xb((p7) obj2, bxVar, 10);
            case 11:
                return new xb((bu2) this.f16175, (lq0) obj2, bxVar, 11);
            default:
                xbVar = new xb((wl0) obj2, bxVar, 12);
                break;
        }
        xbVar.f16175 = obj;
        return xbVar;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f16172;
        zw2 zw2Var = zw2.f17509;
        switch (i2) {
            case 0:
            case 4:
            case 5:
            case 7:
            case 9:
            case 10:
            case 11:
                obj = (tx) obj;
                break;
            case 1:
            case 2:
                obj = (qy1) obj;
                break;
            case 3:
                obj = (wl0) obj;
                break;
            case 6:
                obj = (sz) obj;
                break;
            case 8:
                obj = (nl1) obj;
                break;
        }
        return ((xb) create(obj, (bx) obj2)).invokeSuspend(zw2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d3, code lost:
    
        if (r3 == 1) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x01d5, code lost:
    
        i.qk0.m8597(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0243, code lost:
    
        if (i.bd3.m3751(r9, r4, r8) != r0) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0253, code lost:
    
        if (r4 == 1) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x027a, code lost:
    
        if (r8 == r3) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
    
        if (r2.mo3371(r9, r8) == r0) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0041, code lost:
    
        if (r9 != r3) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b2, code lost:
    
        if (((java.util.concurrent.atomic.AtomicInteger) ((i.mz) r0.f11545).f9939).decrementAndGet() != 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009a, code lost:
    
        if (r9 != r3) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a4, code lost:
    
        if (r4.invoke(r9, r8) != r3) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d0, code lost:
    
        if (i.gi.m5574(1000, r8) != r0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f0, code lost:
    
        if (r3 == 1) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0105, code lost:
    
        if (i.l00.m6653(r2, r9, r8) == r0) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
    
        if (r3 == 1) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x010f, code lost:
    
        if (r3 == 1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0170, code lost:
    
        i.qk0.m8597(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0173, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x012f, code lost:
    
        if (r3 == 1) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0144, code lost:
    
        if (i.bd3.m3749(r2, r9, r8) == r0) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x014e, code lost:
    
        if (r3 == 1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x016e, code lost:
    
        if (r3 == 1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0191, code lost:
    
        if (r4 == 1) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0255, code lost:
    
        i.qk0.m8597(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ab, code lost:
    
        if (r8 == r3) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01b5, code lost:
    
        if (r3 == 1) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01c9, code lost:
    
        if (r2.mo5181(r9, r8) == r0) goto L133;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00a4 -> B:35:0x00a6). Please report as a decompilation issue!!! */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        ux uxVar;
        String str;
        xb xbVar;
        switch (this.f16172) {
            case 0:
                obj2 = zw2.f17509;
                uxVar = ux.f14912;
                int i2 = this.f16173;
                if (i2 == 0) {
                    qk0.m8597(obj);
                    sb sbVar = ((zb) this.f16175).f17229;
                    fh fhVar = (fh) this.f16174;
                    this.f16173 = 1;
                    Object mo3371 = ((tb) sbVar).f13911.mo3371(fhVar, this);
                    if (mo3371 != uxVar) {
                        mo3371 = obj2;
                        break;
                    }
                }
                break;
            case 1:
                obj2 = ux.f14912;
                int i3 = this.f16173;
                if (i3 == 0) {
                    qk0.m8597(obj);
                    qy1 qy1Var = (qy1) this.f16175;
                    lg lgVar = (lg) this.f16174;
                    kg kgVar = new kg(lgVar, qy1Var);
                    ov ovVar = lgVar.f8966;
                    ovVar.getClass();
                    synchronized (ovVar.f10897) {
                        if (ovVar.f10894.add(kgVar)) {
                            if (ovVar.f10894.size() == 1) {
                                ovVar.f10893 = ovVar.mo7564();
                                qb1 m8390 = qb1.m8390();
                                int i4 = pv.f11860;
                                Objects.toString(ovVar.f10893);
                                m8390.getClass();
                                ovVar.mo7565();
                            }
                            Object jwVar = lgVar.mo5684(ovVar.f10893) ? new jw(lgVar.mo5685()) : iw.f7444;
                            qy1Var.getClass();
                            qy1Var.mo5659(jwVar);
                        }
                    }
                    jg jgVar = new jg(0, (lg) this.f16174, kgVar);
                    this.f16173 = 1;
                    break;
                }
                break;
            case 2:
                obj2 = ux.f14912;
                int i5 = this.f16173;
                if (i5 == 0) {
                    qk0.m8597(obj);
                    qy1 qy1Var2 = (qy1) this.f16175;
                    gp gpVar = (gp) this.f16174;
                    this.f16173 = 1;
                    break;
                }
                break;
            case 3:
                obj2 = zw2.f17509;
                uxVar = ux.f14912;
                int i6 = this.f16173;
                if (i6 == 0) {
                    qk0.m8597(obj);
                    wl0 wl0Var = (wl0) this.f16175;
                    hp hpVar = (hp) this.f16174;
                    this.f16173 = 1;
                    Object mo3458 = hpVar.f6804.mo3458(wl0Var, this);
                    if (mo3458 != uxVar) {
                        mo3458 = obj2;
                        break;
                    }
                }
                break;
            case 4:
                obj2 = ux.f14912;
                int i7 = this.f16173;
                if (i7 == 0) {
                    qk0.m8597(obj);
                    oq0 oq0Var = (oq0) this.f16175;
                    qw1 qw1Var = (qw1) this.f16174;
                    this.f16173 = 1;
                    Object invoke = oq0Var.invoke(qw1Var, this);
                    if (invoke != obj2) {
                        return invoke;
                    }
                    return obj2;
                }
                break;
            case 5:
                obj2 = ux.f14912;
                int i8 = this.f16173;
                if (i8 == 0) {
                    qk0.m8597(obj);
                    oq0 oq0Var2 = (oq0) this.f16175;
                    Object obj3 = ((z32) this.f16174).f17119;
                    this.f16173 = 1;
                    Object invoke2 = oq0Var2.invoke(obj3, this);
                    if (invoke2 != obj2) {
                        return invoke2;
                    }
                    return obj2;
                }
                break;
            case 6:
                obj2 = ux.f14912;
                int i9 = this.f16173;
                if (i9 == 0) {
                    qk0.m8597(obj);
                    sz szVar = (sz) this.f16175;
                    List list = (List) this.f16174;
                    this.f16173 = 1;
                    break;
                }
                break;
            case 7:
                obj2 = ux.f14912;
                int i10 = this.f16173;
                if (i10 == 0) {
                    qk0.m8597(obj);
                    oq0 oq0Var3 = (oq0) this.f16175;
                    Object obj4 = ((lz) this.f16174).f9200;
                    this.f16173 = 1;
                    Object invoke3 = oq0Var3.invoke(obj4, this);
                    if (invoke3 != obj2) {
                        return invoke3;
                    }
                    return obj2;
                }
                break;
            case 8:
                obj2 = ux.f14912;
                int i11 = this.f16173;
                if (i11 == 0) {
                    qk0.m8597(obj);
                    nl1 nl1Var = (nl1) this.f16175;
                    l00 l00Var = (l00) this.f16174;
                    this.f16173 = 1;
                    break;
                }
                break;
            case 9:
                obj2 = ux.f14912;
                int i12 = this.f16173;
                if (i12 == 0) {
                    qk0.m8597(obj);
                    this.f16173 = 1;
                    break;
                } else {
                    if (i12 == 1) {
                        qk0.m8597(obj);
                    }
                    str = "call to 'resume' before 'invoke' with coroutine";
                    jk.m6318(str);
                    return null;
                }
                qb1 m83902 = qb1.m8390();
                String str2 = oc3.f10659;
                m83902.getClass();
                ((qy1) this.f16174).mo5659(new jw(7));
                return zw2.f17509;
            case 10:
                p7 p7Var = (p7) this.f16174;
                uxVar = ux.f14912;
                int i13 = this.f16173;
                if (i13 == 0) {
                    qk0.m8597(obj);
                    if (((AtomicInteger) ((mz) p7Var.f11545).f9939).get() <= 0) {
                        str = "Check failed.";
                        jk.m6318(str);
                        return null;
                    }
                    bd3.m3763(((tx) p7Var.f11547).mo5326());
                    xbVar = (xb) p7Var.f11549;
                    gl glVar = (gl) p7Var.f11548;
                    this.f16175 = xbVar;
                    this.f16173 = 1;
                    glVar.getClass();
                    obj = gl.m5642(glVar, this);
                    break;
                } else if (i13 == 1) {
                    xbVar = (xb) this.f16175;
                    qk0.m8597(obj);
                    this.f16175 = null;
                    this.f16173 = 2;
                    break;
                } else {
                    if (i13 == 2) {
                        qk0.m8597(obj);
                        break;
                    }
                    str = "call to 'resume' before 'invoke' with coroutine";
                    jk.m6318(str);
                    return null;
                }
            case 11:
                lq0 lq0Var = (lq0) this.f16174;
                uxVar = ux.f14912;
                int i14 = this.f16173;
                try {
                    if (i14 == 0) {
                        qk0.m8597(obj);
                        bu2 bu2Var = (bu2) this.f16175;
                        this.f16173 = 1;
                        obj = bu2.m3850(bu2Var, this);
                        break;
                    } else {
                        if (i14 == 1) {
                            qk0.m8597(obj);
                        }
                        str = "call to 'resume' before 'invoke' with coroutine";
                        jk.m6318(str);
                        return null;
                    }
                    return zw2.f17509;
                } finally {
                    lq0Var.invoke();
                }
            default:
                obj2 = ux.f14912;
                int i15 = this.f16173;
                if (i15 == 0) {
                    qk0.m8597(obj);
                    Object obj5 = this.f16175;
                    wl0 wl0Var2 = (wl0) this.f16174;
                    this.f16173 = 1;
                    break;
                }
                break;
        }
    }
}
