package kotlin.reflect.jvm.internal.impl.name;

import i.cj2;
import i.g10;
import i.jj2;
import i.jk;
import i.y21;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class FqNameUnsafe {
    public static final Companion Companion = new Companion(null);
    private static final Name ROOT_NAME;
    private static final Pattern SPLIT_BY_DOTS;
    private final String fqName;
    private transient FqNameUnsafe parent;
    private transient FqName safe;
    private transient Name shortName;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }

        public final FqNameUnsafe topLevel(Name name) {
            name.getClass();
            String asString = name.asString();
            asString.getClass();
            return new FqNameUnsafe(asString, FqName.ROOT.toUnsafe(), name, null);
        }
    }

    static {
        Name special = Name.special("<root>");
        special.getClass();
        ROOT_NAME = special;
        Pattern compile = Pattern.compile("\\.");
        compile.getClass();
        SPLIT_BY_DOTS = compile;
    }

    public FqNameUnsafe(String str) {
        str.getClass();
        this.fqName = str;
    }

    public FqNameUnsafe(String str, FqName fqName) {
        str.getClass();
        fqName.getClass();
        this.fqName = str;
        this.safe = fqName;
    }

    private FqNameUnsafe(String str, FqNameUnsafe fqNameUnsafe, Name name) {
        this.fqName = str;
        this.parent = fqNameUnsafe;
        this.shortName = name;
    }

    public /* synthetic */ FqNameUnsafe(String str, FqNameUnsafe fqNameUnsafe, Name name, g10 g10Var) {
        this(str, fqNameUnsafe, name);
    }

    private final void compute() {
        int indexOfLastDotWithBackticksSupport = indexOfLastDotWithBackticksSupport(this.fqName);
        String str = this.fqName;
        if (indexOfLastDotWithBackticksSupport >= 0) {
            this.shortName = Name.guessByFirstCharacter(str.substring(indexOfLastDotWithBackticksSupport + 1));
            this.parent = new FqNameUnsafe(this.fqName.substring(0, indexOfLastDotWithBackticksSupport));
        } else {
            this.shortName = Name.guessByFirstCharacter(str);
            this.parent = FqName.ROOT.toUnsafe();
        }
    }

    private final int indexOfLastDotWithBackticksSupport(String str) {
        int length = str.length() - 1;
        boolean z = false;
        while (length >= 0) {
            char charAt = str.charAt(length);
            if (charAt == '.' && !z) {
                return length;
            }
            if (charAt == '`') {
                z = !z;
            } else if (charAt == '\\') {
                length--;
            }
            length--;
        }
        return -1;
    }

    private static final List<Name> pathSegments$collectSegmentsOf(FqNameUnsafe fqNameUnsafe) {
        if (fqNameUnsafe.isRoot()) {
            return new ArrayList();
        }
        List<Name> pathSegments$collectSegmentsOf = pathSegments$collectSegmentsOf(fqNameUnsafe.parent());
        pathSegments$collectSegmentsOf.add(fqNameUnsafe.shortName());
        return pathSegments$collectSegmentsOf;
    }

    public final String asString() {
        return this.fqName;
    }

    public final FqNameUnsafe child(Name name) {
        String str;
        name.getClass();
        if (isRoot()) {
            str = name.asString();
        } else {
            str = this.fqName + '.' + name.asString();
        }
        str.getClass();
        return new FqNameUnsafe(str, this, name);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof FqNameUnsafe) && y21.m9980(this.fqName, ((FqNameUnsafe) obj).fqName);
        }
        return true;
    }

    public int hashCode() {
        return this.fqName.hashCode();
    }

    public final boolean isRoot() {
        return this.fqName.length() == 0;
    }

    public final boolean isSafe() {
        return this.safe != null || cj2.m3990(asString(), '<', 0, 6) < 0;
    }

    public final FqNameUnsafe parent() {
        FqNameUnsafe fqNameUnsafe = this.parent;
        if (fqNameUnsafe != null) {
            return fqNameUnsafe;
        }
        if (isRoot()) {
            jk.m6318("root");
            return null;
        }
        compute();
        FqNameUnsafe fqNameUnsafe2 = this.parent;
        fqNameUnsafe2.getClass();
        return fqNameUnsafe2;
    }

    public final List<Name> pathSegments() {
        return pathSegments$collectSegmentsOf(this);
    }

    public final Name shortName() {
        Name name = this.shortName;
        if (name != null) {
            return name;
        }
        if (isRoot()) {
            jk.m6318("root");
            return null;
        }
        compute();
        Name name2 = this.shortName;
        name2.getClass();
        return name2;
    }

    public final Name shortNameOrSpecial() {
        return isRoot() ? ROOT_NAME : shortName();
    }

    public final boolean startsWith(Name name) {
        name.getClass();
        if (isRoot()) {
            return false;
        }
        int m3990 = cj2.m3990(this.fqName, '.', 0, 6);
        if (m3990 == -1) {
            m3990 = this.fqName.length();
        }
        int i2 = m3990;
        String asString = name.asString();
        asString.getClass();
        return i2 == asString.length() && jj2.m6305(0, 0, i2, this.fqName, asString, false);
    }

    public final FqName toSafe() {
        FqName fqName = this.safe;
        if (fqName != null) {
            return fqName;
        }
        FqName fqName2 = new FqName(this);
        this.safe = fqName2;
        return fqName2;
    }

    public String toString() {
        if (!isRoot()) {
            return this.fqName;
        }
        String asString = ROOT_NAME.asString();
        asString.getClass();
        return asString;
    }
}
