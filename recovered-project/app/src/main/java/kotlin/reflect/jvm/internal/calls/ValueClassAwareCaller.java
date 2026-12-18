package kotlin.reflect.jvm.internal.calls;

import com.aspsine.multithreaddownload.core.DataUsageInfo;
import com.google.firebase.messaging.Constants;
import i.b23;
import i.cj2;
import i.da1;
import i.ja;
import i.lr;
import i.mq0;
import i.mr;
import i.nr;
import i.p21;
import i.q21;
import i.qe3;
import i.r21;
import i.ut1;
import i.ux;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.calls.CallerImpl;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0002 \u0001*\u0004\u0018\u00010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0002,-B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0015R\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller;", "Ljava/lang/reflect/Member;", DataUsageInfo.MOBILE, "Lkotlin/reflect/jvm/internal/calls/Caller;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "descriptor", "oldCaller", "", "isDefault", "<init>", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/calls/Caller;Z)V", "", "index", "Li/r21;", "getRealSlicesOfParameters", "(I)Li/r21;", "", "args", "", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", "Z", "caller", "Lkotlin/reflect/jvm/internal/calls/Caller;", "member", "Ljava/lang/reflect/Member;", "getMember", "()Ljava/lang/reflect/Member;", "Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;", "slices", "[Li/r21;", "hasMfvcParameters", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "", "getParameterTypes", "()Ljava/util/List;", "parameterTypes", "isBoundInstanceCallWithValueClasses", "()Z", "BoxUnboxData", "MultiFieldValueClassPrimaryConstructorCaller", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ValueClassAwareCaller<M extends Member> implements Caller<M> {
    private final Caller<M> caller;
    private final BoxUnboxData data;
    private final boolean hasMfvcParameters;
    private final boolean isDefault;
    private final M member;
    private final r21[] slices;

    /* compiled from: RBMods */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;", "", "Li/r21;", "argumentRange", "", "", "Ljava/lang/reflect/Method;", "unboxParameters", "box", "<init>", "(Li/r21;[Ljava/util/List;Ljava/lang/reflect/Method;)V", "Li/r21;", "getArgumentRange", "()Li/r21;", "[Ljava/util/List;", "getUnboxParameters", "()[Ljava/util/List;", "Ljava/lang/reflect/Method;", "getBox", "()Ljava/lang/reflect/Method;", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class BoxUnboxData {
        private final r21 argumentRange;
        private final Method box;
        private final List<Method>[] unboxParameters;

        public BoxUnboxData(r21 r21Var, List<Method>[] listArr, Method method) {
            r21Var.getClass();
            listArr.getClass();
            this.argumentRange = r21Var;
            this.unboxParameters = listArr;
            this.box = method;
        }

        public final r21 getArgumentRange() {
            return this.argumentRange;
        }

        public final Method getBox() {
            return this.box;
        }

        public final List<Method>[] getUnboxParameters() {
            return this.unboxParameters;
        }
    }

    /* compiled from: RBMods */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010 2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030\"H\u0016¢\u0006\u0002\u0010#R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u0019\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\n0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001c¨\u0006$"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "constructorDesc", "", "originalParameters", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;", "<init>", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/util/List;)V", "constructorImpl", "Ljava/lang/reflect/Method;", "boxMethod", "parameterUnboxMethods", "member", "getMember", "()Ljava/lang/Void;", "returnType", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "originalParametersGroups", "Ljava/lang/Class;", "getOriginalParametersGroups", "()Ljava/util/List;", "parameterTypes", "getParameterTypes", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class MultiFieldValueClassPrimaryConstructorCaller implements Caller {
        private final Method boxMethod;
        private final Method constructorImpl;
        private final List<List<Class<?>>> originalParametersGroups;
        private final List<Type> parameterTypes;
        private final List<List<Method>> parameterUnboxMethods;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v15, types: [java.util.ArrayList] */
        public MultiFieldValueClassPrimaryConstructorCaller(FunctionDescriptor functionDescriptor, KDeclarationContainerImpl kDeclarationContainerImpl, String str, List<? extends ParameterDescriptor> list) {
            ?? m8502;
            List valueClassUnboxMethods;
            functionDescriptor.getClass();
            kDeclarationContainerImpl.getClass();
            str.getClass();
            list.getClass();
            Method findMethodBySignature = kDeclarationContainerImpl.findMethodBySignature("constructor-impl", str);
            findMethodBySignature.getClass();
            this.constructorImpl = findMethodBySignature;
            Method findMethodBySignature2 = kDeclarationContainerImpl.findMethodBySignature("box-impl", cj2.m4001(str, "V") + ReflectClassUtilKt.getDesc(kDeclarationContainerImpl.getJClass()));
            findMethodBySignature2.getClass();
            this.boxMethod = findMethodBySignature2;
            ArrayList arrayList = new ArrayList(nr.m7566(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                KotlinType type = ((ParameterDescriptor) it.next()).getType();
                type.getClass();
                valueClassUnboxMethods = ValueClassAwareCallerKt.getValueClassUnboxMethods(TypeSubstitutionKt.asSimpleType(type), functionDescriptor);
                arrayList.add(valueClassUnboxMethods);
            }
            this.parameterUnboxMethods = arrayList;
            ArrayList arrayList2 = new ArrayList(nr.m7566(list, 10));
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    mr.m7317();
                    throw null;
                }
                ClassifierDescriptor mo11013getDeclarationDescriptor = ((ParameterDescriptor) obj).getType().getConstructor().mo11013getDeclarationDescriptor();
                mo11013getDeclarationDescriptor.getClass();
                ClassDescriptor classDescriptor = (ClassDescriptor) mo11013getDeclarationDescriptor;
                List<Method> list2 = this.parameterUnboxMethods.get(i2);
                if (list2 != null) {
                    m8502 = new ArrayList(nr.m7566(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        m8502.add(((Method) it2.next()).getReturnType());
                    }
                } else {
                    Class<?> javaClass = UtilKt.toJavaClass(classDescriptor);
                    javaClass.getClass();
                    m8502 = qe3.m8502(javaClass);
                }
                arrayList2.add(m8502);
                i2 = i3;
            }
            this.originalParametersGroups = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                lr.m6826((Iterable) it3.next(), arrayList3);
            }
            this.parameterTypes = arrayList3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Iterable] */
        /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
        @Override // kotlin.reflect.jvm.internal.calls.Caller
        public Object call(Object[] args) {
            ?? m8502;
            args.getClass();
            List<List<Method>> list = this.parameterUnboxMethods;
            list.getClass();
            int length = args.length;
            ArrayList arrayList = new ArrayList(Math.min(nr.m7566(list, 10), length));
            int i2 = 0;
            for (Object obj : list) {
                if (i2 >= length) {
                    break;
                }
                arrayList.add(new ut1(args[i2], obj));
                i2++;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ut1 ut1Var = (ut1) it.next();
                Object obj2 = ut1Var.f14851;
                List list2 = (List) ut1Var.f14852;
                if (list2 != null) {
                    m8502 = new ArrayList(nr.m7566(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        m8502.add(((Method) it2.next()).invoke(obj2, null));
                    }
                } else {
                    m8502 = qe3.m8502(obj2);
                }
                lr.m6826(m8502, arrayList2);
            }
            Object[] array = arrayList2.toArray(new Object[0]);
            Method method = this.constructorImpl;
            int length2 = array.length;
            method.invoke(null, Arrays.copyOf(array, length2));
            return this.boxMethod.invoke(null, Arrays.copyOf(array, length2));
        }

        public boolean default$isBoundInstanceCallWithValueClasses() {
            return false;
        }

        public Void getMember() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        /* renamed from: getMember */
        public /* bridge */ /* synthetic */ Member mo11001getMember() {
            return (Member) getMember();
        }

        public final List<List<Class<?>>> getOriginalParametersGroups() {
            return this.originalParametersGroups;
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        public List<Type> getParameterTypes() {
            return this.parameterTypes;
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        public Type getReturnType() {
            Class<?> returnType = this.boxMethod.getReturnType();
            returnType.getClass();
            return returnType;
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        public /* bridge */ boolean isBoundInstanceCallWithValueClasses() {
            return default$isBoundInstanceCallWithValueClasses();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x00f7, code lost:
    
        if ((r12 instanceof kotlin.reflect.jvm.internal.calls.BoundCaller) != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x00c3, code lost:
    
        r13 = kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt.toInlineClass(r13);
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ValueClassAwareCaller(CallableMemberDescriptor callableMemberDescriptor, Caller<? extends M> caller, boolean z) {
        Class inlineClass;
        int i2;
        List makeKotlinParameterTypes;
        Iterator it;
        int i3;
        int i4;
        BoxUnboxData boxUnboxData;
        KotlinType unsubstitutedUnderlyingType;
        callableMemberDescriptor.getClass();
        caller.getClass();
        this.isDefault = z;
        boolean z2 = false;
        if (caller instanceof CallerImpl.Method.BoundStatic) {
            ReceiverParameterDescriptor extensionReceiverParameter = callableMemberDescriptor.getExtensionReceiverParameter();
            extensionReceiverParameter = extensionReceiverParameter == null ? callableMemberDescriptor.getDispatchReceiverParameter() : extensionReceiverParameter;
            KotlinType type = extensionReceiverParameter != null ? extensionReceiverParameter.getType() : null;
            if (type != null && InlineClassesUtilsKt.needsMfvcFlattening(type)) {
                if (z) {
                    List<ValueParameterDescriptor> valueParameters = callableMemberDescriptor.getValueParameters();
                    valueParameters.getClass();
                    if (!valueParameters.isEmpty()) {
                        Iterator<T> it2 = valueParameters.iterator();
                        while (it2.hasNext()) {
                            if (!((ValueParameterDescriptor) it2.next()).declaresDefaultValue()) {
                            }
                        }
                    }
                }
                List<Method> mfvcUnboxMethods = ValueClassAwareCallerKt.getMfvcUnboxMethods(TypeSubstitutionKt.asSimpleType(type));
                mfvcUnboxMethods.getClass();
                ArrayList arrayList = new ArrayList(nr.m7566(mfvcUnboxMethods, 10));
                Iterator<T> it3 = mfvcUnboxMethods.iterator();
                while (it3.hasNext()) {
                    arrayList.add(((Method) it3.next()).invoke(((CallerImpl.Method.BoundStatic) caller).getBoundReceiver(), null));
                }
                caller = new CallerImpl.Method.BoundStaticMultiFieldValueClass(((CallerImpl.Method) caller).mo11001getMember(), arrayList.toArray(new Object[0]));
            }
        }
        this.caller = (Caller<M>) caller;
        this.member = caller.mo11001getMember();
        KotlinType returnType = callableMemberDescriptor.getReturnType();
        returnType.getClass();
        boolean z3 = callableMemberDescriptor instanceof FunctionDescriptor;
        Method boxMethod = ((z3 && ((FunctionDescriptor) callableMemberDescriptor).isSuspend() && (unsubstitutedUnderlyingType = InlineClassesUtilsKt.unsubstitutedUnderlyingType(returnType)) != null && KotlinBuiltIns.isPrimitiveType(unsubstitutedUnderlyingType)) || inlineClass == null) ? null : ValueClassAwareCallerKt.getBoxMethod(inlineClass, callableMemberDescriptor);
        if (InlineClassesUtilsKt.isGetterOfUnderlyingPropertyOfValueClass(callableMemberDescriptor)) {
            boxUnboxData = new BoxUnboxData(r21.f12676, new List[0], boxMethod);
        } else {
            if ((!(caller instanceof CallerImpl.Method.BoundStatic) || caller.getIsCallByToValueClassMangledMethod()) && !(caller instanceof CallerImpl.Method.BoundStaticMultiFieldValueClass)) {
                if (!(callableMemberDescriptor instanceof ConstructorDescriptor)) {
                    if (callableMemberDescriptor.getDispatchReceiverParameter() != null && !(caller instanceof BoundCaller)) {
                        DeclarationDescriptor containingDeclaration = callableMemberDescriptor.getContainingDeclaration();
                        containingDeclaration.getClass();
                        if (!InlineClassesUtilsKt.isValueClass(containingDeclaration)) {
                            i2 = 1;
                            int i5 = caller instanceof CallerImpl.Method.BoundStaticMultiFieldValueClass ? -caller.getReceiverComponentsCount() : i2;
                            makeKotlinParameterTypes = ValueClassAwareCallerKt.makeKotlinParameterTypes(callableMemberDescriptor, caller.mo11001getMember(), new mq0() { // from class: kotlin.reflect.jvm.internal.calls.ValueClassAwareCaller$$Lambda$0
                                @Override // i.mq0
                                public Object invoke(Object obj) {
                                    boolean data$lambda$0$1;
                                    data$lambda$0$1 = ValueClassAwareCaller.data$lambda$0$1((ClassDescriptor) obj);
                                    return Boolean.valueOf(data$lambda$0$1);
                                }
                            });
                            it = makeKotlinParameterTypes.iterator();
                            int i6 = 0;
                            while (it.hasNext()) {
                                List<Method> mfvcUnboxMethods2 = ValueClassAwareCallerKt.getMfvcUnboxMethods(TypeSubstitutionKt.asSimpleType((KotlinType) it.next()));
                                i6 += mfvcUnboxMethods2 != null ? mfvcUnboxMethods2.size() : 1;
                            }
                            i3 = i6 + i5 + (this.isDefault ? ((i6 + 31) / 32) + 1 : 0) + ((z3 || !((FunctionDescriptor) callableMemberDescriptor).isSuspend()) ? 0 : 1);
                            ValueClassAwareCallerKt.checkParametersSize(this, i3, callableMemberDescriptor, this.isDefault);
                            r21 m3648 = b23.m3648(Math.max(i2, 0), makeKotlinParameterTypes.size() + i2);
                            List[] listArr = new List[i3];
                            i4 = 0;
                            while (i4 < i3) {
                                listArr[i4] = (i4 > m3648.f11476 || m3648.f11475 > i4) ? null : ValueClassAwareCallerKt.getValueClassUnboxMethods(TypeSubstitutionKt.asSimpleType((KotlinType) makeKotlinParameterTypes.get(i4 - i2)), callableMemberDescriptor);
                                i4++;
                            }
                            boxUnboxData = new BoxUnboxData(m3648, listArr, boxMethod);
                        }
                    }
                }
                i2 = 0;
                if (caller instanceof CallerImpl.Method.BoundStaticMultiFieldValueClass) {
                }
                makeKotlinParameterTypes = ValueClassAwareCallerKt.makeKotlinParameterTypes(callableMemberDescriptor, caller.mo11001getMember(), new mq0() { // from class: kotlin.reflect.jvm.internal.calls.ValueClassAwareCaller$$Lambda$0
                    @Override // i.mq0
                    public Object invoke(Object obj) {
                        boolean data$lambda$0$1;
                        data$lambda$0$1 = ValueClassAwareCaller.data$lambda$0$1((ClassDescriptor) obj);
                        return Boolean.valueOf(data$lambda$0$1);
                    }
                });
                it = makeKotlinParameterTypes.iterator();
                int i62 = 0;
                while (it.hasNext()) {
                }
                i3 = i62 + i5 + (this.isDefault ? ((i62 + 31) / 32) + 1 : 0) + ((z3 || !((FunctionDescriptor) callableMemberDescriptor).isSuspend()) ? 0 : 1);
                ValueClassAwareCallerKt.checkParametersSize(this, i3, callableMemberDescriptor, this.isDefault);
                r21 m36482 = b23.m3648(Math.max(i2, 0), makeKotlinParameterTypes.size() + i2);
                List[] listArr2 = new List[i3];
                i4 = 0;
                while (i4 < i3) {
                }
                boxUnboxData = new BoxUnboxData(m36482, listArr2, boxMethod);
            }
            i2 = -1;
            if (caller instanceof CallerImpl.Method.BoundStaticMultiFieldValueClass) {
            }
            makeKotlinParameterTypes = ValueClassAwareCallerKt.makeKotlinParameterTypes(callableMemberDescriptor, caller.mo11001getMember(), new mq0() { // from class: kotlin.reflect.jvm.internal.calls.ValueClassAwareCaller$$Lambda$0
                @Override // i.mq0
                public Object invoke(Object obj) {
                    boolean data$lambda$0$1;
                    data$lambda$0$1 = ValueClassAwareCaller.data$lambda$0$1((ClassDescriptor) obj);
                    return Boolean.valueOf(data$lambda$0$1);
                }
            });
            it = makeKotlinParameterTypes.iterator();
            int i622 = 0;
            while (it.hasNext()) {
            }
            i3 = i622 + i5 + (this.isDefault ? ((i622 + 31) / 32) + 1 : 0) + ((z3 || !((FunctionDescriptor) callableMemberDescriptor).isSuspend()) ? 0 : 1);
            ValueClassAwareCallerKt.checkParametersSize(this, i3, callableMemberDescriptor, this.isDefault);
            r21 m364822 = b23.m3648(Math.max(i2, 0), makeKotlinParameterTypes.size() + i2);
            List[] listArr22 = new List[i3];
            i4 = 0;
            while (i4 < i3) {
            }
            boxUnboxData = new BoxUnboxData(m364822, listArr22, boxMethod);
        }
        this.data = boxUnboxData;
        da1 m8490 = qe3.m8490();
        Caller<M> caller2 = this.caller;
        int length = caller2 instanceof CallerImpl.Method.BoundStaticMultiFieldValueClass ? ((CallerImpl.Method.BoundStaticMultiFieldValueClass) caller2).getBoundReceiverComponents().length : caller2 instanceof CallerImpl.Method.BoundStatic ? 1 : 0;
        if (length > 0) {
            m8490.add(b23.m3648(0, length));
        }
        List<Method>[] unboxParameters = boxUnboxData.getUnboxParameters();
        int length2 = unboxParameters.length;
        int i7 = 0;
        while (i7 < length2) {
            List<Method> list = unboxParameters[i7];
            int size = (list != null ? list.size() : 1) + length;
            m8490.add(b23.m3648(length, size));
            i7++;
            length = size;
        }
        this.slices = (r21[]) qe3.m8497(m8490).toArray(new r21[0]);
        Iterable argumentRange = this.data.getArgumentRange();
        if (!(argumentRange instanceof Collection) || !((Collection) argumentRange).isEmpty()) {
            Iterator it4 = argumentRange.iterator();
            while (true) {
                q21 q21Var = (q21) it4;
                if (!q21Var.f11955) {
                    break;
                }
                List<Method> list2 = this.data.getUnboxParameters()[q21Var.nextInt()];
                if (list2 != null && list2.size() > 1) {
                    z2 = true;
                    break;
                }
            }
        }
        this.hasMfvcParameters = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean data$lambda$0$1(ClassDescriptor classDescriptor) {
        classDescriptor.getClass();
        return InlineClassesUtilsKt.isValueClass(classDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public Object call(Object[] args) {
        Object invoke;
        Object obj;
        Object defaultPrimitiveValue;
        args.getClass();
        r21 argumentRange = this.data.getArgumentRange();
        List<Method>[] unboxParameters = this.data.getUnboxParameters();
        Method box = this.data.getBox();
        boolean isEmpty = argumentRange.isEmpty();
        int i2 = argumentRange.f11476;
        int i3 = argumentRange.f11475;
        if (!isEmpty) {
            if (this.hasMfvcParameters) {
                int length = args.length;
                da1 da1Var = new da1(length);
                for (int i4 = 0; i4 < i3; i4++) {
                    da1Var.add(args[i4]);
                }
                if (i3 <= i2) {
                    while (true) {
                        List<Method> list = unboxParameters[i3];
                        Object obj2 = args[i3];
                        if (list != null) {
                            for (Method method : list) {
                                if (obj2 != null) {
                                    defaultPrimitiveValue = method.invoke(obj2, null);
                                } else {
                                    Class<?> returnType = method.getReturnType();
                                    returnType.getClass();
                                    defaultPrimitiveValue = UtilKt.defaultPrimitiveValue(returnType);
                                }
                                da1Var.add(defaultPrimitiveValue);
                            }
                        } else {
                            da1Var.add(obj2);
                        }
                        if (i3 == i2) {
                            break;
                        }
                        i3++;
                    }
                }
                int i5 = i2 + 1;
                int i6 = length - 1;
                if (i5 <= i6) {
                    while (true) {
                        da1Var.add(args[i5]);
                        if (i5 == i6) {
                            break;
                        }
                        i5++;
                    }
                }
                args = qe3.m8497(da1Var).toArray(new Object[0]);
            } else {
                int length2 = args.length;
                Object[] objArr = new Object[length2];
                for (int i7 = 0; i7 < length2; i7++) {
                    if (i7 > i2 || i3 > i7) {
                        obj = args[i7];
                    } else {
                        List<Method> list2 = unboxParameters[i7];
                        Method method2 = list2 != null ? (Method) lr.m6841(list2) : null;
                        obj = args[i7];
                        if (method2 != null) {
                            if (obj != null) {
                                obj = method2.invoke(obj, null);
                            } else {
                                Class<?> returnType2 = method2.getReturnType();
                                returnType2.getClass();
                                obj = UtilKt.defaultPrimitiveValue(returnType2);
                            }
                        }
                    }
                    objArr[i7] = obj;
                }
                args = objArr;
            }
        }
        Object call = this.caller.call(args);
        return (call == ux.f14912 || box == null || (invoke = box.invoke(null, call)) == null) ? call : invoke;
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    /* renamed from: getMember */
    public M mo11001getMember() {
        return this.member;
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public List<Type> getParameterTypes() {
        return this.caller.getParameterTypes();
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [i.r21, i.p21] */
    /* JADX WARN: Type inference failed for: r3v2, types: [i.r21, i.p21] */
    public final r21 getRealSlicesOfParameters(int index) {
        if (index >= 0) {
            r21[] r21VarArr = this.slices;
            if (index < r21VarArr.length) {
                return r21VarArr[index];
            }
        }
        r21[] r21VarArr2 = this.slices;
        int length = r21VarArr2.length;
        if (length == 0) {
            return new p21(index, index, 1);
        }
        int i2 = ((r21) ja.m6224(r21VarArr2)).f11476 + 1 + (index - length);
        return new p21(i2, i2, 1);
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public Type getReturnType() {
        return this.caller.getReturnType();
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public boolean isBoundInstanceCallWithValueClasses() {
        return this.caller instanceof CallerImpl.Method.BoundInstance;
    }
}
