package i;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: RBMods */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface xh0 {
    boolean deserialize() default true;

    boolean serialize() default true;
}
