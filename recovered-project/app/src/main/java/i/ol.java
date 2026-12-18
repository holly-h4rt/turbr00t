package i;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ol {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final p12 f10777;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ml f10778;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final p12 f10779;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final ml f10780;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final ConcurrentHashMap f10781;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ConcurrentHashMap f10782;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ConcurrentHashMap f10783;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f10784;

    public ol() {
        p12 p12Var = p12.f11458;
        p12 p12Var2 = p12.f11448;
        this.f10783 = new ConcurrentHashMap();
        this.f10782 = new ConcurrentHashMap();
        this.f10778 = new ml(0);
        this.f10780 = new ml(1);
        this.f10781 = new ConcurrentHashMap();
        this.f10779 = p12Var;
        this.f10784 = "default";
        this.f10777 = p12Var2;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m7678(String str, InvocationTargetException invocationTargetException) {
        Throwable cause = invocationTargetException.getCause();
        if (cause != null) {
            StringBuilder m5294 = f30.m5294(str, ": ");
            m5294.append(cause.getMessage());
            throw new RuntimeException(m5294.toString(), cause);
        }
        StringBuilder m52942 = f30.m5294(str, ": ");
        m52942.append(invocationTargetException.getMessage());
        throw new RuntimeException(m52942.toString(), invocationTargetException);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m7679(zg0 zg0Var, gh0 gh0Var) {
        try {
            Object m5572 = gh0Var.m5572();
            if (m5572 != null) {
                m7680(m5572, zg0Var);
            }
        } catch (InvocationTargetException e) {
            m7678("Producer " + gh0Var + " threw an exception.", e);
            throw null;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m7680(Object obj, zg0 zg0Var) {
        try {
            zg0Var.m10362(obj);
        } catch (InvocationTargetException e) {
            m7678("Could not dispatch event: " + obj.getClass() + " to handler " + zg0Var, e);
            throw null;
        }
    }

    public final String toString() {
        return vs1.m9757(new StringBuilder("[Bus \""), this.f10784, "\"]");
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m7681(Object obj) {
        if (obj == null) {
            jk.m6313("Object to unregister must not be null.");
            return;
        }
        this.f10779.m8028(this);
        p12 p12Var = this.f10777;
        for (Map.Entry entry : p12Var.m8029(obj).entrySet()) {
            Class cls = (Class) entry.getKey();
            ConcurrentHashMap concurrentHashMap = this.f10782;
            gh0 gh0Var = (gh0) concurrentHashMap.get(cls);
            gh0 gh0Var2 = (gh0) entry.getValue();
            if (gh0Var2 == null || !gh0Var2.equals(gh0Var)) {
                throw new IllegalArgumentException("Missing event producer for an annotated method. Is " + obj.getClass() + " registered?");
            }
            ((gh0) concurrentHashMap.remove(cls)).f6185 = false;
        }
        for (Map.Entry entry2 : p12Var.m8027(obj).entrySet()) {
            Set<zg0> set = (Set) this.f10783.get((Class) entry2.getKey());
            Collection<?> collection = (Collection) entry2.getValue();
            if (set == null || !set.containsAll(collection)) {
                throw new IllegalArgumentException("Missing event handler for an annotated method. Is " + obj.getClass() + " registered?");
            }
            for (zg0 zg0Var : set) {
                if (collection.contains(zg0Var)) {
                    zg0Var.f17307 = false;
                }
            }
            set.removeAll(collection);
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m7682(Object obj) {
        if (obj == null) {
            jk.m6313("Object to register must not be null.");
            return;
        }
        this.f10779.m8028(this);
        p12 p12Var = this.f10777;
        HashMap m8029 = p12Var.m8029(obj);
        Iterator it = m8029.keySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            ConcurrentHashMap concurrentHashMap = this.f10782;
            ConcurrentHashMap concurrentHashMap2 = this.f10783;
            if (!hasNext) {
                HashMap m8027 = p12Var.m8027(obj);
                for (Class cls : m8027.keySet()) {
                    Set set = (Set) concurrentHashMap2.get(cls);
                    if (set == null) {
                        set = new CopyOnWriteArraySet();
                        Set set2 = (Set) concurrentHashMap2.putIfAbsent(cls, set);
                        if (set2 != null) {
                            set = set2;
                        }
                    }
                    if (!set.addAll((Set) m8027.get(cls))) {
                        jk.m6316("Object already registered.");
                        return;
                    }
                }
                for (Map.Entry entry : m8027.entrySet()) {
                    gh0 gh0Var = (gh0) concurrentHashMap.get((Class) entry.getKey());
                    if (gh0Var != null && gh0Var.f6185) {
                        for (zg0 zg0Var : (Set) entry.getValue()) {
                            if (gh0Var.f6185) {
                                if (zg0Var.f17307) {
                                    m7679(zg0Var, gh0Var);
                                }
                            }
                        }
                    }
                }
                return;
            }
            Class cls2 = (Class) it.next();
            gh0 gh0Var2 = (gh0) m8029.get(cls2);
            gh0 gh0Var3 = (gh0) concurrentHashMap.putIfAbsent(cls2, gh0Var2);
            if (gh0Var3 != null) {
                StringBuilder sb = new StringBuilder("Producer method for type ");
                sb.append(cls2);
                sb.append(" found on type ");
                sb.append(gh0Var2.f6187.getClass());
                Class<?> cls3 = gh0Var3.f6187.getClass();
                sb.append(", but already registered by type ");
                sb.append(cls3);
                sb.append(".");
                throw new IllegalArgumentException(sb.toString());
            }
            Set set3 = (Set) concurrentHashMap2.get(cls2);
            if (set3 != null && !set3.isEmpty()) {
                Iterator it2 = set3.iterator();
                while (it2.hasNext()) {
                    m7679((zg0) it2.next(), gh0Var2);
                }
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7683(Object obj) {
        ml mlVar;
        if (obj == null) {
            jk.m6313("Event to post must not be null.");
            return;
        }
        this.f10779.m8028(this);
        Class<?> cls = obj.getClass();
        ConcurrentHashMap concurrentHashMap = this.f10781;
        Set set = (Set) concurrentHashMap.get(cls);
        boolean z = false;
        if (set == null) {
            LinkedList linkedList = new LinkedList();
            HashSet hashSet = new HashSet();
            linkedList.add(cls);
            while (!linkedList.isEmpty()) {
                Class cls2 = (Class) linkedList.remove(0);
                hashSet.add(cls2);
                Class superclass = cls2.getSuperclass();
                if (superclass != null) {
                    linkedList.add(superclass);
                }
            }
            set = (Set) concurrentHashMap.putIfAbsent(cls, hashSet);
            if (set == null) {
                set = hashSet;
            }
        }
        Iterator it = set.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            mlVar = this.f10778;
            if (!hasNext) {
                break;
            }
            Set set2 = (Set) this.f10783.get((Class) it.next());
            if (set2 != null && !set2.isEmpty()) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    ((ConcurrentLinkedQueue) mlVar.get()).offer(new nl(obj, (zg0) it2.next()));
                }
                z = true;
            }
        }
        if (!z && !(obj instanceof c10)) {
            m7683(new c10(this, obj));
        }
        ml mlVar2 = this.f10780;
        if (((Boolean) mlVar2.get()).booleanValue()) {
            return;
        }
        mlVar2.set(Boolean.TRUE);
        while (true) {
            try {
                nl nlVar = (nl) ((ConcurrentLinkedQueue) mlVar.get()).poll();
                if (nlVar == null) {
                    return;
                }
                zg0 zg0Var = nlVar.f10286;
                if (zg0Var.f17307) {
                    m7680(nlVar.f10287, zg0Var);
                }
            } finally {
                mlVar2.set(Boolean.FALSE);
            }
        }
    }
}
