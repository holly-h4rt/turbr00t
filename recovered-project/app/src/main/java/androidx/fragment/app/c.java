package androidx.fragment.app;

import android.view.View;
import i.zw1;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f1146 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ z f1147;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f1148;

    public /* synthetic */ c(f fVar, z zVar) {
        this.f1148 = fVar;
        this.f1147 = zVar;
    }

    public /* synthetic */ c(ArrayList arrayList, z zVar, f fVar) {
        this.f1148 = arrayList;
        this.f1147 = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1146;
        z zVar = this.f1147;
        Object obj = this.f1148;
        if (i2 != 0) {
            if (((f) obj).f1156.contains(zVar)) {
                int i3 = zVar.f1203;
                View view = zVar.f1204.mView;
                view.getClass();
                zw1.m10450(i3, view);
                return;
            }
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        if (arrayList.contains(zVar)) {
            arrayList.remove(zVar);
            View view2 = zVar.f1204.mView;
            int i4 = zVar.f1203;
            view2.getClass();
            zw1.m10450(i4, view2);
        }
    }
}
