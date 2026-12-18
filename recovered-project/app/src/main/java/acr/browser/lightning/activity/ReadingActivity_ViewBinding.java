package acr.browser.lightning.activity;

import acr.browser.lightning.view.SearchActionView;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.turbr00t.idm.R;
import i.jk;
import idm.internet.download.manager.MyToolbar;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ReadingActivity_ViewBinding implements Unbinder {
    private ReadingActivity target;

    public ReadingActivity_ViewBinding(ReadingActivity readingActivity) {
        this(readingActivity, readingActivity.getWindow().getDecorView());
    }

    public ReadingActivity_ViewBinding(ReadingActivity readingActivity, View view) {
        this.target = readingActivity;
        readingActivity.toolbar = (MyToolbar) Utils.findRequiredViewAsType(view, R.id.toolbar, "field 'toolbar'", MyToolbar.class);
        readingActivity.searchActionView = (SearchActionView) Utils.findRequiredViewAsType(view, R.id.search_actionview, "field 'searchActionView'", SearchActionView.class);
        readingActivity.scrollView = (NestedScrollView) Utils.findRequiredViewAsType(view, R.id.scrollView, "field 'scrollView'", NestedScrollView.class);
        readingActivity.mBody = (TextView) Utils.findRequiredViewAsType(view, R.id.textViewBody, "field 'mBody'", TextView.class);
    }

    @Override // butterknife.Unbinder
    public void unbind() {
        ReadingActivity readingActivity = this.target;
        if (readingActivity == null) {
            jk.m6318("Bindings already cleared.");
            return;
        }
        this.target = null;
        readingActivity.toolbar = null;
        readingActivity.searchActionView = null;
        readingActivity.scrollView = null;
        readingActivity.mBody = null;
    }
}
