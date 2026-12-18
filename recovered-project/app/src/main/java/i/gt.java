package i;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class gt implements kb2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f6299;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f6300;

    public /* synthetic */ gt(Object obj, int i2) {
        this.f6300 = i2;
        this.f6299 = obj;
    }

    @Override // i.kb2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Bundle mo5700() {
        Bundle lambda$init$0;
        Bundle lambda$attachController$4;
        ut1[] ut1VarArr;
        int i2 = this.f6300;
        Object obj = this.f6299;
        if (i2 == 0) {
            return tt.m9390((tt) obj);
        }
        if (i2 == 1) {
            lambda$init$0 = ((FragmentActivity) obj).lambda$init$0();
            return lambda$init$0;
        }
        if (i2 == 2) {
            lambda$attachController$4 = ((FragmentManager) obj).lambda$attachController$4();
            return lambda$attachController$4;
        }
        rr rrVar = (rr) obj;
        for (Map.Entry entry : kh1.m6544((LinkedHashMap) rrVar.f13006).entrySet()) {
            rrVar.m8891(((zh2) entry.getValue()).m10365(), (String) entry.getKey());
        }
        for (Map.Entry entry2 : kh1.m6544((LinkedHashMap) rrVar.f13005).entrySet()) {
            rrVar.m8891(((kb2) entry2.getValue()).mo5700(), (String) entry2.getKey());
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) rrVar.f13004;
        if (linkedHashMap.isEmpty()) {
            ut1VarArr = new ut1[0];
        } else {
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                arrayList.add(new ut1((String) entry3.getKey(), entry3.getValue()));
            }
            ut1VarArr = (ut1[]) arrayList.toArray(new ut1[0]);
        }
        return gi.m5582((ut1[]) Arrays.copyOf(ut1VarArr, ut1VarArr.length));
    }
}
