package i;

import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum va3 {
    NONE(0),
    TUMBLR(3),
    REDDIT(4),
    TWITTER(5),
    PINTEREST(6),
    TIKTOK(7),
    GOOGLE_APP_IMAGE(8),
    MEGA_FILE(9),
    MEGA_FOLDER(10),
    MEGA(11),
    GOOGLE_DRIVE_FILE(12),
    GOOGLE_DRIVE_FOLDER(13);


    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static final HashMap f15115 = new HashMap();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f15118;

    static {
        for (va3 va3Var : values()) {
            f15115.put(Integer.valueOf(va3Var.f15118), va3Var);
        }
    }

    va3(int i2) {
        this.f15118 = i2;
    }
}
