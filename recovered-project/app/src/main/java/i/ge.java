package i;

import com.turbr00t.idm.R;
import idm.internet.download.manager.backup.BackupRestoreActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ge implements lf, li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ BackupRestoreActivity f6116;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Integer[] f6117;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f6118;

    public /* synthetic */ ge(BackupRestoreActivity backupRestoreActivity, Integer[] numArr, String str) {
        this.f6116 = backupRestoreActivity;
        this.f6117 = numArr;
        this.f6118 = str;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = BackupRestoreActivity.f18095;
        this.f6116.m10939(this.f6118, this.f6117);
    }

    @Override // i.lf
    /* renamed from: ۦۖ۫ */
    public void mo5474(boolean z) {
        int i2 = BackupRestoreActivity.f18095;
        BackupRestoreActivity backupRestoreActivity = this.f6116;
        cr m10931 = backupRestoreActivity.m10931();
        Integer[] numArr = this.f6117;
        String str = this.f6118;
        ((m10931 == null || !m10931.mo4057()) ? new ei1(backupRestoreActivity).title(R.string.backup_destination).content(backupRestoreActivity.m10923(m10931)).positiveText(R.string.configure).onPositive(new wd(backupRestoreActivity, 7)).neutralText(R.string.local_file).onNeutral(new ge(backupRestoreActivity, numArr, str)).negativeText(R.string.action_cancel) : new ei1(backupRestoreActivity).title(R.string.backup_destination).items(m10931.mo4053(), backupRestoreActivity.getString(R.string.local_file)).itemsCallback(new g4(backupRestoreActivity, m10931, numArr, str, 4))).show();
    }
}
