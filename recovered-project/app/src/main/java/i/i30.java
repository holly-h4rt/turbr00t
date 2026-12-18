package i;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i30 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String f6991;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f6992 = false;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final File f6993;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public j30[] f6994;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public byte[] f6995;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final sy1 f6996;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Executor f6997;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final byte[] f6998;

    public i30(AssetManager assetManager, Executor executor, sy1 sy1Var, String str, File file) {
        this.f6997 = executor;
        this.f6996 = sy1Var;
        this.f6991 = str;
        this.f6993 = file;
        int i2 = Build.VERSION.SDK_INT;
        this.f6998 = i2 >= 31 ? ji.f7831 : (i2 == 29 || i2 == 30) ? ji.f7823 : null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5981(int i2, Serializable serializable) {
        this.f6997.execute(new j3(this, i2, serializable, 4));
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final FileInputStream m5982(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null) {
                message.contains("compressed");
            }
            return null;
        }
    }
}
