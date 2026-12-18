package i;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class r8 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final View f12783;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f12784;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Context f12785;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Method f12786;

    public r8(View view, String str) {
        this.f12783 = view;
        this.f12784 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        Method method;
        Method method2 = this.f12786;
        if (method2 == null) {
            View view2 = this.f12783;
            Context context = view2.getContext();
            while (true) {
                String str3 = this.f12784;
                if (context == null) {
                    int id = view2.getId();
                    if (id == -1) {
                        str2 = "";
                    } else {
                        str2 = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    StringBuilder m9758 = vs1.m9758("Could not find method ", str3, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    m9758.append(view2.getClass());
                    m9758.append(str2);
                    throw new IllegalStateException(m9758.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str3, View.class)) != null) {
                        this.f12786 = method;
                        this.f12785 = context;
                        method2 = method;
                        break;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        try {
            method2.invoke(this.f12785, view);
        } catch (IllegalAccessException e) {
            e = e;
            str = "Could not execute non-public method for android:onClick";
            ab2.m3400(str, e);
        } catch (InvocationTargetException e2) {
            e = e2;
            str = "Could not execute method for android:onClick";
            ab2.m3400(str, e);
        }
    }
}
