package i;

import acr.browser.lightning.activity.ObjectCrudActivity;
import acr.browser.lightning.activity.WebsiteSettingsListActivity;
import acr.browser.lightning.utils.App;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.aspsine.multithreaddownload.core.ObjectCrudInfo;
import com.aspsine.multithreaddownload.util.Credential;
import com.aspsine.multithreaddownload.util.DomainPartLimit;
import com.aspsine.multithreaddownload.util.WebsiteLimit;
import java.util.Comparator;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class z3 implements Comparator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17105;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AlphanumComparator f17106;

    public /* synthetic */ z3(int i2, AlphanumComparator alphanumComparator) {
        this.f17105 = i2;
        this.f17106 = alphanumComparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String domain;
        String domain2;
        String domain3;
        String domain4;
        int lambda$doInBackground$0;
        int lambda$add$0;
        int i2 = this.f17105;
        AlphanumComparator alphanumComparator = this.f17106;
        try {
            switch (i2) {
                case 0:
                    domain = ((WebsiteSettingsInfo) obj).getDomain();
                    domain2 = ((WebsiteSettingsInfo) obj2).getDomain();
                    return alphanumComparator.compare(domain, domain2);
                case 1:
                    DomainPartLimit domainPartLimit = (DomainPartLimit) obj2;
                    domain3 = ((DomainPartLimit) obj).getDomain();
                    domain4 = domainPartLimit.getDomain();
                    break;
                case 2:
                    domain = ((App) obj).getAppName();
                    domain2 = ((App) obj2).getAppName();
                    return alphanumComparator.compare(domain, domain2);
                case 3:
                    lg1 lg1Var = (lg1) obj2;
                    domain3 = ((lg1) obj).f8974;
                    domain4 = lg1Var.f8974;
                    break;
                case 4:
                    return ObjectCrudActivity.Adapter.m672(alphanumComparator, (ObjectCrudInfo) obj, (ObjectCrudInfo) obj2);
                case 5:
                    Credential credential = (Credential) obj2;
                    domain3 = ((Credential) obj).getDomain();
                    domain4 = credential.getDomain();
                    break;
                case 6:
                    WebsiteLimit websiteLimit = (WebsiteLimit) obj2;
                    domain3 = ((WebsiteLimit) obj).getDomain();
                    domain4 = websiteLimit.getDomain();
                    break;
                case 7:
                    lambda$doInBackground$0 = WebsiteSettingsListActivity.GetData.lambda$doInBackground$0(alphanumComparator, (WebsiteSettingsInfo) obj, (WebsiteSettingsInfo) obj2);
                    return lambda$doInBackground$0;
                default:
                    lambda$add$0 = WebsiteSettingsListActivity.SiteAdapter.lambda$add$0(alphanumComparator, (WebsiteSettingsInfo) obj, (WebsiteSettingsInfo) obj2);
                    return lambda$add$0;
            }
            return alphanumComparator.compare(domain3, domain4);
        } catch (Exception unused) {
            return 0;
        }
    }
}
