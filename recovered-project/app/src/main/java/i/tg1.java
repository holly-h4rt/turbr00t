package i;

import java.io.File;
import java.io.FileFilter;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class tg1 implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return file.isDirectory() || (file.isFile() && file.getName().toLowerCase(Locale.ROOT).endsWith(".torrent"));
    }
}
