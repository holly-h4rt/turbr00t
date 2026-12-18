package i;

import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.util.Credential;
import com.turbr00t.idm.R;
import idm.internet.download.manager.SavedPasswords;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cb2 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Credential f3639;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mg1 f3640;

    public cb2(mg1 mg1Var, Credential credential) {
        this.f3640 = mg1Var;
        this.f3639 = credential;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SavedPasswords savedPasswords = (SavedPasswords) this.f3640.f9625;
        PopupMenu popupMenu = new PopupMenu(savedPasswords, view);
        savedPasswords.getMenuInflater().inflate(R.menu.menu_password_row, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(new bb2(this));
        popupMenu.show();
    }
}
