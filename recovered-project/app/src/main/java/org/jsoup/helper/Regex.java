package org.jsoup.helper;

import java.lang.reflect.Method;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.jsoup.internal.SharedConstants;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Regex {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final boolean f18426;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Pattern f18427;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface Matcher {
        boolean find();
    }

    static {
        boolean z = false;
        try {
            try {
                Class<?> cls = Class.forName("com.google.re2j.Pattern", false, Regex.class.getClassLoader());
                try {
                    Class<?> cls2 = Class.forName("java.lang.Module");
                    Method method = Class.class.getMethod("getModule", null);
                    Object invoke = method.invoke(Regex.class, null);
                    Object invoke2 = method.invoke(cls, null);
                    if (!((Boolean) cls2.getMethod("canRead", cls2).invoke(invoke, invoke2)).booleanValue()) {
                        cls2.getMethod("addReads", cls2).invoke(invoke, invoke2);
                    }
                } catch (ClassNotFoundException unused) {
                }
                z = true;
            } catch (ReflectiveOperationException e) {
                System.err.println("Warning: (bug? please report) couldn't access re2j from jsoup due to modules: " + e);
            }
        } catch (ClassNotFoundException unused2) {
        }
        f18426 = z;
    }

    public Regex(Pattern pattern) {
        this.f18427 = pattern;
    }

    public static Regex compile(String str) {
        if (usingRe2j()) {
            return e.m11043(str);
        }
        try {
            return new Regex(Pattern.compile(str));
        } catch (PatternSyntaxException e) {
            throw new ValidationException("Pattern syntax error: " + e.getMessage());
        }
    }

    public static Regex fromPattern(Pattern pattern) {
        return new Regex(pattern);
    }

    public static boolean usingRe2j() {
        return f18426 && Boolean.parseBoolean(System.getProperty(SharedConstants.UseRe2j, "true"));
    }

    public Matcher matcher(CharSequence charSequence) {
        return new f(this.f18427.matcher(charSequence));
    }

    public String toString() {
        return this.f18427.toString();
    }
}
