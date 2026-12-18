package i;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: RBMods */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface j51 {
    boolean nullSafe() default true;

    Class value();
}
