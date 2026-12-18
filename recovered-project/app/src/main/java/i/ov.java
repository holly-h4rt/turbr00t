package i;

import android.content.Context;
import java.util.LinkedHashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ov {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Object f10893;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final LinkedHashSet f10894;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Context f10895;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final rr f10896;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object f10897;

    public ov(Context context, rr rrVar) {
        this.f10896 = rrVar;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.f10895 = applicationContext;
        this.f10897 = new Object();
        this.f10894 = new LinkedHashSet();
    }

    /* renamed from: ۦۖۢ */
    public abstract void mo7563();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7764(Object obj) {
        synchronized (this.f10897) {
            Object obj2 = this.f10893;
            if (obj2 == null || !obj2.equals(obj)) {
                this.f10893 = obj;
                ((mh) this.f10896.f13003).execute(new z4(17, lr.m6836(this.f10894), this));
            }
        }
    }

    /* renamed from: ۦۖ۫ */
    public abstract Object mo7564();

    /* renamed from: ۦۖ۬ */
    public abstract void mo7565();
}
