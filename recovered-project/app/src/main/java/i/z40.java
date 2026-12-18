package i;

import acr.browser.lightning.view.IDMDownloadListener;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class z40 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ TextView f17125;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ View f17126;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Object f17127;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ View f17128;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f17129;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f17130;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f17131;

    public /* synthetic */ z40(MainActivity.a aVar, View view, View view2, CheckBox checkBox, View view3, CheckBox checkBox2) {
        this.f17130 = 2;
        this.f17129 = aVar;
        this.f17131 = view;
        this.f17126 = view2;
        this.f17127 = checkBox;
        this.f17128 = view3;
        this.f17125 = checkBox2;
    }

    public /* synthetic */ z40(Object obj, Object obj2, Object obj3, TextView textView, View view, View view2, int i2) {
        this.f17130 = i2;
        this.f17129 = obj;
        this.f17131 = obj2;
        this.f17127 = obj3;
        this.f17125 = textView;
        this.f17126 = view;
        this.f17128 = view2;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i2 = this.f17130;
        TextView textView = this.f17125;
        View view = this.f17128;
        Object obj = this.f17127;
        View view2 = this.f17126;
        Object obj2 = this.f17131;
        Object obj3 = this.f17129;
        if (i2 == 0) {
            boolean z2 = !z;
            ((EditText) obj3).setEnabled(z2);
            ((View) obj2).setEnabled(z2);
            ((CheckBox) obj).setEnabled(z2);
            ((CheckBox) textView).setEnabled(z2);
            ((CheckBox) view2).setEnabled(z2);
            ((CheckBox) view).setEnabled(z2);
            return;
        }
        if (i2 == 1) {
            ((IDMDownloadListener) obj3).lambda$showAddDialog$13((DownloadInfo) obj2, (StringBuilder) obj, (MaterialEditText) textView, (ImageView) view2, (ImageView) view, compoundButton, z);
            return;
        }
        MainActivity.a aVar = (MainActivity.a) obj3;
        CheckBox checkBox = (CheckBox) obj;
        CheckBox checkBox2 = (CheckBox) textView;
        aVar.m10815((View) obj2, z);
        aVar.m10815(view2, z && checkBox.isChecked());
        aVar.m10815(view, z && checkBox2.isChecked());
    }
}
