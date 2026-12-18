package i;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m20 extends lt2 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final Object f9330 = new Object();

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final ExecutorService f9331 = Executors.newFixedThreadPool(4, new l20());

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public volatile Handler f9332;

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public static Handler m7151(Looper looper) {
        return i7.m6052(looper);
    }
}
