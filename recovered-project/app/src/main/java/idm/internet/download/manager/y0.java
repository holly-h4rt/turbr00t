package idm.internet.download.manager;

import i.li1;
import i.m30;
import i.mi1;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y0 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18360;

    public y0(MainActivity.a aVar) {
        this.f18360 = aVar;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        MainActivity.a aVar = this.f18360;
        new n0(aVar, aVar.getActivity(), false).execute();
    }
}
