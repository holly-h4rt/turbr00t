package i;

import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nj0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final HashMap f10274 = new HashMap();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f10275;

    public nj0(String str) {
        this.f10275 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final File m7548(Uri uri) {
        String str;
        Uri uri2;
        String encodedPath = uri.getEncodedPath();
        int indexOf = encodedPath.indexOf(47, 1);
        if (indexOf != -1) {
            String decode = Uri.decode(encodedPath.substring(1, indexOf));
            String decode2 = Uri.decode(encodedPath.substring(indexOf + 1));
            File file = (File) this.f10274.get(decode);
            if (file != null) {
                File file2 = new File(file, decode2);
                try {
                    File canonicalFile = file2.getCanonicalFile();
                    if (FileProvider.m2240(canonicalFile.getPath()).startsWith(FileProvider.m2240(file.getPath()).concat("/"))) {
                        return canonicalFile;
                    }
                    throw new SecurityException("Resolved path jumped beyond configured root");
                } catch (IOException unused) {
                    str = "Failed to resolve canonical path for ";
                    uri2 = file2;
                }
            } else {
                str = "Unable to find configured root for ";
                uri2 = uri;
            }
        } else {
            str = "Unable to find path from root: ";
            uri2 = uri;
        }
        vk0.m9707(uri2, str);
        return null;
    }
}
