package kotlin.reflect.jvm.internal.impl.load.java;

import i.kh1;
import i.o71;
import i.ut1;
import i.vs1;
import kotlin.reflect.jvm.internal.impl.load.java.JavaNullabilityAnnotationsStatus;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class JavaNullabilityAnnotationSettingsKt {
    private static final FqName CHECKER_FRAMEWORK_COMPATQUAL_ANNOTATIONS_PACKAGE;
    private static final FqName JSPECIFY_ANNOTATIONS_PACKAGE;
    private static final FqName JSPECIFY_OLD_ANNOTATIONS_PACKAGE;
    private static final JavaNullabilityAnnotationsStatus JSR_305_DEFAULT_SETTINGS;
    private static final NullabilityAnnotationStates<JavaNullabilityAnnotationsStatus> NULLABILITY_ANNOTATION_SETTINGS;
    private static final FqName[] RXJAVA3_ANNOTATIONS;
    private static final FqName RXJAVA3_ANNOTATIONS_PACKAGE;
    private static final String RXJAVA3_ANNOTATIONS_PACKAGE_NAME;

    static {
        FqName fqName = new FqName("org.jspecify.nullness");
        JSPECIFY_OLD_ANNOTATIONS_PACKAGE = fqName;
        FqName fqName2 = new FqName("org.jspecify.annotations");
        JSPECIFY_ANNOTATIONS_PACKAGE = fqName2;
        FqName fqName3 = new FqName("io.reactivex.rxjava3.annotations");
        RXJAVA3_ANNOTATIONS_PACKAGE = fqName3;
        FqName fqName4 = new FqName("org.checkerframework.checker.nullness.compatqual");
        CHECKER_FRAMEWORK_COMPATQUAL_ANNOTATIONS_PACKAGE = fqName4;
        String asString = fqName3.asString();
        RXJAVA3_ANNOTATIONS_PACKAGE_NAME = asString;
        RXJAVA3_ANNOTATIONS = new FqName[]{new FqName(vs1.m9737(asString, ".Nullable")), new FqName(vs1.m9737(asString, ".NonNull"))};
        FqName fqName5 = new FqName("org.jetbrains.annotations");
        JavaNullabilityAnnotationsStatus.Companion companion = JavaNullabilityAnnotationsStatus.Companion;
        ut1 ut1Var = new ut1(fqName5, companion.getDEFAULT());
        ut1 ut1Var2 = new ut1(new FqName("androidx.annotation"), companion.getDEFAULT());
        ut1 ut1Var3 = new ut1(new FqName("android.support.annotation"), companion.getDEFAULT());
        ut1 ut1Var4 = new ut1(new FqName("android.annotation"), companion.getDEFAULT());
        ut1 ut1Var5 = new ut1(new FqName("com.android.annotations"), companion.getDEFAULT());
        ut1 ut1Var6 = new ut1(new FqName("org.eclipse.jdt.annotation"), companion.getDEFAULT());
        ut1 ut1Var7 = new ut1(new FqName("org.checkerframework.checker.nullness.qual"), companion.getDEFAULT());
        ut1 ut1Var8 = new ut1(fqName4, companion.getDEFAULT());
        ut1 ut1Var9 = new ut1(new FqName("javax.annotation"), companion.getDEFAULT());
        ut1 ut1Var10 = new ut1(new FqName("edu.umd.cs.findbugs.annotations"), companion.getDEFAULT());
        ut1 ut1Var11 = new ut1(new FqName("io.reactivex.annotations"), companion.getDEFAULT());
        FqName fqName6 = new FqName("androidx.annotation.RecentlyNullable");
        ReportLevel reportLevel = ReportLevel.WARN;
        ut1 ut1Var12 = new ut1(fqName6, new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null));
        ut1 ut1Var13 = new ut1(new FqName("androidx.annotation.RecentlyNonNull"), new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null));
        ut1 ut1Var14 = new ut1(new FqName("lombok"), companion.getDEFAULT());
        o71 o71Var = new o71(2, 1, 0);
        ReportLevel reportLevel2 = ReportLevel.STRICT;
        NULLABILITY_ANNOTATION_SETTINGS = new NullabilityAnnotationStatesImpl(kh1.m6548(ut1Var, ut1Var2, ut1Var3, ut1Var4, ut1Var5, ut1Var6, ut1Var7, ut1Var8, ut1Var9, ut1Var10, ut1Var11, ut1Var12, ut1Var13, ut1Var14, new ut1(fqName, new JavaNullabilityAnnotationsStatus(reportLevel, o71Var, reportLevel2)), new ut1(fqName2, new JavaNullabilityAnnotationsStatus(reportLevel, new o71(2, 1, 0), reportLevel2)), new ut1(fqName3, new JavaNullabilityAnnotationsStatus(reportLevel, new o71(1, 8, 0), reportLevel2)), new ut1(new FqName("jakarta.annotation"), new JavaNullabilityAnnotationsStatus(reportLevel, new o71(2, 4, 0), reportLevel2))));
        JSR_305_DEFAULT_SETTINGS = new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null);
    }

    public static final Jsr305Settings getDefaultJsr305Settings(o71 o71Var) {
        ReportLevel reportLevelBefore;
        o71Var.getClass();
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = JSR_305_DEFAULT_SETTINGS;
        if (javaNullabilityAnnotationsStatus.getSinceVersion() != null) {
            o71 sinceVersion = javaNullabilityAnnotationsStatus.getSinceVersion();
            sinceVersion.getClass();
            if (sinceVersion.f10600 - o71Var.f10600 <= 0) {
                reportLevelBefore = javaNullabilityAnnotationsStatus.getReportLevelAfter();
                ReportLevel reportLevel = reportLevelBefore;
                return new Jsr305Settings(reportLevel, getDefaultMigrationJsr305ReportLevelForGivenGlobal(reportLevel), null, 4, null);
            }
        }
        reportLevelBefore = javaNullabilityAnnotationsStatus.getReportLevelBefore();
        ReportLevel reportLevel2 = reportLevelBefore;
        return new Jsr305Settings(reportLevel2, getDefaultMigrationJsr305ReportLevelForGivenGlobal(reportLevel2), null, 4, null);
    }

    public static final ReportLevel getDefaultMigrationJsr305ReportLevelForGivenGlobal(ReportLevel reportLevel) {
        reportLevel.getClass();
        if (reportLevel == ReportLevel.WARN) {
            return null;
        }
        return reportLevel;
    }

    public static final ReportLevel getDefaultReportLevelForAnnotation(FqName fqName, o71 o71Var) {
        fqName.getClass();
        o71Var.getClass();
        return getReportLevelForAnnotation(fqName, NullabilityAnnotationStates.Companion.getEMPTY(), o71Var);
    }

    public static final FqName getJSPECIFY_ANNOTATIONS_PACKAGE() {
        return JSPECIFY_ANNOTATIONS_PACKAGE;
    }

    public static final FqName[] getRXJAVA3_ANNOTATIONS() {
        return RXJAVA3_ANNOTATIONS;
    }

    public static final ReportLevel getReportLevelForAnnotation(FqName fqName, NullabilityAnnotationStates<? extends ReportLevel> nullabilityAnnotationStates, o71 o71Var) {
        fqName.getClass();
        nullabilityAnnotationStates.getClass();
        o71Var.getClass();
        ReportLevel reportLevel = nullabilityAnnotationStates.get(fqName);
        if (reportLevel != null) {
            return reportLevel;
        }
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = NULLABILITY_ANNOTATION_SETTINGS.get(fqName);
        if (javaNullabilityAnnotationsStatus == null) {
            return ReportLevel.IGNORE;
        }
        if (javaNullabilityAnnotationsStatus.getSinceVersion() != null) {
            o71 sinceVersion = javaNullabilityAnnotationsStatus.getSinceVersion();
            sinceVersion.getClass();
            if (sinceVersion.f10600 - o71Var.f10600 <= 0) {
                return javaNullabilityAnnotationsStatus.getReportLevelAfter();
            }
        }
        return javaNullabilityAnnotationsStatus.getReportLevelBefore();
    }
}
