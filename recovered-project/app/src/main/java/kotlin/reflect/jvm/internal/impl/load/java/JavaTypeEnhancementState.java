package kotlin.reflect.jvm.internal.impl.load.java;

import i.g10;
import i.mq0;
import i.o71;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class JavaTypeEnhancementState {
    public static final Companion Companion = new Companion(null);
    private final boolean disabledDefaultAnnotations;
    private final mq0 getReportLevelForAnnotation;
    private final Jsr305Settings jsr305;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ReportLevel getDefault$lambda$0(o71 o71Var, FqName fqName) {
            fqName.getClass();
            return JavaNullabilityAnnotationSettingsKt.getDefaultReportLevelForAnnotation(fqName, o71Var);
        }

        public final JavaTypeEnhancementState getDefault(final o71 o71Var) {
            o71Var.getClass();
            return new JavaTypeEnhancementState(JavaNullabilityAnnotationSettingsKt.getDefaultJsr305Settings(o71Var), new mq0(o71Var) { // from class: kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState$Companion$$Lambda$0
                private final o71 arg$0;

                {
                    this.arg$0 = o71Var;
                }

                @Override // i.mq0
                public Object invoke(Object obj) {
                    ReportLevel default$lambda$0;
                    default$lambda$0 = JavaTypeEnhancementState.Companion.getDefault$lambda$0(this.arg$0, (FqName) obj);
                    return default$lambda$0;
                }
            });
        }
    }

    public JavaTypeEnhancementState(Jsr305Settings jsr305Settings, mq0 mq0Var) {
        jsr305Settings.getClass();
        mq0Var.getClass();
        this.jsr305 = jsr305Settings;
        this.getReportLevelForAnnotation = mq0Var;
        this.disabledDefaultAnnotations = jsr305Settings.isDisabled() || mq0Var.invoke(JavaNullabilityAnnotationSettingsKt.getJSPECIFY_ANNOTATIONS_PACKAGE()) == ReportLevel.IGNORE;
    }

    public final boolean getDisabledDefaultAnnotations() {
        return this.disabledDefaultAnnotations;
    }

    public final mq0 getGetReportLevelForAnnotation() {
        return this.getReportLevelForAnnotation;
    }

    public final Jsr305Settings getJsr305() {
        return this.jsr305;
    }

    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.jsr305 + ", getReportLevelForAnnotation=" + this.getReportLevelForAnnotation + ')';
    }
}
