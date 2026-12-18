package i;

import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum v4 {
    /* JADX INFO: Fake field, exist only in values array */
    NONE(0),
    /* JADX INFO: Fake field, exist only in values array */
    MANUAL(1),
    /* JADX INFO: Fake field, exist only in values array */
    WEB(2),
    /* JADX INFO: Fake field, exist only in values array */
    LOCAL(3);


    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final HashMap f14974 = new HashMap();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f14976;

    static {
        for (v4 v4Var : values()) {
            f14974.put(Integer.valueOf(v4Var.f14976), v4Var);
        }
    }

    v4(int i2) {
        this.f14976 = i2;
    }
}
