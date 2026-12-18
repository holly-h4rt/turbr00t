package kotlin.reflect.jvm.internal.impl.km;

import i.f30;
import i.g10;
import i.y21;
import i.zw1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class KmClassifier {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Class extends KmClassifier {
        private final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Class(String str) {
            super(null);
            str.getClass();
            this.name = str;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof Class) && y21.m9980(this.name, ((Class) obj).name);
            }
            return true;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        public String toString() {
            return zw1.m10446(new StringBuilder("Class(name="), this.name, ')');
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class TypeAlias extends KmClassifier {
        private final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TypeAlias(String str) {
            super(null);
            str.getClass();
            this.name = str;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof TypeAlias) && y21.m9980(this.name, ((TypeAlias) obj).name);
            }
            return true;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        public String toString() {
            return zw1.m10446(new StringBuilder("TypeAlias(name="), this.name, ')');
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class TypeParameter extends KmClassifier {
        private final int id;

        public TypeParameter(int i2) {
            super(null);
            this.id = i2;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof TypeParameter) && this.id == ((TypeParameter) obj).id;
            }
            return true;
        }

        public final int getId() {
            return this.id;
        }

        public int hashCode() {
            return Integer.hashCode(this.id);
        }

        public String toString() {
            return f30.m5297(new StringBuilder("TypeParameter(id="), this.id, ')');
        }
    }

    private KmClassifier() {
    }

    public /* synthetic */ KmClassifier(g10 g10Var) {
        this();
    }
}
