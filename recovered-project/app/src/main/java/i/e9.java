package i;

import com.aspsine.multithreaddownload.WebArchive;
import idm.internet.download.manager.Archive;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e9 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Archive f4928;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4929;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ WebArchive f4930;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f4931;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f4932;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e9(Archive archive, mi1 mi1Var, WebArchive webArchive, int i2, mi1 mi1Var2, int i3) {
        super(mi1Var);
        this.f4929 = i3;
        this.f4928 = archive;
        this.f4930 = webArchive;
        this.f4932 = i2;
        this.f4931 = mi1Var2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f4929;
        WebArchive webArchive = this.f4930;
        try {
            if (i2 != 0) {
                String path = webArchive.getPath();
                Archive archive = this.f4928;
                Archive.m10478(archive, path);
                Archive.m10478(archive, webArchive.getIcon_path());
                mz m9257 = t80.m9252().m9257();
                int id = webArchive.getId();
                om2 om2Var = (om2) m9257.f9939;
                om2Var.getClass();
                ((cz) om2Var.f10826).getWritableDatabase().execSQL("delete from saved_pages where _id = ?", new Object[]{Integer.valueOf(id)});
            } else {
                mz m92572 = t80.m9252().m9257();
                int id2 = webArchive.getId();
                String title = webArchive.getTitle();
                om2 om2Var2 = (om2) m92572.f9939;
                om2Var2.getClass();
                ((cz) om2Var2.f10826).getWritableDatabase().execSQL("update saved_pages set title = ? where _id = ?", new Object[]{title, Integer.valueOf(id2)});
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        int i2 = this.f4929;
        mi1 mi1Var = this.f4931;
        int i3 = this.f4932;
        k9 k9Var = this.f4928.f17560;
        if (i2 != 0) {
            ((ArrayList) k9Var.f8276).remove(i3);
            k9Var.notifyItemRemoved(i3);
        } else {
            k9Var.notifyItemChanged(i3);
        }
        mi1Var.dismiss();
    }
}
