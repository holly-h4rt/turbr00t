package idm.internet.download.manager;

import android.view.View;
import android.view.ViewGroup;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.core.Pair;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.bb1;
import i.c01;
import i.ei1;
import i.g4;
import i.le1;
import i.mz;
import idm.internet.download.manager.MainActivity;
import java.util.Collection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y extends bb1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Collection f18358;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18359;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(MainActivity.a aVar, c01 c01Var, Collection collection) {
        super(c01Var);
        this.f18359 = aVar;
        this.f18358 = collection;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        ThreadInfo m7401;
        Collection collection = this.f18358;
        if (collection.size() != 1 || (m7401 = mz.m7342(this.f18359.getActivity()).m7401(0, ((DownloadInfo) collection.iterator().next()).getUUID())) == null) {
            return null;
        }
        return new Pair(m7401.m2653(), m7401.m2652());
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        Pair pair = (Pair) obj;
        MainActivity.a aVar = this.f18359;
        View inflate = aVar.getLayoutInflater().inflate(R.layout.dialog_update_decryption_key, (ViewGroup) null);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.decryption_key);
        MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.decryption_iv);
        if (pair != null) {
            materialEditText.setText((CharSequence) pair.getKey());
            materialEditText2.setText((CharSequence) pair.getValue());
        }
        new ei1(aVar.getActivity()).autoDismiss(false).canceledOnTouchOutside(false).title(R.string.update_decryption_key).customView(inflate, false).positiveText(aVar.getString(R.string.update)).negativeText(aVar.getString(R.string.action_cancel)).onPositive(new g4(this, materialEditText, materialEditText2, this.f18358, 15)).onNegative(new le1(this, 2)).show();
    }
}
