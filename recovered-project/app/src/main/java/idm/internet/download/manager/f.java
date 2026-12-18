package idm.internet.download.manager;

import acr.browser.lightning.view.DismissListener;
import android.content.DialogInterface;
import i.mi1;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f extends DismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f18168;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AtomicInteger f18169;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ mi1 f18170;

    public f(StringBuilder sb, AtomicInteger atomicInteger, mi1 mi1Var) {
        this.f18168 = sb;
        this.f18169 = atomicInteger;
        this.f18170 = mi1Var;
    }

    @Override // acr.browser.lightning.view.DismissListener
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        if (this.f18168.length() > 0) {
            this.f18169.set(3);
        }
        this.f18170.dismiss();
    }
}
