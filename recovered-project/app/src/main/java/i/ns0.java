package i;

import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ns0 implements ParameterizedType {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Type f10352;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Type f10353;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Type[] f10354;

    public ns0(Type type, Class cls, Type... typeArr) {
        Objects.requireNonNull(cls);
        if (type == null && !Modifier.isStatic(cls.getModifiers()) && cls.getDeclaringClass() != null) {
            vk0.m9707(cls, "Must specify owner type for ");
            throw null;
        }
        this.f10352 = type != null ? lt2.m6871(type) : null;
        this.f10353 = lt2.m6871(cls);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.f10354 = typeArr2;
        int length = typeArr2.length;
        for (int i2 = 0; i2 < length; i2++) {
            Objects.requireNonNull(this.f10354[i2]);
            lt2.m6862(this.f10354[i2]);
            Type[] typeArr3 = this.f10354;
            typeArr3[i2] = lt2.m6871(typeArr3[i2]);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && lt2.m6894(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f10354.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f10352;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f10353;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.f10354) ^ this.f10353.hashCode();
        Type type = this.f10352;
        return (type != null ? type.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        Type[] typeArr = this.f10354;
        int length = typeArr.length;
        Type type = this.f10353;
        if (length == 0) {
            return lt2.m6896(type);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(lt2.m6896(type));
        sb.append("<");
        sb.append(lt2.m6896(typeArr[0]));
        for (int i2 = 1; i2 < length; i2++) {
            sb.append(", ");
            sb.append(lt2.m6896(typeArr[i2]));
        }
        sb.append(">");
        return sb.toString();
    }
}
