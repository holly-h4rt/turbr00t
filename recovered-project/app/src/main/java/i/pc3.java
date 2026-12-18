package i;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pc3 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ArrayList f11640;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ArrayList f11641 = new ArrayList();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final List f11642;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f11643;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public us1 f11644;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f11645;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final zc3 f11646;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final uh0 f11647;

    static {
        qb1.m8389("WorkContinuationImpl");
    }

    public pc3(zc3 zc3Var, String str, uh0 uh0Var, List list, int i2) {
        this.f11646 = zc3Var;
        this.f11645 = str;
        this.f11647 = uh0Var;
        this.f11642 = list;
        this.f11640 = new ArrayList(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (uh0Var == uh0.f14693 && ((hd3) list.get(i3)).f6592.f7723 != Long.MAX_VALUE) {
                jk.m6316("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
                throw null;
            }
            String uuid = ((hd3) list.get(i3)).f6593.toString();
            uuid.getClass();
            this.f11640.add(uuid);
            this.f11641.add(uuid);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static HashSet m8170(pc3 pc3Var) {
        HashSet hashSet = new HashSet();
        pc3Var.getClass();
        return hashSet;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final us1 m8171() {
        if (this.f11643) {
            qb1 m8390 = qb1.m8390();
            TextUtils.join(", ", this.f11640);
            m8390.getClass();
        } else {
            zc3 zc3Var = this.f11646;
            this.f11644 = bd3.m3753(zc3Var.f17251.f6306, "EnqueueRunnable_" + this.f11647.name(), (id2) zc3Var.f17246.f13004, new ga(this, 12));
        }
        return this.f11644;
    }
}
