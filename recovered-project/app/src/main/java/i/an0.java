package i;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.FolderPicker;
import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class an0 implements AdapterView.OnItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ FolderPicker f2792;

    public an0(FolderPicker folderPicker) {
        this.f2792 = folderPicker;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        CharSequence text;
        FolderPicker folderPicker = this.f2792;
        folderPicker.f17818++;
        TextView textView = (TextView) view.findViewById(R.id.folderName);
        if (textView == null || (text = textView.getText()) == null || text.length() <= 0) {
            return;
        }
        boolean equals = text.equals("../");
        String str = folderPicker.f17797;
        if (equals) {
            if (str.contains("/")) {
                String str2 = folderPicker.f17797;
                String substring = str2.substring(0, str2.lastIndexOf(47));
                folderPicker.f17797 = substring;
                if (substring.length() == 0) {
                    folderPicker.f17797 = "/";
                }
                folderPicker.m10724(folderPicker.f17797, true);
                return;
            }
            return;
        }
        StringBuilder m10436 = zw1.m10436(str);
        m10436.append(folderPicker.f17797.endsWith("/") ? "" : "/");
        m10436.append((Object) text);
        String sb = m10436.toString();
        if (!((en0) folderPicker.f17792.getItem(i2)).f5150) {
            folderPicker.f17797 = sb;
            folderPicker.m10724(sb, false);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("result", sb);
        if (d43.m4749(folderPicker.f17802)) {
            Serializable serializable = folderPicker.f17803;
            if (serializable != null) {
                intent.putExtra("extra_return_object", serializable);
            }
        } else {
            intent.putExtra("extra_data", folderPicker.f17802);
        }
        folderPicker.m10722(intent);
    }
}
