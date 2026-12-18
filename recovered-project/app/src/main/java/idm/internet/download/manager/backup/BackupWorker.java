package idm.internet.download.manager.backup;

import acr.browser.lightning.app.IDMContextWrapper;
import acr.browser.lightning.database.passwords.PasswordDatabase;
import android.content.Context;
import android.text.TextUtils;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.turbr00t.idm.R;
import i.cr;
import i.d43;
import i.lt2;
import i.oa1;
import i.q7;
import i.qa1;
import i.ra1;
import i.vd;
import i.yy;
import java.util.concurrent.CountDownLatch;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class BackupWorker extends Worker {
    public BackupWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m10960(Context context, String str) {
        try {
            d43.m4567(context).m7965(str);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r11v18, types: [i.ra1, java.lang.Object] */
    @Override // androidx.work.Worker
    /* renamed from: ۦۖۢ */
    public final ra1 mo2600() {
        Context context = this.f13414;
        try {
            String str = d43.m4567(context).f11169;
            if (TextUtils.isEmpty(str)) {
                return new oa1();
            }
            BackupScheduleConfig backupScheduleConfig = (BackupScheduleConfig) d43.f4186.m10087(BackupScheduleConfig.class, str);
            if (backupScheduleConfig == null || !backupScheduleConfig.isEnabled()) {
                return new oa1();
            }
            if (!lt2.m6879(context, backupScheduleConfig)) {
                return new Object();
            }
            yy yyVar = new yy(context);
            cr m10249 = yyVar.m10249(backupScheduleConfig.getProviderType());
            int m10243 = yyVar.m10243(backupScheduleConfig.getProviderType(), m10249);
            if (m10243 != 1) {
                m10960(context, yyVar.m10242(m10243));
                return new oa1();
            }
            Integer[] selectedDataCategories = backupScheduleConfig.getSelectedDataCategories();
            if (selectedDataCategories == null || selectedDataCategories.length == 0) {
                m10960(context, IDMContextWrapper.wrapWithAppLanguage(context).getString(R.string.backup_no_data_categories_selected));
                return new oa1();
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            String[] strArr = new String[1];
            String decryptedBackupPassword = backupScheduleConfig.getDecryptedBackupPassword();
            if (TextUtils.isEmpty(decryptedBackupPassword) && backupScheduleConfig.hasSelectedDataCategory(15) && !backupScheduleConfig.isUnencryptedBrowserPasswordsConfirmed() && PasswordDatabase.getInstance(context).hasPasswords()) {
                m10960(context, context.getString(R.string.browser_passwords_raw_backup_confirmation_required));
                return new oa1();
            }
            yyVar.m10244(m10249, selectedDataCategories, decryptedBackupPassword, null, new q7(this, countDownLatch, strArr, 3));
            countDownLatch.await();
            if (!TextUtils.isEmpty(strArr[0])) {
                m10960(context, strArr[0]);
                return new oa1();
            }
            int maxBackupsToKeep = backupScheduleConfig.getMaxBackupsToKeep();
            if (maxBackupsToKeep > 0) {
                CountDownLatch countDownLatch2 = new CountDownLatch(1);
                q7 q7Var = new q7(this, countDownLatch2, context, 4);
                if (maxBackupsToKeep <= 0) {
                    q7Var.m3506(null);
                } else {
                    m10249.mo4055(new vd(yyVar, q7Var, maxBackupsToKeep, m10249));
                }
                countDownLatch2.await();
            }
            return new qa1();
        } catch (Exception e) {
            m10960(context, e.getMessage());
            return new oa1();
        }
    }
}
