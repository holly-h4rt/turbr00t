package i;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.platforminfo.LibraryVersion;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.tracing.ComponentMonitor;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt implements ComponentFactory {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ String f15899;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15900;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f15901;

    public /* synthetic */ wt(String str, int i2, Object obj) {
        this.f15900 = i2;
        this.f15899 = str;
        this.f15901 = obj;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        LibraryVersion lambda$fromContext$0;
        int i2 = this.f15900;
        Object obj = this.f15901;
        String str = this.f15899;
        if (i2 == 0) {
            return ComponentMonitor.m3227(str, (Component) obj, componentContainer);
        }
        lambda$fromContext$0 = LibraryVersionComponent.lambda$fromContext$0(str, (LibraryVersionComponent.VersionExtractor) obj, componentContainer);
        return lambda$fromContext$0;
    }
}
