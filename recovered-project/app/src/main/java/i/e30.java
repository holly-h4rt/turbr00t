package i;

import idm.internet.download.manager.userscript.UserScriptLog;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e30 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final e30 f4819;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final e30 f4820;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ e30[] f4821;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final e30 f4822;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.e30, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [i.e30, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [i.e30, java.lang.Enum] */
    static {
        ?? r0 = new Enum("WARNING", 0);
        f4819 = r0;
        ?? r1 = new Enum(UserScriptLog.LEVEL_ERROR, 1);
        f4820 = r1;
        ?? r2 = new Enum("HIDDEN", 2);
        f4822 = r2;
        f4821 = new e30[]{r0, r1, r2};
    }

    public static e30 valueOf(String str) {
        return (e30) Enum.valueOf(e30.class, str);
    }

    public static e30[] values() {
        return (e30[]) f4821.clone();
    }
}
