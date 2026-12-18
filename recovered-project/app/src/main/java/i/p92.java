package i;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Picture;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p92 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public em f11584;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public r82 f11585;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public HashMap f11586;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static p92 m8133(AssetManager assetManager, String str) {
        ha2 ha2Var = new ha2();
        InputStream open = assetManager.open(str);
        try {
            return ha2Var.m5788(open);
        } finally {
            try {
                open.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static w82 m8134(u82 u82Var, String str) {
        w82 m8134;
        w82 w82Var = (w82) u82Var;
        if (str.equals(w82Var.f15609)) {
            return w82Var;
        }
        for (Object obj : u82Var.mo7634()) {
            if (obj instanceof w82) {
                w82 w82Var2 = (w82) obj;
                if (str.equals(w82Var2.f15609)) {
                    return w82Var2;
                }
                if ((obj instanceof u82) && (m8134 = m8134((u82) obj, str)) != null) {
                    return m8134;
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static p92 m8135(Context context, int i2) {
        Resources resources = context.getResources();
        ha2 ha2Var = new ha2();
        InputStream openRawResource = resources.openRawResource(i2);
        try {
            return ha2Var.m5788(openRawResource);
        } finally {
            try {
                openRawResource.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Picture m8136() {
        float m3939;
        c82 c82Var = this.f11585.f12791;
        if (c82Var == null) {
            return m8137(512, 512);
        }
        float m39392 = c82Var.m3939();
        r82 r82Var = this.f11585;
        q72 q72Var = r82Var.f3613;
        if (q72Var != null) {
            m3939 = (q72Var.f12077 * m39392) / q72Var.f12078;
        } else {
            c82 c82Var2 = r82Var.f12792;
            m3939 = c82Var2 != null ? c82Var2.m3939() : m39392;
        }
        return m8137((int) Math.ceil(m39392), (int) Math.ceil(m3939));
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final Picture m8137(int i2, int i3) {
        Picture picture = new Picture();
        new y92(picture.beginRecording(i2, i3), new q72(0.0f, 0.0f, i2, i3)).m10101(this, false);
        picture.endRecording();
        return picture;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m8138(Canvas canvas) {
        new y92(canvas, new q72(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight())).m10101(this, true);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m8139(float f) {
        r82 r82Var = this.f11585;
        if (r82Var != null) {
            r82Var.f12791 = new c82(f);
        } else {
            jk.m6316("SVG document is empty");
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final y82 m8140(String str) {
        if (str != null && str.length() > 1 && str.startsWith("#")) {
            String substring = str.substring(1);
            HashMap hashMap = this.f11586;
            if (substring.length() != 0) {
                if (substring.equals(this.f11585.f15609)) {
                    return this.f11585;
                }
                if (hashMap.containsKey(substring)) {
                    return (y82) hashMap.get(substring);
                }
                w82 m8134 = m8134(this.f11585, substring);
                hashMap.put(substring, m8134);
                return m8134;
            }
        }
        return null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m8141(float f) {
        r82 r82Var = this.f11585;
        if (r82Var != null) {
            r82Var.f12792 = new c82(f);
        } else {
            jk.m6316("SVG document is empty");
        }
    }
}
