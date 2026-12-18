package i;

import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cn0 extends fi1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f3791;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f3792;

    public /* synthetic */ cn0(Object obj, int i2) {
        this.f3792 = i2;
        this.f3791 = obj;
    }

    @Override // i.fi1
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo4014(mi1 mi1Var) {
        int i2 = this.f3792;
        Object obj = this.f3791;
        if (i2 == 0) {
            FolderPicker folderPicker = (FolderPicker) obj;
            if (mi1Var.f9660.getText().toString().trim().length() > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(folderPicker.f17797);
                sb.append(folderPicker.f17797.endsWith("/") ? "" : "/");
                sb.append(mi1Var.f9660.getText().toString().trim());
                new db(this, folderPicker, sb.toString()).execute();
                return;
            }
            return;
        }
        MainActivity mainActivity = ((kd1) obj).f8349;
        try {
            try {
                mainActivity.startActivity(new Intent("android.settings.USAGE_ACCESS_SETTINGS").addFlags(268435456));
            } catch (Exception e) {
                Toast.makeText(mainActivity.getApplicationContext(), "An exception occurred. Error msg: " + e.getMessage(), 1).show();
            }
        } catch (Throwable unused) {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + mainActivity.getPackageName()));
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addFlags(268435456);
            mainActivity.startActivity(intent);
        }
    }
}
