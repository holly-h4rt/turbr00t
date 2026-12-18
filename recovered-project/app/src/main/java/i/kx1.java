package i;

import android.content.Context;
import java.util.List;
import kotlin.reflect.KProperty;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kx1 implements s12 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Object f8697 = new Object();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public volatile ix1 f8698;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final tx f8699;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ed1 f8700;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f8701;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final mq0 f8702;

    public kx1(String str, ed1 ed1Var, mq0 mq0Var, tx txVar) {
        this.f8701 = str;
        this.f8700 = ed1Var;
        this.f8702 = mq0Var;
        this.f8699 = txVar;
    }

    @Override // i.s12
    public final Object getValue(Object obj, KProperty kProperty) {
        ix1 ix1Var;
        Context context = (Context) obj;
        context.getClass();
        kProperty.getClass();
        ix1 ix1Var2 = this.f8698;
        if (ix1Var2 != null) {
            return ix1Var2;
        }
        synchronized (this.f8697) {
            if (this.f8698 == null) {
                Context applicationContext = context.getApplicationContext();
                ed1 ed1Var = this.f8700;
                mq0 mq0Var = this.f8702;
                applicationContext.getClass();
                List list = (List) mq0Var.invoke(applicationContext);
                tx txVar = this.f8699;
                jx1 jx1Var = new jx1(applicationContext, this, 0);
                list.getClass();
                this.f8698 = new ix1(new ix1(new l00(new sj0(new rj0(1, jx1Var)), qe3.m8502(new xb(list, null, 6)), ed1Var, txVar)));
            }
            ix1Var = this.f8698;
            ix1Var.getClass();
        }
        return ix1Var;
    }
}
