package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class z52 extends mg {
    public z52(bx bxVar) {
        super(bxVar);
        if (bxVar == null || bxVar.getContext() == vf0.f15229) {
            return;
        }
        jk.m6316("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // i.bx
    public final kx getContext() {
        return vf0.f15229;
    }
}
