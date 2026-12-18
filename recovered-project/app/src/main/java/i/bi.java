package i;

import acr.browser.lightning.database.BookmarkManager;
import android.content.Context;
import android.net.Uri;
import androidx.work.impl.WorkDatabase;
import idm.internet.download.manager.MainActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class bi implements Callable {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Object f3270;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f3271;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f3272;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f3273;

    public /* synthetic */ bi(Object obj, Object obj2, Object obj3, int i2) {
        this.f3272 = i2;
        this.f3271 = obj;
        this.f3273 = obj2;
        this.f3270 = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object lambda$restoreBookmarks$1;
        int i2 = this.f3272;
        Object obj = this.f3270;
        Object obj2 = this.f3273;
        Object obj3 = this.f3271;
        if (i2 == 0) {
            lambda$restoreBookmarks$1 = BookmarkManager.lambda$restoreBookmarks$1((Context) obj3, (ArrayList) obj2, (File) obj);
            return lambda$restoreBookmarks$1;
        }
        if (i2 == 1) {
            MainActivity mainActivity = (MainActivity) obj3;
            Uri uri = (Uri) obj2;
            String str = (String) obj;
            int i3 = MainActivity.f17890;
            return uri.getScheme().equalsIgnoreCase("file") ? uri.getPath() : uri.getScheme().equalsIgnoreCase("content") ? lx0.m6951(mainActivity.getApplicationContext(), uri) : str;
        }
        String str2 = (String) obj;
        WorkDatabase workDatabase = ((my1) obj3).f9921;
        pd3 mo2604 = workDatabase.mo2604();
        mo2604.getClass();
        str2.getClass();
        ((ArrayList) obj2).addAll((List) lt2.m6906(mo2604.f11655, true, false, new y20(str2, 19)));
        return workDatabase.mo2603().m7538(str2);
    }
}
