package kotlin.reflect.jvm.internal;

import com.google.firebase.messaging.Constants;
import i.a42;
import i.ag0;
import i.b42;
import i.cj2;
import i.dz1;
import i.f30;
import i.gi;
import i.ja;
import i.jj2;
import i.jw0;
import i.lq0;
import i.lr;
import i.nr;
import i.oq0;
import i.pg0;
import i.qe3;
import i.s71;
import i.u71;
import i.uv2;
import i.xf0;
import i.y21;
import i.yf0;
import i.zw2;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.reflect.KCallable;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVisibility;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.TypeParameterTable;
import kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.Java16SealedRecordLoader;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.km.Attributes;
import kotlin.reflect.jvm.internal.impl.km.ClassKind;
import kotlin.reflect.jvm.internal.impl.km.KmClass;
import kotlin.reflect.jvm.internal.impl.km.KmClassifier;
import kotlin.reflect.jvm.internal.impl.km.KmType;
import kotlin.reflect.jvm.internal.impl.km.KmTypeParameter;
import kotlin.reflect.jvm.internal.impl.km.internal.ReadersKt;
import kotlin.reflect.jvm.internal.impl.km.jvm.KotlinClassMetadata;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import kotlin.reflect.jvm.internal.types.DescriptorKType;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u007f*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u00052\u00020\u0006:\u0005\u0080\u0001\u0081\u0001\u007fB\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J)\u0010'\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030&0\r2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020-2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b0\u0010/R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u00103R'\u00106\u001a\u0012\u0012\u000e\u0012\f05R\b\u0012\u0004\u0012\u00028\u00000\u0000048\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020;0:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u001e\u0010A\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020B0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010@R\u0016\u0010F\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010!R\u0016\u0010H\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010!R \u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000I0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010@R\u001e\u0010M\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010@R\u0016\u0010P\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010=R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020T0:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010=R\"\u0010X\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00040:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010=R\u0016\u0010\\\u001a\u0004\u0018\u00010Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0014\u0010]\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010_\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010^R\u0014\u0010`\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010^R\u0014\u0010a\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010^R\u0014\u0010b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010^R\u0014\u0010c\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bc\u0010^R\u0014\u0010d\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010^R\u0014\u0010e\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u0010^R\u0014\u0010f\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010^R\u0014\u0010h\u001a\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bg\u0010^R\u0011\u0010k\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bi\u0010jR\u0016\u0010o\u001a\u0004\u0018\u00010l8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0014\u0010*\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0014\u0010u\u001a\u00020r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0014\u0010x\u001a\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bv\u0010wR\u0014\u0010z\u001a\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\by\u0010wR\u0014\u0010~\u001a\u00020{8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}¨\u0006\u0082\u0001"}, d2 = {"Lkotlin/reflect/jvm/internal/KClassImpl;", "", "T", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "name", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "getProperties", "(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "getFunctions", "", "index", "getLocalProperty", "(I)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "value", "", "isInstance", "(Ljava/lang/Object;)Z", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "scope", "Lkotlin/reflect/jvm/internal/KClassImpl$MemberBelonginess;", "belonginess", "Lkotlin/reflect/jvm/internal/DescriptorKCallable;", "getMembers", "(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;Lkotlin/reflect/jvm/internal/KClassImpl$MemberBelonginess;)Ljava/util/Collection;", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "classId", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", "moduleData", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "createSyntheticClassOrFail", "(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "createSyntheticClass", "Ljava/lang/Class;", "getJClass", "()Ljava/lang/Class;", "Li/s71;", "Lkotlin/reflect/jvm/internal/KClassImpl$Data;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Li/s71;", "getData", "()Li/s71;", "", "", "getAnnotations", "()Ljava/util/List;", "annotations", "Lkotlin/reflect/KCallable;", "()Ljava/util/Collection;", "members", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "getConstructorDescriptors", "constructorDescriptors", "getSimpleName", "simpleName", "getQualifiedName", "qualifiedName", "Lkotlin/reflect/KFunction;", "getConstructors", "constructors", "getNestedClasses", "nestedClasses", "getObjectInstance", "()Ljava/lang/Object;", "objectInstance", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "typeParameters", "Lkotlin/reflect/KType;", "getSupertypes", "supertypes", "getSealedSubclasses", "sealedSubclasses", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "visibility", "isFinal", "()Z", "isOpen", "isAbstract", "isSealed", "isData", "isInner", "isCompanion", "isFun", "isValue", "isInline$kotlin_reflection", "isInline", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/km/KmClass;", "getKmClass", "()Lkotlin/metadata/KmClass;", "kmClass", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "Lkotlin/reflect/jvm/internal/impl/km/ClassKind;", "getClassKind$kotlin_reflection", "()Lkotlin/metadata/ClassKind;", "classKind", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "memberScope", "getStaticScope$kotlin_reflection", "staticScope", "Lkotlin/reflect/jvm/internal/impl/km/Modality;", "getModality", "()Lkotlin/metadata/Modality;", "modality", "Companion", "Data", "MemberBelonginess", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class KClassImpl<T> extends KDeclarationContainerImpl implements KClass<T>, KTypeParameterOwnerImpl, TypeConstructorMarker {
    private static final Set<String> SPECIAL_JVM_ANNOTATION_NAMES;
    private final s71 data;
    private final Class<T> jClass;

    /* compiled from: RBMods */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001b\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\rR\u001d\u0010!\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010 R\u001d\u0010$\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010 R-\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000&0%8FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b'\u0010\u0016\u0012\u0004\b*\u0010+\u001a\u0004\b(\u0010)R%\u00100\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030-0%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u0016\u001a\u0004\b/\u0010)R#\u00105\u001a\u0004\u0018\u00018\u00008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b1\u0010\u0010\u0012\u0004\b4\u0010+\u001a\u0004\b2\u00103R!\u00109\u001a\b\u0012\u0004\u0012\u0002060\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u0016\u001a\u0004\b8\u0010\rR\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\u0016\u001a\u0004\b<\u0010=R!\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\u0016\u001a\u0004\b@\u0010\rR)\u0010D\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000-0\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\u0016\u001a\u0004\bC\u0010\rR%\u0010H\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030E0%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010\u0016\u001a\u0004\bG\u0010)R%\u0010K\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030E0%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\u0016\u001a\u0004\bJ\u0010)R%\u0010N\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030E0%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\u0016\u001a\u0004\bM\u0010)R%\u0010Q\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030E0%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010\u0016\u001a\u0004\bP\u0010)R%\u0010T\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030E0%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010\u0016\u001a\u0004\bS\u0010)R%\u0010W\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030E0%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bU\u0010\u0016\u001a\u0004\bV\u0010)R%\u0010Z\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030E0%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bX\u0010\u0016\u001a\u0004\bY\u0010)R%\u0010]\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030E0%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\u0016\u001a\u0004\b\\\u0010)¨\u0006^"}, d2 = {"Lkotlin/reflect/jvm/internal/KClassImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "<init>", "(Lkotlin/reflect/jvm/internal/KClassImpl;)V", "Ljava/lang/Class;", "jClass", "", "calculateLocalClassName", "(Ljava/lang/Class;)Ljava/lang/String;", "", "Lkotlin/reflect/KType;", "computeLegacySupertypes", "()Ljava/util/List;", "Lkotlin/reflect/jvm/internal/impl/km/KmClass;", "kmClass$delegate", "Li/s71;", "getKmClass", "()Lkotlin/metadata/KmClass;", "kmClass", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "descriptor$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "", "annotations$delegate", "getAnnotations", "annotations", "simpleName$delegate", "getSimpleName", "()Ljava/lang/String;", "simpleName", "qualifiedName$delegate", "getQualifiedName", "qualifiedName", "", "Lkotlin/reflect/KFunction;", "constructors$delegate", "getConstructors", "()Ljava/util/Collection;", "getConstructors$annotations", "()V", "constructors", "Lkotlin/reflect/KClass;", "nestedClasses$delegate", "getNestedClasses", "nestedClasses", "objectInstance$delegate", "getObjectInstance", "()Ljava/lang/Object;", "getObjectInstance$annotations", "objectInstance", "Lkotlin/reflect/KTypeParameter;", "typeParameters$delegate", "getTypeParameters", "typeParameters", "Lkotlin/reflect/jvm/internal/TypeParameterTable;", "typeParameterTable$delegate", "getTypeParameterTable", "()Lkotlin/reflect/jvm/internal/TypeParameterTable;", "typeParameterTable", "supertypes$delegate", "getSupertypes", "supertypes", "sealedSubclasses$delegate", "getSealedSubclasses", "sealedSubclasses", "Lkotlin/reflect/jvm/internal/DescriptorKCallable;", "declaredNonStaticMembers$delegate", "getDeclaredNonStaticMembers", "declaredNonStaticMembers", "declaredStaticMembers$delegate", "getDeclaredStaticMembers", "declaredStaticMembers", "inheritedNonStaticMembers$delegate", "getInheritedNonStaticMembers", "inheritedNonStaticMembers", "inheritedStaticMembers$delegate", "getInheritedStaticMembers", "inheritedStaticMembers", "allNonStaticMembers$delegate", "getAllNonStaticMembers", "allNonStaticMembers", "allStaticMembers$delegate", "getAllStaticMembers", "allStaticMembers", "declaredMembers$delegate", "getDeclaredMembers", "declaredMembers", "allMembers$delegate", "getAllMembers", "allMembers", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public final class Data extends KDeclarationContainerImpl.Data {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;

        /* renamed from: allMembers$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal allMembers;

        /* renamed from: allNonStaticMembers$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal allNonStaticMembers;

        /* renamed from: allStaticMembers$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal allStaticMembers;

        /* renamed from: annotations$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal annotations;

        /* renamed from: constructors$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal constructors;

        /* renamed from: declaredMembers$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal declaredMembers;

        /* renamed from: declaredNonStaticMembers$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal declaredNonStaticMembers;

        /* renamed from: declaredStaticMembers$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal declaredStaticMembers;

        /* renamed from: descriptor$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal descriptor;

        /* renamed from: inheritedNonStaticMembers$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal inheritedNonStaticMembers;

        /* renamed from: inheritedStaticMembers$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal inheritedStaticMembers;

        /* renamed from: kmClass$delegate, reason: from kotlin metadata */
        private final s71 kmClass;

        /* renamed from: nestedClasses$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal nestedClasses;

        /* renamed from: objectInstance$delegate, reason: from kotlin metadata */
        private final s71 objectInstance;

        /* renamed from: qualifiedName$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal qualifiedName;

        /* renamed from: sealedSubclasses$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal sealedSubclasses;

        /* renamed from: simpleName$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal simpleName;

        /* renamed from: supertypes$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal supertypes;

        /* renamed from: typeParameterTable$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal typeParameterTable;

        /* renamed from: typeParameters$delegate, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal typeParameters;

        static {
            dz1 dz1Var = new dz1(Data.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0);
            b42 b42Var = a42.f2510;
            $$delegatedProperties = new KProperty[]{b42Var.property1(dz1Var), f30.O(Data.class, "annotations", "getAnnotations()Ljava/util/List;", 0, b42Var), f30.O(Data.class, "simpleName", "getSimpleName()Ljava/lang/String;", 0, b42Var), f30.O(Data.class, "qualifiedName", "getQualifiedName()Ljava/lang/String;", 0, b42Var), f30.O(Data.class, "constructors", "getConstructors()Ljava/util/Collection;", 0, b42Var), f30.O(Data.class, "nestedClasses", "getNestedClasses()Ljava/util/Collection;", 0, b42Var), f30.O(Data.class, "typeParameters", "getTypeParameters()Ljava/util/List;", 0, b42Var), f30.O(Data.class, "typeParameterTable", "getTypeParameterTable()Lkotlin/reflect/jvm/internal/TypeParameterTable;", 0, b42Var), f30.O(Data.class, "supertypes", "getSupertypes()Ljava/util/List;", 0, b42Var), f30.O(Data.class, "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;", 0, b42Var), f30.O(Data.class, "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;", 0, b42Var), f30.O(Data.class, "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;", 0, b42Var), f30.O(Data.class, "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;", 0, b42Var), f30.O(Data.class, "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;", 0, b42Var), f30.O(Data.class, "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;", 0, b42Var), f30.O(Data.class, "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;", 0, b42Var), f30.O(Data.class, "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;", 0, b42Var), f30.O(Data.class, "allMembers", "getAllMembers()Ljava/util/Collection;", 0, b42Var)};
        }

        public Data() {
            super();
            lq0 lq0Var = new lq0(KClassImpl.this, this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$0
                private final KClassImpl arg$0;
                private final KClassImpl.Data arg$1;

                {
                    this.arg$0 = r1;
                    this.arg$1 = this;
                }

                @Override // i.lq0
                public Object invoke() {
                    KmClass kmClass_delegate$lambda$0;
                    kmClass_delegate$lambda$0 = KClassImpl.Data.kmClass_delegate$lambda$0(this.arg$0, this.arg$1);
                    return kmClass_delegate$lambda$0;
                }
            };
            u71 u71Var = u71.f14476;
            this.kmClass = y21.m9989(u71Var, lq0Var);
            this.descriptor = ReflectProperties.lazySoft(new lq0(KClassImpl.this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$1
                private final KClassImpl arg$0;

                {
                    this.arg$0 = r1;
                }

                @Override // i.lq0
                public Object invoke() {
                    ClassDescriptor descriptor_delegate$lambda$0;
                    descriptor_delegate$lambda$0 = KClassImpl.Data.descriptor_delegate$lambda$0(this.arg$0);
                    return descriptor_delegate$lambda$0;
                }
            });
            this.annotations = ReflectProperties.lazySoft(new lq0(KClassImpl.this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$2
                private final KClassImpl arg$0;

                {
                    this.arg$0 = r1;
                }

                @Override // i.lq0
                public Object invoke() {
                    List annotations_delegate$lambda$0;
                    annotations_delegate$lambda$0 = KClassImpl.Data.annotations_delegate$lambda$0(this.arg$0);
                    return annotations_delegate$lambda$0;
                }
            });
            this.simpleName = ReflectProperties.lazySoft(new lq0(KClassImpl.this, this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$3
                private final KClassImpl arg$0;
                private final KClassImpl.Data arg$1;

                {
                    this.arg$0 = r1;
                    this.arg$1 = this;
                }

                @Override // i.lq0
                public Object invoke() {
                    String simpleName_delegate$lambda$0;
                    simpleName_delegate$lambda$0 = KClassImpl.Data.simpleName_delegate$lambda$0(this.arg$0, this.arg$1);
                    return simpleName_delegate$lambda$0;
                }
            });
            this.qualifiedName = ReflectProperties.lazySoft(new lq0(KClassImpl.this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$4
                private final KClassImpl arg$0;

                {
                    this.arg$0 = r1;
                }

                @Override // i.lq0
                public Object invoke() {
                    String qualifiedName_delegate$lambda$0;
                    qualifiedName_delegate$lambda$0 = KClassImpl.Data.qualifiedName_delegate$lambda$0(this.arg$0);
                    return qualifiedName_delegate$lambda$0;
                }
            });
            this.constructors = ReflectProperties.lazySoft(new lq0(KClassImpl.this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$5
                private final KClassImpl arg$0;

                {
                    this.arg$0 = r1;
                }

                @Override // i.lq0
                public Object invoke() {
                    List constructors_delegate$lambda$0;
                    constructors_delegate$lambda$0 = KClassImpl.Data.constructors_delegate$lambda$0(this.arg$0);
                    return constructors_delegate$lambda$0;
                }
            });
            this.nestedClasses = ReflectProperties.lazySoft(new lq0(this, KClassImpl.this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$6
                private final KClassImpl.Data arg$0;
                private final KClassImpl arg$1;

                {
                    this.arg$0 = this;
                    this.arg$1 = r2;
                }

                @Override // i.lq0
                public Object invoke() {
                    List nestedClasses_delegate$lambda$0;
                    nestedClasses_delegate$lambda$0 = KClassImpl.Data.nestedClasses_delegate$lambda$0(this.arg$0, this.arg$1);
                    return nestedClasses_delegate$lambda$0;
                }
            });
            this.objectInstance = y21.m9989(u71Var, new lq0(this, KClassImpl.this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$7
                private final KClassImpl.Data arg$0;
                private final KClassImpl arg$1;

                {
                    this.arg$0 = this;
                    this.arg$1 = r2;
                }

                @Override // i.lq0
                public Object invoke() {
                    Object objectInstance_delegate$lambda$0;
                    objectInstance_delegate$lambda$0 = KClassImpl.Data.objectInstance_delegate$lambda$0(this.arg$0, this.arg$1);
                    return objectInstance_delegate$lambda$0;
                }
            });
            this.typeParameters = ReflectProperties.lazySoft(new lq0(this, KClassImpl.this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$8
                private final KClassImpl.Data arg$0;
                private final KClassImpl arg$1;

                {
                    this.arg$0 = this;
                    this.arg$1 = r2;
                }

                @Override // i.lq0
                public Object invoke() {
                    List typeParameters_delegate$lambda$0;
                    typeParameters_delegate$lambda$0 = KClassImpl.Data.typeParameters_delegate$lambda$0(this.arg$0, this.arg$1);
                    return typeParameters_delegate$lambda$0;
                }
            });
            this.typeParameterTable = ReflectProperties.lazySoft(new lq0(this, KClassImpl.this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$9
                private final KClassImpl.Data arg$0;
                private final KClassImpl arg$1;

                {
                    this.arg$0 = this;
                    this.arg$1 = r2;
                }

                @Override // i.lq0
                public Object invoke() {
                    TypeParameterTable typeParameterTable_delegate$lambda$0;
                    typeParameterTable_delegate$lambda$0 = KClassImpl.Data.typeParameterTable_delegate$lambda$0(this.arg$0, this.arg$1);
                    return typeParameterTable_delegate$lambda$0;
                }
            });
            this.supertypes = ReflectProperties.lazySoft(new lq0(KClassImpl.this, this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$10
                private final KClassImpl arg$0;
                private final KClassImpl.Data arg$1;

                {
                    this.arg$0 = r1;
                    this.arg$1 = this;
                }

                @Override // i.lq0
                public Object invoke() {
                    List supertypes_delegate$lambda$0;
                    supertypes_delegate$lambda$0 = KClassImpl.Data.supertypes_delegate$lambda$0(this.arg$0, this.arg$1);
                    return supertypes_delegate$lambda$0;
                }
            });
            this.sealedSubclasses = ReflectProperties.lazySoft(new lq0(KClassImpl.this, this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$11
                private final KClassImpl arg$0;
                private final KClassImpl.Data arg$1;

                {
                    this.arg$0 = r1;
                    this.arg$1 = this;
                }

                @Override // i.lq0
                public Object invoke() {
                    List sealedSubclasses_delegate$lambda$0;
                    sealedSubclasses_delegate$lambda$0 = KClassImpl.Data.sealedSubclasses_delegate$lambda$0(this.arg$0, this.arg$1);
                    return sealedSubclasses_delegate$lambda$0;
                }
            });
            this.declaredNonStaticMembers = ReflectProperties.lazySoft(new lq0(KClassImpl.this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$12
                private final KClassImpl arg$0;

                {
                    this.arg$0 = r1;
                }

                @Override // i.lq0
                public Object invoke() {
                    Collection declaredNonStaticMembers_delegate$lambda$0;
                    declaredNonStaticMembers_delegate$lambda$0 = KClassImpl.Data.declaredNonStaticMembers_delegate$lambda$0(this.arg$0);
                    return declaredNonStaticMembers_delegate$lambda$0;
                }
            });
            this.declaredStaticMembers = ReflectProperties.lazySoft(new lq0(KClassImpl.this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$13
                private final KClassImpl arg$0;

                {
                    this.arg$0 = r1;
                }

                @Override // i.lq0
                public Object invoke() {
                    Collection declaredStaticMembers_delegate$lambda$0;
                    declaredStaticMembers_delegate$lambda$0 = KClassImpl.Data.declaredStaticMembers_delegate$lambda$0(this.arg$0);
                    return declaredStaticMembers_delegate$lambda$0;
                }
            });
            this.inheritedNonStaticMembers = ReflectProperties.lazySoft(new lq0(KClassImpl.this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$14
                private final KClassImpl arg$0;

                {
                    this.arg$0 = r1;
                }

                @Override // i.lq0
                public Object invoke() {
                    Collection inheritedNonStaticMembers_delegate$lambda$0;
                    inheritedNonStaticMembers_delegate$lambda$0 = KClassImpl.Data.inheritedNonStaticMembers_delegate$lambda$0(this.arg$0);
                    return inheritedNonStaticMembers_delegate$lambda$0;
                }
            });
            this.inheritedStaticMembers = ReflectProperties.lazySoft(new lq0(KClassImpl.this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$15
                private final KClassImpl arg$0;

                {
                    this.arg$0 = r1;
                }

                @Override // i.lq0
                public Object invoke() {
                    Collection inheritedStaticMembers_delegate$lambda$0;
                    inheritedStaticMembers_delegate$lambda$0 = KClassImpl.Data.inheritedStaticMembers_delegate$lambda$0(this.arg$0);
                    return inheritedStaticMembers_delegate$lambda$0;
                }
            });
            this.allNonStaticMembers = ReflectProperties.lazySoft(new lq0(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$16
                private final KClassImpl.Data arg$0;

                {
                    this.arg$0 = this;
                }

                @Override // i.lq0
                public Object invoke() {
                    List allNonStaticMembers_delegate$lambda$0;
                    allNonStaticMembers_delegate$lambda$0 = KClassImpl.Data.allNonStaticMembers_delegate$lambda$0(this.arg$0);
                    return allNonStaticMembers_delegate$lambda$0;
                }
            });
            this.allStaticMembers = ReflectProperties.lazySoft(new lq0(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$17
                private final KClassImpl.Data arg$0;

                {
                    this.arg$0 = this;
                }

                @Override // i.lq0
                public Object invoke() {
                    List allStaticMembers_delegate$lambda$0;
                    allStaticMembers_delegate$lambda$0 = KClassImpl.Data.allStaticMembers_delegate$lambda$0(this.arg$0);
                    return allStaticMembers_delegate$lambda$0;
                }
            });
            this.declaredMembers = ReflectProperties.lazySoft(new lq0(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$18
                private final KClassImpl.Data arg$0;

                {
                    this.arg$0 = this;
                }

                @Override // i.lq0
                public Object invoke() {
                    List declaredMembers_delegate$lambda$0;
                    declaredMembers_delegate$lambda$0 = KClassImpl.Data.declaredMembers_delegate$lambda$0(this.arg$0);
                    return declaredMembers_delegate$lambda$0;
                }
            });
            this.allMembers = ReflectProperties.lazySoft(new lq0(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$19
                private final KClassImpl.Data arg$0;

                {
                    this.arg$0 = this;
                }

                @Override // i.lq0
                public Object invoke() {
                    List allMembers_delegate$lambda$0;
                    allMembers_delegate$lambda$0 = KClassImpl.Data.allMembers_delegate$lambda$0(this.arg$0);
                    return allMembers_delegate$lambda$0;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List allMembers_delegate$lambda$0(Data data) {
            return lr.m6848(data.getAllStaticMembers(), data.getAllNonStaticMembers());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List allNonStaticMembers_delegate$lambda$0(Data data) {
            return lr.m6848(data.getInheritedNonStaticMembers(), data.getDeclaredNonStaticMembers());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List allStaticMembers_delegate$lambda$0(Data data) {
            return lr.m6848(data.getInheritedStaticMembers(), data.getDeclaredStaticMembers());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List annotations_delegate$lambda$0(KClassImpl kClassImpl) {
            Annotation[] annotations = kClassImpl.getJClass().getAnnotations();
            annotations.getClass();
            ArrayList arrayList = new ArrayList();
            for (Annotation annotation : annotations) {
                if (!KClassImpl.SPECIAL_JVM_ANNOTATION_NAMES.contains(gi.m5602(gi.m5604(annotation)).getName())) {
                    arrayList.add(annotation);
                }
            }
            return UtilKt.unwrapRepeatableAnnotations(arrayList);
        }

        private final String calculateLocalClassName(Class<?> jClass) {
            String str;
            String simpleName = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                str = enclosingMethod.getName() + '$';
            } else {
                Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
                if (enclosingConstructor == null) {
                    return cj2.m4003(simpleName);
                }
                str = enclosingConstructor.getName() + '$';
            }
            return cj2.m4002(simpleName, str);
        }

        private final List<KType> computeLegacySupertypes() {
            Collection<KotlinType> mo11014getSupertypes = getDescriptor().getTypeConstructor().mo11014getSupertypes();
            mo11014getSupertypes.getClass();
            ArrayList arrayList = new ArrayList(mo11014getSupertypes.size());
            final KClassImpl<T> kClassImpl = KClassImpl.this;
            for (final KotlinType kotlinType : mo11014getSupertypes) {
                kotlinType.getClass();
                arrayList.add(new DescriptorKType(kotlinType, new lq0(kotlinType, kClassImpl) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$20
                    private final KotlinType arg$0;
                    private final KClassImpl arg$1;

                    {
                        this.arg$0 = kotlinType;
                        this.arg$1 = kClassImpl;
                    }

                    @Override // i.lq0
                    public Object invoke() {
                        Type computeLegacySupertypes$lambda$0$0;
                        computeLegacySupertypes$lambda$0$0 = KClassImpl.Data.computeLegacySupertypes$lambda$0$0(this.arg$0, this.arg$1);
                        return computeLegacySupertypes$lambda$0$0;
                    }
                }));
            }
            if (!KotlinBuiltIns.isSpecialClassWithNoSupertypes(getDescriptor())) {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        KClassifier classifier = ((KType) it.next()).getClassifier();
                        KClassImpl kClassImpl2 = classifier instanceof KClassImpl ? (KClassImpl) classifier : null;
                        if (kClassImpl2 == null || (kClassImpl2.getClassKind$kotlin_reflection() != ClassKind.INTERFACE && kClassImpl2.getClassKind$kotlin_reflection() != ClassKind.ANNOTATION_CLASS)) {
                            break;
                        }
                    }
                }
                arrayList.add(StandardKTypes.INSTANCE.getANY());
            }
            return CollectionsKt.compact(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Type computeLegacySupertypes$lambda$0$0(KotlinType kotlinType, KClassImpl kClassImpl) {
            String str;
            String str2;
            Type type;
            ClassifierDescriptor mo11013getDeclarationDescriptor = kotlinType.getConstructor().mo11013getDeclarationDescriptor();
            if (!(mo11013getDeclarationDescriptor instanceof ClassDescriptor)) {
                jw0.m6370(mo11013getDeclarationDescriptor, "Supertype not a class: ");
                return null;
            }
            Class<?> javaClass = UtilKt.toJavaClass((ClassDescriptor) mo11013getDeclarationDescriptor);
            if (javaClass != null) {
                if (y21.m9980(kClassImpl.getJClass().getSuperclass(), javaClass)) {
                    type = kClassImpl.getJClass().getGenericSuperclass();
                } else {
                    Class<?>[] interfaces = kClassImpl.getJClass().getInterfaces();
                    interfaces.getClass();
                    int m6229 = ja.m6229(interfaces, javaClass);
                    if (m6229 >= 0) {
                        type = kClassImpl.getJClass().getGenericInterfaces()[m6229];
                    } else {
                        str = "No superclass of ";
                        str2 = " in Java reflection for ";
                    }
                }
                Type type2 = type;
                type2.getClass();
                return type2;
            }
            str = "Unsupported superclass of ";
            str2 = ": ";
            jw0.m6356(str, kClassImpl, str2, mo11013getDeclarationDescriptor);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List constructors_delegate$lambda$0(KClassImpl kClassImpl) {
            Collection<ConstructorDescriptor> constructorDescriptors = kClassImpl.getConstructorDescriptors();
            ArrayList arrayList = new ArrayList(nr.m7566(constructorDescriptors, 10));
            Iterator<T> it = constructorDescriptors.iterator();
            while (it.hasNext()) {
                arrayList.add(new DescriptorKFunction(kClassImpl, (ConstructorDescriptor) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List declaredMembers_delegate$lambda$0(Data data) {
            return lr.m6848(data.getDeclaredStaticMembers(), data.getDeclaredNonStaticMembers());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection declaredNonStaticMembers_delegate$lambda$0(KClassImpl kClassImpl) {
            return kClassImpl.getMembers(kClassImpl.getMemberScope$kotlin_reflection(), MemberBelonginess.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection declaredStaticMembers_delegate$lambda$0(KClassImpl kClassImpl) {
            return kClassImpl.getMembers(kClassImpl.getStaticScope$kotlin_reflection(), MemberBelonginess.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ClassDescriptor descriptor_delegate$lambda$0(KClassImpl kClassImpl) {
            ClassId classId = kClassImpl.getClassId();
            RuntimeModuleData moduleData = ((Data) kClassImpl.getData().getValue()).getModuleData();
            ClassDescriptor deserializeClass = (classId.isLocal() && kClassImpl.getJClass().isAnnotationPresent(Metadata.class)) ? moduleData.getDeserialization().deserializeClass(classId) : FindClassInModuleKt.findClassAcrossModuleDependencies(moduleData.getModule(), classId);
            return deserializeClass == null ? kClassImpl.createSyntheticClassOrFail(classId, moduleData) : deserializeClass;
        }

        private final Collection<DescriptorKCallable<?>> getDeclaredStaticMembers() {
            T value = this.declaredStaticMembers.getValue(this, $$delegatedProperties[11]);
            value.getClass();
            return (Collection) value;
        }

        private final Collection<DescriptorKCallable<?>> getInheritedNonStaticMembers() {
            T value = this.inheritedNonStaticMembers.getValue(this, $$delegatedProperties[12]);
            value.getClass();
            return (Collection) value;
        }

        private final Collection<DescriptorKCallable<?>> getInheritedStaticMembers() {
            T value = this.inheritedStaticMembers.getValue(this, $$delegatedProperties[13]);
            value.getClass();
            return (Collection) value;
        }

        private final TypeParameterTable getTypeParameterTable() {
            T value = this.typeParameterTable.getValue(this, $$delegatedProperties[7]);
            value.getClass();
            return (TypeParameterTable) value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection inheritedNonStaticMembers_delegate$lambda$0(KClassImpl kClassImpl) {
            return kClassImpl.getMembers(kClassImpl.getMemberScope$kotlin_reflection(), MemberBelonginess.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection inheritedStaticMembers_delegate$lambda$0(KClassImpl kClassImpl) {
            return kClassImpl.getMembers(kClassImpl.getStaticScope$kotlin_reflection(), MemberBelonginess.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final KmClass kmClass_delegate$lambda$0(KClassImpl kClassImpl, Data data) {
            if (SystemPropertiesKt.getLoadMetadataDirectly()) {
                Metadata metadata = (Metadata) kClassImpl.getJClass().getAnnotation(Metadata.class);
                if (metadata == null) {
                    return null;
                }
                KotlinClassMetadata readLenient = KotlinClassMetadata.Companion.readLenient(metadata);
                KotlinClassMetadata.Class r6 = readLenient instanceof KotlinClassMetadata.Class ? (KotlinClassMetadata.Class) readLenient : null;
                if (r6 != null) {
                    return r6.getKmClass();
                }
                return null;
            }
            ClassDescriptor descriptor = data.getDescriptor();
            if (!(descriptor instanceof FunctionClassDescriptor)) {
                DeserializedClassDescriptor deserializedClassDescriptor = descriptor instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) descriptor : null;
                if (deserializedClassDescriptor != null) {
                    return ReadersKt.toKmClass$default(deserializedClassDescriptor.getClassProto(), deserializedClassDescriptor.getC().getNameResolver(), false, null, 6, null);
                }
                return null;
            }
            FunctionClassDescriptor functionClassDescriptor = (FunctionClassDescriptor) descriptor;
            if (functionClassDescriptor.getFunctionTypeKind() instanceof FunctionTypeKind.Function) {
                return BuiltinsKt.createFunctionKmClass(functionClassDescriptor.getArity());
            }
            jw0.m6361("Unsupported function type kind: ", functionClassDescriptor.getFunctionTypeKind(), " (", descriptor);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List nestedClasses_delegate$lambda$0(Data data, KClassImpl kClassImpl) {
            ArrayList arrayList;
            KmClass kmClass = data.getKmClass();
            if (kmClass != null) {
                ClassId classId = ConvertFromMetadataKt.toClassId(kmClass.getName());
                ClassLoader safeClassLoader = ReflectClassUtilKt.getSafeClassLoader(kClassImpl.getJClass());
                List<String> nestedClasses = kmClass.getNestedClasses();
                arrayList = new ArrayList();
                Iterator<T> it = nestedClasses.iterator();
                while (it.hasNext()) {
                    Name identifier = Name.identifier((String) it.next());
                    identifier.getClass();
                    Class loadClass$default = UtilKt.loadClass$default(safeClassLoader, classId.createNestedClassId(identifier), 0, 2, null);
                    KClass orCreateKotlinClass = loadClass$default != null ? a42.f2510.getOrCreateKotlinClass(loadClass$default) : null;
                    if (orCreateKotlinClass != null) {
                        arrayList.add(orCreateKotlinClass);
                    }
                }
            } else {
                Class<?>[] declaredClasses = kClassImpl.getJClass().getDeclaredClasses();
                declaredClasses.getClass();
                arrayList = new ArrayList();
                for (Class<?> cls : declaredClasses) {
                    cls.getClass();
                    KClass orCreateKotlinClass2 = a42.f2510.getOrCreateKotlinClass(cls);
                    if (orCreateKotlinClass2 != null) {
                        arrayList.add(orCreateKotlinClass2);
                    }
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object objectInstance_delegate$lambda$0(Data data, KClassImpl kClassImpl) {
            KmClass kmClass = data.getKmClass();
            if (kmClass == null) {
                return null;
            }
            if (Attributes.getKind(kmClass) != ClassKind.OBJECT && Attributes.getKind(kmClass) != ClassKind.COMPANION_OBJECT) {
                return null;
            }
            Object obj = ((Attributes.getKind(kmClass) != ClassKind.COMPANION_OBJECT || lr.m6831(CompanionObjectMapping.INSTANCE.getClassIds(), ConvertFromMetadataKt.toClassId(kmClass.getName()).getOuterClassId())) ? kClassImpl.getJClass().getDeclaredField("INSTANCE") : kClassImpl.getJClass().getEnclosingClass().getDeclaredField(ConvertFromMetadataKt.toNonLocalSimpleName(kmClass.getName()))).get(null);
            obj.getClass();
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String qualifiedName_delegate$lambda$0(KClassImpl kClassImpl) {
            if (kClassImpl.getJClass().isAnonymousClass()) {
                return null;
            }
            ClassId classId = kClassImpl.getClassId();
            if (classId.isLocal()) {
                return null;
            }
            return classId.asSingleFqName().asString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List sealedSubclasses_delegate$lambda$0(KClassImpl kClassImpl, Data data) {
            ArrayList arrayList;
            ClassLoader safeClassLoader = ReflectClassUtilKt.getSafeClassLoader(kClassImpl.getJClass());
            KmClass kmClass = data.getKmClass();
            if (kmClass != null) {
                List<String> sealedSubclasses = kmClass.getSealedSubclasses();
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = sealedSubclasses.iterator();
                while (it.hasNext()) {
                    KClass<?> loadKClass = ConvertFromMetadataKt.loadKClass(safeClassLoader, (String) it.next());
                    if (loadKClass != null) {
                        arrayList2.add(loadKClass);
                    }
                }
                return arrayList2;
            }
            Java16SealedRecordLoader java16SealedRecordLoader = Java16SealedRecordLoader.INSTANCE;
            boolean m9980 = y21.m9980(java16SealedRecordLoader.loadIsSealed(kClassImpl.getJClass()), Boolean.TRUE);
            xf0 xf0Var = xf0.f16260;
            if (m9980) {
                Class<?>[] loadGetPermittedSubclasses = java16SealedRecordLoader.loadGetPermittedSubclasses(kClassImpl.getJClass());
                if (loadGetPermittedSubclasses != null) {
                    arrayList = new ArrayList(loadGetPermittedSubclasses.length);
                    for (Class<?> cls : loadGetPermittedSubclasses) {
                        arrayList.add(gi.m5601(cls));
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    return arrayList;
                }
            }
            return xf0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String simpleName_delegate$lambda$0(KClassImpl kClassImpl, Data data) {
            if (kClassImpl.getJClass().isAnonymousClass()) {
                return null;
            }
            ClassId classId = kClassImpl.getClassId();
            if (classId.isLocal()) {
                return data.calculateLocalClassName(kClassImpl.getJClass());
            }
            String asString = classId.getShortClassName().asString();
            asString.getClass();
            return asString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List supertypes_delegate$lambda$0(final KClassImpl kClassImpl, Data data) {
            String qualifiedName;
            String name;
            final ClassId classId;
            if (y21.m9980(kClassImpl.getJClass(), Object.class)) {
                return xf0.f16260;
            }
            if (SystemPropertiesKt.getUseK1Implementation()) {
                return data.computeLegacySupertypes();
            }
            ArrayList arrayList = new ArrayList();
            KmClass kmClass = data.getKmClass();
            List<KmType> supertypes = kmClass != null ? kmClass.getSupertypes() : null;
            if (supertypes != null) {
                for (KmType kmType : supertypes) {
                    KmClassifier classifier = kmType.getClassifier();
                    KmClassifier.Class r5 = classifier instanceof KmClassifier.Class ? (KmClassifier.Class) classifier : null;
                    if (r5 == null || (name = r5.getName()) == null || (classId = ConvertFromMetadataKt.toClassId(name)) == null) {
                        StringBuilder sb = new StringBuilder("Supertype of ");
                        sb.append(kClassImpl);
                        KmClassifier classifier2 = kmType.getClassifier();
                        sb.append(" not a class: ");
                        sb.append(classifier2);
                        throw new KotlinReflectionInternalError(sb.toString());
                    }
                    final Class loadClass$default = UtilKt.loadClass$default(ReflectClassUtilKt.getSafeClassLoader(kClassImpl.getJClass()), classId, 0, 2, null);
                    if (loadClass$default == null) {
                        jw0.m6356("Unsupported superclass of ", kClassImpl, ": ", classId);
                        return null;
                    }
                    arrayList.add(ConvertFromMetadataKt.toKType(kmType, ReflectClassUtilKt.getSafeClassLoader(kClassImpl.getJClass()), data.getTypeParameterTable(), new lq0(kClassImpl, loadClass$default, classId) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$$Lambda$21
                        private final KClassImpl arg$0;
                        private final Class arg$1;
                        private final ClassId arg$2;

                        {
                            this.arg$0 = kClassImpl;
                            this.arg$1 = loadClass$default;
                            this.arg$2 = classId;
                        }

                        @Override // i.lq0
                        public Object invoke() {
                            Type supertypes_delegate$lambda$0$0$0;
                            supertypes_delegate$lambda$0$0$0 = KClassImpl.Data.supertypes_delegate$lambda$0$0$0(this.arg$0, this.arg$1, this.arg$2);
                            return supertypes_delegate$lambda$0$0$0;
                        }
                    }));
                }
                if (kClassImpl.getJClass().isArray()) {
                    arrayList.add(StandardKTypes.INSTANCE.getCLONEABLE());
                }
                if (Serializable.class.isAssignableFrom(kClassImpl.getJClass())) {
                    StandardKTypes standardKTypes = StandardKTypes.INSTANCE;
                    if (!arrayList.contains(standardKTypes.getSERIALIZABLE()) && (qualifiedName = data.getQualifiedName()) != null && jj2.m6307(qualifiedName, "kotlin.", false)) {
                        arrayList.add(standardKTypes.getSERIALIZABLE());
                    }
                }
            } else {
                Type genericSuperclass = kClassImpl.getJClass().getGenericSuperclass();
                yf0 yf0Var = yf0.f16742;
                if (genericSuperclass != null) {
                    Type type = !genericSuperclass.equals(Object.class) ? genericSuperclass : null;
                    if (type != null) {
                        arrayList.add(ConvertFromJavaKt.toKType$default(type, yf0Var, TypeNullability.NOT_NULL, false, 4, null));
                    }
                }
                Type[] genericInterfaces = kClassImpl.getJClass().getGenericInterfaces();
                genericInterfaces.getClass();
                for (Type type2 : genericInterfaces) {
                    type2.getClass();
                    arrayList.add(ConvertFromJavaKt.toKType$default(type2, yf0Var, TypeNullability.NOT_NULL, false, 4, null));
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    KClassifier classifier3 = ((KType) it.next()).getClassifier();
                    KClassImpl kClassImpl2 = classifier3 instanceof KClassImpl ? (KClassImpl) classifier3 : null;
                    if (kClassImpl2 == null || (kClassImpl2.getClassKind$kotlin_reflection() != ClassKind.INTERFACE && kClassImpl2.getClassKind$kotlin_reflection() != ClassKind.ANNOTATION_CLASS)) {
                        break;
                    }
                }
            }
            arrayList.add(StandardKTypes.INSTANCE.getANY());
            return CollectionsKt.compact(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Type supertypes_delegate$lambda$0$0$0(KClassImpl kClassImpl, Class cls, ClassId classId) {
            Type type;
            if (y21.m9980(kClassImpl.getJClass().getSuperclass(), cls)) {
                type = kClassImpl.getJClass().getGenericSuperclass();
            } else {
                Class<?>[] interfaces = kClassImpl.getJClass().getInterfaces();
                interfaces.getClass();
                int m6229 = ja.m6229(interfaces, cls);
                if (m6229 < 0) {
                    jw0.m6356("No superclass of ", kClassImpl, " in Java reflection for ", classId);
                    return null;
                }
                type = kClassImpl.getJClass().getGenericInterfaces()[m6229];
            }
            type.getClass();
            return type;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static final TypeParameterTable typeParameterTable_delegate$lambda$0(Data data, KClassImpl kClassImpl) {
            KClass kClass;
            KClassImpl kClassImpl2;
            s71 data2;
            Data data3;
            if (data.getKmClass() == null) {
                return TypeParameterTable.EMPTY;
            }
            TypeParameterTable.Companion companion = TypeParameterTable.INSTANCE;
            KmClass kmClass = data.getKmClass();
            kmClass.getClass();
            List<KmTypeParameter> typeParameters = kmClass.getTypeParameters();
            Class<?> enclosingClass = kClassImpl.getJClass().getEnclosingClass();
            TypeParameterTable typeParameterTable = null;
            if (enclosingClass != null) {
                KmClass kmClass2 = data.getKmClass();
                kmClass2.getClass();
                if (!Attributes.isInner(kmClass2)) {
                    enclosingClass = null;
                }
                if (enclosingClass != null) {
                    kClass = a42.f2510.getOrCreateKotlinClass(enclosingClass);
                    kClassImpl2 = !(kClass instanceof KClassImpl) ? (KClassImpl) kClass : null;
                    if (kClassImpl2 != null && (data2 = kClassImpl2.getData()) != null && (data3 = (Data) data2.getValue()) != null) {
                        typeParameterTable = data3.getTypeParameterTable();
                    }
                    return companion.create(typeParameters, typeParameterTable, kClassImpl, ReflectClassUtilKt.getSafeClassLoader(kClassImpl.getJClass()));
                }
            }
            kClass = null;
            if (!(kClass instanceof KClassImpl)) {
            }
            if (kClassImpl2 != null) {
                typeParameterTable = data3.getTypeParameterTable();
            }
            return companion.create(typeParameters, typeParameterTable, kClassImpl, ReflectClassUtilKt.getSafeClassLoader(kClassImpl.getJClass()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List typeParameters_delegate$lambda$0(Data data, KClassImpl kClassImpl) {
            if (!SystemPropertiesKt.getUseK1Implementation()) {
                if (data.getKmClass() != null) {
                    return data.getTypeParameterTable().getOwnTypeParameters();
                }
                TypeVariable<Class<T>>[] typeParameters = kClassImpl.getJClass().getTypeParameters();
                typeParameters.getClass();
                return ConvertFromJavaKt.toKTypeParameters(typeParameters);
            }
            List<TypeParameterDescriptor> declaredTypeParameters = data.getDescriptor().getDeclaredTypeParameters();
            declaredTypeParameters.getClass();
            ArrayList arrayList = new ArrayList(nr.m7566(declaredTypeParameters, 10));
            for (TypeParameterDescriptor typeParameterDescriptor : declaredTypeParameters) {
                typeParameterDescriptor.getClass();
                arrayList.add(new KTypeParameterImpl(kClassImpl, typeParameterDescriptor));
            }
            return arrayList;
        }

        public final Collection<DescriptorKCallable<?>> getAllMembers() {
            T value = this.allMembers.getValue(this, $$delegatedProperties[17]);
            value.getClass();
            return (Collection) value;
        }

        public final Collection<DescriptorKCallable<?>> getAllNonStaticMembers() {
            T value = this.allNonStaticMembers.getValue(this, $$delegatedProperties[14]);
            value.getClass();
            return (Collection) value;
        }

        public final Collection<DescriptorKCallable<?>> getAllStaticMembers() {
            T value = this.allStaticMembers.getValue(this, $$delegatedProperties[15]);
            value.getClass();
            return (Collection) value;
        }

        public final List<Annotation> getAnnotations() {
            T value = this.annotations.getValue(this, $$delegatedProperties[1]);
            value.getClass();
            return (List) value;
        }

        public final Collection<KFunction<T>> getConstructors() {
            T value = this.constructors.getValue(this, $$delegatedProperties[4]);
            value.getClass();
            return (Collection) value;
        }

        public final Collection<DescriptorKCallable<?>> getDeclaredMembers() {
            T value = this.declaredMembers.getValue(this, $$delegatedProperties[16]);
            value.getClass();
            return (Collection) value;
        }

        public final Collection<DescriptorKCallable<?>> getDeclaredNonStaticMembers() {
            T value = this.declaredNonStaticMembers.getValue(this, $$delegatedProperties[10]);
            value.getClass();
            return (Collection) value;
        }

        public final ClassDescriptor getDescriptor() {
            T value = this.descriptor.getValue(this, $$delegatedProperties[0]);
            value.getClass();
            return (ClassDescriptor) value;
        }

        public final KmClass getKmClass() {
            return (KmClass) this.kmClass.getValue();
        }

        public final Collection<KClass<?>> getNestedClasses() {
            T value = this.nestedClasses.getValue(this, $$delegatedProperties[5]);
            value.getClass();
            return (Collection) value;
        }

        public final T getObjectInstance() {
            return (T) this.objectInstance.getValue();
        }

        public final String getQualifiedName() {
            return (String) this.qualifiedName.getValue(this, $$delegatedProperties[3]);
        }

        public final List<KClass<? extends T>> getSealedSubclasses() {
            T value = this.sealedSubclasses.getValue(this, $$delegatedProperties[9]);
            value.getClass();
            return (List) value;
        }

        public final String getSimpleName() {
            return (String) this.simpleName.getValue(this, $$delegatedProperties[2]);
        }

        public final List<KType> getSupertypes() {
            T value = this.supertypes.getValue(this, $$delegatedProperties[8]);
            value.getClass();
            return (List) value;
        }

        public final List<KTypeParameter> getTypeParameters() {
            T value = this.typeParameters.getValue(this, $$delegatedProperties[6]);
            value.getClass();
            return (List) value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RBMods */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tj\u0002\b\u0004j\u0002\b\u0005¨\u0006\n"}, d2 = {"Lkotlin/reflect/jvm/internal/KClassImpl$MemberBelonginess;", "", "<init>", "(Ljava/lang/String;I)V", "DECLARED", "INHERITED", "accept", "", "member", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class MemberBelonginess {
        private static final /* synthetic */ pg0 $ENTRIES;
        private static final /* synthetic */ MemberBelonginess[] $VALUES;
        public static final MemberBelonginess DECLARED = new MemberBelonginess("DECLARED", 0);
        public static final MemberBelonginess INHERITED = new MemberBelonginess("INHERITED", 1);

        private static final /* synthetic */ MemberBelonginess[] $values() {
            return new MemberBelonginess[]{DECLARED, INHERITED};
        }

        static {
            MemberBelonginess[] $values = $values();
            $VALUES = $values;
            $ENTRIES = y21.m10000($values);
        }

        private MemberBelonginess(String str, int i2) {
        }

        public static MemberBelonginess valueOf(String str) {
            return (MemberBelonginess) Enum.valueOf(MemberBelonginess.class, str);
        }

        public static MemberBelonginess[] values() {
            return (MemberBelonginess[]) $VALUES.clone();
        }

        public final boolean accept(CallableMemberDescriptor member) {
            member.getClass();
            return member.getKind().isReal() == (this == DECLARED);
        }
    }

    /* compiled from: RBMods */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            try {
                iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KotlinClassHeader.Kind.SYNTHETIC_CLASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[KotlinClassHeader.Kind.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[KotlinClassHeader.Kind.CLASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        Set<ClassId> special_annotations = SpecialJvmAnnotations.INSTANCE.getSPECIAL_ANNOTATIONS();
        HashSet hashSet = new HashSet();
        Iterator<T> it = special_annotations.iterator();
        while (it.hasNext()) {
            hashSet.add(((ClassId) it.next()).asSingleFqName().toString());
        }
        SPECIAL_JVM_ANNOTATION_NAMES = hashSet;
    }

    public KClassImpl(Class<T> cls) {
        cls.getClass();
        this.jClass = cls;
        this.data = y21.m9989(u71.f14476, new lq0(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$$Lambda$0
            private final KClassImpl arg$0;

            {
                this.arg$0 = this;
            }

            @Override // i.lq0
            public Object invoke() {
                KClassImpl.Data data$lambda$0;
                data$lambda$0 = KClassImpl.data$lambda$0(this.arg$0);
                return data$lambda$0;
            }
        });
    }

    private final ClassDescriptor createSyntheticClass(ClassId classId, RuntimeModuleData moduleData) {
        final ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl(new EmptyPackageFragmentDescriptor(moduleData.getModule(), classId.getPackageFqName()), classId.getShortClassName(), Modality.FINAL, kotlin.reflect.jvm.internal.impl.descriptors.ClassKind.CLASS, qe3.m8502(moduleData.getModule().getBuiltIns().getAny().getDefaultType()), SourceElement.NO_SOURCE, false, moduleData.getDeserialization().getStorageManager());
        final StorageManager storageManager = moduleData.getDeserialization().getStorageManager();
        classDescriptorImpl.initialize(new GivenFunctionsMemberScope(classDescriptorImpl, storageManager) { // from class: kotlin.reflect.jvm.internal.KClassImpl$createSyntheticClass$1$1
            @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
            public List<FunctionDescriptor> computeDeclaredFunctions() {
                return xf0.f16260;
            }
        }, ag0.f2710, null);
        return classDescriptorImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClassDescriptor createSyntheticClassOrFail(ClassId classId, RuntimeModuleData moduleData) {
        String str;
        KotlinClassHeader classHeader;
        if (!getJClass().isSynthetic()) {
            ReflectKotlinClass create = ReflectKotlinClass.Factory.create(getJClass());
            KotlinClassHeader.Kind kind = (create == null || (classHeader = create.getClassHeader()) == null) ? null : classHeader.getKind();
            switch (kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case -1:
                case 6:
                    str = "Unresolved class: ";
                    break;
                case 0:
                default:
                    jw0.m6365();
                    return null;
                case 1:
                case 2:
                case 3:
                case 4:
                    break;
                case 5:
                    str = "Unknown class: ";
                    break;
            }
            jw0.m6361(str, getJClass(), " (kind = ", kind);
            return null;
        }
        return createSyntheticClass(classId, moduleData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Data data$lambda$0(KClassImpl kClassImpl) {
        return new Data();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClassId getClassId() {
        return RuntimeTypeMapper.INSTANCE.mapJvmClassToKotlinClassId(getJClass());
    }

    private final KmClass getKmClass() {
        return ((Data) this.data.getValue()).getKmClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PropertyDescriptor getLocalProperty$lambda$1$0$0(MemberDeserializer memberDeserializer, ProtoBuf.Property property) {
        memberDeserializer.getClass();
        property.getClass();
        return memberDeserializer.loadProperty(property, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0014 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Collection<DescriptorKCallable<?>> getMembers(MemberScope scope, MemberBelonginess belonginess) {
        DescriptorKCallable descriptorKCallable;
        CreateKCallableVisitor createKCallableVisitor = new CreateKCallableVisitor(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$getMembers$visitor$1
            {
                super(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorVisitorEmptyBodies, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
            public DescriptorKCallable<?> visitConstructorDescriptor(ConstructorDescriptor constructorDescriptor, zw2 zw2Var) {
                constructorDescriptor.getClass();
                zw2Var.getClass();
                throw new IllegalStateException("No constructors should appear here: " + constructorDescriptor);
            }
        };
        Collection<DeclarationDescriptor> contributedDescriptors$default = ResolutionScope.DefaultImpls.getContributedDescriptors$default(scope, null, null, 3, null);
        ArrayList arrayList = new ArrayList();
        for (DeclarationDescriptor declarationDescriptor : contributedDescriptors$default) {
            if (declarationDescriptor instanceof CallableMemberDescriptor) {
                CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) declarationDescriptor;
                if (!y21.m9980(callableMemberDescriptor.getVisibility(), DescriptorVisibilities.INVISIBLE_FAKE) && belonginess.accept(callableMemberDescriptor)) {
                    descriptorKCallable = (DescriptorKCallable) declarationDescriptor.accept(createKCallableVisitor, zw2.f17509);
                    if (descriptorKCallable == null) {
                        arrayList.add(descriptorKCallable);
                    }
                }
            }
            descriptorKCallable = null;
            if (descriptorKCallable == null) {
            }
        }
        return lr.m6836(arrayList);
    }

    private final kotlin.reflect.jvm.internal.impl.km.Modality getModality() {
        kotlin.reflect.jvm.internal.impl.km.Modality modality;
        KmClass kmClass = getKmClass();
        if (kmClass != null && (modality = Attributes.getModality(kmClass)) != null) {
            return modality;
        }
        if (!getJClass().isAnnotation() && !getJClass().isEnum()) {
            if (y21.m9980(Java16SealedRecordLoader.INSTANCE.loadIsSealed(getJClass()), Boolean.TRUE)) {
                return kotlin.reflect.jvm.internal.impl.km.Modality.SEALED;
            }
            if (Modifier.isAbstract(getJClass().getModifiers())) {
                return kotlin.reflect.jvm.internal.impl.km.Modality.ABSTRACT;
            }
            if (!Modifier.isFinal(getJClass().getModifiers())) {
                return kotlin.reflect.jvm.internal.impl.km.Modality.OPEN;
            }
        }
        return kotlin.reflect.jvm.internal.impl.km.Modality.FINAL;
    }

    @Override // kotlin.reflect.KClass
    public boolean equals(Object other) {
        return (other instanceof KClassImpl) && gi.m5600(this).equals(gi.m5600((KClass) other));
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        return ((Data) this.data.getValue()).getAnnotations();
    }

    public final ClassKind getClassKind$kotlin_reflection() {
        ClassKind kind;
        KmClass kmClass = getKmClass();
        return (kmClass == null || (kind = Attributes.getKind(kmClass)) == null) ? getJClass().isAnnotation() ? ClassKind.ANNOTATION_CLASS : getJClass().isInterface() ? ClassKind.INTERFACE : getJClass().isEnum() ? ClassKind.ENUM_CLASS : getJClass().getSuperclass().isEnum() ? ClassKind.ENUM_ENTRY : ClassKind.CLASS : kind;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection<ConstructorDescriptor> getConstructorDescriptors() {
        ClassDescriptor descriptor = getDescriptor();
        if (descriptor.getKind() == kotlin.reflect.jvm.internal.impl.descriptors.ClassKind.INTERFACE || descriptor.getKind() == kotlin.reflect.jvm.internal.impl.descriptors.ClassKind.OBJECT) {
            return xf0.f16260;
        }
        Collection<ClassConstructorDescriptor> constructors = descriptor.getConstructors();
        constructors.getClass();
        return constructors;
    }

    @Override // kotlin.reflect.KClass
    public Collection<KFunction<T>> getConstructors() {
        return ((Data) this.data.getValue()).getConstructors();
    }

    public final s71 getData() {
        return this.data;
    }

    public final ClassDescriptor getDescriptor() {
        return ((Data) this.data.getValue()).getDescriptor();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection<FunctionDescriptor> getFunctions(Name name) {
        name.getClass();
        MemberScope memberScope$kotlin_reflection = getMemberScope$kotlin_reflection();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        return lr.m6848(getStaticScope$kotlin_reflection().getContributedFunctions(name, noLookupLocation), memberScope$kotlin_reflection.getContributedFunctions(name, noLookupLocation));
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl, i.rq
    public Class<T> getJClass() {
        return this.jClass;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public PropertyDescriptor getLocalProperty(int index) {
        Class<?> declaringClass;
        if (getJClass().getSimpleName().equals("DefaultImpls") && (declaringClass = getJClass().getDeclaringClass()) != null && declaringClass.isInterface()) {
            KClass orCreateKotlinClass = a42.f2510.getOrCreateKotlinClass(declaringClass);
            orCreateKotlinClass.getClass();
            return ((KClassImpl) orCreateKotlinClass).getLocalProperty(index);
        }
        ClassDescriptor descriptor = getDescriptor();
        DeserializedClassDescriptor deserializedClassDescriptor = descriptor instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) descriptor : null;
        if (deserializedClassDescriptor != null) {
            ProtoBuf.Class classProto = deserializedClassDescriptor.getClassProto();
            GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, List<ProtoBuf.Property>> generatedExtension = JvmProtoBuf.classLocalVariable;
            generatedExtension.getClass();
            ProtoBuf.Property property = (ProtoBuf.Property) ProtoBufUtilKt.getExtensionOrNull(classProto, generatedExtension, index);
            if (property != null) {
                return (PropertyDescriptor) UtilKt.deserializeToDescriptor(getJClass(), property, deserializedClassDescriptor.getC().getNameResolver(), deserializedClassDescriptor.getC().getTypeTable(), deserializedClassDescriptor.getMetadataVersion(), new oq0() { // from class: kotlin.reflect.jvm.internal.KClassImpl$$Lambda$1
                    @Override // i.oq0
                    public Object invoke(Object obj, Object obj2) {
                        PropertyDescriptor localProperty$lambda$1$0$0;
                        localProperty$lambda$1$0$0 = KClassImpl.getLocalProperty$lambda$1$0$0((MemberDeserializer) obj, (ProtoBuf.Property) obj2);
                        return localProperty$lambda$1$0$0;
                    }
                });
            }
        }
        return null;
    }

    public final MemberScope getMemberScope$kotlin_reflection() {
        return getDescriptor().getDefaultType().getMemberScope();
    }

    @Override // kotlin.reflect.KDeclarationContainer
    public Collection<KCallable<?>> getMembers() {
        return ((Data) this.data.getValue()).getAllMembers();
    }

    @Override // kotlin.reflect.KClass
    public Collection<KClass<?>> getNestedClasses() {
        return ((Data) this.data.getValue()).getNestedClasses();
    }

    @Override // kotlin.reflect.KClass
    public T getObjectInstance() {
        return (T) ((Data) this.data.getValue()).getObjectInstance();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection<PropertyDescriptor> getProperties(Name name) {
        name.getClass();
        MemberScope memberScope$kotlin_reflection = getMemberScope$kotlin_reflection();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        return lr.m6848(getStaticScope$kotlin_reflection().getContributedVariables(name, noLookupLocation), memberScope$kotlin_reflection.getContributedVariables(name, noLookupLocation));
    }

    @Override // kotlin.reflect.KClass
    public String getQualifiedName() {
        return ((Data) this.data.getValue()).getQualifiedName();
    }

    @Override // kotlin.reflect.KClass
    public List<KClass<? extends T>> getSealedSubclasses() {
        return ((Data) this.data.getValue()).getSealedSubclasses();
    }

    @Override // kotlin.reflect.KClass
    public String getSimpleName() {
        return ((Data) this.data.getValue()).getSimpleName();
    }

    public final MemberScope getStaticScope$kotlin_reflection() {
        MemberScope staticScope = getDescriptor().getStaticScope();
        staticScope.getClass();
        return staticScope;
    }

    @Override // kotlin.reflect.KClass
    public List<KType> getSupertypes() {
        return ((Data) this.data.getValue()).getSupertypes();
    }

    @Override // kotlin.reflect.KClass
    public List<KTypeParameter> getTypeParameters() {
        return ((Data) this.data.getValue()).getTypeParameters();
    }

    @Override // kotlin.reflect.KClass
    public KVisibility getVisibility() {
        DescriptorVisibility visibility = getDescriptor().getVisibility();
        visibility.getClass();
        return UtilKt.toKVisibility(visibility);
    }

    @Override // kotlin.reflect.KClass
    public int hashCode() {
        return gi.m5600(this).hashCode();
    }

    @Override // kotlin.reflect.KClass
    public boolean isAbstract() {
        return getModality() == kotlin.reflect.jvm.internal.impl.km.Modality.ABSTRACT;
    }

    @Override // kotlin.reflect.KClass
    public boolean isCompanion() {
        KmClass kmClass = getKmClass();
        return (kmClass != null ? Attributes.getKind(kmClass) : null) == ClassKind.COMPANION_OBJECT;
    }

    @Override // kotlin.reflect.KClass
    public boolean isData() {
        KmClass kmClass = getKmClass();
        return kmClass != null && Attributes.isData(kmClass);
    }

    @Override // kotlin.reflect.KClass
    public boolean isFinal() {
        return getModality() == kotlin.reflect.jvm.internal.impl.km.Modality.FINAL;
    }

    @Override // kotlin.reflect.KClass
    public boolean isFun() {
        KmClass kmClass = getKmClass();
        return kmClass != null && Attributes.isFunInterface(kmClass);
    }

    public final boolean isInline$kotlin_reflection() {
        KmClass kmClass = getKmClass();
        return (kmClass != null ? kmClass.getInlineClassUnderlyingType() : null) != null;
    }

    @Override // kotlin.reflect.KClass
    public boolean isInner() {
        KmClass kmClass = getKmClass();
        return kmClass == null ? (getJClass().getDeclaringClass() == null || Modifier.isStatic(getJClass().getModifiers())) ? false : true : Attributes.isInner(kmClass);
    }

    @Override // kotlin.reflect.KClass
    public boolean isInstance(Object value) {
        Integer functionClassArity = ReflectClassUtilKt.getFunctionClassArity(getJClass());
        if (functionClassArity != null) {
            return uv2.m9573(functionClassArity.intValue(), value);
        }
        Class wrapperByPrimitive = ReflectClassUtilKt.getWrapperByPrimitive(getJClass());
        if (wrapperByPrimitive == null) {
            wrapperByPrimitive = getJClass();
        }
        return wrapperByPrimitive.isInstance(value);
    }

    @Override // kotlin.reflect.KClass
    public boolean isOpen() {
        return getModality() == kotlin.reflect.jvm.internal.impl.km.Modality.OPEN;
    }

    @Override // kotlin.reflect.KClass
    public boolean isSealed() {
        return getModality() == kotlin.reflect.jvm.internal.impl.km.Modality.SEALED;
    }

    @Override // kotlin.reflect.KClass
    public boolean isValue() {
        KmClass kmClass = getKmClass();
        return kmClass != null && Attributes.isValue(kmClass);
    }

    public String toString() {
        String str;
        ClassId classId = getClassId();
        FqName packageFqName = classId.getPackageFqName();
        if (packageFqName.isRoot()) {
            str = "";
        } else {
            str = packageFqName.asString() + '.';
        }
        return "class ".concat(str.concat(jj2.m6312(classId.getRelativeClassName().asString(), '.', '$')));
    }
}
