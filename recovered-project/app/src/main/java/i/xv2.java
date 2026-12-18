package i;

import java.util.List;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xv2 implements KType {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final KClassifier f16419;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final List f16420;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f16421;

    public xv2(KClassifier kClassifier, List list, int i2) {
        kClassifier.getClass();
        list.getClass();
        this.f16419 = kClassifier;
        this.f16420 = list;
        this.f16421 = i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xv2) {
            xv2 xv2Var = (xv2) obj;
            if (y21.m9980(this.f16419, xv2Var.f16419) && y21.m9980(this.f16420, xv2Var.f16420) && this.f16421 == xv2Var.f16421) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public final List getAnnotations() {
        return xf0.f16260;
    }

    @Override // kotlin.reflect.KType
    public final List getArguments() {
        return this.f16420;
    }

    @Override // kotlin.reflect.KType
    public final KClassifier getClassifier() {
        return this.f16419;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f16421) + ((this.f16420.hashCode() + (this.f16419.hashCode() * 31)) * 31);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.KType
    /* renamed from: isMarkedNullable */
    public final boolean getIsMarkedNullable() {
        return this.f16421 & 1;
    }

    public final String toString() {
        return m9948(false).concat(" (Kotlin reflection is not available)");
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String m9948(boolean z) {
        KClassifier kClassifier = this.f16419;
        KClass kClass = kClassifier instanceof KClass ? (KClass) kClassifier : null;
        Class m5602 = kClass != null ? gi.m5602(kClass) : null;
        return f30.m5296(m5602 == null ? kClassifier.toString() : (this.f16421 & 4) != 0 ? "kotlin.Nothing" : m5602.isArray() ? m5602.equals(boolean[].class) ? "kotlin.BooleanArray" : m5602.equals(char[].class) ? "kotlin.CharArray" : m5602.equals(byte[].class) ? "kotlin.ByteArray" : m5602.equals(short[].class) ? "kotlin.ShortArray" : m5602.equals(int[].class) ? "kotlin.IntArray" : m5602.equals(float[].class) ? "kotlin.FloatArray" : m5602.equals(long[].class) ? "kotlin.LongArray" : m5602.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array" : (z && m5602.isPrimitive()) ? gi.m5600((KClass) kClassifier).getName() : m5602.getName(), this.f16420.isEmpty() ? "" : lr.m6817(this.f16420, ", ", "<", ">", new lx(this, 11), 24), getIsMarkedNullable() ? "?" : "");
    }
}
