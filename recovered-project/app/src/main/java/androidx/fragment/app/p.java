package androidx.fragment.app;

import androidx.fragment.app.FragmentManager;
import i.u2;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class p implements u2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ FragmentManager f1167;

    public p(FragmentManager fragmentManager) {
        this.f1167 = fragmentManager;
    }

    @Override // i.u2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo2314(Object obj) {
        w wVar;
        Map map = (Map) obj;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            iArr[i2] = ((Boolean) arrayList.get(i2)).booleanValue() ? 0 : -1;
        }
        FragmentManager fragmentManager = this.f1167;
        FragmentManager.LaunchedFragmentInfo pollFirst = fragmentManager.mLaunchedFragments.pollFirst();
        if (pollFirst != null) {
            String str = pollFirst.f1113;
            int i3 = pollFirst.f1114;
            wVar = fragmentManager.mFragmentStore;
            Fragment m2342 = wVar.m2342(str);
            if (m2342 != null) {
                m2342.onRequestPermissionsResult(i3, strArr, iArr);
            }
        }
    }
}
