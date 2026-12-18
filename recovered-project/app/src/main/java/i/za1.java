package i;

import java.io.PrintWriter;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class za1 extends xa1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ya1 f17218;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final k81 f17219;

    public za1(k81 k81Var, y63 y63Var) {
        this.f17219 = k81Var;
        y63Var.getClass();
        iy iyVar = iy.f7456;
        iyVar.getClass();
        p7 p7Var = new p7(y63Var, ya1.f16674, iyVar);
        KClass orCreateKotlinClass = a42.f2510.getOrCreateKotlinClass(ya1.class);
        orCreateKotlinClass.getClass();
        String qualifiedName = orCreateKotlinClass.getQualifiedName();
        if (qualifiedName != null) {
            this.f17218 = (ya1) p7Var.m8105(orCreateKotlinClass, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        } else {
            jk.m6316("Local and anonymous classes can not be ViewModels");
            throw null;
        }
    }

    public final String toString() {
        int lastIndexOf;
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        k81 k81Var = this.f17219;
        String simpleName = k81Var.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (lastIndexOf = (simpleName = k81Var.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(lastIndexOf + 1);
        }
        sb.append(simpleName);
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(k81Var)));
        sb.append("}}");
        return sb.toString();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10345(String str, PrintWriter printWriter) {
        mg2 mg2Var = this.f17218.f16675;
        if (mg2Var.f9628 > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (mg2Var.f9628 > 0) {
                if (mg2Var.m7267(0) != null) {
                    mw.m7332();
                    return;
                }
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(mg2Var.f9626[0]);
                printWriter.print(": ");
                throw null;
            }
        }
    }
}
