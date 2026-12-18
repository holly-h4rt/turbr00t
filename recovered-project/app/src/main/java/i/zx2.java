package i;

import com.aspsine.multithreaddownload.core.ObjectCrudInfo;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zx2 extends ObjectCrudInfo {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f17513;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public long f17514;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f17515;

    public zx2(long j, String str, String str2) {
        this.f17514 = j;
        this.f17513 = str;
        this.f17515 = str2;
    }

    @Override // com.aspsine.multithreaddownload.core.ObjectCrudInfo
    public final long getId() {
        return this.f17514;
    }

    @Override // com.aspsine.multithreaddownload.core.ObjectCrudInfo
    public final CharSequence getName() {
        return this.f17513;
    }

    @Override // com.aspsine.multithreaddownload.core.ObjectCrudInfo
    public final boolean isMatch(Pattern pattern) {
        String str;
        String str2 = this.f17513;
        return (str2 != null && pattern.matcher(str2).find()) || ((str = this.f17515) != null && pattern.matcher(str).find());
    }
}
