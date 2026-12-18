package butterknife;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: RBMods */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface BindFont {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public @interface TypefaceStyle {
    }

    int style() default 0;

    int value();
}
