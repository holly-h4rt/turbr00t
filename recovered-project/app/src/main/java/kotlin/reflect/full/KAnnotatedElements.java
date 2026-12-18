package kotlin.reflect.full;

import i.gi;
import i.xf0;
import i.y21;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KAnnotatedElement;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\"\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0087\b¢\u0006\u0002\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0087\b\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00010\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0087\b\u001a*\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00010\b\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0007¨\u0006\u000b"}, d2 = {"findAnnotation", "T", "", "Lkotlin/reflect/KAnnotatedElement;", "(Lkotlin/reflect/KAnnotatedElement;)Ljava/lang/annotation/Annotation;", "hasAnnotation", "", "findAnnotations", "", "klass", "Lkotlin/reflect/KClass;", "kotlin-reflection"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class KAnnotatedElements {
    public static final <T extends Annotation> T findAnnotation(KAnnotatedElement kAnnotatedElement) {
        kAnnotatedElement.getClass();
        Iterator<T> it = kAnnotatedElement.getAnnotations().iterator();
        if (!it.hasNext()) {
            y21.m10013();
            throw null;
        }
        y21.m10013();
        throw null;
    }

    public static final <T extends Annotation> List<T> findAnnotations(KAnnotatedElement kAnnotatedElement) {
        kAnnotatedElement.getClass();
        y21.m10013();
        throw null;
    }

    public static final <T extends Annotation> List<T> findAnnotations(KAnnotatedElement kAnnotatedElement, KClass<T> kClass) {
        Object obj;
        kAnnotatedElement.getClass();
        kClass.getClass();
        List<Annotation> annotations = kAnnotatedElement.getAnnotations();
        Class m5602 = gi.m5602(kClass);
        annotations.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : annotations) {
            if (m5602.isInstance(obj2)) {
                arrayList.add(obj2);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        Class<? extends Annotation> loadRepeatableContainer = Java8RepeatableContainerLoader.INSTANCE.loadRepeatableContainer(gi.m5602(kClass));
        if (loadRepeatableContainer != null) {
            Iterator<T> it = kAnnotatedElement.getAnnotations().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (gi.m5602(gi.m5604((Annotation) obj)).equals(loadRepeatableContainer)) {
                    break;
                }
            }
            Annotation annotation = (Annotation) obj;
            if (annotation != null) {
                Object invoke = annotation.getClass().getMethod("value", null).invoke(annotation, null);
                invoke.getClass();
                List<T> asList = Arrays.asList((Annotation[]) invoke);
                asList.getClass();
                return asList;
            }
        }
        return xf0.f16260;
    }

    public static final <T extends Annotation> boolean hasAnnotation(KAnnotatedElement kAnnotatedElement) {
        kAnnotatedElement.getClass();
        Iterator<T> it = kAnnotatedElement.getAnnotations().iterator();
        if (!it.hasNext()) {
            y21.m10013();
            throw null;
        }
        y21.m10013();
        throw null;
    }
}
