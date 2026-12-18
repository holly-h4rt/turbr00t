package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import i.g10;
import i.y21;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class JvmMemberSignature {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Field extends JvmMemberSignature {
        private final String desc;
        private final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Field(String str, String str2) {
            super(null);
            str.getClass();
            str2.getClass();
            this.name = str;
            this.desc = str2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        public String asString() {
            return getName() + ':' + getDesc();
        }

        public final String component1() {
            return this.name;
        }

        public final String component2() {
            return this.desc;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Field) {
                Field field = (Field) obj;
                if (y21.m9980(this.name, field.name) && y21.m9980(this.desc, field.desc)) {
                    return true;
                }
            }
            return false;
        }

        public String getDesc() {
            return this.desc;
        }

        public String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.desc.hashCode() + (this.name.hashCode() * 31);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Method extends JvmMemberSignature {
        private final String desc;
        private final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Method(String str, String str2) {
            super(null);
            str.getClass();
            str2.getClass();
            this.name = str;
            this.desc = str2;
        }

        public static /* synthetic */ Method copy$default(Method method, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = method.name;
            }
            if ((i2 & 2) != 0) {
                str2 = method.desc;
            }
            return method.copy(str, str2);
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        public String asString() {
            return getName() + getDesc();
        }

        public final Method copy(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new Method(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Method) {
                Method method = (Method) obj;
                if (y21.m9980(this.name, method.name) && y21.m9980(this.desc, method.desc)) {
                    return true;
                }
            }
            return false;
        }

        public String getDesc() {
            return this.desc;
        }

        public String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.desc.hashCode() + (this.name.hashCode() * 31);
        }
    }

    private JvmMemberSignature() {
    }

    public /* synthetic */ JvmMemberSignature(g10 g10Var) {
        this();
    }

    public abstract String asString();

    public final String toString() {
        return asString();
    }
}
