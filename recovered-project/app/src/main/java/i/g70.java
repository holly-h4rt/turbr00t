package i;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g70 implements Executor {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final g70 f5975;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final /* synthetic */ g70[] f5976;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.g70] */
    static {
        ?? r0 = new Enum("INSTANCE", 0);
        f5975 = r0;
        f5976 = new g70[]{r0};
    }

    public static g70 valueOf(String str) {
        return (g70) Enum.valueOf(g70.class, str);
    }

    public static g70[] values() {
        return (g70[]) f5976.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
