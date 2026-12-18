package i;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: RBMods */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface md2 {
    String[] alternate() default {};

    String value();
}
