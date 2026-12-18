package i;

import android.view.View;
import java.util.Collection;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i00 extends p71 implements mq0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f6947;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f6948;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i00(Object obj, int i2) {
        super(1);
        this.f6947 = i2;
        this.f6948 = obj;
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        int i2 = this.f6947;
        if (i2 == 0) {
            Throwable th = (Throwable) obj;
            l00 l00Var = (l00) this.f6948;
            if (th != null) {
                l00Var.f8729.m7147(new ek0(th));
            }
            if (l00Var.f8727.f2778 != p12.f11456) {
                ((vj0) l00Var.f8727.getValue()).close();
            }
        } else {
            if (i2 == 1) {
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Collection collection = (Collection) this.f6948;
                View view = (View) entry.getValue();
                u53 u53Var = i63.f7043;
                return Boolean.valueOf(lr.m6831(collection, z53.m10322(view)));
            }
            ((la1) this.f6948).cancel(false);
        }
        return zw2.f17509;
    }
}
