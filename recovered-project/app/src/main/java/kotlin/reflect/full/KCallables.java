package kotlin.reflect.full;

import i.a42;
import i.bx;
import i.em;
import i.jk;
import i.jw0;
import i.qk0;
import i.ux;
import i.y21;
import i.zw2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.ReflectKCallable;
import kotlin.reflect.jvm.internal.UtilKt;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u000b\u001a!\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a8\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0016\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\u0018\u00010\bH\u0087@¢\u0006\u0004\b\n\u0010\u000b\u001a6\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\b0\fH\u0087@¢\u0006\u0004\b\r\u0010\u000e\"$\u0010\u0013\u001a\u0004\u0018\u00010\u0003*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010\"(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016\"$\u0010\u001b\u001a\u0004\u0018\u00010\u0003*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u0019\u0010\u0010\"(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001c\u0010\u0016¨\u0006\u001f"}, d2 = {"Lkotlin/reflect/KCallable;", "", "name", "Lkotlin/reflect/KParameter;", "findParameterByName", "(Lkotlin/reflect/KCallable;Ljava/lang/String;)Lkotlin/reflect/KParameter;", "R", "", "", "args", "callSuspend", "(Lkotlin/reflect/KCallable;[Ljava/lang/Object;Li/bx;)Ljava/lang/Object;", "", "callSuspendBy", "(Lkotlin/reflect/KCallable;Ljava/util/Map;Li/bx;)Ljava/lang/Object;", "getInstanceParameter", "(Lkotlin/reflect/KCallable;)Lkotlin/reflect/KParameter;", "getInstanceParameter$annotations", "(Lkotlin/reflect/KCallable;)V", "instanceParameter", "", "getContextParameters", "(Lkotlin/reflect/KCallable;)Ljava/util/List;", "getContextParameters$annotations", "contextParameters", "getExtensionReceiverParameter", "getExtensionReceiverParameter$annotations", "extensionReceiverParameter", "getValueParameters", "getValueParameters$annotations", "valueParameters", "kotlin-reflection"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class KCallables {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R> Object callSuspend(KCallable<? extends R> kCallable, Object[] objArr, bx bxVar) {
        KCallables$callSuspend$1 kCallables$callSuspend$1;
        int i2;
        if (bxVar instanceof KCallables$callSuspend$1) {
            kCallables$callSuspend$1 = (KCallables$callSuspend$1) bxVar;
            int i3 = kCallables$callSuspend$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                kCallables$callSuspend$1.label = i3 - Integer.MIN_VALUE;
                Object obj = kCallables$callSuspend$1.result;
                i2 = kCallables$callSuspend$1.label;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    if (!kCallable.isSuspend()) {
                        return kCallable.call(Arrays.copyOf(objArr, objArr.length));
                    }
                    if (!(kCallable instanceof KFunction)) {
                        jw0.m6366(kCallable, "Cannot callSuspend on a property ", ": suspend properties are not supported yet");
                        return null;
                    }
                    kCallables$callSuspend$1.L$0 = kCallable;
                    kCallables$callSuspend$1.L$1 = objArr;
                    kCallables$callSuspend$1.label = 1;
                    em emVar = new em(2);
                    ArrayList arrayList = emVar.f5091;
                    emVar.m5162(objArr);
                    emVar.m5169(kCallables$callSuspend$1);
                    obj = kCallable.call(arrayList.toArray(new Object[arrayList.size()]));
                    ux uxVar = ux.f14912;
                    if (obj == uxVar) {
                        return uxVar;
                    }
                } else {
                    if (i2 != 1) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kCallable = (KCallable) kCallables$callSuspend$1.L$0;
                    qk0.m8597(obj);
                }
                KFunction kFunction = (KFunction) kCallable;
                return (y21.m9980(kFunction.getReturnType().getClassifier(), a42.f2510.getOrCreateKotlinClass(zw2.class)) || kFunction.getReturnType().isMarkedNullable()) ? obj : zw2.f17509;
            }
        }
        kCallables$callSuspend$1 = new KCallables$callSuspend$1(bxVar);
        Object obj2 = kCallables$callSuspend$1.result;
        i2 = kCallables$callSuspend$1.label;
        if (i2 != 0) {
        }
        KFunction kFunction2 = (KFunction) kCallable;
        if (y21.m9980(kFunction2.getReturnType().getClassifier(), a42.f2510.getOrCreateKotlinClass(zw2.class))) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R> Object callSuspendBy(KCallable<? extends R> kCallable, Map<KParameter, ? extends Object> map, bx bxVar) {
        KCallables$callSuspendBy$1 kCallables$callSuspendBy$1;
        int i2;
        if (bxVar instanceof KCallables$callSuspendBy$1) {
            kCallables$callSuspendBy$1 = (KCallables$callSuspendBy$1) bxVar;
            int i3 = kCallables$callSuspendBy$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                kCallables$callSuspendBy$1.label = i3 - Integer.MIN_VALUE;
                Object obj = kCallables$callSuspendBy$1.result;
                i2 = kCallables$callSuspendBy$1.label;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    if (!kCallable.isSuspend()) {
                        return kCallable.callBy(map);
                    }
                    if (!(kCallable instanceof KFunction)) {
                        jw0.m6366(kCallable, "Cannot callSuspendBy on a property ", ": suspend properties are not supported yet");
                        return null;
                    }
                    ReflectKCallable<?> asReflectCallable = UtilKt.asReflectCallable(kCallable);
                    if (asReflectCallable == null) {
                        jw0.m6370(kCallable, "This callable does not support a default call: ");
                        return null;
                    }
                    kCallables$callSuspendBy$1.L$0 = kCallable;
                    kCallables$callSuspendBy$1.L$1 = map;
                    kCallables$callSuspendBy$1.L$2 = asReflectCallable;
                    kCallables$callSuspendBy$1.label = 1;
                    obj = asReflectCallable.callDefaultMethod(map, kCallables$callSuspendBy$1);
                    ux uxVar = ux.f14912;
                    if (obj == uxVar) {
                        return uxVar;
                    }
                } else {
                    if (i2 != 1) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kCallable = (KCallable) kCallables$callSuspendBy$1.L$0;
                    qk0.m8597(obj);
                }
                KFunction kFunction = (KFunction) kCallable;
                return (y21.m9980(kFunction.getReturnType().getClassifier(), a42.f2510.getOrCreateKotlinClass(zw2.class)) || kFunction.getReturnType().isMarkedNullable()) ? obj : zw2.f17509;
            }
        }
        kCallables$callSuspendBy$1 = new KCallables$callSuspendBy$1(bxVar);
        Object obj2 = kCallables$callSuspendBy$1.result;
        i2 = kCallables$callSuspendBy$1.label;
        if (i2 != 0) {
        }
        KFunction kFunction2 = (KFunction) kCallable;
        if (y21.m9980(kFunction2.getReturnType().getClassifier(), a42.f2510.getOrCreateKotlinClass(zw2.class))) {
        }
    }

    public static final KParameter findParameterByName(KCallable<?> kCallable, String str) {
        kCallable.getClass();
        str.getClass();
        Iterator<T> it = kCallable.getParameters().iterator();
        Object obj = null;
        boolean z = false;
        Object obj2 = null;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if (y21.m9980(((KParameter) next).getName(), str)) {
                    if (z) {
                        break;
                    }
                    z = true;
                    obj2 = next;
                }
            } else if (z) {
                obj = obj2;
            }
        }
        return (KParameter) obj;
    }

    public static final List<KParameter> getContextParameters(KCallable<?> kCallable) {
        kCallable.getClass();
        List<KParameter> parameters = kCallable.getParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parameters) {
            if (((KParameter) obj).getKind() == KParameter.Kind.CONTEXT) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getContextParameters$annotations(KCallable kCallable) {
    }

    public static final KParameter getExtensionReceiverParameter(KCallable<?> kCallable) {
        kCallable.getClass();
        Iterator<T> it = kCallable.getParameters().iterator();
        Object obj = null;
        boolean z = false;
        Object obj2 = null;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if (((KParameter) next).getKind() == KParameter.Kind.EXTENSION_RECEIVER) {
                    if (z) {
                        break;
                    }
                    z = true;
                    obj2 = next;
                }
            } else if (z) {
                obj = obj2;
            }
        }
        return (KParameter) obj;
    }

    public static /* synthetic */ void getExtensionReceiverParameter$annotations(KCallable kCallable) {
    }

    public static final KParameter getInstanceParameter(KCallable<?> kCallable) {
        kCallable.getClass();
        Iterator<T> it = kCallable.getParameters().iterator();
        Object obj = null;
        boolean z = false;
        Object obj2 = null;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if (((KParameter) next).getKind() == KParameter.Kind.INSTANCE) {
                    if (z) {
                        break;
                    }
                    z = true;
                    obj2 = next;
                }
            } else if (z) {
                obj = obj2;
            }
        }
        return (KParameter) obj;
    }

    public static /* synthetic */ void getInstanceParameter$annotations(KCallable kCallable) {
    }

    public static final List<KParameter> getValueParameters(KCallable<?> kCallable) {
        kCallable.getClass();
        List<KParameter> parameters = kCallable.getParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parameters) {
            if (((KParameter) obj).getKind() == KParameter.Kind.VALUE) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getValueParameters$annotations(KCallable kCallable) {
    }
}
