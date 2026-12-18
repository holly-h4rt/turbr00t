package i;

import acr.browser.lightning.view.DismissListener;
import android.content.DialogInterface;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bb0 extends DismissListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ ExecutorService f3110;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f3111;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ v7 f3112;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3113;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f3114;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f3115;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f3116;

    public /* synthetic */ bb0(v7 v7Var, AtomicReference atomicReference, AtomicReference atomicReference2, AtomicReference atomicReference3, ExecutorService executorService, AtomicBoolean atomicBoolean, int i2) {
        this.f3113 = i2;
        this.f3112 = v7Var;
        this.f3114 = atomicReference;
        this.f3116 = atomicReference2;
        this.f3115 = atomicReference3;
        this.f3110 = executorService;
        this.f3111 = atomicBoolean;
    }

    @Override // acr.browser.lightning.view.DismissListener
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        int i2 = this.f3113;
        AtomicBoolean atomicBoolean = this.f3111;
        ExecutorService executorService = this.f3110;
        AtomicReference atomicReference = this.f3114;
        AtomicReference atomicReference2 = this.f3116;
        AtomicReference atomicReference3 = this.f3115;
        v7 v7Var = this.f3112;
        if (i2 != 0) {
            MainActivity mainActivity = (MainActivity) v7Var;
            try {
                d43.m4364(atomicReference);
                if (atomicReference2.get() != null) {
                    ((zi0) atomicReference2.get()).m10368();
                    atomicReference2.set(null);
                }
                if (atomicReference3.get() != null) {
                    ((pu) atomicReference3.get()).m8258();
                    atomicReference3.set(null);
                }
            } catch (Throwable unused) {
            }
            try {
                executorService.shutdownNow();
            } catch (Throwable unused2) {
            }
            mainActivity.f17910 = null;
            if (atomicBoolean.get()) {
                new ng1(mainActivity, false).execute();
                p7.m8078().m8118(new mc1(mainActivity, 6), 2000L);
                return;
            }
            return;
        }
        Downloader downloader = (Downloader) v7Var;
        try {
            if (atomicReference.get() != null) {
                ((xm) atomicReference.get()).cancel();
                atomicReference.set(null);
            }
            if (atomicReference2.get() != null) {
                ((zi0) atomicReference2.get()).m10368();
                atomicReference2.set(null);
            }
            if (atomicReference3.get() != null) {
                ((pu) atomicReference3.get()).m8258();
                atomicReference3.set(null);
            }
        } catch (Throwable unused3) {
        }
        try {
            executorService.shutdownNow();
        } catch (Throwable unused4) {
        }
        downloader.f17712 = null;
        if (atomicBoolean.get()) {
            downloader.finish();
        }
    }
}
