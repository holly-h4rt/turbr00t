package i;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.NinePatchDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class jn2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Typeface f7943 = Typeface.create("sans-serif-condensed", 0);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final int f7942 = 16;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final boolean f7944 = true;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final int f7940 = -1;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final int f7938 = -1;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final int f7939 = -1;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static Toast f7941 = null;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static Toast m6344(Context context, CharSequence charSequence, int i2, int i3, int i4) {
        Toast makeText = Toast.makeText(context, "", i4);
        View inflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.toast_layout, (ViewGroup) null);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.toast_icon);
        TextView textView = (TextView) inflate.findViewById(R.id.toast_text);
        NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) qe3.m8512(context, R.drawable.toast_frame);
        ninePatchDrawable.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
        inflate.setBackground(ninePatchDrawable);
        imageView.setVisibility(8);
        textView.setText(charSequence);
        textView.setTextColor(i3);
        textView.setTypeface(f7943);
        textView.setTextSize(2, f7942);
        makeText.setView(inflate);
        if (!f7944) {
            Toast toast = f7941;
            if (toast != null) {
                toast.cancel();
            }
            f7941 = makeText;
        }
        int i5 = f7940;
        if (i5 == -1) {
            i5 = makeText.getGravity();
        }
        int i6 = f7938;
        if (i6 == -1) {
            i6 = makeText.getXOffset();
        }
        int i7 = f7939;
        if (i7 == -1) {
            i7 = makeText.getYOffset();
        }
        makeText.setGravity(i5, i6, i7);
        return makeText;
    }
}
