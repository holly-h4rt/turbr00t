package i;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class dt1 extends vq0 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final dt1 f4606 = new vq0(2, ft1.class, "isReceiverEnabled", "isReceiverEnabled(Landroid/content/pm/PackageManager;Landroid/content/ComponentName;)Z", 1);

    /* JADX WARN: Can't wrap try/catch for region: R(8:9|1a|18|19|20|(1:22)|24|41) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0035, code lost:
    
        r2 = i.qb1.m8390();
        r4.getClassName();
        r2.getClass();
     */
    @Override // i.oq0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        PackageManager packageManager = (PackageManager) obj;
        ComponentName componentName = (ComponentName) obj2;
        packageManager.getClass();
        componentName.getClass();
        HashMap hashMap = ft1.f5771;
        int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
        boolean z = false;
        if (componentEnabledSetting == 0) {
            HashMap hashMap2 = ft1.f5771;
            synchronized (hashMap2) {
                Boolean bool = (Boolean) hashMap2.get(componentName);
                if (bool != null) {
                    z = bool.booleanValue();
                }
            }
            ActivityInfo receiverInfo = packageManager.getReceiverInfo(componentName, 512);
            if (receiverInfo != null) {
                z = ((ComponentInfo) receiverInfo).enabled;
            }
            hashMap2 = ft1.f5771;
            synchronized (hashMap2) {
                hashMap2.put(componentName, Boolean.valueOf(z));
            }
        } else if (componentEnabledSetting == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
