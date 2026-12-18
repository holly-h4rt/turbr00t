package i;

import java.io.Serializable;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class o3 implements tq0, Serializable {
    protected final Object receiver;
    private final Class owner = TypeDeserializer.class;
    private final String name = "simpleType";
    private final String signature = "simpleType(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;Z)Lorg/jetbrains/kotlin/types/SimpleType;";
    private final boolean isTopLevel = false;
    private final int arity = 1;
    private final int flags = 0;

    public o3(Object obj) {
        this.receiver = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o3) {
            o3 o3Var = (o3) obj;
            if (this.isTopLevel == o3Var.isTopLevel && this.arity == o3Var.arity && this.flags == o3Var.flags && y21.m9980(this.receiver, o3Var.receiver) && y21.m9980(this.owner, o3Var.owner) && this.name.equals(o3Var.name) && this.signature.equals(o3Var.signature)) {
                return true;
            }
        }
        return false;
    }

    @Override // i.tq0
    public int getArity() {
        return this.arity;
    }

    public KDeclarationContainer getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? a42.f2510.getOrCreateKotlinPackage(cls, "") : a42.f2510.getOrCreateKotlinClass(cls);
    }

    public int hashCode() {
        Object obj = this.receiver;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.owner;
        return ((((vs1.m9747(vs1.m9747((hashCode + (cls != null ? cls.hashCode() : 0)) * 31, 31, this.name), 31, this.signature) + (this.isTopLevel ? 1231 : 1237)) * 31) + this.arity) * 31) + this.flags;
    }

    public String toString() {
        return a42.f2510.renderLambdaToString(this);
    }
}
