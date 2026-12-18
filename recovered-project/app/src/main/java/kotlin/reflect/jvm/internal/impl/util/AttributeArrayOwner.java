package kotlin.reflect.jvm.internal.impl.util;

import i.ab2;
import i.jk;
import i.mr;
import i.nr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class AttributeArrayOwner<K, T> extends AbstractArrayMapOwner<K, T> {
    private ArrayMap<T> arrayMap;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AttributeArrayOwner() {
        this(r0);
        EmptyArrayMap emptyArrayMap = EmptyArrayMap.INSTANCE;
        emptyArrayMap.getClass();
    }

    public AttributeArrayOwner(ArrayMap<T> arrayMap) {
        arrayMap.getClass();
        this.arrayMap = arrayMap;
    }

    private final String buildDiagnosticMessage(ArrayMap<T> arrayMap, int i2, String str) {
        StringBuilder sb = new StringBuilder("Race condition happened, the size of ArrayMap is " + i2 + " but it isn't an `" + str + '`');
        sb.append('\n');
        StringBuilder sb2 = new StringBuilder("Type: ");
        sb2.append(arrayMap.getClass());
        sb.append(sb2.toString());
        sb.append('\n');
        StringBuilder sb3 = new StringBuilder();
        Map<String, Integer> allValuesThreadUnsafeForRendering = getTypeRegistry().allValuesThreadUnsafeForRendering();
        sb3.append("[\n");
        ArrayList arrayList = new ArrayList(nr.m7566(arrayMap, 10));
        int i3 = 0;
        for (T t : arrayMap) {
            int i4 = i3 + 1;
            T t2 = null;
            if (i3 < 0) {
                mr.m7317();
                throw null;
            }
            Iterator<T> it = allValuesThreadUnsafeForRendering.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    T next = it.next();
                    if (((Number) ((Map.Entry) next).getValue()).intValue() == i3) {
                        t2 = next;
                        break;
                    }
                }
            }
            sb3.append("  " + ((Map.Entry) t2) + '[' + i3 + "]: " + t);
            sb3.append('\n');
            arrayList.add(sb3);
            i3 = i4;
        }
        sb3.append("]");
        sb3.append('\n');
        sb.append("Content: ".concat(sb3.toString()));
        sb.append('\n');
        return sb.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    public final ArrayMap<T> getArrayMap() {
        return this.arrayMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    public final void registerComponent(String str, T t) {
        OneElementArrayMap oneElementArrayMap;
        str.getClass();
        t.getClass();
        int id = getTypeRegistry().getId(str);
        int size = this.arrayMap.getSize();
        if (size != 0) {
            if (size == 1) {
                ArrayMap<T> arrayMap = this.arrayMap;
                try {
                    arrayMap.getClass();
                    OneElementArrayMap oneElementArrayMap2 = (OneElementArrayMap) arrayMap;
                    if (oneElementArrayMap2.getIndex() == id) {
                        oneElementArrayMap = new OneElementArrayMap(t, id);
                    } else {
                        ArrayMapImpl arrayMapImpl = new ArrayMapImpl();
                        arrayMapImpl.set(oneElementArrayMap2.getIndex(), oneElementArrayMap2.getValue());
                        this.arrayMap = arrayMapImpl;
                    }
                } catch (ClassCastException e) {
                    ab2.m3400(buildDiagnosticMessage(arrayMap, 1, "OneElementArrayMap"), e);
                    return;
                }
            }
            this.arrayMap.set(id, t);
            return;
        }
        ArrayMap<T> arrayMap2 = this.arrayMap;
        if (!(arrayMap2 instanceof EmptyArrayMap)) {
            jk.m6318(buildDiagnosticMessage(arrayMap2, 0, "EmptyArrayMap"));
            return;
        }
        oneElementArrayMap = new OneElementArrayMap(t, id);
        this.arrayMap = oneElementArrayMap;
    }
}
