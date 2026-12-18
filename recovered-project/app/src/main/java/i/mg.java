package i;

import com.google.firebase.messaging.Constants;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class mg implements bx, vx, Serializable {
    private final bx completion;

    public mg(bx bxVar) {
        this.completion = bxVar;
    }

    public bx create(bx bxVar) {
        bxVar.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public bx create(Object obj, bx bxVar) {
        bxVar.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public vx getCallerFrame() {
        bx bxVar = this.completion;
        if (bxVar instanceof vx) {
            return (vx) bxVar;
        }
        return null;
    }

    public final bx getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i2;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        d10 d10Var = (d10) getClass().getAnnotation(d10.class);
        String str2 = null;
        if (d10Var == null || d10Var.v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField(Constants.ScionAnalytics.PARAM_LABEL);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i2 = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i2 = -1;
        }
        int i3 = i2 >= 0 ? d10Var.l()[i2] : -1;
        t80 t80Var = qk0.f12353;
        t80 t80Var2 = qk0.f12354;
        if (t80Var2 == null) {
            try {
                t80 t80Var3 = new t80(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null), 21);
                qk0.f12354 = t80Var3;
                t80Var2 = t80Var3;
            } catch (Exception unused2) {
                qk0.f12354 = t80Var;
                t80Var2 = t80Var;
            }
        }
        if (t80Var2 != t80Var && (method = (Method) t80Var2.f13863) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = (Method) t80Var2.f13865) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = (Method) t80Var2.f13864;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = d10Var.c();
        } else {
            str = str2 + '/' + d10Var.c();
        }
        return new StackTraceElement(str, d10Var.m(), d10Var.f(), i3);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.bx
    public final void resumeWith(Object obj) {
        while (true) {
            mg mgVar = this;
            bx bxVar = mgVar.completion;
            bxVar.getClass();
            try {
                obj = mgVar.invokeSuspend(obj);
                if (obj == ux.f14912) {
                    return;
                }
            } catch (Throwable th) {
                obj = new a62(th);
            }
            mgVar.releaseIntercepted();
            if (!(bxVar instanceof mg)) {
                bxVar.resumeWith(obj);
                return;
            }
            this = bxVar;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }
}
