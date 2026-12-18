package kotlin.reflect.jvm.internal.impl.name;

import i.cj2;
import i.g10;
import i.jj2;
import i.y21;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ClassId {
    public static final Companion Companion = new Companion(null);
    private final boolean isLocal;
    private final FqName packageFqName;
    private final FqName relativeClassName;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }

        public static /* synthetic */ ClassId fromString$default(Companion companion, String str, boolean z, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z = false;
            }
            return companion.fromString(str, z);
        }

        public final ClassId fromString(String str, boolean z) {
            String m6308;
            str.getClass();
            int m3990 = cj2.m3990(str, '`', 0, 6);
            if (m3990 == -1) {
                m3990 = str.length();
            }
            int m3983 = cj2.m3983(m3990, 4, str, "/");
            String str2 = "";
            if (m3983 == -1) {
                m6308 = jj2.m6308(str, "`", "");
            } else {
                String replace = str.substring(0, m3983).replace('/', '.');
                replace.getClass();
                m6308 = jj2.m6308(str.substring(m3983 + 1), "`", "");
                str2 = replace;
            }
            return new ClassId(new FqName(str2), new FqName(m6308), z);
        }

        public final ClassId topLevel(FqName fqName) {
            fqName.getClass();
            return new ClassId(fqName.parent(), fqName.shortName());
        }
    }

    public ClassId(FqName fqName, FqName fqName2, boolean z) {
        fqName.getClass();
        fqName2.getClass();
        this.packageFqName = fqName;
        this.relativeClassName = fqName2;
        this.isLocal = z;
        fqName2.isRoot();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClassId(FqName fqName, Name name) {
        this(fqName, FqName.Companion.topLevel(name), false);
        fqName.getClass();
        name.getClass();
    }

    private static final String asString$escapeSlashes(FqName fqName) {
        String asString = fqName.asString();
        if (!cj2.m3991(asString, '/')) {
            return asString;
        }
        return "`" + asString + '`';
    }

    public static final ClassId topLevel(FqName fqName) {
        return Companion.topLevel(fqName);
    }

    public final FqName asSingleFqName() {
        if (this.packageFqName.isRoot()) {
            return this.relativeClassName;
        }
        return new FqName(this.packageFqName.asString() + '.' + this.relativeClassName.asString());
    }

    public final String asString() {
        if (this.packageFqName.isRoot()) {
            return asString$escapeSlashes(this.relativeClassName);
        }
        return jj2.m6312(this.packageFqName.asString(), '.', '/') + "/" + asString$escapeSlashes(this.relativeClassName);
    }

    public final ClassId createNestedClassId(Name name) {
        name.getClass();
        return new ClassId(this.packageFqName, this.relativeClassName.child(name), this.isLocal);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClassId) {
            ClassId classId = (ClassId) obj;
            if (y21.m9980(this.packageFqName, classId.packageFqName) && y21.m9980(this.relativeClassName, classId.relativeClassName) && this.isLocal == classId.isLocal) {
                return true;
            }
        }
        return false;
    }

    public final ClassId getOuterClassId() {
        FqName parent = this.relativeClassName.parent();
        if (parent.isRoot()) {
            return null;
        }
        return new ClassId(this.packageFqName, parent, this.isLocal);
    }

    public final FqName getPackageFqName() {
        return this.packageFqName;
    }

    public final FqName getRelativeClassName() {
        return this.relativeClassName;
    }

    public final Name getShortClassName() {
        return this.relativeClassName.shortName();
    }

    public int hashCode() {
        return Boolean.hashCode(this.isLocal) + ((this.relativeClassName.hashCode() + (this.packageFqName.hashCode() * 31)) * 31);
    }

    public final boolean isLocal() {
        return this.isLocal;
    }

    public final boolean isNestedClass() {
        return !this.relativeClassName.parent().isRoot();
    }

    public String toString() {
        if (!this.packageFqName.isRoot()) {
            return asString();
        }
        return "/" + asString();
    }
}
