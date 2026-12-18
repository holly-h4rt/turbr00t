package kotlin.reflect.jvm.internal.impl.load.java.structure;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface JavaField extends JavaMember {
    boolean getHasConstantNotNullInitializer();

    JavaType getType();

    boolean isEnumEntry();
}
