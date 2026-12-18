package i;

import android.content.Intent;
import android.net.Uri;
import com.aspsine.multithreaddownload.StringPair;
import idm.internet.download.manager.Archive;
import java.util.ArrayList;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class a9 implements n9 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Archive f2601;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2602;

    public /* synthetic */ a9(Archive archive, int i2) {
        this.f2602 = i2;
        this.f2601 = archive;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f2602;
        Archive archive = this.f2601;
        ArrayList arrayList = (ArrayList) obj;
        if (i2 != 0) {
            int i3 = Archive.f17556;
            archive.startActivityForResult(new Intent(archive.getApplicationContext(), (Class<?>) rz0.m8960(archive.getApplicationContext(), false)).putExtra("reordered", true).addFlags(131072).putExtra("extra_called_from_within_app", true).setData(Uri.parse(((StringPair) arrayList.get(0)).getKey())), R.styleable.AppCompatTheme_windowFixedHeightMajor);
        } else {
            int i4 = Archive.f17556;
            archive.startActivityForResult(new Intent(archive.getApplicationContext(), (Class<?>) rz0.m8960(archive.getApplicationContext(), false)).putExtra("reordered", true).addFlags(131072).putExtra("extra_called_from_within_app", true).putExtra("extra_url_title_list", arrayList), R.styleable.AppCompatTheme_windowFixedHeightMajor);
            archive.f17560.clearSelection();
        }
    }
}
