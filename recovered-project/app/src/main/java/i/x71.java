package i;

import android.view.View;
import android.widget.TextView;
import androidx.media3.ui.LegacyPlayerControlView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x71 implements ym2, View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ LegacyPlayerControlView f16117;

    public x71(LegacyPlayerControlView legacyPlayerControlView) {
        this.f16117 = legacyPlayerControlView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = LegacyPlayerControlView.f1270;
    }

    @Override // i.ym2
    /* renamed from: ۦۖۨ */
    public final void mo8701(long j) {
        LegacyPlayerControlView legacyPlayerControlView = this.f16117;
        legacyPlayerControlView.f1279 = true;
        TextView textView = legacyPlayerControlView.f1287;
        if (textView != null) {
            textView.setText(q23.m8334(legacyPlayerControlView.f1292, legacyPlayerControlView.f1293, j));
        }
    }

    @Override // i.ym2
    /* renamed from: ۦۖ۫ */
    public final void mo8702(long j) {
        LegacyPlayerControlView legacyPlayerControlView = this.f16117;
        TextView textView = legacyPlayerControlView.f1287;
        if (textView != null) {
            textView.setText(q23.m8334(legacyPlayerControlView.f1292, legacyPlayerControlView.f1293, j));
        }
    }

    @Override // i.ym2
    /* renamed from: ۦۖ۬ */
    public final void mo8703(boolean z) {
        this.f16117.f1279 = false;
    }
}
