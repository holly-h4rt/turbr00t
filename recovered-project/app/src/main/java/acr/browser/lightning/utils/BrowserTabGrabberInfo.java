package acr.browser.lightning.utils;

import acr.browser.lightning.view.LightningView;
import android.content.Context;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import i.d43;
import i.gi1;
import java.util.UUID;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BrowserTabGrabberInfo implements gi1 {
    private boolean current;
    private boolean lazy;
    private int position;
    private LightningView tab;
    private String title;
    private String url;
    private final String uuid = UUID.randomUUID().toString();

    public BrowserTabGrabberInfo(int i2, LightningView lightningView, boolean z, boolean z2, String str, String str2) {
        this.position = i2;
        this.tab = lightningView;
        this.current = z;
        this.lazy = z2;
        this.title = str;
        this.url = str2;
    }

    public int getPosition() {
        return this.position;
    }

    public LightningView getTab() {
        return this.tab;
    }

    @Override // i.gi1
    public CharSequence getText(Context context) {
        boolean m4273 = d43.m4273(this.title, this.url);
        if (!this.current) {
            String valueOf = String.valueOf(this.position);
            String str = this.title;
            return m4273 ? TextUtils.concat(valueOf, ". ", str) : TextUtils.concat(valueOf, ". ", str, "\n", this.url);
        }
        CharSequence m4245 = d43.m4245(context.getString(R.string.current_tab));
        if (m4273) {
            return TextUtils.concat(m4245, "\n", d43.m4327(this.position + ". " + this.title));
        }
        return TextUtils.concat(m4245, "\n", d43.m4327(this.position + ". " + this.title), "\n", this.url);
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUuid() {
        return this.uuid;
    }

    public boolean isCurrent() {
        return this.current;
    }

    public boolean isLazy() {
        return this.lazy;
    }

    public void setCurrent(boolean z) {
        this.current = z;
    }

    public void setLazy(boolean z) {
        this.lazy = z;
    }

    public void setPosition(int i2) {
        this.position = i2;
    }

    public void setTab(LightningView lightningView) {
        this.tab = lightningView;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return TextUtils.concat(this.title, "\n", this.url).toString();
    }
}
