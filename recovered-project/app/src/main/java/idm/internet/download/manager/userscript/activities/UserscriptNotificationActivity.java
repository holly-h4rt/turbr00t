package idm.internet.download.manager.userscript.activities;

import android.content.Intent;
import android.os.Bundle;
import i.v7;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class UserscriptNotificationActivity extends v7 {
    @Override // androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            String stringExtra = getIntent().getStringExtra("extra_notification_id");
            String stringExtra2 = getIntent().getStringExtra("extra_script_id");
            String stringExtra3 = getIntent().getStringExtra("replyAction");
            String stringExtra4 = getIntent().getStringExtra("tabId");
            Intent intent = new Intent(stringExtra3).setPackage(getPackageName());
            intent.putExtra("extra_notification_id", stringExtra);
            intent.putExtra("extra_script_id", stringExtra2);
            intent.putExtra("tabId", stringExtra4);
            intent.putExtra("notificationRevision", getIntent().getIntExtra("notificationRevision", -1));
            sendBroadcast(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        finish();
        overridePendingTransition(0, 0);
    }
}
