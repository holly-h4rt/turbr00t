package i;

import androidx.work.impl.WorkDatabase_Impl;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e31 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final qb f4823;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final qb f4824;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ReentrantLock f4825;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Object f4826;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final bu2 f4827;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final WorkDatabase_Impl f4828;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final LinkedHashMap f4829;

    public e31(WorkDatabase_Impl workDatabase_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.f4828 = workDatabase_Impl;
        bu2 bu2Var = new bu2(workDatabase_Impl, linkedHashMap, linkedHashMap2, strArr, workDatabase_Impl.f2589, new d31(1, this, e31.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, 0));
        this.f4827 = bu2Var;
        this.f4829 = new LinkedHashMap();
        this.f4825 = new ReentrantLock();
        this.f4823 = new qb(this, 5);
        this.f4824 = new qb(this, 6);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.f4826 = new Object();
        bu2Var.f3426 = new ga(this, 7);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object m5070(uk2 uk2Var) {
        Object m3854;
        WorkDatabase_Impl workDatabase_Impl = this.f4828;
        return ((!workDatabase_Impl.m3366() || workDatabase_Impl.m3359()) && (m3854 = this.f4827.m3854(uk2Var)) == ux.f14912) ? m3854 : zw2.f17509;
    }
}
