package i;

import idm.internet.download.manager.backup.BackupRestoreActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class fe implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5534;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BackupRestoreActivity f5535;

    public /* synthetic */ fe(BackupRestoreActivity backupRestoreActivity, int i2) {
        this.f5534 = i2;
        this.f5535 = backupRestoreActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f5534;
        BackupRestoreActivity backupRestoreActivity = this.f5535;
        if (i2 != 0) {
            int i3 = BackupRestoreActivity.f18095;
            backupRestoreActivity.m10955();
        } else {
            int i4 = BackupRestoreActivity.f18095;
            if (backupRestoreActivity.m10938()) {
                return;
            }
            backupRestoreActivity.finish();
        }
    }
}
