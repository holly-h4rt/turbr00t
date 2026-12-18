package i;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.Html;
import android.text.TextUtils;
import android.util.Base64;
import com.turbr00t.idm.R;
import idm.internet.download.manager.ColorSelection;
import java.io.FileOutputStream;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class is extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7410;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f7411;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ ColorSelection f7412;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f7413;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ is(ColorSelection colorSelection, ColorSelection colorSelection2, String str, int i2) {
        super(colorSelection2, false, -1);
        this.f7410 = i2;
        this.f7412 = colorSelection;
        this.f7413 = str;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        Throwable th;
        byte[] m4606;
        int i2 = this.f7410;
        String str = this.f7413;
        FileOutputStream fileOutputStream = null;
        if (i2 != 0) {
            lx0 lx0Var = new lx0(str);
            if (lx0Var.m7014() && lx0Var.m7021(true) < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED && (m4606 = d43.m4606(lx0Var)) != null && m4606.length > 0) {
                this.f7411 = new String(Base64.decode(m4606, 2));
            }
        } else {
            ColorSelection colorSelection = this.f7412;
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("/1DM_Theme_");
                sb.append(colorSelection.f17594 ? "Dark-" : "Light-");
                sb.append(d43.f4175.format(new Date()));
                sb.append(".txt");
                this.f7411 = sb.toString();
                FileOutputStream m7025 = new lx0(this.f7411).m7025(null);
                try {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(colorSelection.f17594 ? "D~" : "L~");
                    sb2.append(colorSelection.m10503());
                    m7025.write(Base64.encode(sb2.toString().getBytes(), 2));
                    m7025.flush();
                    d43.m4387(m7025);
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = m7025;
                    d43.m4387(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r7) {
        int i2 = this.f7410;
        ColorSelection colorSelection = this.f7412;
        super.onPostExecute(r7);
        int i3 = 1;
        if (i2 == 0) {
            d43.m4244(colorSelection.getApplicationContext(), Html.fromHtml(colorSelection.getString(R.string.export_theme_success, vs1.m9757(new StringBuilder("<b>"), this.f7411, "</b>"))), 1);
            return;
        }
        if (TextUtils.isEmpty(this.f7411) || !(this.f7411.startsWith("D~") || this.f7411.startsWith("L~"))) {
            d43.m4315(colorSelection.getApplicationContext(), colorSelection.getString(R.string.invalid_file), 1);
            return;
        }
        boolean startsWith = this.f7411.startsWith("D~");
        boolean z = colorSelection.f17594;
        if (startsWith != z) {
            new ei1(colorSelection).canceledOnTouchOutside(false).title(colorSelection.getString(R.string.theme_mismatch_tilte) + "!").content(Html.fromHtml(colorSelection.getString(R.string.theme_mismatch_desc, colorSelection.m10501(z, true), colorSelection.m10501(startsWith, true), colorSelection.m10501(startsWith, true)))).positiveText(colorSelection.getString(R.string.action_yes)).negativeText(colorSelection.getString(R.string.action_no)).neutralText(colorSelection.getString(R.string.action_cancel)).onPositive(new me(i3, this, startsWith)).onNegative(new bi1(this, 21)).show();
            return;
        }
        String substring = this.f7411.substring(2);
        d43.m4566(colorSelection.getApplicationContext()).m7590(colorSelection.f17594 ? "theme_custom_dark_colors" : "theme_custom_light_colors", substring);
        d43.m4567(colorSelection.getApplicationContext()).m7981(colorSelection.f17594);
        d43.m4567(colorSelection.getApplicationContext()).m7972(substring, colorSelection.f17594);
        d43.m4244(colorSelection.getApplicationContext(), colorSelection.getString(R.string.import_theme_success), 1);
        colorSelection.f17593.replace(colorSelection.m10502());
        colorSelection.f17596 = true;
    }
}
