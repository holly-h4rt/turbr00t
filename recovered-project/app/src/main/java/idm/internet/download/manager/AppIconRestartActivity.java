package idm.internet.download.manager;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class AppIconRestartActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            startActivity(new Intent(this, (Class<?>) MainActivity.class).setAction("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER"));
        } finally {
            try {
            } finally {
            }
        }
    }
}
