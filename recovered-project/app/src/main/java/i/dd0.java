package i;

import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dd0 extends aj0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f4362;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f4363;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f4364;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dd0(ki2 ki2Var, te teVar, int i2) {
        super(1);
        this.f4362 = i2;
        this.f4364 = ki2Var;
        this.f4363 = teVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd0(BackupRestoreActivity backupRestoreActivity, mi1 mi1Var) {
        super(1);
        this.f4362 = 2;
        this.f4363 = backupRestoreActivity;
        this.f4364 = mi1Var;
    }

    @Override // i.xw0
    public final boolean isCancelled() {
        int i2 = this.f4362;
        return (i2 == 0 || i2 == 1) ? ((te) this.f4363).isCancelled() : ((mi1) this.f4364).m7289();
    }

    @Override // i.aj0
    /* renamed from: ۦۖۢ */
    public final void mo3505(Object obj) {
        mj0 mj0Var;
        ki2 ki2Var;
        int i2 = this.f4362;
        Object obj2 = this.f4364;
        Object obj3 = this.f4363;
        long j = 0;
        if (i2 == 0) {
            mj0Var = (mj0) obj;
            ki2Var = (ki2) obj2;
            Iterator it = mj0Var.f9666.iterator();
            while (it.hasNext()) {
                j += ((mc) it.next()).f9550;
            }
        } else if (i2 != 1) {
            ((BackupRestoreActivity) obj3).runOnUiThread(new o7(this, (mi1) obj2, (ki2) obj, 12));
            return;
        } else {
            mj0Var = (mj0) obj;
            ki2Var = (ki2) obj2;
            Iterator it2 = mj0Var.f9666.iterator();
            while (it2.hasNext()) {
                j += ((mc) it2.next()).f9550;
            }
        }
        ki2Var.f8443 = j;
        ki2Var.f8444 = mj0Var.f9666.size();
        ((te) obj3).m3506(ki2Var);
    }

    @Override // i.aj0
    /* renamed from: ۦۖۨ */
    public final void mo3508(String str) {
        int i2 = this.f4362;
        Object obj = this.f4363;
        if (i2 == 0 || i2 == 1) {
            ((te) obj).m3504(str);
        } else {
            ((BackupRestoreActivity) obj).runOnUiThread(new o7(this, (mi1) this.f4364, str, 11));
        }
    }

    @Override // i.aj0
    /* renamed from: ۦۖ۫ */
    public final void mo3509() {
        int i2 = this.f4362;
        Object obj = this.f4363;
        if (i2 == 0 || i2 == 1) {
            ((te) obj).m3503();
            return;
        }
        mi1 mi1Var = (mi1) this.f4364;
        Objects.requireNonNull(mi1Var);
        ((BackupRestoreActivity) obj).runOnUiThread(new re(mi1Var, 0));
    }
}
