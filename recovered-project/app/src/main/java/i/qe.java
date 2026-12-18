package i;

import androidx.fragment.app.FragmentManager;
import idm.internet.download.manager.backup.BackupRestoreActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qe extends ur1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ Object f12264;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ int f12265 = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe(FragmentManager fragmentManager) {
        super(false);
        this.f12264 = fragmentManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe(BackupRestoreActivity backupRestoreActivity) {
        super(true);
        this.f12264 = backupRestoreActivity;
    }

    @Override // i.ur1
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo8479() {
        int i2 = this.f12265;
        Object obj = this.f12264;
        if (i2 != 0) {
            ((FragmentManager) obj).handleOnBackPressed();
        } else {
            int i3 = BackupRestoreActivity.f18095;
            ((BackupRestoreActivity) obj).O();
        }
    }
}
