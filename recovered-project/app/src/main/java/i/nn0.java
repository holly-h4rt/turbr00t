package i;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nn0 implements ze0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Handler f10310;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public ThreadPoolExecutor f10311;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public ThreadPoolExecutor f10312;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Context f10313;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final mn0 f10314;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Object f10315 = new Object();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final hq f10316;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public qe3 f10317;

    public nn0(Context context, mn0 mn0Var) {
        lt2.m6865(context, "Context cannot be null");
        this.f10313 = context.getApplicationContext();
        this.f10314 = mn0Var;
        this.f10316 = on0.f10827;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7553() {
        synchronized (this.f10315) {
            this.f10317 = null;
            Handler handler = this.f10310;
            if (handler != null) {
                handler.removeCallbacks(null);
            }
            this.f10310 = null;
            ThreadPoolExecutor threadPoolExecutor = this.f10312;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.shutdown();
            }
            this.f10311 = null;
            this.f10312 = null;
        }
    }

    @Override // i.ze0
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo7554(qe3 qe3Var) {
        synchronized (this.f10315) {
            this.f10317 = qe3Var;
        }
        synchronized (this.f10315) {
            if (this.f10317 != null) {
                ThreadPoolExecutor threadPoolExecutor = this.f10311;
                int i2 = 1;
                if (threadPoolExecutor == null) {
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new au("emojiCompat"));
                    threadPoolExecutor2.allowCoreThreadTimeOut(true);
                    this.f10312 = threadPoolExecutor2;
                    this.f10311 = threadPoolExecutor2;
                    threadPoolExecutor = threadPoolExecutor2;
                }
                threadPoolExecutor.execute(new ym0(this, i2));
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final xn0 m7555() {
        String m5269;
        try {
            hq hqVar = this.f10316;
            Context context = this.f10313;
            mn0 mn0Var = this.f10314;
            hqVar.getClass();
            ArrayList arrayList = new ArrayList(1);
            Object obj = new Object[]{mn0Var}[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            gb m6774 = ln0.m6774(context, Collections.unmodifiableList(arrayList));
            int i2 = m6774.f6061;
            if (i2 == 0) {
                xn0[] xn0VarArr = (xn0[]) ((List) m6774.f6062).get(0);
                if (xn0VarArr != null && xn0VarArr.length != 0) {
                    return xn0VarArr[0];
                }
                m5269 = "fetchFonts failed (empty result)";
            } else {
                m5269 = f30.m5269(i2, "fetchFonts failed (", ")");
            }
            jw0.m6363(m5269);
        } catch (PackageManager.NameNotFoundException e) {
            jk.m6320("provider not found", e);
        }
        return null;
    }
}
