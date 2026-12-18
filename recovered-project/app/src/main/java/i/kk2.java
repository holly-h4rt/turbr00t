package i;

import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kk2 implements n72 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final bq0 f8454;

    public kk2(bq0 bq0Var) {
        bq0Var.getClass();
        this.f8454 = bq0Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f8454.close();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [i.tk2, i.rk2] */
    @Override // i.n72
    /* renamed from: ۦۖۢ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final tk2 mo6558(String str) {
        str.getClass();
        bq0 bq0Var = this.f8454;
        bq0Var.getClass();
        String obj = cj2.m3992(str).toString();
        if (obj.length() >= 3) {
            String upperCase = obj.substring(0, 3).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            int hashCode = upperCase.hashCode();
            if (hashCode == 79487 ? upperCase.equals("PRA") : !(hashCode == 81978 ? !upperCase.equals("SEL") : !(hashCode == 85954 && upperCase.equals("WIT")))) {
                ?? tk2Var = new tk2(bq0Var, str);
                tk2Var.f12948 = new int[0];
                tk2Var.f12945 = new long[0];
                tk2Var.f12946 = new double[0];
                tk2Var.f12947 = new String[0];
                tk2Var.f12949 = new byte[0];
                return tk2Var;
            }
        }
        return new sk2(bq0Var, str);
    }
}
