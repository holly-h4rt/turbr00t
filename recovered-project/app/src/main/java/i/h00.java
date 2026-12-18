package i;

import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h00 extends uk2 implements mq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f6402;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f6403;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6404 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f6405;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f6406;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ l00 f6407;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h00(l00 l00Var, kx kxVar, oq0 oq0Var, bx bxVar) {
        super(1, bxVar);
        this.f6407 = l00Var;
        this.f6402 = kxVar;
        this.f6403 = oq0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h00(z32 z32Var, l00 l00Var, x32 x32Var, bx bxVar) {
        super(1, bxVar);
        this.f6402 = z32Var;
        this.f6407 = l00Var;
        this.f6403 = x32Var;
    }

    @Override // i.mg
    public final bx create(bx bxVar) {
        int i2 = this.f6404;
        Object obj = this.f6403;
        Object obj2 = this.f6402;
        l00 l00Var = this.f6407;
        return i2 != 0 ? new h00(l00Var, (kx) obj2, (oq0) obj, bxVar) : new h00((z32) obj2, l00Var, (x32) obj, bxVar);
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        return ((h00) create((bx) obj)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r4.m6655(r11, true, r10) != r3) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004c, code lost:
    
        if (r11 != r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0035, code lost:
    
        if (r11 != r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d8, code lost:
    
        if (r11 == r3) goto L56;
     */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        z32 z32Var;
        x32 x32Var;
        String str;
        lz lzVar;
        int i2 = this.f6404;
        Object obj2 = this.f6403;
        Object obj3 = this.f6402;
        Object obj4 = ux.f14912;
        l00 l00Var = this.f6407;
        bx bxVar = null;
        if (i2 == 0) {
            x32 x32Var2 = (x32) obj2;
            z32 z32Var2 = (z32) obj3;
            int i3 = this.f6405;
            try {
            } catch (ay unused) {
                Object obj5 = z32Var2.f17119;
                this.f6406 = x32Var2;
                this.f6405 = 3;
                obj = l00Var.m6655(obj5, true, this);
            }
            if (i3 == 0) {
                qk0.m8597(obj);
                this.f6406 = z32Var2;
                this.f6405 = 1;
                obj = l00Var.m6654(this);
                if (obj != obj4) {
                    z32Var = z32Var2;
                }
                return obj4;
            }
            if (i3 == 1) {
                z32Var = (z32) ((Serializable) this.f6406);
                qk0.m8597(obj);
            } else {
                if (i3 == 2) {
                    x32Var = (x32) ((Serializable) this.f6406);
                    qk0.m8597(obj);
                    x32Var.f16055 = ((Number) obj).intValue();
                    obj4 = zw2.f17509;
                    return obj4;
                }
                if (i3 == 3) {
                    x32Var2 = (x32) ((Serializable) this.f6406);
                    qk0.m8597(obj);
                    x32Var2.f16055 = ((Number) obj).intValue();
                    obj4 = zw2.f17509;
                    return obj4;
                }
            }
            z32Var.f17119 = obj;
            mf2 m6656 = l00Var.m6656();
            this.f6406 = x32Var2;
            this.f6405 = 2;
            obj = m6656.m7219();
            if (obj != obj4) {
                x32Var = x32Var2;
                x32Var.f16055 = ((Number) obj).intValue();
                obj4 = zw2.f17509;
            }
            return obj4;
        }
        int i4 = this.f6405;
        if (i4 == 0) {
            qk0.m8597(obj);
            this.f6405 = 1;
            obj = l00.m6650(l00Var, true, this);
        } else if (i4 == 1) {
            qk0.m8597(obj);
        } else {
            if (i4 == 2) {
                lzVar = (lz) this.f6406;
                qk0.m8597(obj);
                Object obj6 = lzVar.f9200;
                if ((obj6 != null ? obj6.hashCode() : 0) != lzVar.f9201) {
                    str = "Data in DataStore was mutated but DataStore is only compatible with Immutable types.";
                    jk.m6318(str);
                    return null;
                }
                if (!y21.m9980(lzVar.f9200, obj)) {
                    this.f6406 = obj;
                    this.f6405 = 3;
                }
                return obj;
            }
            if (i4 == 3) {
                Object obj7 = this.f6406;
                qk0.m8597(obj);
                return obj7;
            }
        }
        lzVar = (lz) obj;
        xb xbVar = new xb((oq0) obj2, lzVar, bxVar, 7);
        this.f6406 = lzVar;
        this.f6405 = 2;
        obj = qe3.m8536((kx) obj3, xbVar, this);
        str = "call to 'resume' before 'invoke' with coroutine";
        jk.m6318(str);
        return null;
    }
}
