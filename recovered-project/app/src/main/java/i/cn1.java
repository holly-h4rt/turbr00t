package i;

import java.io.File;
import java.io.FileFilter;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cn1 implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return !file.getName().equals("MultiDex.lock");
    }
}
