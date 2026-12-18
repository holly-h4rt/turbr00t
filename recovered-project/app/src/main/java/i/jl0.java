package i;

import android.util.FloatProperty;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class jl0 {
    final String mPropertyName;

    public jl0(String str) {
        this.mPropertyName = str;
    }

    public static <T> jl0 createFloatPropertyCompat(FloatProperty<T> floatProperty) {
        return new il0(floatProperty.getName(), floatProperty);
    }

    public abstract float getValue(Object obj);

    public abstract void setValue(Object obj, float f);
}
