package i;

import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.ui.PlayerControlView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qv1 implements ym2, View.OnClickListener, PopupWindow.OnDismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ PlayerControlView f12548;

    public qv1(PlayerControlView playerControlView) {
        this.f12548 = playerControlView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float[] fArr = PlayerControlView.f1304;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        PlayerControlView playerControlView = this.f12548;
        if (playerControlView.f1348) {
            playerControlView.f1308.m3863();
        }
    }

    @Override // i.ym2
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo8701(long j) {
        PlayerControlView playerControlView = this.f12548;
        playerControlView.f1330 = true;
        TextView textView = playerControlView.f1314;
        if (textView != null) {
            textView.setText(q23.m8334(playerControlView.f1347, playerControlView.f1346, j));
        }
        playerControlView.f1308.m3861();
    }

    @Override // i.ym2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo8702(long j) {
        PlayerControlView playerControlView = this.f12548;
        TextView textView = playerControlView.f1314;
        if (textView != null) {
            textView.setText(q23.m8334(playerControlView.f1347, playerControlView.f1346, j));
        }
    }

    @Override // i.ym2
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo8703(boolean z) {
        PlayerControlView playerControlView = this.f12548;
        playerControlView.f1330 = false;
        playerControlView.f1308.m3863();
    }
}
