package kotlin.reflect.jvm.internal.impl.km.internal;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.km.internal.extensions.MetadataExtensions;
import kotlin.reflect.jvm.internal.impl.metadata.serialization.MutableVersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.serialization.StringTable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class WriteContext {
    private final List<MetadataExtensions> extensions;
    private final StringTable strings;
    private final MutableVersionRequirementTable versionRequirements;

    public final int get(String str) {
        str.getClass();
        return this.strings.getStringIndex(str);
    }

    public final int getClassName$kotlin_metadata(String str) {
        str.getClass();
        return WriteUtilsKt.getClassNameIndex(this.strings, str);
    }

    public final List<MetadataExtensions> getExtensions$kotlin_metadata() {
        return this.extensions;
    }

    public final StringTable getStrings() {
        return this.strings;
    }

    public final MutableVersionRequirementTable getVersionRequirements$kotlin_metadata() {
        return this.versionRequirements;
    }
}
