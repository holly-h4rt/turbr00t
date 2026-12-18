package i;

import android.animation.PropertyValuesHolder;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.util.Property;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class kz1 {
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static <V> PropertyValuesHolder m6648(Property<?, V> property, Path path) {
        return PropertyValuesHolder.ofObject(property, (TypeConverter) null, path);
    }
}
