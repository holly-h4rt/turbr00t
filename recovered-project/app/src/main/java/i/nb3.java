package i;

import android.view.WindowInsets;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class nb3 extends qb3 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final WindowInsets.Builder f10193;

    public nb3() {
        this.f10193 = mb3.m7210();
    }

    public nb3(ac3 ac3Var) {
        super(ac3Var);
        WindowInsets m3445 = ac3Var.m3445();
        this.f10193 = m3445 != null ? mb3.m7209(m3445) : mb3.m7210();
    }

    @Override // i.qb3
    /* renamed from: ۦۖ۠ */
    public void mo6745(j21 j21Var) {
        this.f10193.setStableInsets(j21Var.m6190());
    }

    @Override // i.qb3
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public void mo7527(j21 j21Var) {
        this.f10193.setSystemGestureInsets(j21Var.m6190());
    }

    @Override // i.qb3
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public void mo7528(j21 j21Var) {
        this.f10193.setMandatorySystemGestureInsets(j21Var.m6190());
    }

    @Override // i.qb3
    /* renamed from: ۦۖۦ */
    public void mo6746(j21 j21Var) {
        this.f10193.setSystemWindowInsets(j21Var.m6190());
    }

    @Override // i.qb3
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public void mo7529(j21 j21Var) {
        this.f10193.setTappableElementInsets(j21Var.m6190());
    }

    @Override // i.qb3
    /* renamed from: ۦۖۨ */
    public ac3 mo6747() {
        m8397();
        ac3 m3442 = ac3.m3442(null, this.f10193.build());
        m3442.f2670.mo8809(this.f12171);
        return m3442;
    }
}
