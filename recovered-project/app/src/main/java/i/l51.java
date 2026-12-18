package i;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l51 implements lu2 {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final k51 f8807;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final nw f8808;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ConcurrentHashMap f8809 = new ConcurrentHashMap();

    static {
        int i2 = 0;
        f8807 = new k51(i2);
        new k51(i2);
    }

    public l51(nw nwVar) {
        this.f8808 = nwVar;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ku2 m6679(nw nwVar, y92 y92Var, yv2 yv2Var, j51 j51Var, boolean z) {
        ku2 mo4791;
        Object mo3545 = nwVar.m7578(yv2.get(j51Var.value()), true).mo3545();
        boolean nullSafe = j51Var.nullSafe();
        if (mo3545 instanceof ku2) {
            mo4791 = (ku2) mo3545;
        } else {
            if (!(mo3545 instanceof lu2)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + mo3545.getClass().getName() + " as a @JsonAdapter for " + yv2Var.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            lu2 lu2Var = (lu2) mo3545;
            if (z) {
                lu2 lu2Var2 = (lu2) this.f8809.putIfAbsent(yv2Var.getRawType(), lu2Var);
                if (lu2Var2 != null) {
                    lu2Var = lu2Var2;
                }
            }
            mo4791 = lu2Var.mo4791(y92Var, yv2Var);
        }
        return (mo4791 == null || !nullSafe) ? mo4791 : mo4791.m6635();
    }

    @Override // i.lu2
    /* renamed from: ۦۖ۫ */
    public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
        j51 j51Var = (j51) yv2Var.getRawType().getAnnotation(j51.class);
        if (j51Var == null) {
            return null;
        }
        return m6679(this.f8808, y92Var, yv2Var, j51Var, true);
    }
}
