package i;

import acr.browser.lightning.activity.BrowserHistoryActivity;
import acr.browser.lightning.database.HistoryRecord;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import java.util.Comparator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class xk implements Comparator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16312;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AlphanumComparator f16313;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ xg0 f16314;

    public /* synthetic */ xk(xg0 xg0Var, AlphanumComparator alphanumComparator, int i2) {
        this.f16312 = i2;
        this.f16314 = xg0Var;
        this.f16313 = alphanumComparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int lambda$doInBackground$0;
        long j;
        long j2;
        String str;
        String str2;
        long j3;
        long j4;
        int i2 = this.f16312;
        AlphanumComparator alphanumComparator = this.f16313;
        xg0 xg0Var = this.f16314;
        if (i2 == 0) {
            lambda$doInBackground$0 = ((BrowserHistoryActivity.LoadDataTask) xg0Var).lambda$doInBackground$0(alphanumComparator, (HistoryRecord) obj, (HistoryRecord) obj2);
            return lambda$doInBackground$0;
        }
        dn0 dn0Var = (dn0) obj;
        dn0 dn0Var2 = (dn0) obj2;
        int i3 = ((jn0) xg0Var).f7928;
        if (i3 != 1) {
            if (i3 == 2) {
                str = dn0Var2.f4544;
                str2 = dn0Var.f4544;
            } else {
                if (i3 != 3) {
                    if (i3 == 4) {
                        j3 = dn0Var2.f4541;
                        j4 = dn0Var.f4541;
                    } else if (i3 != 5) {
                        j3 = dn0Var2.f4542;
                        j4 = dn0Var.f4542;
                    } else {
                        j = dn0Var.f4541;
                        j2 = dn0Var2.f4541;
                    }
                    return Long.compare(j3, j4);
                }
                str = dn0Var.f4544;
                str2 = dn0Var2.f4544;
            }
            return alphanumComparator.compare(str, str2);
        }
        j = dn0Var.f4542;
        j2 = dn0Var2.f4542;
        return Long.compare(j, j2);
    }
}
