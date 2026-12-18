package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import i.g10;
import i.pg0;
import i.y21;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class AnnotationUseSiteTarget {
    private static final /* synthetic */ pg0 $ENTRIES;
    private static final /* synthetic */ AnnotationUseSiteTarget[] $VALUES;
    public static final AnnotationUseSiteTarget ALL;
    public static final AnnotationUseSiteTarget FIELD;
    public static final AnnotationUseSiteTarget FILE;
    public static final AnnotationUseSiteTarget PROPERTY;
    public static final AnnotationUseSiteTarget RECEIVER;
    private final String renderName;
    public static final AnnotationUseSiteTarget PROPERTY_GETTER = new AnnotationUseSiteTarget("PROPERTY_GETTER", 4, "get");
    public static final AnnotationUseSiteTarget PROPERTY_SETTER = new AnnotationUseSiteTarget("PROPERTY_SETTER", 5, "set");
    public static final AnnotationUseSiteTarget CONSTRUCTOR_PARAMETER = new AnnotationUseSiteTarget("CONSTRUCTOR_PARAMETER", 7, "param");
    public static final AnnotationUseSiteTarget SETTER_PARAMETER = new AnnotationUseSiteTarget("SETTER_PARAMETER", 8, "setparam");
    public static final AnnotationUseSiteTarget PROPERTY_DELEGATE_FIELD = new AnnotationUseSiteTarget("PROPERTY_DELEGATE_FIELD", 9, "delegate");

    private static final /* synthetic */ AnnotationUseSiteTarget[] $values() {
        return new AnnotationUseSiteTarget[]{ALL, FIELD, FILE, PROPERTY, PROPERTY_GETTER, PROPERTY_SETTER, RECEIVER, CONSTRUCTOR_PARAMETER, SETTER_PARAMETER, PROPERTY_DELEGATE_FIELD};
    }

    static {
        String str = null;
        int i2 = 1;
        g10 g10Var = null;
        ALL = new AnnotationUseSiteTarget("ALL", 0, str, i2, g10Var);
        FIELD = new AnnotationUseSiteTarget("FIELD", 1, str, i2, g10Var);
        FILE = new AnnotationUseSiteTarget("FILE", 2, str, i2, g10Var);
        PROPERTY = new AnnotationUseSiteTarget("PROPERTY", 3, str, i2, g10Var);
        RECEIVER = new AnnotationUseSiteTarget("RECEIVER", 6, null, i2, g10Var);
        AnnotationUseSiteTarget[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y21.m10000($values);
    }

    private AnnotationUseSiteTarget(String str, int i2, String str2) {
        this.renderName = str2 == null ? CapitalizeDecapitalizeKt.toLowerCaseAsciiOnly(name()) : str2;
    }

    public /* synthetic */ AnnotationUseSiteTarget(String str, int i2, String str2, int i3, g10 g10Var) {
        this(str, i2, (i3 & 1) != 0 ? null : str2);
    }

    public static AnnotationUseSiteTarget valueOf(String str) {
        return (AnnotationUseSiteTarget) Enum.valueOf(AnnotationUseSiteTarget.class, str);
    }

    public static AnnotationUseSiteTarget[] values() {
        return (AnnotationUseSiteTarget[]) $VALUES.clone();
    }

    public final String getRenderName() {
        return this.renderName;
    }
}
