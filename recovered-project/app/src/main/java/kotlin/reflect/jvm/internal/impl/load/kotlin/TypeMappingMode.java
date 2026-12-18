package kotlin.reflect.jvm.internal.impl.load.kotlin;

import acr.browser.lightning.view.Barcode;
import com.google.android.gms.common.ConnectionResult;
import i.g10;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class TypeMappingMode {
    public static final TypeMappingMode CLASS_DECLARATION;
    public static final Companion Companion = new Companion(null);
    public static final TypeMappingMode DEFAULT;
    public static final TypeMappingMode DEFAULT_UAST;
    public static final TypeMappingMode GENERIC_ARGUMENT;
    public static final TypeMappingMode GENERIC_ARGUMENT_FOR_SUPER_TYPES_AS_IS;
    public static final TypeMappingMode GENERIC_ARGUMENT_UAST;
    public static final TypeMappingMode INVOKE_DYNAMIC_BOOTSTRAP_ARGUMENT;
    public static final TypeMappingMode RETURN_TYPE_BOXED;
    public static final TypeMappingMode SUPER_TYPE;
    public static final TypeMappingMode SUPER_TYPE_AS_IS;
    public static final TypeMappingMode SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS;
    public static final TypeMappingMode VALUE_FOR_ANNOTATION;
    private final TypeMappingMode genericArgumentMode;
    private final TypeMappingMode genericContravariantArgumentMode;
    private final TypeMappingMode genericInvariantArgumentMode;
    private final boolean ignoreTypeArgumentsBounds;
    private final boolean isForAnnotationParameter;
    private final boolean kotlinCollectionsToJavaCollections;
    private final boolean mapTypeAliases;
    private final boolean needInlineClassWrapping;
    private final boolean needPrimitiveBoxing;
    private final boolean skipDeclarationSiteWildcards;
    private final boolean skipDeclarationSiteWildcardsIfPossible;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        TypeMappingMode typeMappingMode = null;
        TypeMappingMode typeMappingMode2 = null;
        boolean z7 = false;
        boolean z8 = false;
        TypeMappingMode typeMappingMode3 = new TypeMappingMode(z, z2, z3, z4, z5, null, z6, typeMappingMode, typeMappingMode2, z7, z8, 2047, null);
        GENERIC_ARGUMENT = typeMappingMode3;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        TypeMappingMode typeMappingMode4 = null;
        TypeMappingMode typeMappingMode5 = null;
        g10 g10Var = null;
        TypeMappingMode typeMappingMode6 = new TypeMappingMode(z8, z9, z7, z8, z10, 0 == true ? 1 : 0, z11, typeMappingMode4, typeMappingMode5, false, true, 1023, g10Var);
        GENERIC_ARGUMENT_FOR_SUPER_TYPES_AS_IS = typeMappingMode6;
        boolean z12 = false;
        TypeMappingMode typeMappingMode7 = new TypeMappingMode(z8, z9, z7, z8, z10, 0 == true ? 1 : 0, z11, typeMappingMode4, typeMappingMode5, true, z12, 1535, g10Var);
        GENERIC_ARGUMENT_UAST = typeMappingMode7;
        RETURN_TYPE_BOXED = new TypeMappingMode(z8, true, z7, z8, z10, 0 == true ? 1 : 0, z11, typeMappingMode4, typeMappingMode5, false, z12, 2045, g10Var);
        DEFAULT = new TypeMappingMode(z, z2, z3, z4, z5, typeMappingMode3, z6, typeMappingMode, typeMappingMode2, z7, z8, 2012, 0 == true ? 1 : 0);
        DEFAULT_UAST = new TypeMappingMode(z8, false, z7, z8, z10, typeMappingMode7, z11, typeMappingMode4, typeMappingMode5, true, z12, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED, g10Var);
        g10 g10Var2 = null;
        CLASS_DECLARATION = new TypeMappingMode(z, true, z3, z4, z5, typeMappingMode3, z6, typeMappingMode, typeMappingMode2, z7, z8, 2012, g10Var2);
        boolean z13 = false;
        SUPER_TYPE = new TypeMappingMode(z, z13, z3, true, z5, typeMappingMode3, z6, typeMappingMode, typeMappingMode2, z7, z8, 2007, g10Var2);
        boolean z14 = false;
        boolean z15 = true;
        boolean z16 = false;
        boolean z17 = true;
        SUPER_TYPE_AS_IS = new TypeMappingMode(z8, z14, z7, z15, z10, typeMappingMode6, z11, typeMappingMode4, typeMappingMode5, z16, z17, 983, g10Var);
        SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS = new TypeMappingMode(z8, z14, z7, z15, z10, typeMappingMode6, z11, typeMappingMode4, typeMappingMode5, z16, z17, 919, g10Var);
        boolean z18 = true;
        boolean z19 = false;
        VALUE_FOR_ANNOTATION = new TypeMappingMode(z, z13, z18, z19, z5, typeMappingMode3, z6, typeMappingMode, typeMappingMode2, z7, z11, 2008, null);
        INVOKE_DYNAMIC_BOOTSTRAP_ARGUMENT = new TypeMappingMode(true, z18, z19, z5, false, 0 == true ? 1 : 0, z15, typeMappingMode2, null, z11, false, 1980, null);
    }

    public TypeMappingMode() {
        this(false, false, false, false, false, null, false, null, null, false, false, 2047, null);
    }

    public TypeMappingMode(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TypeMappingMode typeMappingMode, boolean z6, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z7, boolean z8) {
        this.needPrimitiveBoxing = z;
        this.needInlineClassWrapping = z2;
        this.isForAnnotationParameter = z3;
        this.skipDeclarationSiteWildcards = z4;
        this.skipDeclarationSiteWildcardsIfPossible = z5;
        this.genericArgumentMode = typeMappingMode;
        this.kotlinCollectionsToJavaCollections = z6;
        this.genericContravariantArgumentMode = typeMappingMode2;
        this.genericInvariantArgumentMode = typeMappingMode3;
        this.mapTypeAliases = z7;
        this.ignoreTypeArgumentsBounds = z8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ TypeMappingMode(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TypeMappingMode typeMappingMode, boolean z6, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z7, boolean z8, int i2, g10 g10Var) {
        this(z, z2, z3, z4, z5, typeMappingMode, (i2 & 64) != 0 ? true : z6, (i2 & 128) != 0 ? typeMappingMode : typeMappingMode2, (i2 & Barcode.QR_CODE) != 0 ? typeMappingMode : typeMappingMode3, (i2 & 512) != 0 ? false : z7, (i2 & Barcode.UPC_E) != 0 ? false : z8);
        z = (i2 & 1) != 0 ? true : z;
        z2 = (i2 & 2) != 0 ? true : z2;
        z3 = (i2 & 4) != 0 ? false : z3;
        z4 = (i2 & 8) != 0 ? false : z4;
        z5 = (i2 & 16) != 0 ? false : z5;
        typeMappingMode = (i2 & 32) != 0 ? null : typeMappingMode;
    }

    public final boolean getKotlinCollectionsToJavaCollections() {
        return this.kotlinCollectionsToJavaCollections;
    }

    public final boolean getMapTypeAliases() {
        return this.mapTypeAliases;
    }

    public final boolean getNeedInlineClassWrapping() {
        return this.needInlineClassWrapping;
    }

    public final boolean getNeedPrimitiveBoxing() {
        return this.needPrimitiveBoxing;
    }

    public final boolean isForAnnotationParameter() {
        return this.isForAnnotationParameter;
    }

    public final TypeMappingMode toGenericArgumentMode(Variance variance, boolean z) {
        TypeMappingMode typeMappingMode;
        variance.getClass();
        if (z && this.isForAnnotationParameter) {
            return this;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[variance.ordinal()];
        if (i2 == 1) {
            typeMappingMode = this.genericContravariantArgumentMode;
            if (typeMappingMode == null) {
                return this;
            }
        } else if (i2 != 2) {
            typeMappingMode = this.genericArgumentMode;
            if (typeMappingMode == null) {
                return this;
            }
        } else {
            typeMappingMode = this.genericInvariantArgumentMode;
            if (typeMappingMode == null) {
                return this;
            }
        }
        return typeMappingMode;
    }

    public final TypeMappingMode wrapInlineClassesMode() {
        return new TypeMappingMode(this.needPrimitiveBoxing, true, this.isForAnnotationParameter, this.skipDeclarationSiteWildcards, this.skipDeclarationSiteWildcardsIfPossible, this.genericArgumentMode, this.kotlinCollectionsToJavaCollections, this.genericContravariantArgumentMode, this.genericInvariantArgumentMode, this.mapTypeAliases, this.ignoreTypeArgumentsBounds);
    }
}
