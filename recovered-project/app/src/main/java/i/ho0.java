package i;

import androidx.fragment.app.Fragment;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ho0 extends jo0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ Fragment f6797;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ u2 f6798;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f6799;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ sq0 f6800;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ v2 f6801;

    public ho0(Fragment fragment, sq0 sq0Var, AtomicReference atomicReference, v2 v2Var, u2 u2Var) {
        this.f6797 = fragment;
        this.f6800 = sq0Var;
        this.f6799 = atomicReference;
        this.f6801 = v2Var;
        this.f6798 = u2Var;
    }

    @Override // i.jo0
    /* renamed from: ۦۖ۫ */
    public final void mo2310() {
        Fragment fragment = this.f6797;
        this.f6799.set(((e3) this.f6800.apply()).m5066(fragment.generateActivityResultKey(), fragment, this.f6801, this.f6798));
    }
}
