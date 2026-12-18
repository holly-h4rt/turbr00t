package i;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: RBMods */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface d10 {
    String c() default "";

    String f() default "";

    int[] l() default {};

    String m() default "";

    int v() default 2;
}
