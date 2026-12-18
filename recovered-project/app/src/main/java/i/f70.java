package i;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f70 implements Executor {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final f70 f5422;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final /* synthetic */ f70[] f5423;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.f70] */
    static {
        ?? r0 = new Enum("INSTANCE", 0);
        f5422 = r0;
        f5423 = new f70[]{r0};
    }

    public static f70 valueOf(String str) {
        return (f70) Enum.valueOf(f70.class, str);
    }

    public static f70[] values() {
        return (f70[]) f5423.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
