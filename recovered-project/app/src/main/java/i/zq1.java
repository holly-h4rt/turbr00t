package i;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.util.Property;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class zq1 {
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static <T, V> ObjectAnimator m10421(T t, Property<T, V> property, Path path) {
        return ObjectAnimator.ofObject(t, property, (TypeConverter) null, path);
    }
}
