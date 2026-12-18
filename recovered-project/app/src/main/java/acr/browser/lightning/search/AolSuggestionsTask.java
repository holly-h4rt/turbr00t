package acr.browser.lightning.search;

import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.utils.FileUtils;
import android.app.Application;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import i.f30;
import java.io.FileInputStream;
import java.io.StringReader;
import java.util.List;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class AolSuggestionsTask extends BaseSuggestionsTask {
    private static final String ENCODING = "UTF-8";

    public AolSuggestionsTask(String str, Application application, String str2) {
        super(str, application, str2);
    }

    @Override // acr.browser.lightning.search.BaseSuggestionsTask
    public String getEncoding() {
        return ENCODING;
    }

    @Override // acr.browser.lightning.search.BaseSuggestionsTask
    public String getQueryUrl(String str, String str2) {
        return f30.m5292("https://search.aol.com/sugg/gossip/gossip-us-ura/?command=", str);
    }

    @Override // acr.browser.lightning.search.BaseSuggestionsTask
    public void parseResults(FileInputStream fileInputStream, List<BookMarkItem> list) {
        NodeList elementsByTagName = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(FileUtils.readStringFromFile(fileInputStream, ENCODING)))).getElementsByTagName("s");
        int length = elementsByTagName.getLength();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            try {
                String nodeValue = elementsByTagName.item(i3).getAttributes().getNamedItem("k").getNodeValue();
                if (TextUtils.isEmpty(nodeValue)) {
                    continue;
                } else {
                    list.add(new BookMarkItem("", this.mSearchSubtitle + " \"" + nodeValue + '\"', nodeValue, R.drawable.ic_search));
                    i2++;
                    if (i2 >= 6) {
                        return;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // acr.browser.lightning.search.BaseSuggestionsTask
    public /* bridge */ /* synthetic */ List run(boolean z) {
        return super.run(z);
    }
}
