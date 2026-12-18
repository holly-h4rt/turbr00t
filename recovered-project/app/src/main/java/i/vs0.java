package i;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class vs0 implements lq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15420;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ lq0 f15421;

    public /* synthetic */ vs0(lq0 lq0Var, int i2) {
        this.f15420 = i2;
        this.f15421 = lq0Var;
    }

    @Override // i.lq0
    public final Object invoke() {
        int i2 = this.f15420;
        lq0 lq0Var = this.f15421;
        if (i2 != 0) {
            lq0Var.invoke();
            return zw2.f17509;
        }
        try {
            return (List) lq0Var.invoke();
        } catch (SSLPeerUnverifiedException unused) {
            return xf0.f16260;
        }
    }
}
