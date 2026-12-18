package idm.internet.download.manager;

import i.li1;
import i.m30;
import i.mi1;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d1 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f18156;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18157;

    public d1(MainActivity.a aVar, ArrayList arrayList) {
        this.f18157 = aVar;
        this.f18156 = arrayList;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        new c1(this, this.f18157.getActivity(), mi1Var).execute();
    }
}
