package i;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import androidx.multidex.MultiDex;
import i.ab2;
import java.io.File;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class bn1 extends Application {
    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        ApplicationInfo applicationInfo;
        super.attachBaseContext(context);
        if (MultiDex.f1401) {
            return;
        }
        try {
            try {
                applicationInfo = getApplicationInfo();
            } catch (RuntimeException unused) {
                applicationInfo = null;
            }
            if (applicationInfo != null) {
                MultiDex.m2393(this, new File(applicationInfo.sourceDir), new File(applicationInfo.dataDir));
            }
        } catch (Exception e) {
            throw new RuntimeException(ab2.AnonymousClass0.m("MultiDex installation failed (", e.getMessage(), ")."));
        }
    }
}
