package i;

import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class te extends aj0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ BackupRestoreActivity f14035;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f14036;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ cr f14037;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f14038;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te(BackupRestoreActivity backupRestoreActivity, mi1 mi1Var, int i2, cr crVar) {
        super(1);
        this.f14035 = backupRestoreActivity;
        this.f14036 = mi1Var;
        this.f14038 = i2;
        this.f14037 = crVar;
    }

    @Override // i.xw0
    public final boolean isCancelled() {
        return this.f14036.m7289() || this.f14035.isFinishing();
    }

    @Override // i.aj0
    /* renamed from: ۦۖۢ */
    public final void mo3505(Object obj) {
        this.f14035.runOnUiThread(new se(this, this.f14036, this.f14038, (ki2) obj, this.f14037));
    }

    @Override // i.aj0
    /* renamed from: ۦۖۨ */
    public final void mo3508(String str) {
        this.f14035.runOnUiThread(new o7(this, this.f14036, str, 6));
    }

    @Override // i.aj0
    /* renamed from: ۦۖ۫ */
    public final void mo3509() {
        mi1 mi1Var = this.f14036;
        Objects.requireNonNull(mi1Var);
        this.f14035.runOnUiThread(new re(mi1Var, 0));
    }
}
