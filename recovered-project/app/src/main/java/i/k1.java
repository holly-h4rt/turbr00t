package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.BrowserHistoryActivity;
import acr.browser.lightning.database.passwords.PasswordDatabase;
import acr.browser.lightning.database.passwords.PasswordEntry;
import acr.browser.lightning.fragment.AccessibilitySettingsFragment;
import acr.browser.lightning.utils.BrowserTabGrabberInfo;
import acr.browser.lightning.view.IDMMenuItem;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.aspsine.multithreaddownload.core.Pair;
import com.aspsine.multithreaddownload.core.ToolbarMenuInfo;
import java.io.File;
import java.util.Comparator;
import org.jsoup.nodes.Entities;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class k1 implements Comparator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8096;

    public /* synthetic */ k1(int i2) {
        this.f8096 = i2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0007. Please report as an issue. */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int lambda$remove$0;
        String m4429;
        String m44292;
        long j;
        long j2;
        int lambda$showMenuItem$30;
        int lambda$openAllPageSources$74;
        int lambda$openGrabber$130;
        int lambda$remove$02;
        long j3;
        long j4;
        AlphanumComparator alphanumComparator;
        String str;
        String str2;
        ck1 ck1Var;
        ck1 ck1Var2;
        AlphanumComparator alphanumComparator2;
        String str3;
        String str4;
        hk1 hk1Var;
        hk1 hk1Var2;
        switch (this.f8096) {
            case 0:
                return AccessibilitySettingsFragment.m1547((Integer) obj, (Integer) obj2);
            case 1:
                return AccessibilitySettingsFragment.m1542((ToolbarMenuInfo) obj, (ToolbarMenuInfo) obj2);
            case 2:
                lambda$remove$0 = AdblockerSourceManagementActivity.AdblockerSourceListAdapter.lambda$remove$0((Pair) obj, (Pair) obj2);
                return lambda$remove$0;
            case 3:
                return ((File) obj).getName().compareTo(((File) obj2).getName());
            case 4:
                m4429 = d43.m4429(((mc) obj).f9549, "");
                m44292 = d43.m4429(((mc) obj2).f9549, "");
                return m4429.compareToIgnoreCase(m44292);
            case 5:
                m4429 = d43.m4429(((mc) obj2).f9549, "");
                m44292 = d43.m4429(((mc) obj).f9549, "");
                return m4429.compareToIgnoreCase(m44292);
            case 6:
                j = ((mc) obj2).f9550;
                j2 = ((mc) obj).f9550;
                return Long.compare(j, j2);
            case 7:
                j = ((mc) obj2).f9547;
                j2 = ((mc) obj).f9547;
                return Long.compare(j, j2);
            case 8:
                lambda$showMenuItem$30 = BrowserActivity.lambda$showMenuItem$30((IDMMenuItem) obj, (IDMMenuItem) obj2);
                return lambda$showMenuItem$30;
            case 9:
                return ((String) obj).compareToIgnoreCase((String) obj2);
            case 10:
                lambda$openAllPageSources$74 = BrowserActivity.lambda$openAllPageSources$74((BrowserTabGrabberInfo) obj, (BrowserTabGrabberInfo) obj2);
                return lambda$openAllPageSources$74;
            case 11:
                lambda$openGrabber$130 = BrowserActivity.lambda$openGrabber$130((BrowserTabGrabberInfo) obj, (BrowserTabGrabberInfo) obj2);
                return lambda$openGrabber$130;
            case 12:
                lambda$remove$02 = BrowserHistoryActivity.HistoryAdapter.lambda$remove$0((Integer) obj, (Integer) obj2);
                return lambda$remove$02;
            case 13:
                return d43.m4389(d43.m4429(((oc2) obj).f10658), d43.m4429(((oc2) obj2).f10658));
            case 14:
                Entities.EscapeMode escapeMode = Entities.EscapeMode.base;
                return ((String) obj2).length() - ((String) obj).length();
            case 15:
                j3 = ((cj0) obj).f3744;
                j4 = ((cj0) obj2).f3744;
                return Long.compare(j3, j4);
            case 16:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                int length = bArr.length;
                int length2 = bArr2.length;
                if (length != length2) {
                    return length - length2;
                }
                for (int i2 = 0; i2 < length; i2++) {
                    byte b = bArr[i2];
                    byte b2 = bArr2[i2];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 17:
            case 20:
                j3 = ((ToolbarMenuInfo) obj).getOrderId();
                j4 = ((ToolbarMenuInfo) obj2).getOrderId();
                return Long.compare(j3, j4);
            case 18:
                j3 = ((Long) obj).longValue();
                j4 = ((Long) obj2).longValue();
                return Long.compare(j3, j4);
            case 19:
                qz0 qz0Var = (qz0) obj;
                qz0 qz0Var2 = (qz0) obj2;
                boolean z = qz0Var.f12612;
                if (z != qz0Var2.f12612) {
                    return z ? -1 : 1;
                }
                int compare = Integer.compare(qz0Var2.f12610, qz0Var.f12610);
                return compare == 0 ? Integer.compare(qz0Var.f12611, qz0Var2.f12611) : compare;
            case 21:
                alphanumComparator = jk1.f7859;
                str = ((ck1) obj2).f3762;
                str2 = ((ck1) obj).f3762;
                return alphanumComparator.compare(str, str2);
            case 22:
                ck1Var = (ck1) obj;
                ck1Var2 = (ck1) obj2;
                alphanumComparator2 = jk1.f7859;
                str3 = ck1Var.f3762;
                str4 = ck1Var2.f3762;
                return alphanumComparator2.compare(str3, str4);
            case 23:
                ck1Var = (ck1) obj;
                ck1Var2 = (ck1) obj2;
                int compare2 = Long.compare(ck1Var2.m4010(true), ck1Var.m4010(true));
                if (compare2 != 0) {
                    return compare2;
                }
                alphanumComparator2 = jk1.f7859;
                str3 = ck1Var.f3762;
                str4 = ck1Var2.f3762;
                return alphanumComparator2.compare(str3, str4);
            case 24:
                ck1Var = (ck1) obj;
                ck1Var2 = (ck1) obj2;
                int compare3 = Long.compare(ck1Var.m4010(true), ck1Var2.m4010(true));
                if (compare3 != 0) {
                    return compare3;
                }
                alphanumComparator2 = jk1.f7859;
                str3 = ck1Var.f3762;
                str4 = ck1Var2.f3762;
                return alphanumComparator2.compare(str3, str4);
            case 25:
                alphanumComparator = jk1.f7859;
                str = ((hk1) obj2).f6686;
                str2 = ((hk1) obj).f6686;
                return alphanumComparator.compare(str, str2);
            case 26:
                hk1Var = (hk1) obj;
                hk1Var2 = (hk1) obj2;
                alphanumComparator2 = jk1.f7859;
                str3 = hk1Var.f6686;
                str4 = hk1Var2.f6686;
                return alphanumComparator2.compare(str3, str4);
            case 27:
                hk1Var = (hk1) obj;
                hk1Var2 = (hk1) obj2;
                int compare4 = Long.compare(hk1Var2.f6687, hk1Var.f6687);
                if (compare4 != 0) {
                    return compare4;
                }
                alphanumComparator2 = jk1.f7859;
                str3 = hk1Var.f6686;
                str4 = hk1Var2.f6686;
                return alphanumComparator2.compare(str3, str4);
            case 28:
                hk1Var = (hk1) obj;
                hk1Var2 = (hk1) obj2;
                int compare5 = Long.compare(hk1Var.f6687, hk1Var2.f6687);
                if (compare5 != 0) {
                    return compare5;
                }
                alphanumComparator2 = jk1.f7859;
                str3 = hk1Var.f6686;
                str4 = hk1Var2.f6686;
                return alphanumComparator2.compare(str3, str4);
            default:
                return PasswordDatabase.m1433((PasswordEntry) obj, (PasswordEntry) obj2);
        }
    }
}
