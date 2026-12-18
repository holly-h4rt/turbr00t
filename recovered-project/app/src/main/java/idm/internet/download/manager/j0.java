package idm.internet.download.manager;

import acr.browser.lightning.view.DismissListener;
import android.content.DialogInterface;
import android.os.HandlerThread;
import idm.internet.download.manager.MainActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j0 extends DismissListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ HandlerThread f18187;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ boolean f18188;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18189;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f18190;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ HandlerThread f18191;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ HandlerThread f18192;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f18193;

    public j0(MainActivity.a aVar, AtomicBoolean atomicBoolean, HandlerThread handlerThread, AtomicBoolean atomicBoolean2, HandlerThread handlerThread2, HandlerThread handlerThread3, boolean z) {
        this.f18189 = aVar;
        this.f18190 = atomicBoolean;
        this.f18191 = handlerThread;
        this.f18193 = atomicBoolean2;
        this.f18192 = handlerThread2;
        this.f18187 = handlerThread3;
        this.f18188 = z;
    }

    @Override // acr.browser.lightning.view.DismissListener
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        MainActivity.a aVar = this.f18189;
        try {
            if (aVar.getActivity() instanceof MainActivity) {
                ((MainActivity) aVar.getActivity()).f17916 = null;
            }
        } catch (Throwable unused) {
        }
        try {
            this.f18190.set(true);
            HandlerThread handlerThread = this.f18191;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
        } catch (Throwable unused2) {
        }
        try {
            this.f18193.set(true);
            HandlerThread handlerThread2 = this.f18192;
            if (handlerThread2 != null) {
                handlerThread2.quitSafely();
            }
        } catch (Throwable unused3) {
        }
        try {
            this.f18187.quitSafely();
        } catch (Throwable unused4) {
        }
        if (this.f18188) {
            aVar.m10806(false, true);
        }
    }
}
