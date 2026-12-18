package i;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.activity.result.ActivityResult;
import com.turbr00t.idm.R;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.io.File;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class wd implements ji1, u2, i01, li1, ff {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15710;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BackupRestoreActivity f15711;

    public /* synthetic */ wd(BackupRestoreActivity backupRestoreActivity, int i2) {
        this.f15710 = i2;
        this.f15711 = backupRestoreActivity;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f15710;
        BackupRestoreActivity backupRestoreActivity = this.f15711;
        if (i2 == 3) {
            int i3 = BackupRestoreActivity.f18095;
            backupRestoreActivity.m10940(new fe(backupRestoreActivity, 0));
        } else if (i2 != 5) {
            backupRestoreActivity.f18096.performClick();
        } else {
            int i4 = BackupRestoreActivity.f18095;
            backupRestoreActivity.finish();
        }
    }

    @Override // i.ff
    /* renamed from: ۦۖ۠ */
    public void mo5373(String str, Integer[] numArr) {
        int i2 = BackupRestoreActivity.f18095;
        int length = numArr.length;
        BackupRestoreActivity backupRestoreActivity = this.f15711;
        if (length == 0) {
            d43.m4315(backupRestoreActivity, backupRestoreActivity.getString(R.string.no_option_selected), 1);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        backupRestoreActivity.m10927(numArr, str, new ge(backupRestoreActivity, numArr, str));
    }

    @Override // i.i01
    /* renamed from: ۦۖۡ */
    public void mo3821(String str) {
        if (str == null) {
            int i2 = BackupRestoreActivity.f18095;
            return;
        }
        BackupRestoreActivity backupRestoreActivity = this.f15711;
        backupRestoreActivity.f18129 = str;
        backupRestoreActivity.f18142.remove(0);
        backupRestoreActivity.m10955();
        backupRestoreActivity.m10956();
    }

    @Override // i.ji1
    /* renamed from: ۦۖۢ */
    public boolean mo2111(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        int i2 = BackupRestoreActivity.f18095;
        if (numArr.length == 0) {
            he0.m5797(R.string.no_option_selected, mi1Var.f9645).show();
            return true;
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        p7 m8078 = p7.m8078();
        BackupRestoreActivity backupRestoreActivity = this.f15711;
        m8078.m8116(new xd(backupRestoreActivity, numArr, arrayList, sb, 1), new xd(backupRestoreActivity, mi1Var, arrayList, sb, 0));
        return true;
    }

    @Override // i.u2
    /* renamed from: ۦۖ۫ */
    public void mo2314(Object obj) {
        Uri data;
        Uri data2;
        ActivityResult activityResult = (ActivityResult) obj;
        if (this.f15710 != 1) {
            int i2 = BackupRestoreActivity.f18095;
            int i3 = activityResult.f581;
            Intent intent = activityResult.f582;
            BackupRestoreActivity backupRestoreActivity = this.f15711;
            if (i3 == -1 && intent != null && (data2 = intent.getData()) != null && backupRestoreActivity.f18121 != null) {
                backupRestoreActivity.getContentResolver().takePersistableUriPermission(data2, intent.getFlags() & 3);
                d43.m4447(backupRestoreActivity.getApplicationContext());
                new xe(backupRestoreActivity, backupRestoreActivity, data2, backupRestoreActivity.f18121, backupRestoreActivity.f18122).execute();
            }
            backupRestoreActivity.f18121 = null;
            backupRestoreActivity.f18122 = null;
            return;
        }
        BackupRestoreActivity backupRestoreActivity2 = this.f15711;
        af afVar = backupRestoreActivity2.f18144;
        backupRestoreActivity2.f18144 = null;
        int i4 = activityResult.f581;
        Intent intent2 = activityResult.f582;
        if (i4 != -1 || intent2 == null || (data = intent2.getData()) == null) {
            return;
        }
        backupRestoreActivity2.getContentResolver().takePersistableUriPermission(data, intent2.getFlags() & 3);
        d43.m4447(backupRestoreActivity2.getApplicationContext());
        lx0 lx0Var = new lx0(data.toString());
        File file = lx0Var.f9191;
        backupRestoreActivity2.m10959(true, file.getName(), null, mc.m7211(file.getName()), new m1(backupRestoreActivity2, lx0Var, afVar, 4));
    }
}
