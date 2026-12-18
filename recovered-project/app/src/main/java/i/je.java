package i;

import com.turbr00t.idm.R;
import idm.internet.download.manager.backup.BackupRestoreActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class je {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ BackupRestoreActivity f7724;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f7725;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ mi1 f7726;

    public /* synthetic */ je(BackupRestoreActivity backupRestoreActivity, mi1 mi1Var, int i2) {
        this.f7725 = i2;
        this.f7724 = backupRestoreActivity;
        this.f7726 = mi1Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6244(final long j, final long j2) {
        Runnable runnable;
        final BackupRestoreActivity backupRestoreActivity;
        if (this.f7725 != 0) {
            int i2 = BackupRestoreActivity.f18095;
            backupRestoreActivity = this.f7724;
            final mi1 mi1Var = this.f7726;
            final int i3 = 1;
            runnable = new Runnable() { // from class: i.oe
                @Override // java.lang.Runnable
                public final void run() {
                    int i4 = i3;
                    long j3 = j;
                    long j4 = j2;
                    mi1 mi1Var2 = mi1Var;
                    BackupRestoreActivity backupRestoreActivity2 = backupRestoreActivity;
                    if (i4 != 0) {
                        int i5 = BackupRestoreActivity.f18095;
                        backupRestoreActivity2.m10952(mi1Var2, R.string.backup_downloading, j4 <= 0);
                        if (j4 <= 0) {
                            return;
                        }
                    } else {
                        int i6 = BackupRestoreActivity.f18095;
                        backupRestoreActivity2.m10952(mi1Var2, R.string.backup_uploading, j4 <= 0);
                        if (j4 <= 0) {
                            return;
                        }
                    }
                    mi1Var2.m7279((int) ((j3 * 100) / j4));
                }
            };
        } else {
            int i4 = BackupRestoreActivity.f18095;
            backupRestoreActivity = this.f7724;
            final mi1 mi1Var2 = this.f7726;
            final int i5 = 0;
            runnable = new Runnable() { // from class: i.oe
                @Override // java.lang.Runnable
                public final void run() {
                    int i42 = i5;
                    long j3 = j;
                    long j4 = j2;
                    mi1 mi1Var22 = mi1Var2;
                    BackupRestoreActivity backupRestoreActivity2 = backupRestoreActivity;
                    if (i42 != 0) {
                        int i52 = BackupRestoreActivity.f18095;
                        backupRestoreActivity2.m10952(mi1Var22, R.string.backup_downloading, j4 <= 0);
                        if (j4 <= 0) {
                            return;
                        }
                    } else {
                        int i6 = BackupRestoreActivity.f18095;
                        backupRestoreActivity2.m10952(mi1Var22, R.string.backup_uploading, j4 <= 0);
                        if (j4 <= 0) {
                            return;
                        }
                    }
                    mi1Var22.m7279((int) ((j3 * 100) / j4));
                }
            };
        }
        backupRestoreActivity.runOnUiThread(runnable);
    }
}
