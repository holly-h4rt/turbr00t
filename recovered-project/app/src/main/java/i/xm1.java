package i;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class xm1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final HashSet f16336 = new HashSet();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final ArrayList f16335 = new ArrayList();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final ArrayList f16337 = new ArrayList();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static String m9930(lx0 lx0Var) {
        return lx0.m6995(lx0Var.f9191).toLowerCase(Locale.ROOT);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m9931(String str, String str2) {
        HashSet hashSet = f16336;
        synchronized (hashSet) {
            hashSet.remove(str);
            f16335.remove(str2);
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static boolean m9932(String str, String str2) {
        return str.startsWith(str2) && (str.length() == str2.length() || str2.endsWith(File.separator) || str.charAt(str2.length()) == File.separatorChar);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m9933(String str, String str2) {
        boolean z;
        HashSet hashSet = f16336;
        synchronized (hashSet) {
            Iterator it = hashSet.iterator();
            while (true) {
                if (it.hasNext()) {
                    String str3 = (String) it.next();
                    if (m9932(str, str3) || m9932(str3, str) || m9932(str2, str3) || m9932(str3, str2)) {
                        break;
                    }
                } else {
                    Iterator it2 = f16335.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            String str4 = (String) it2.next();
                            if (m9932(str, str4) || m9932(str4, str)) {
                                break;
                            }
                        } else {
                            Iterator it3 = f16337.iterator();
                            while (it3.hasNext()) {
                                String str5 = (String) it3.next();
                                if (!m9932(str5, str) && !m9932(str5, str2)) {
                                }
                            }
                            f16336.add(str);
                            f16335.add(str2);
                            z = true;
                        }
                    }
                }
            }
            z = false;
            break;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        r3 = false;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m9934(String str) {
        boolean z;
        HashSet hashSet = f16336;
        synchronized (hashSet) {
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    Iterator it2 = f16335.iterator();
                    while (it2.hasNext()) {
                        if (m9932(str, (String) it2.next())) {
                        }
                    }
                    f16337.add(str);
                    z = true;
                } else if (m9932(str, (String) it.next())) {
                    break;
                }
            }
        }
        return z;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m9935(String str) {
        synchronized (f16336) {
            f16337.remove(str);
        }
    }
}
