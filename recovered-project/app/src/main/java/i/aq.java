package i;

import acr.browser.lightning.constant.StartPageNewsStore;
import idm.internet.download.manager.CheckAppVersion;
import java.io.File;
import java.io.FilenameFilter;
import java.io.Serializable;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class aq implements FilenameFilter {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Serializable f2812;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2813;

    public /* synthetic */ aq(int i2, Serializable serializable) {
        this.f2813 = i2;
        this.f2812 = serializable;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        int i2 = this.f2813;
        Serializable serializable = this.f2812;
        if (i2 != 0) {
            return StartPageNewsStore.m1312((String) serializable, file, str);
        }
        Pattern pattern = CheckAppVersion.f17577;
        return ((Pattern) serializable).matcher(str).find();
    }
}
