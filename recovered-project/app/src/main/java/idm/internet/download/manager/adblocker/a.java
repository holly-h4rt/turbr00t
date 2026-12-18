package idm.internet.download.manager.adblocker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String f18053;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f18054;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f18055;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f18056;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f18057;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final List f18058;

    public a(WebResource$CatalogResource webResource$CatalogResource) {
        this.f18057 = webResource$CatalogResource.kind;
        this.f18056 = b.m10904(webResource$CatalogResource.name);
        this.f18058 = webResource$CatalogResource.dependencies == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(webResource$CatalogResource.dependencies));
        String str = webResource$CatalogResource.functionName;
        this.f18055 = str == null ? "" : str;
        this.f18053 = webResource$CatalogResource.code;
        this.f18054 = webResource$CatalogResource.requiresTrust;
    }
}
