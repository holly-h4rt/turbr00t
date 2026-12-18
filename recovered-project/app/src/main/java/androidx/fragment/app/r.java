package androidx.fragment.app;

import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentManager;
import i.u2;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class r implements u2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ FragmentManager f1169;

    public r(FragmentManager fragmentManager) {
        this.f1169 = fragmentManager;
    }

    @Override // i.u2
    /* renamed from: ۦۖ۫ */
    public final void mo2314(Object obj) {
        w wVar;
        ActivityResult activityResult = (ActivityResult) obj;
        FragmentManager fragmentManager = this.f1169;
        FragmentManager.LaunchedFragmentInfo pollFirst = fragmentManager.mLaunchedFragments.pollFirst();
        if (pollFirst != null) {
            String str = pollFirst.f1113;
            int i2 = pollFirst.f1114;
            wVar = fragmentManager.mFragmentStore;
            Fragment m2342 = wVar.m2342(str);
            if (m2342 != null) {
                m2342.onActivityResult(i2, activityResult.f581, activityResult.f582);
            }
        }
    }
}
