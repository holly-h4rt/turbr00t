package i;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class uy1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final n52 f14921 = new Object();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Object f14920 = new Object();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static bu0 f14922 = null;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static bu0 m9601() {
        bu0 bu0Var = new bu0(21, (byte) 0);
        f14922 = bu0Var;
        f14921.set(bu0Var);
        return f14922;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static long m9602(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return (Build.VERSION.SDK_INT >= 33 ? c1.m3893(packageManager, context) : packageManager.getPackageInfo(context.getPackageName(), 0)).lastUpdateTime;
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x000d, code lost:
    
        if (i.uy1.f14922 == null) goto L10;
     */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m9603(Context context, boolean z) {
        boolean z2;
        int i2;
        AssetFileDescriptor openFd;
        if (z || f14922 == null) {
            synchronized (f14920) {
                if (!z) {
                }
                int i3 = 0;
                try {
                    openFd = context.getAssets().openFd("dexopt/baseline.prof");
                } catch (IOException unused) {
                    z2 = false;
                }
                try {
                    z2 = openFd.getLength() > 0;
                    openFd.close();
                    if (Build.VERSION.SDK_INT != 30) {
                        File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                        long length = file.length();
                        boolean z3 = file.exists() && length > 0;
                        File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                        long length2 = file2.length();
                        boolean z4 = file2.exists() && length2 > 0;
                        try {
                            long m9602 = m9602(context);
                            File file3 = new File(context.getFilesDir(), "profileInstalled");
                            ty1 m9409 = file3.exists() ? ty1.m9409(file3) : null;
                            if (m9409 != null && m9409.f14297 == m9602 && (i2 = m9409.f14295) != 2) {
                                i3 = i2;
                            } else if (!z2) {
                                i3 = 327680;
                            } else if (z3) {
                                i3 = 1;
                            } else if (z4) {
                                i3 = 2;
                            }
                            if (z && z4 && i3 != 1) {
                                i3 = 2;
                            }
                            if (m9409 != null && m9409.f14295 == 2 && i3 == 1 && length < m9409.f14294) {
                                i3 = 3;
                            }
                            ty1 ty1Var = new ty1(1, i3, m9602, length2);
                            if (m9409 == null || !m9409.equals(ty1Var)) {
                                ty1Var.m9410(file3);
                            }
                        } catch (PackageManager.NameNotFoundException | IOException unused2) {
                        }
                    }
                    m9601();
                } finally {
                }
            }
        }
    }
}
