package org.jsoup.internal;

import i.do1;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class NamespaceBindings {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final do1 f18476 = new do1("", null);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final HashMap f18478 = new HashMap();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayDeque f18477 = new ArrayDeque();

    public static String declarationPrefix(String str) {
        if (str.equals("xmlns")) {
            return "";
        }
        if (str.startsWith("xmlns:")) {
            return str.substring(6);
        }
        return null;
    }

    public static boolean isDeclaration(String str) {
        return declarationPrefix(str) != null;
    }

    public void applyDeclarations(Attributes attributes) {
        Iterator<Attribute> it = attributes.iterator();
        while (it.hasNext()) {
            Attribute next = it.next();
            String declarationPrefix = declarationPrefix(next.getKey());
            if (declarationPrefix != null) {
                put(declarationPrefix, next.getValue());
            }
        }
    }

    public void clear() {
        this.f18478.clear();
        this.f18477.clear();
    }

    public String get(String str) {
        return (String) this.f18478.get(str);
    }

    public void popScope() {
        while (true) {
            do1 do1Var = (do1) this.f18477.pop();
            if (do1Var == f18476) {
                return;
            }
            String str = do1Var.f4552;
            String str2 = do1Var.f4553;
            HashMap hashMap = this.f18478;
            if (str == null) {
                hashMap.remove(str2);
            } else {
                hashMap.put(str2, str);
            }
        }
    }

    public void pushScope() {
        this.f18477.push(f18476);
    }

    public void put(String str, String str2) {
        HashMap hashMap = this.f18478;
        String str3 = (String) hashMap.get(str);
        if (str2.equals(str3)) {
            return;
        }
        hashMap.put(str, str2);
        ArrayDeque arrayDeque = this.f18477;
        if (arrayDeque.isEmpty()) {
            return;
        }
        arrayDeque.push(new do1(str, str3));
    }
}
