package i;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Trace;
import androidx.collection.LruCache;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class sn0 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final df2 f13547;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final ThreadPoolExecutor f13548;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final LruCache f13549 = new LruCache(16);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Object f13550;

    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.util.concurrent.ThreadFactory] */
    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f13548 = threadPoolExecutor;
        f13550 = new Object();
        f13547 = new df2(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050 A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:3:0x000b, B:5:0x0013, B:10:0x001a, B:11:0x001e, B:16:0x0050, B:17:0x0056, B:19:0x005c, B:22:0x008a, B:24:0x008f, B:25:0x0098, B:28:0x006f, B:29:0x0072, B:30:0x0073, B:35:0x009f, B:36:0x00a2, B:38:0x002d, B:40:0x0035, B:42:0x0038, B:44:0x003c, B:46:0x0048, B:54:0x00a3, B:32:0x0084, B:21:0x0067), top: B:2:0x000b, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056 A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:3:0x000b, B:5:0x0013, B:10:0x001a, B:11:0x001e, B:16:0x0050, B:17:0x0056, B:19:0x005c, B:22:0x008a, B:24:0x008f, B:25:0x0098, B:28:0x006f, B:29:0x0072, B:30:0x0073, B:35:0x009f, B:36:0x00a2, B:38:0x002d, B:40:0x0035, B:42:0x0038, B:44:0x003c, B:46:0x0048, B:54:0x00a3, B:32:0x0084, B:21:0x0067), top: B:2:0x000b, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:3:0x000b, B:5:0x0013, B:10:0x001a, B:11:0x001e, B:16:0x0050, B:17:0x0056, B:19:0x005c, B:22:0x008a, B:24:0x008f, B:25:0x0098, B:28:0x006f, B:29:0x0072, B:30:0x0073, B:35:0x009f, B:36:0x00a2, B:38:0x002d, B:40:0x0035, B:42:0x0038, B:44:0x003c, B:46:0x0048, B:54:0x00a3, B:32:0x0084, B:21:0x0067), top: B:2:0x000b, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0098 A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:3:0x000b, B:5:0x0013, B:10:0x001a, B:11:0x001e, B:16:0x0050, B:17:0x0056, B:19:0x005c, B:22:0x008a, B:24:0x008f, B:25:0x0098, B:28:0x006f, B:29:0x0072, B:30:0x0073, B:35:0x009f, B:36:0x00a2, B:38:0x002d, B:40:0x0035, B:42:0x0038, B:44:0x003c, B:46:0x0048, B:54:0x00a3, B:32:0x0084, B:21:0x0067), top: B:2:0x000b, inners: #0, #2, #3 }] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static rn0 m9182(String str, Context context, List list, int i2) {
        rn0 rn0Var;
        int i3;
        Typeface mo3555;
        LruCache lruCache = f13549;
        Trace.beginSection(ji.m6280("getFontSync"));
        try {
            Typeface typeface = (Typeface) lruCache.get(str);
            if (typeface != null) {
                rn0Var = new rn0(typeface);
            } else {
                try {
                    gb m6774 = ln0.m6774(context, list);
                    List list2 = (List) m6774.f6062;
                    int i4 = m6774.f6061;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            i3 = -2;
                            if (i3 != 0) {
                                rn0Var = new rn0(i3);
                            } else if (list2.size() > 1) {
                                LruCache lruCache2 = zv2.f17498;
                                Trace.beginSection(ji.m6280("TypefaceCompat.createFromFontInfoWithFallback"));
                                try {
                                    mo3555 = zv2.f17499.mo3779(context, list2, i2);
                                    Trace.endSection();
                                    if (mo3555 == null) {
                                        lruCache.put(str, mo3555);
                                        rn0Var = new rn0(mo3555);
                                    } else {
                                        rn0Var = new rn0(-3);
                                    }
                                } finally {
                                }
                            } else {
                                xn0[] xn0VarArr = (xn0[]) list2.get(0);
                                LruCache lruCache3 = zv2.f17498;
                                Trace.beginSection(ji.m6280("TypefaceCompat.createFromFontInfo"));
                                try {
                                    mo3555 = zv2.f17499.mo3555(context, xn0VarArr, i2);
                                    Trace.endSection();
                                    if (mo3555 == null) {
                                    }
                                } finally {
                                }
                            }
                        }
                        i3 = -3;
                        if (i3 != 0) {
                        }
                    } else {
                        xn0[] xn0VarArr2 = (xn0[]) list2.get(0);
                        if (xn0VarArr2 == null || xn0VarArr2.length == 0) {
                            i3 = 1;
                        } else {
                            int length = xn0VarArr2.length;
                            int i5 = 0;
                            while (true) {
                                if (i5 >= length) {
                                    i3 = 0;
                                    break;
                                }
                                int i6 = xn0VarArr2[i5].f16342;
                                if (i6 == 0) {
                                    i5++;
                                } else if (i6 >= 0) {
                                    i3 = i6;
                                }
                            }
                        }
                        if (i3 != 0) {
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    rn0Var = new rn0(-1);
                }
            }
            return rn0Var;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m9183(int i2, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < list.size(); i3++) {
            sb.append(((mn0) list.get(i3)).f9709);
            sb.append("-");
            sb.append(i2);
            if (i3 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }
}
