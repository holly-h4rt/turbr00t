package acr.browser.lightning.utils;

import android.util.Base64;
import i.md2;
import i.p7;
import i.xh0;
import i.y92;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class WebClientFilterInfo {

    @md2("b")
    @xh0
    private String filter;

    @md2("a")
    @xh0
    private int id;

    @md2("c")
    @xh0
    private String resourceType;

    @md2("d")
    @xh0
    private String resourceTypeForDisplay;

    @md2("f")
    @xh0
    private String resourceUrl;

    @md2("e")
    @xh0
    private String sourceUrl;

    public WebClientFilterInfo() {
    }

    public WebClientFilterInfo(int i2, String str, String str2, String str3, String str4, String str5) {
        this.id = i2;
        this.filter = str;
        this.resourceType = str2;
        this.resourceTypeForDisplay = str3;
        this.sourceUrl = str4;
        this.resourceUrl = str5;
    }

    public static WebClientFilterInfo parseFromBase64String(String str) {
        try {
            p7 m8078 = p7.m8078();
            return (WebClientFilterInfo) ((y92) m8078.f11545).m10087(WebClientFilterInfo.class, new String(Base64.decode(str, 2)));
        } catch (Throwable unused) {
            return null;
        }
    }

    public String getFilter() {
        return this.filter;
    }

    public int getId() {
        return this.id;
    }

    public String getResourceType() {
        return this.resourceType;
    }

    public String getResourceTypeForDisplay() {
        return this.resourceTypeForDisplay;
    }

    public String getResourceUrl() {
        return this.resourceUrl;
    }

    public String getSourceUrl() {
        return this.sourceUrl;
    }

    public String toBase64String() {
        return Base64.encodeToString(((y92) p7.m8078().f11545).m10100(this).getBytes(), 2);
    }
}
