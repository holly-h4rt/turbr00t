package i;

import acr.browser.lightning.dialog.ReorderableSelectableMenuDialog;
import acr.browser.lightning.view.IDMMenuItem;
import android.net.Uri;
import idm.internet.download.manager.userscript.Resource;
import idm.internet.download.manager.userscript.UserScript;
import java.util.Comparator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class t42 implements Comparator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13810;

    public /* synthetic */ t42(int i2) {
        this.f13810 = i2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0005. Please report as an issue. */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int lambda$show$1;
        jg2 jg2Var;
        jg2 jg2Var2;
        int m4042;
        int m40422;
        int i2;
        int i3 = 0;
        switch (this.f13810) {
            case 0:
                lambda$show$1 = ReorderableSelectableMenuDialog.lambda$show$1((IDMMenuItem) obj, (IDMMenuItem) obj2);
                return lambda$show$1;
            case 1:
                jg2 jg2Var3 = (jg2) obj;
                jg2Var = (jg2) obj2;
                int compare = Integer.compare(jg2Var.f7806, jg2Var3.f7806);
                if (compare != 0) {
                    return compare;
                }
                int compareTo = jg2Var3.f7808.compareTo(jg2Var.f7808);
                if (compareTo != 0) {
                    return compareTo;
                }
                jg2Var2 = jg2Var3;
                return jg2Var2.f7805.compareTo(jg2Var.f7805);
            case 2:
                jg2Var = (jg2) obj;
                jg2Var2 = (jg2) obj2;
                int compare2 = Integer.compare(jg2Var2.f7807, jg2Var.f7807);
                if (compare2 != 0) {
                    return compare2;
                }
                int compareTo2 = jg2Var2.f7808.compareTo(jg2Var.f7808);
                if (compareTo2 != 0) {
                    return compareTo2;
                }
                return jg2Var2.f7805.compareTo(jg2Var.f7805);
            case 3:
                return Long.compare(((bh2) obj).f3269, ((bh2) obj2).f3269);
            case 4:
                return ((Double) obj).compareTo((Double) obj2);
            case 5:
                m4042 = ((cp1) obj).m4042();
                m40422 = ((cp1) obj2).m4042();
                return Integer.compare(m4042, m40422);
            case 6:
                String str = (String) obj;
                String str2 = (String) obj2;
                int compare3 = Integer.compare(str2.length(), str.length());
                return compare3 == 0 ? str.compareTo(str2) : compare3;
            case 7:
                UserScript userScript = (UserScript) obj;
                UserScript userScript2 = (UserScript) obj2;
                String m4429 = d43.m4429(userScript.getName(), "");
                String m44292 = d43.m4429(userScript2.getName(), "");
                Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                int compare4 = comparator.compare(m4429, m44292);
                return compare4 != 0 ? compare4 : comparator.compare(userScript.getScriptId(), userScript2.getScriptId());
            case 8:
                m4042 = ((Resource) obj).getOrder();
                m40422 = ((Resource) obj2).getOrder();
                return Integer.compare(m4042, m40422);
            case 9:
                boolean m6968 = lx0.m6968((Uri) obj);
                if (m6968 != lx0.m6968((Uri) obj2)) {
                    if (m6968) {
                        return -1;
                    }
                    return 1;
                }
                return 0;
            case 10:
                return ((String) obj2).length() - ((String) obj).length();
            default:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                if (str3 == null) {
                    if (str4 != null) {
                        return -1;
                    }
                    return 0;
                }
                if (str4 != null) {
                    try {
                        i2 = d43.m4251(str3, "/").split("/").length;
                        try {
                            i3 = d43.m4251(str4, "/").split("/").length;
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        i2 = 0;
                    }
                    return i3 - i2;
                }
                return 1;
        }
    }
}
