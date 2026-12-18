package javax.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.meta.TypeQualifierValidator;
import javax.annotation.meta.When;

/* compiled from: RBMods */
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface RegEx {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class Checker implements TypeQualifierValidator<RegEx> {
        @Override // javax.annotation.meta.TypeQualifierValidator
        public When forConstantValue(RegEx regEx, Object obj) {
            if (obj instanceof String) {
                try {
                    Pattern.compile((String) obj);
                    return When.ALWAYS;
                } catch (PatternSyntaxException unused) {
                }
            }
            return When.NEVER;
        }
    }

    When when() default When.ALWAYS;
}
