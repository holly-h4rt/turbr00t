package i;

import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public enum u91 {
    DEFAULT(0),
    DETECTED_DESC(1),
    DETECTED_ASC(2),
    SIZE_DESC(3),
    SIZE_ASC(4),
    NAME_DESC(5),
    NAME_ASC(6),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO_FIRST(7),
    /* JADX INFO: Fake field, exist only in values array */
    AUDIO_FIRST(8),
    FILE_TYPE(9);


    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final HashMap f14523 = new HashMap();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f14526;

    static {
        for (u91 u91Var : values()) {
            f14523.put(Integer.valueOf(u91Var.f14526), u91Var);
        }
    }

    u91(int i2) {
        this.f14526 = i2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static u91 m9462(Integer num) {
        HashMap hashMap = f14523;
        return hashMap.containsKey(num) ? (u91) hashMap.get(num) : DEFAULT;
    }
}
