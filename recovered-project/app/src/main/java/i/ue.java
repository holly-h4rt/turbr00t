package i;

import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ue extends aj0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ String f14624;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ bf f14625;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ BackupRestoreActivity f14626;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f14627;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ List f14628;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ lx0 f14629;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue(BackupRestoreActivity backupRestoreActivity, mi1 mi1Var, lx0 lx0Var, List list, String str, bf bfVar) {
        super(1);
        this.f14626 = backupRestoreActivity;
        this.f14627 = mi1Var;
        this.f14629 = lx0Var;
        this.f14628 = list;
        this.f14624 = str;
        this.f14625 = bfVar;
    }

    @Override // i.xw0
    public final boolean isCancelled() {
        return this.f14627.m7289();
    }

    @Override // i.aj0
    /* renamed from: ۦۖۢ */
    public final void mo3505(Object obj) {
        BackupRestoreActivity backupRestoreActivity = this.f14626;
        if (backupRestoreActivity.isFinishing()) {
            return;
        }
        int i2 = BackupRestoreActivity.f18095;
        backupRestoreActivity.m10937(this.f14629, this.f14628, this.f14624, true, this.f14627, null, this.f14625);
    }

    @Override // i.aj0
    /* renamed from: ۦۖۨ */
    public final void mo3508(String str) {
        this.f14629.m7000();
        this.f14626.runOnUiThread(new o7(this, this.f14627, str, 9));
    }

    @Override // i.aj0
    /* renamed from: ۦۖ۫ */
    public final void mo3509() {
        this.f14629.m7000();
        this.f14626.runOnUiThread(new re(this.f14627, 1));
    }
}
