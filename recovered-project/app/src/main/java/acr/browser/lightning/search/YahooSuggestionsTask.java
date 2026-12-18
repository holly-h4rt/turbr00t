package acr.browser.lightning.search;

import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.utils.FileUtils;
import android.app.Application;
import com.turbr00t.idm.R;
import i.f30;
import java.io.FileInputStream;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class YahooSuggestionsTask extends BaseSuggestionsTask {
    private static final String ENCODING = "UTF-8";

    public YahooSuggestionsTask(String str, Application application, String str2) {
        super(str, application, str2);
    }

    @Override // acr.browser.lightning.search.BaseSuggestionsTask
    public String getEncoding() {
        return ENCODING;
    }

    @Override // acr.browser.lightning.search.BaseSuggestionsTask
    public String getQueryUrl(String str, String str2) {
        return f30.m5292("https://sugg.search.yahoo.com/sg/?output=json&nresults=6&command=", str);
    }

    @Override // acr.browser.lightning.search.BaseSuggestionsTask
    public void parseResults(FileInputStream fileInputStream, List<BookMarkItem> list) {
        JSONObject optJSONObject = new JSONObject(FileUtils.readStringFromFile(fileInputStream, ENCODING)).optJSONObject("gossip");
        if (optJSONObject != null) {
            JSONArray jSONArray = optJSONObject.getJSONArray("results");
            int length = jSONArray.length();
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                Object obj = jSONArray.get(i3);
                if (obj instanceof JSONObject) {
                    String string = ((JSONObject) obj).getString("key");
                    list.add(new BookMarkItem("", this.mSearchSubtitle + " \"" + string + '\"', string, R.drawable.ic_search));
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
