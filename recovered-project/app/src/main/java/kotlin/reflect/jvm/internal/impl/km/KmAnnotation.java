package kotlin.reflect.jvm.internal.impl.km;

import i.lr;
import i.mq0;
import i.qe3;
import i.ut1;
import i.xf0;
import i.y21;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class KmAnnotation {
    private final Map<String, KmAnnotationArgument> arguments;
    private final String className;

    /* JADX WARN: Multi-variable type inference failed */
    public KmAnnotation(String str, Map<String, ? extends KmAnnotationArgument> map) {
        str.getClass();
        map.getClass();
        this.className = str;
        this.arguments = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toString$lambda$0(ut1 ut1Var) {
        ut1Var.getClass();
        return ((String) ut1Var.f14851) + " = " + ((KmAnnotationArgument) ut1Var.f14852);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KmAnnotation) {
                KmAnnotation kmAnnotation = (KmAnnotation) obj;
                if (!y21.m9980(this.className, kmAnnotation.className) || !y21.m9980(this.arguments, kmAnnotation.arguments)) {
                }
            }
            return false;
        }
        return true;
    }

    public final Map<String, KmAnnotationArgument> getArguments() {
        return this.arguments;
    }

    public final String getClassName() {
        return this.className;
    }

    public int hashCode() {
        return this.arguments.hashCode() + (this.className.hashCode() * 31);
    }

    public String toString() {
        Iterable iterable;
        Map<String, KmAnnotationArgument> map = this.arguments;
        map.getClass();
        int size = map.size();
        Iterable iterable2 = xf0.f16260;
        if (size != 0) {
            Iterator<Map.Entry<String, KmAnnotationArgument>> it = map.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry<String, KmAnnotationArgument> next = it.next();
                if (it.hasNext()) {
                    ArrayList arrayList = new ArrayList(map.size());
                    arrayList.add(new ut1(next.getKey(), next.getValue()));
                    do {
                        Map.Entry<String, KmAnnotationArgument> next2 = it.next();
                        arrayList.add(new ut1(next2.getKey(), next2.getValue()));
                    } while (it.hasNext());
                    iterable = arrayList;
                    return "@" + this.className + '(' + lr.m6817(iterable, null, null, null, new mq0() { // from class: kotlin.reflect.jvm.internal.impl.km.KmAnnotation$$Lambda$0
                        @Override // i.mq0
                        public Object invoke(Object obj) {
                            CharSequence string$lambda$0;
                            string$lambda$0 = KmAnnotation.toString$lambda$0((ut1) obj);
                            return string$lambda$0;
                        }
                    }, 31) + ')';
                }
                iterable2 = qe3.m8502(new ut1(next.getKey(), next.getValue()));
            }
        }
        iterable = iterable2;
        return "@" + this.className + '(' + lr.m6817(iterable, null, null, null, new mq0() { // from class: kotlin.reflect.jvm.internal.impl.km.KmAnnotation$$Lambda$0
            @Override // i.mq0
            public Object invoke(Object obj) {
                CharSequence string$lambda$0;
                string$lambda$0 = KmAnnotation.toString$lambda$0((ut1) obj);
                return string$lambda$0;
            }
        }, 31) + ')';
    }
}
