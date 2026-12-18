package i;

import android.content.SharedPreferences;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonGroup;
import idm.internet.download.manager.userscript.UserScript;
import java.util.Comparator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class uh1 implements Comparator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14697;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f14698;

    public /* synthetic */ uh1(Object obj, int i2) {
        this.f14697 = i2;
        this.f14698 = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int lambda$new$0;
        int i2 = this.f14697;
        Object obj3 = this.f14698;
        if (i2 == 0) {
            lambda$new$0 = ((MaterialButtonGroup) obj3).lambda$new$0((MaterialButton) obj, (MaterialButton) obj2);
            return lambda$new$0;
        }
        if (i2 != 1) {
            return ((t42) obj3).compare((String) ((Map.Entry) obj).getKey(), (String) ((Map.Entry) obj2).getKey());
        }
        SharedPreferences sharedPreferences = (SharedPreferences) obj3;
        return Long.compare(sharedPreferences.getLong(((UserScript) obj).getScriptId(), 0L), sharedPreferences.getLong(((UserScript) obj2).getScriptId(), 0L));
    }
}
