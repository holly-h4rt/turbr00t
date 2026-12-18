package i;

import android.content.Context;
import com.turbr00t.idm.R;
import idm.internet.download.manager.backup.AppActionBackupService;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import idm.internet.download.manager.backup.BackupWorker;
import java.util.concurrent.CountDownLatch;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q7 extends aj0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f12061;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f12062;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f12063;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f12064;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q7(Object obj, Object obj2, Object obj3, int i2) {
        super(1);
        this.f12062 = i2;
        this.f12063 = obj;
        this.f12064 = obj2;
        this.f12061 = obj3;
    }

    @Override // i.xw0
    public final boolean isCancelled() {
        int i2 = this.f12062;
        Object obj = this.f12063;
        return (i2 == 0 || i2 == 1) ? ((AppActionBackupService) obj).f18084.get() : i2 != 2 ? ((BackupWorker) obj).m9119() : ((mi1) this.f12064).m7289();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000d, code lost:
    
        if (r0 != 3) goto L12;
     */
    @Override // i.aj0
    /* renamed from: ۦۖۢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3505(Object obj) {
        int i2 = this.f12062;
        Object obj2 = this.f12064;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    ((BackupRestoreActivity) this.f12063).runOnUiThread(new o7(this, (mi1) obj2, (cr) this.f12061, 8));
                    return;
                }
            }
            ((CountDownLatch) obj2).countDown();
        }
        ((CountDownLatch) obj2).countDown();
    }

    @Override // i.aj0
    /* renamed from: ۦۖۨ */
    public final void mo3508(String str) {
        int i2 = this.f12062;
        Object obj = this.f12063;
        Object obj2 = this.f12061;
        Object obj3 = this.f12064;
        if (i2 == 0) {
            ((String[]) obj2)[0] = str;
        } else if (i2 == 1) {
            AppActionBackupService.m10908((Context) obj2, ((AppActionBackupService) obj).getString(R.string.backup_cleanup_failed, str));
        } else if (i2 == 2) {
            ((BackupRestoreActivity) obj).runOnUiThread(new o7(this, (mi1) obj3, str, 7));
            return;
        } else if (i2 != 3) {
            Context context = (Context) obj2;
            BackupWorker.m10960(context, context.getString(R.string.backup_cleanup_failed, str));
        } else {
            ((String[]) obj2)[0] = str;
        }
        ((CountDownLatch) obj3).countDown();
    }

    @Override // i.aj0
    /* renamed from: ۦۖ۫ */
    public final void mo3509() {
        int i2 = this.f12062;
        Object obj = this.f12064;
        if (i2 != 0) {
            int i3 = 1;
            if (i2 != 1 && i2 == 2) {
                ((BackupRestoreActivity) this.f12063).runOnUiThread(new re((mi1) obj, i3));
                return;
            }
        }
        ((CountDownLatch) obj).countDown();
    }
}
