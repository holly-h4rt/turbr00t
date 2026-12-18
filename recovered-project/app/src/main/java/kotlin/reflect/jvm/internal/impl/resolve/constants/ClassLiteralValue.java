package kotlin.reflect.jvm.internal.impl.resolve.constants;

import i.y21;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ClassLiteralValue {
    private final int arrayNestedness;
    private final ClassId classId;

    public ClassLiteralValue(ClassId classId, int i2) {
        classId.getClass();
        this.classId = classId;
        this.arrayNestedness = i2;
    }

    public final ClassId component1() {
        return this.classId;
    }

    public final int component2() {
        return this.arrayNestedness;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClassLiteralValue) {
            ClassLiteralValue classLiteralValue = (ClassLiteralValue) obj;
            if (y21.m9980(this.classId, classLiteralValue.classId) && this.arrayNestedness == classLiteralValue.arrayNestedness) {
                return true;
            }
        }
        return false;
    }

    public final int getArrayNestedness() {
        return this.arrayNestedness;
    }

    public final ClassId getClassId() {
        return this.classId;
    }

    public int hashCode() {
        return Integer.hashCode(this.arrayNestedness) + (this.classId.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i2 = this.arrayNestedness;
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("kotlin/Array<");
        }
        sb.append(this.classId);
        int i4 = this.arrayNestedness;
        for (int i5 = 0; i5 < i4; i5++) {
            sb.append(">");
        }
        return sb.toString();
    }
}
