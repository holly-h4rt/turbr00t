package i;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class oz extends uk2 implements mq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11410;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f11411;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f11412;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oz(Object obj, bx bxVar, int i2) {
        super(1, bxVar);
        this.f11410 = i2;
        this.f11412 = obj;
    }

    @Override // i.mg
    public final bx create(bx bxVar) {
        int i2 = this.f11410;
        Object obj = this.f11412;
        return i2 != 0 ? new oz((h00) obj, bxVar, 1) : new oz((ge2) obj, bxVar, 0);
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        return ((oz) create((bx) obj)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0087, code lost:
    
        if (r0 == r2) goto L33;
     */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2 = this.f11410;
        Object obj2 = this.f11412;
        ux uxVar = ux.f14912;
        int i3 = this.f11411;
        if (i2 == 0) {
            zw2 zw2Var = zw2.f17509;
            if (i3 != 0) {
                if (i3 == 1) {
                    qk0.m8597(obj);
                }
                jk.m6318("call to 'resume' before 'invoke' with coroutine");
            } else {
                qk0.m8597(obj);
                ge2 ge2Var = (ge2) obj2;
                this.f11411 = 1;
                SharedPreferences.Editor edit = ((SharedPreferences) ge2Var.f6149.getValue()).edit();
                Set set = ge2Var.f6150;
                if (set == null) {
                    edit.clear();
                } else {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) ge2Var.f6149.getValue()).getAll().isEmpty()) {
                        Context context = ge2Var.f6154;
                        String str = ge2Var.f6151;
                        if (str != null) {
                            ee2.m5122(context, str);
                        }
                    }
                    if (set != null) {
                        set.clear();
                    }
                } else {
                    vk0.m9708("Unable to delete migrated keys from SharedPreferences.");
                }
            }
            return zw2Var;
        }
        if (i3 == 0) {
            qk0.m8597(obj);
            this.f11411 = 1;
            Object invoke = ((h00) obj2).invoke(this);
            if (invoke != uxVar) {
                return invoke;
            }
            return uxVar;
        }
        if (i3 == 1) {
            qk0.m8597(obj);
            return obj;
        }
        jk.m6318("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
