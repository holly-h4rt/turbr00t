package i;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ll0 extends ShapeDrawable.ShaderFactory {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ int f9026;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ int f9027;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ int f9028;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f9029;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ int f9030;

    public ll0(int i2, int i3, int i4, int i5, int i6) {
        this.f9029 = i2;
        this.f9028 = i3;
        this.f9030 = i4;
        this.f9027 = i5;
        this.f9026 = i6;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i2, int i3) {
        float f = i2 / 2;
        return new LinearGradient(f, 0.0f, f, i3, new int[]{this.f9029, this.f9028, this.f9030, this.f9027, this.f9026}, new float[]{0.0f, 0.2f, 0.5f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
    }
}
