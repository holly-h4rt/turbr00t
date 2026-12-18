package kotlin.reflect.jvm.internal.impl.km;

import i.nr;
import i.y21;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.km.internal.extensions.KmTypeExtension;
import kotlin.reflect.jvm.internal.impl.km.internal.extensions.MetadataExtensions;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class KmType {
    private KmType abbreviatedType;
    private final List<KmTypeProjection> arguments;
    public KmClassifier classifier;
    private final List<KmTypeExtension> extensions;
    private int flags;
    private KmFlexibleTypeUpperBound flexibleTypeUpperBound;
    private KmType outerType;

    public KmType() {
        this(0);
    }

    public KmType(int i2) {
        this.flags = i2;
        this.arguments = new ArrayList(0);
        List<MetadataExtensions> iNSTANCES$kotlin_metadata = MetadataExtensions.Companion.getINSTANCES$kotlin_metadata();
        ArrayList arrayList = new ArrayList(nr.m7566(iNSTANCES$kotlin_metadata, 10));
        Iterator<T> it = iNSTANCES$kotlin_metadata.iterator();
        while (it.hasNext()) {
            arrayList.add(((MetadataExtensions) it.next()).createTypeExtension());
        }
        this.extensions = arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (KmType.class.equals(obj != null ? obj.getClass() : null)) {
            obj.getClass();
            KmType kmType = (KmType) obj;
            if (this.flags == kmType.flags && y21.m9980(getClassifier(), kmType.getClassifier()) && y21.m9980(this.arguments, kmType.arguments) && y21.m9980(this.outerType, kmType.outerType) && y21.m9980(this.abbreviatedType, kmType.abbreviatedType) && y21.m9980(this.flexibleTypeUpperBound, kmType.flexibleTypeUpperBound) && y21.m9980(this.extensions, kmType.extensions)) {
                return true;
            }
        }
        return false;
    }

    public final KmType getAbbreviatedType() {
        return this.abbreviatedType;
    }

    public final List<KmTypeProjection> getArguments() {
        return this.arguments;
    }

    public final KmClassifier getClassifier() {
        KmClassifier kmClassifier = this.classifier;
        if (kmClassifier != null) {
            return kmClassifier;
        }
        y21.m10008("classifier");
        throw null;
    }

    public final List<KmTypeExtension> getExtensions$kotlin_metadata() {
        return this.extensions;
    }

    public final int getFlags$kotlin_metadata() {
        return this.flags;
    }

    public final KmFlexibleTypeUpperBound getFlexibleTypeUpperBound() {
        return this.flexibleTypeUpperBound;
    }

    public final KmType getOuterType() {
        return this.outerType;
    }

    public int hashCode() {
        return this.arguments.hashCode() + ((getClassifier().hashCode() + (this.flags * 31)) * 31);
    }

    public final void setAbbreviatedType(KmType kmType) {
        this.abbreviatedType = kmType;
    }

    public final void setClassifier(KmClassifier kmClassifier) {
        kmClassifier.getClass();
        this.classifier = kmClassifier;
    }

    public final void setFlags$kotlin_metadata(int i2) {
        this.flags = i2;
    }

    public final void setFlexibleTypeUpperBound(KmFlexibleTypeUpperBound kmFlexibleTypeUpperBound) {
        this.flexibleTypeUpperBound = kmFlexibleTypeUpperBound;
    }

    public final void setOuterType(KmType kmType) {
        this.outerType = kmType;
    }
}
