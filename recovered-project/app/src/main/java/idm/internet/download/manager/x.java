package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.cz;
import i.d43;
import i.kr0;
import i.mi1;
import i.mz;
import i.om2;
import i.zw1;
import idm.internet.download.manager.MainActivity;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Collection f18348;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f18349;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ y f18350;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f18351;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f18352;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f18353;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f18354;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, FragmentActivity fragmentActivity, MaterialEditText materialEditText, MaterialEditText materialEditText2, Collection collection, mi1 mi1Var) {
        super(fragmentActivity);
        this.f18350 = yVar;
        this.f18354 = materialEditText;
        this.f18353 = materialEditText2;
        this.f18348 = collection;
        this.f18349 = mi1Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        Collection<DownloadInfo> collection = this.f18348;
        HashSet hashSet = new HashSet(collection.size());
        for (DownloadInfo downloadInfo : collection) {
            if (downloadInfo.isDecryptionKeyUpdateAllowed()) {
                hashSet.add(downloadInfo.getUUID());
            }
        }
        mz m7342 = mz.m7342(this.f18350.f18359.getActivity());
        String str = this.f18351;
        String str2 = this.f18352;
        om2 om2Var = (om2) m7342.f9939;
        om2Var.getClass();
        if (hashSet.size() <= 0) {
            return null;
        }
        SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
        String upperCase = TextUtils.join("','", hashSet).toUpperCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder();
        sb.append("update threads set m3u8key = ?, m3u8iv = null where upper(tag) in('");
        sb.append(upperCase);
        sb.append("')");
        writableDatabase.execSQL(sb.toString(), new String[]{str});
        sb.setLength(0);
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        writableDatabase.execSQL(zw1.m10438(sb, "update threads set m3u8iv = ? where upper(tag) in('", upperCase, "') and id = 0"), new String[]{str2});
        sb.setLength(0);
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r5) {
        MainActivity.a aVar = this.f18350.f18359;
        d43.m4244(aVar.getActivity(), aVar.getString(R.string.success_action), 1);
        aVar.m10806(false, true);
        super.onPostExecute(r5);
        this.f18349.dismiss();
    }

    @Override // i.xg0
    public final void onPreExecute() {
        super.onPreExecute();
        int i2 = MainActivity.f17890;
        this.f18351 = MyAppCompatActivity.getTrimmedText(this.f18354);
        this.f18352 = MyAppCompatActivity.getTrimmedText(this.f18353);
    }
}
