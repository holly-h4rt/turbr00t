package i;

import acr.browser.lightning.adapters.AppListAdapter;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.utils.App;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.turbr00t.idm.R;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xe extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f16250;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f16251;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16252 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f16253;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f16254;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f16255;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe(c01 c01Var, Activity activity, Intent[] intentArr, String str, CharSequence charSequence, n9 n9Var) {
        super(c01Var);
        this.f16255 = activity;
        this.f16254 = intentArr;
        this.f16253 = str;
        this.f16250 = charSequence;
        this.f16251 = n9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe(BackupRestoreActivity backupRestoreActivity, c01 c01Var, Uri uri, Integer[] numArr, String str) {
        super(c01Var);
        this.f16251 = backupRestoreActivity;
        this.f16254 = uri;
        this.f16250 = numArr;
        this.f16253 = str;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        xe xeVar;
        int i2 = this.f16252;
        Object obj = this.f16254;
        ArrayList arrayList = null;
        if (i2 != 0) {
            Activity activity = (Activity) this.f16255;
            Intent[] intentArr = (Intent[]) obj;
            LinkedHashMap linkedHashMap = rz0.O;
            PackageManager packageManager = activity.getPackageManager();
            HashSet hashSet = new HashSet();
            if (intentArr.length > 0) {
                arrayList = new ArrayList();
                for (Intent intent : intentArr) {
                    List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                    for (ResolveInfo resolveInfo : queryIntentActivities) {
                        if (!hashSet.contains(resolveInfo.activityInfo.packageName)) {
                            hashSet.add(resolveInfo.activityInfo.packageName);
                            ActivityInfo activityInfo = resolveInfo.activityInfo;
                            arrayList.add(new App(activityInfo.packageName, activityInfo.name, rz0.m8958(packageManager, activityInfo.applicationInfo), rz0.m8957(activity, packageManager, resolveInfo.activityInfo.applicationInfo)));
                        }
                    }
                    queryIntentActivities.clear();
                }
            } else {
                List<PackageInfo> installedPackages = packageManager.getInstalledPackages(0);
                ArrayList arrayList2 = new ArrayList(installedPackages.size());
                for (PackageInfo packageInfo : installedPackages) {
                    if (!hashSet.contains(packageInfo.packageName)) {
                        hashSet.add(packageInfo.packageName);
                        arrayList2.add(new App(packageInfo.packageName, null, rz0.m8958(packageManager, packageInfo.applicationInfo), rz0.m8957(activity, packageManager, packageInfo.applicationInfo)));
                    }
                }
                installedPackages.clear();
                arrayList = arrayList2;
            }
            hashSet.clear();
            Collections.sort(arrayList, new z3(2, new AlphanumComparator()));
        } else {
            BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) this.f16251;
            try {
                xeVar = this;
                try {
                    xeVar.f16255 = lc.m6749(backupRestoreActivity, (HistoryDatabase) backupRestoreActivity.f18126.f17018, lx0.m6954(backupRestoreActivity.getApplicationContext(), (Uri) obj, true), rz0.m8997(backupRestoreActivity.getApplicationContext(), -1), Arrays.asList((Integer[]) this.f16250), xeVar, this.f16253);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    lx0 lx0Var = (lx0) xeVar.f16255;
                    if (lx0Var == null) {
                        throw th2;
                    }
                    lx0Var.m7000();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                xeVar = this;
            }
        }
        return arrayList;
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        int i2 = this.f16252;
        Object obj2 = this.f16251;
        int i3 = 1;
        if (i2 == 0) {
            BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) obj2;
            d43.m4244(backupRestoreActivity, backupRestoreActivity.getString(R.string.backup_successful), 1);
            return;
        }
        Activity activity = (Activity) this.f16255;
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_searchable_list, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.search);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.list);
        TextView textView = (TextView) inflate.findViewById(R.id.noRecord);
        textView.setTextColor(d43.m4483(d43.f4112));
        AppListAdapter appListAdapter = new AppListAdapter(textView, (List) obj, this.f16253);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(appListAdapter);
        editText.addTextChangedListener(new ai1(appListAdapter, 2));
        n9 n9Var = (n9) obj2;
        new ei1(activity).title((CharSequence) this.f16250).autoDismiss(false).canceledOnTouchOutside(false).customView(inflate, false).negativeText(R.string.action_cancel).positiveText(R.string.select).neutralText(activity.getString(R.string.reset), false).onNegative(new l50(3)).onNeutral(new j40(n9Var, i3)).onPositive(new m1(appListAdapter, activity, n9Var, 16)).show();
    }
}
