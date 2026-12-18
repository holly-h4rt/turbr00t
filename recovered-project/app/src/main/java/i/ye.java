package i;

import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ye extends aj0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ af f16729;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ BackupRestoreActivity f16730;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f16731;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ cr f16732;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f16733;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye(BackupRestoreActivity backupRestoreActivity, mi1 mi1Var, ArrayList arrayList, cr crVar, af afVar) {
        super(1);
        this.f16730 = backupRestoreActivity;
        this.f16731 = mi1Var;
        this.f16733 = arrayList;
        this.f16732 = crVar;
        this.f16729 = afVar;
    }

    @Override // i.xw0
    public final boolean isCancelled() {
        return this.f16731.m7289();
    }

    @Override // i.aj0
    /* renamed from: ۦۖۢ */
    public final void mo3505(Object obj) {
        this.f16730.runOnUiThread(new l1(this, this.f16731, this.f16733, this.f16732, this.f16729, 3));
    }

    @Override // i.aj0
    /* renamed from: ۦۖۨ */
    public final void mo3508(String str) {
        this.f16730.runOnUiThread(new l1(this, this.f16731, str, this.f16732, this.f16729));
    }

    @Override // i.aj0
    /* renamed from: ۦۖ۫ */
    public final void mo3509() {
        this.f16730.runOnUiThread(new xd(this, this.f16731, this.f16732, this.f16729, 3));
    }
}
