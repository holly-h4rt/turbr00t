package i;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class e40 implements n9 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ TextView f4835;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ boolean f4836;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ lr2 f4837;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ Activity f4838;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f4839;

    public /* synthetic */ e40(Activity activity, lr2 lr2Var, DownloadInfo downloadInfo, boolean z, TextView textView) {
        this.f4838 = activity;
        this.f4837 = lr2Var;
        this.f4839 = downloadInfo;
        this.f4836 = z;
        this.f4835 = textView;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        List list = (List) obj;
        if (list == null || list.size() <= 0) {
            return;
        }
        Activity activity = this.f4838;
        View inflate = activity.getLayoutInflater().inflate(R.layout.torrent_file_selection_dialog, (ViewGroup) null, false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.list);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.cbSelectAll);
        CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.cbFolderView);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.search);
        TextView textView = (TextView) inflate.findViewById(R.id.noRecords);
        textView.setTextColor(d43.m4483(activity));
        lr2 lr2Var = this.f4837;
        DownloadInfo downloadInfo = this.f4839;
        ur2 ur2Var = new ur2(list, materialEditText, textView, lr2Var, downloadInfo);
        if (this.f4836) {
            checkBox2.setChecked(true);
            ur2Var.f14833 = true;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(ur2Var);
        checkBox.setOnClickListener(new r60(7, ur2Var, checkBox));
        materialEditText.addTextChangedListener(new bb(materialEditText, ur2Var));
        new ei1(activity).canceledOnTouchOutside(false).autoDismiss(false).title(activity.getString(R.string.select_files) + "!").customView(inflate, false).onPositive(new g4(activity, ur2Var, downloadInfo, lr2Var, 10, false)).showListener(new k(checkBox2, ur2Var, activity, 1)).onNegative(new mw(19)).dismissListener(new z50(downloadInfo, this.f4835, activity, 1)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).show();
    }
}
