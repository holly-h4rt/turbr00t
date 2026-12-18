package acr.browser.lightning.search;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.database.BookMarkItem;
import android.app.Application;
import android.content.Context;
import com.turbr00t.idm.R;
import i.n9;
import i.x31;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SuggestionsManager {
    private static final ExecutorService JS_AUTO_SUGGESTION = Executors.newSingleThreadExecutor();
    private static final AtomicBoolean sIsTaskExecuting = new AtomicBoolean(false);

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Source {
        GOOGLE,
        DUCK,
        BAIDU,
        YAHOO,
        YAHOO_JAPAN,
        AOL,
        BRAVE
    }

    public static List<BookMarkItem> getNetworkSuggestions(String str, Context context, Source source, boolean z) {
        BaseSuggestionsTask googleSuggestionsTask;
        List run;
        Application application = BrowserApp.get(context);
        AtomicBoolean atomicBoolean = sIsTaskExecuting;
        atomicBoolean.set(true);
        try {
            switch (source) {
                case GOOGLE:
                    googleSuggestionsTask = new GoogleSuggestionsTask(str, application, context.getString(R.string.suggestion));
                    run = googleSuggestionsTask.run(z);
                    break;
                case DUCK:
                    googleSuggestionsTask = new DuckSuggestionsTask(str, application, context.getString(R.string.suggestion));
                    run = googleSuggestionsTask.run(z);
                    break;
                case BAIDU:
                    googleSuggestionsTask = new BaiduSuggestionsTask(str, application, context.getString(R.string.suggestion));
                    run = googleSuggestionsTask.run(z);
                    break;
                case YAHOO:
                    run = new YahooSuggestionsTask(str, application, context.getString(R.string.suggestion)).run(z);
                    break;
                case YAHOO_JAPAN:
                    run = new YahooJapanSuggestionsTask(str, application, context.getString(R.string.suggestion)).run(z);
                    break;
                case AOL:
                    run = new AolSuggestionsTask(str, application, context.getString(R.string.suggestion)).run(z);
                    break;
                case BRAVE:
                    run = new BraveSearchSuggestionsTask(str, application, context.getString(R.string.suggestion)).run(z);
                    break;
                default:
                    run = new ArrayList(0);
                    break;
            }
            atomicBoolean.set(false);
            return run;
        } catch (Throwable th) {
            sIsTaskExecuting.set(false);
            throw th;
        }
    }

    public static void getNetworkSuggestionsTextOnly(String str, Context context, Source source, boolean z, n9 n9Var) {
        JS_AUTO_SUGGESTION.execute(new x31(str, context, source, z, n9Var));
    }

    public static boolean isRequestInProgress() {
        return sIsTaskExecuting.get();
    }

    public static /* synthetic */ void lambda$getNetworkSuggestionsTextOnly$0(String str, Context context, Source source, boolean z, n9 n9Var) {
        try {
            List<BookMarkItem> networkSuggestions = getNetworkSuggestions(str, context, source, z);
            ArrayList arrayList = new ArrayList(networkSuggestions.size());
            Iterator<BookMarkItem> it = networkSuggestions.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getTitle());
            }
            n9Var.mo1159(arrayList);
        } catch (Throwable unused) {
        }
    }
}
