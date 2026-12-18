package idm.internet.download.manager.adblocker;

import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ManualFilterInfo {

    @md2("b")
    @xh0
    private String filter;

    @md2("a")
    @xh0
    private int id;

    public ManualFilterInfo() {
    }

    public ManualFilterInfo(int i2, String str) {
        this.id = i2;
        this.filter = str;
    }

    public String getFilter() {
        return this.filter;
    }

    public int getId() {
        return this.id;
    }

    public void setFilter(String str) {
        this.filter = str;
    }

    public void setId(int i2) {
        this.id = i2;
    }
}
