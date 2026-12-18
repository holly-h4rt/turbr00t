package acr.browser.lightning.search;

import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.utils.FileUtils;
import android.app.Application;
import com.turbr00t.idm.R;
import i.d43;
import java.io.FileInputStream;
import java.util.List;
import org.json.JSONArray;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class YahooJapanSuggestionsTask extends BaseSuggestionsTask {
    private static final String ENCODING = "UTF-8";

    public YahooJapanSuggestionsTask(String str, Application application, String str2) {
        super(str, application, str2);
    }

    @Override // acr.browser.lightning.search.BaseSuggestionsTask
    public String getEncoding() {
        return ENCODING;
    }

    @Override // acr.browser.lightning.search.BaseSuggestionsTask
    public String getQueryUrl(String str, String str2) {
        return "https://search.yahooapis.jp/AssistSearchService/V2/webassistSearch?appid=" + d43.m4567(d43.f4112).f11386 + "&output=json&p=" + str + "&results=6";
    }

    @Override // acr.browser.lightning.search.BaseSuggestionsTask
    public void parseResults(FileInputStream fileInputStream, List<BookMarkItem> list) {
        JSONArray jSONArray = new JSONArray(FileUtils.readStringFromFile(fileInputStream, ENCODING));
        Object obj = jSONArray.length() > 1 ? jSONArray.get(1) : null;
        if (obj instanceof JSONArray) {
            JSONArray jSONArray2 = (JSONArray) obj;
            int length = jSONArray2.length();
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                Object obj2 = jSONArray2.get(i3);
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    list.add(new BookMarkItem("", this.mSearchSubtitle + " \"" + str + '\"', str, R.drawable.ic_search));
                    i2++;
                    if (i2 >= 6) {
                        return;
                    }
                }
            }
        }
    }

    @Override // acr.browser.lightning.search.BaseSuggestionsTask
    public /* bridge */ /* synthetic */ List run(boolean z) {
        return super.run(z);
    }
}
