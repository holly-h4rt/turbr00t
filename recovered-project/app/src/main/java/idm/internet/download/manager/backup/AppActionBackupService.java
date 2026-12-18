package idm.internet.download.manager.backup;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.app.IDMContextWrapper;
import acr.browser.lightning.database.passwords.PasswordDatabase;
import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import i.cr;
import i.d43;
import i.kq1;
import i.lt2;
import i.q7;
import i.rz0;
import i.t8;
import i.vd;
import i.yy;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class AppActionBackupService extends IntentService {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final AtomicBoolean f18084;

    public AppActionBackupService() {
        super("AppActionBackupService");
        this.f18084 = new AtomicBoolean(false);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m10908(Context context, String str) {
        try {
            d43.m4567(context).m7965(str);
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m10909(Context context, int i2) {
        try {
            BackupScheduleConfig m6912 = lt2.m6912(context);
            if (i2 == 1 && m6912.isEnabled() && m6912.getAppAction() == 0) {
                lt2.m6900(context.getApplicationContext(), m6912);
            } else if (m6912.isEnabled() && m6912.getAppAction() == i2) {
                long intervalHours = m6912.getIntervalHours() * 3600000;
                if (intervalHours <= 0) {
                    intervalHours = 21600000;
                }
                long j = d43.m4567(context).f11173;
                if (System.currentTimeMillis() - j >= intervalHours && lt2.m6879(context, m6912)) {
                    Intent intent = new Intent(context, (Class<?>) AppActionBackupService.class);
                    intent.putExtra("config_json", d43.f4186.m10100(m6912));
                    intent.putExtra("last_backup_timestamp", j);
                    rz0.m9082(context, intent);
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(IDMContextWrapper.wrapWithAppLanguage(context));
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        BrowserApp.initApp(getApplication(), getApplicationContext());
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onDestroy() {
        this.f18084.set(true);
        super.onDestroy();
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0104, code lost:
    
        if (r3 != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0118, code lost:
    
        if (r2 == false) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.IntentService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onHandleIntent(Intent intent) {
        Throwable th;
        String stringExtra;
        long longExtra;
        BackupScheduleConfig backupScheduleConfig;
        Context applicationContext;
        yy yyVar;
        cr m10249;
        int m10243;
        if (intent != null) {
            int i2 = 1;
            boolean z = false;
            Object[] objArr = 0;
            try {
                stringExtra = intent.getStringExtra("config_json");
                longExtra = intent.getLongExtra("last_backup_timestamp", 0L);
            } catch (Throwable th2) {
                th = th2;
            }
            if (!TextUtils.isEmpty(stringExtra) && (backupScheduleConfig = (BackupScheduleConfig) d43.f4186.m10087(BackupScheduleConfig.class, stringExtra)) != null && backupScheduleConfig.isEnabled() && lt2.m6879(this, backupScheduleConfig)) {
                long intervalHours = backupScheduleConfig.getIntervalHours() * 3600000;
                if (intervalHours <= 0) {
                    intervalHours = 21600000;
                }
                if (System.currentTimeMillis() - longExtra >= intervalHours) {
                    boolean m10910 = m10910(getString(R.string.backup_in_progress));
                    try {
                        applicationContext = getApplicationContext();
                        yyVar = new yy(applicationContext);
                        m10249 = yyVar.m10249(backupScheduleConfig.getProviderType());
                        m10243 = yyVar.m10243(backupScheduleConfig.getProviderType(), m10249);
                    } catch (Throwable th3) {
                        th = th3;
                        z = m10910;
                        try {
                            m10908(getApplicationContext(), th.getMessage());
                        } catch (Throwable th4) {
                            if (z) {
                                stopForeground(true);
                            }
                            Process.killProcess(Process.myPid());
                            throw th4;
                        }
                    }
                    if (m10243 != 1) {
                        m10908(applicationContext, yyVar.m10242(m10243));
                        if (m10910) {
                            stopForeground(true);
                        }
                    } else {
                        Integer[] selectedDataCategories = backupScheduleConfig.getSelectedDataCategories();
                        if (selectedDataCategories == null || selectedDataCategories.length == 0) {
                            m10908(applicationContext, getString(R.string.backup_no_data_categories_selected));
                        } else {
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            String[] strArr = new String[1];
                            String decryptedBackupPassword = backupScheduleConfig.getDecryptedBackupPassword();
                            if (TextUtils.isEmpty(decryptedBackupPassword) && backupScheduleConfig.hasSelectedDataCategory(15) && !backupScheduleConfig.isUnencryptedBrowserPasswordsConfirmed() && PasswordDatabase.getInstance(applicationContext).hasPasswords()) {
                                m10908(applicationContext, applicationContext.getString(R.string.browser_passwords_raw_backup_confirmation_required));
                                if (m10910) {
                                    stopForeground(true);
                                }
                            } else {
                                yyVar.m10244(m10249, selectedDataCategories, decryptedBackupPassword, null, new q7(this, countDownLatch, strArr, objArr == true ? 1 : 0));
                                countDownLatch.await();
                                if (TextUtils.isEmpty(strArr[0])) {
                                    int maxBackupsToKeep = backupScheduleConfig.getMaxBackupsToKeep();
                                    if (maxBackupsToKeep > 0) {
                                        CountDownLatch countDownLatch2 = new CountDownLatch(1);
                                        q7 q7Var = new q7(this, countDownLatch2, applicationContext, i2);
                                        if (maxBackupsToKeep <= 0) {
                                            q7Var.m3506(null);
                                        } else {
                                            m10249.mo4055(new vd(yyVar, q7Var, maxBackupsToKeep, m10249));
                                        }
                                        countDownLatch2.await();
                                    }
                                    if (m10910) {
                                        stopForeground(true);
                                    }
                                } else {
                                    m10908(applicationContext, strArr[0]);
                                    if (m10910) {
                                        stopForeground(true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        Process.killProcess(Process.myPid());
    }

    public final void onTimeout(int i2, int i3) {
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m10910(String str) {
        int i2 = Build.VERSION.SDK_INT;
        Context applicationContext = getApplicationContext();
        rz0.m9022(this);
        kq1 kq1Var = new kq1(applicationContext, "idm_plus_download_maintenance_notification");
        kq1Var.f8520 = kq1.m6569(str);
        kq1Var.f8530.icon = t8.m9247(getApplicationContext());
        kq1Var.f8512 = -1;
        kq1Var.f8530.when = System.currentTimeMillis();
        kq1Var.m6570(getString(R.string.my_app_name));
        kq1Var.m6572();
        if (i2 >= 31) {
            kq1Var.f8531 = 1;
        }
        startForeground(8, kq1Var.m6578());
        return true;
    }
}
