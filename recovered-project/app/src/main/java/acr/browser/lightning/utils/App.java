package acr.browser.lightning.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import i.n01;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class App implements n01 {
    private final String appName;
    private final String className;
    private final Drawable icon;
    private final String packageName;
    private boolean selected;

    public App(String str, String str2, String str3, Drawable drawable) {
        this.packageName = str;
        this.className = str2;
        this.icon = drawable;
        this.appName = str3;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getClassName() {
        return this.className;
    }

    public Drawable getIcon() {
        return this.icon;
    }

    @Override // i.n01
    public Bitmap getIconBitmap() {
        return null;
    }

    @Override // i.n01
    public Drawable getIconDrawable() {
        return this.icon;
    }

    @Override // i.n01
    public CharSequence getName() {
        return this.appName;
    }

    public String getPackageName() {
        return this.packageName;
    }

    @Override // i.n01
    public CharSequence getSubName() {
        return this.packageName;
    }

    @Override // i.n01
    public boolean isMatch(Pattern pattern) {
        if (pattern == null) {
            return true;
        }
        if (TextUtils.isEmpty(this.packageName) || !pattern.matcher(this.packageName).find()) {
            return !TextUtils.isEmpty(this.appName) && pattern.matcher(this.appName).find();
        }
        return true;
    }

    @Override // i.n01
    public boolean isSelected() {
        return this.selected;
    }

    @Override // i.n01
    public void setSelected(boolean z) {
        this.selected = z;
    }
}
