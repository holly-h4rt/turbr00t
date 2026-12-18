package i;

import android.graphics.Path;
import androidx.transition.PathMotion;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ps2 extends PathMotion {
    @Override // androidx.transition.PathMotion
    public final Path getPath(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return path;
    }
}
