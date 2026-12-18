package javax.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.annotation.meta.TypeQualifierValidator;
import javax.annotation.meta.When;

/* compiled from: RBMods */
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface Nonnegative {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class Checker implements TypeQualifierValidator<Nonnegative> {
        @Override // javax.annotation.meta.TypeQualifierValidator
        public When forConstantValue(Nonnegative nonnegative, Object obj) {
            if (obj instanceof Number) {
                Number number = (Number) obj;
                if (!(number instanceof Long) ? !(!(number instanceof Double) ? !(number instanceof Float) ? number.intValue() < 0 : number.floatValue() < 0.0f : number.doubleValue() < 0.0d) : number.longValue() >= 0) {
                    return When.ALWAYS;
                }
            }
            return When.NEVER;
        }
    }

    When when() default When.ALWAYS;
}
