package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p62 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p62(String str, q62 q62Var) {
        super(r2.toString());
        StringBuilder m5294 = f30.m5294(str, " at pos ");
        m5294.append(q62Var.f12060);
        m5294.append(", remaining input: ");
        m5294.append(q62Var.f12059.substring(q62Var.f12060));
    }
}
