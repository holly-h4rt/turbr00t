package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import i.mq0;
import i.nr;
import i.ut1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ValueClassUtilKt {
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a3, code lost:
    
        if (r5 == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T extends RigidTypeMarker> ValueClassRepresentation<T> loadValueClassRepresentation(ProtoBuf.Class r4, boolean z, NameResolver nameResolver, TypeTable typeTable, mq0 mq0Var, mq0 mq0Var2) {
        RigidTypeMarker rigidTypeMarker;
        r4.getClass();
        nameResolver.getClass();
        typeTable.getClass();
        mq0Var.getClass();
        mq0Var2.getClass();
        if (r4.hasInlineClassUnderlyingPropertyName()) {
            Name name = NameResolverUtilKt.getName(nameResolver, r4.getInlineClassUnderlyingPropertyName());
            ProtoBuf.Type inlineClassUnderlyingType = ProtoTypeTableUtilKt.inlineClassUnderlyingType(r4, typeTable);
            if ((inlineClassUnderlyingType != null && (rigidTypeMarker = (RigidTypeMarker) mq0Var.invoke(inlineClassUnderlyingType)) != null) || (rigidTypeMarker = (RigidTypeMarker) mq0Var2.invoke(name)) != null) {
                return new InlineClassRepresentation(name, rigidTypeMarker);
            }
            throw new IllegalStateException(("cannot determine underlying type for value class " + NameResolverUtilKt.getName(nameResolver, r4.getFqName()) + " with property " + name).toString());
        }
        if (z && Flags.IS_VALUE_CLASS.get(r4.getFlags()).booleanValue()) {
            List<ProtoBuf.Constructor> constructorList = r4.getConstructorList();
            constructorList.getClass();
            Iterator<T> it = constructorList.iterator();
            boolean z2 = false;
            Object obj = null;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (!Flags.IS_SECONDARY.get(((ProtoBuf.Constructor) next).getFlags()).booleanValue()) {
                        if (z2) {
                            break;
                        }
                        z2 = true;
                        obj = next;
                    }
                }
            }
            obj = null;
            ProtoBuf.Constructor constructor = (ProtoBuf.Constructor) obj;
            if (constructor != null) {
                List<ProtoBuf.ValueParameter> valueParameterList = constructor.getValueParameterList();
                valueParameterList.getClass();
                ArrayList arrayList = new ArrayList(nr.m7566(valueParameterList, 10));
                for (ProtoBuf.ValueParameter valueParameter : valueParameterList) {
                    arrayList.add(new ut1(NameResolverUtilKt.getName(nameResolver, valueParameter.getName()), mq0Var.invoke(ProtoTypeTableUtilKt.type(valueParameter, typeTable))));
                }
                return new MultiFieldValueClassRepresentation(arrayList);
            }
        }
        return null;
    }
}
