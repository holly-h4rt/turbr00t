package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ny2 implements t21 {
    @Override // i.t21
    /* renamed from: ۦۖ۫ */
    public final v52 mo6551(i22 i22Var) {
        ma maVar = i22Var.f6977;
        it0 it0Var = (it0) maVar.f9497;
        if (it0Var.m6156("X-IDM-Relay-Wire-Cache") == null) {
            return i22Var.m5980(maVar);
        }
        y42 m7198 = maVar.m7198();
        m7198.f16557.m5167("X-IDM-Relay-Wire-Cache");
        m7198.f16557.m5167("X-IDM-Relay-Wire-Cache-Control");
        m7198.f16557.m5167("X-IDM-Relay-Wire-Pragma");
        m7198.f16557.m5167("Cache-Control");
        m7198.f16557.m5167("Pragma");
        String m6156 = it0Var.m6156("X-IDM-Relay-Wire-Cache-Control");
        if (m6156 != null) {
            m7198.m10032("Cache-Control", m6156);
        }
        String m61562 = it0Var.m6156("X-IDM-Relay-Wire-Pragma");
        if (m61562 != null) {
            m7198.m10032("Pragma", m61562);
        }
        return i22Var.m5980(new ma(m7198));
    }
}
