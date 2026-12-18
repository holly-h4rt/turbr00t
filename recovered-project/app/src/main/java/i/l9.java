package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import com.aspsine.multithreaddownload.WebArchive;
import idm.internet.download.manager.Archive;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l9 extends xg0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8871;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MyAppCompatActivity f8872;

    public /* synthetic */ l9(MyAppCompatActivity myAppCompatActivity, int i2) {
        this.f8871 = i2;
        this.f8872 = myAppCompatActivity;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        if (this.f8871 != 0) {
            return k13.m6389(((UserScriptListActivity) this.f8872).getApplicationContext()).m6421();
        }
        ArrayList m7397 = t80.m9252().m9257().m7397();
        Iterator it = m7397.iterator();
        while (it.hasNext()) {
            ((WebArchive) it.next()).decodeIcon();
        }
        return m7397;
    }

    @Override // i.xg0
    public void onError(Throwable th) {
        if (this.f8871 != 1) {
            super.onError(th);
        } else {
            d43.m4243((UserScriptListActivity) this.f8872, th);
        }
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        int i2 = this.f8871;
        MyAppCompatActivity myAppCompatActivity = this.f8872;
        List list = (List) obj;
        if (i2 != 0) {
            ArrayList arrayList = ((UserScriptListActivity) myAppCompatActivity).f18280;
            arrayList.clear();
            if (list != null) {
                arrayList.addAll(list);
                return;
            }
            return;
        }
        Archive archive = (Archive) myAppCompatActivity;
        archive.f17559.setVisibility(8);
        k9 k9Var = archive.f17560;
        ArrayList arrayList2 = (ArrayList) k9Var.f8276;
        int size = arrayList2.size();
        arrayList2.clear();
        ((LinkedHashMap) k9Var.f8278).clear();
        if (size > 0) {
            k9Var.notifyItemRangeRemoved(0, size);
        }
        Archive.m10477((Archive) k9Var.f8277);
        k9 k9Var2 = archive.f17560;
        ArrayList arrayList3 = (ArrayList) k9Var2.f8276;
        if (list != null && list.size() > 0) {
            int size2 = arrayList3.size();
            arrayList3.addAll(list);
            k9Var2.notifyItemRangeInserted(size2, list.size());
        }
        MyAppCompatActivity.setVisibility(archive.f17561, ((ArrayList) archive.f17560.f8276).size() == 0 ? 0 : 8);
    }

    @Override // i.xg0
    public void onPreExecute() {
        if (this.f8871 != 0) {
            super.onPreExecute();
            return;
        }
        Archive archive = (Archive) this.f8872;
        archive.f17559.setVisibility(0);
        archive.f17561.setVisibility(8);
        k9 k9Var = archive.f17560;
        ArrayList arrayList = (ArrayList) k9Var.f8276;
        int size = arrayList.size();
        arrayList.clear();
        ((LinkedHashMap) k9Var.f8278).clear();
        if (size > 0) {
            k9Var.notifyItemRangeRemoved(0, size);
        }
        Archive.m10477((Archive) k9Var.f8277);
    }
}
