package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class oh0 extends ku2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ yv2 f10724;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ ph0 f10725;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ y92 f10726;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ boolean f10727;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public volatile ku2 f10728;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ boolean f10729;

    public oh0(ph0 ph0Var, boolean z, boolean z2, y92 y92Var, yv2 yv2Var) {
        this.f10725 = ph0Var;
        this.f10727 = z;
        this.f10729 = z2;
        this.f10726 = y92Var;
        this.f10724 = yv2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r8 == r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x005f, code lost:
    
        if (r8 == r2) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084 A[SYNTHETIC] */
    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3551(JsonReader jsonReader) {
        Iterator it;
        if (this.f10727) {
            jsonReader.skipValue();
            return null;
        }
        ku2 ku2Var = this.f10728;
        if (ku2Var == null) {
            y92 y92Var = this.f10726;
            ph0 ph0Var = this.f10725;
            yv2 yv2Var = this.f10724;
            l51 l51Var = (l51) y92Var.f16652;
            l51Var.getClass();
            ConcurrentHashMap concurrentHashMap = l51Var.f8809;
            if (ph0Var != l51.f8807) {
                Class rawType = yv2Var.getRawType();
                lu2 lu2Var = (lu2) concurrentHashMap.get(rawType);
                if (lu2Var == null) {
                    j51 j51Var = (j51) rawType.getAnnotation(j51.class);
                    if (j51Var != null) {
                        Class value = j51Var.value();
                        if (lu2.class.isAssignableFrom(value)) {
                            lu2 lu2Var2 = (lu2) l51Var.f8808.m7578(yv2.get(value), true).mo3545();
                            lu2 lu2Var3 = (lu2) concurrentHashMap.putIfAbsent(rawType, lu2Var2);
                            if (lu2Var3 != null) {
                                lu2Var2 = lu2Var3;
                            }
                        }
                    }
                    it = y92Var.f16656.iterator();
                    boolean z = false;
                    while (true) {
                        if (!it.hasNext()) {
                            lu2 lu2Var4 = (lu2) it.next();
                            if (z) {
                                ku2 mo4791 = lu2Var4.mo4791(y92Var, yv2Var);
                                if (mo4791 != null) {
                                    ku2Var = mo4791;
                                    break;
                                }
                            } else if (lu2Var4 == ph0Var) {
                                z = true;
                            }
                        } else {
                            if (z) {
                                vk0.m9707(yv2Var, "GSON cannot serialize or deserialize ");
                                return null;
                            }
                            ku2Var = y92Var.m10088(yv2Var);
                        }
                    }
                    this.f10728 = ku2Var;
                }
            }
            ph0Var = l51Var;
            it = y92Var.f16656.iterator();
            boolean z2 = false;
            while (true) {
                if (!it.hasNext()) {
                }
            }
            this.f10728 = ku2Var;
        }
        return ku2Var.mo3551(jsonReader);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (r7 == r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x005e, code lost:
    
        if (r7 == r1) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083 A[SYNTHETIC] */
    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        Iterator it;
        if (this.f10729) {
            jsonWriter.nullValue();
            return;
        }
        ku2 ku2Var = this.f10728;
        if (ku2Var == null) {
            y92 y92Var = this.f10726;
            ph0 ph0Var = this.f10725;
            yv2 yv2Var = this.f10724;
            l51 l51Var = (l51) y92Var.f16652;
            l51Var.getClass();
            ConcurrentHashMap concurrentHashMap = l51Var.f8809;
            if (ph0Var != l51.f8807) {
                Class rawType = yv2Var.getRawType();
                lu2 lu2Var = (lu2) concurrentHashMap.get(rawType);
                if (lu2Var == null) {
                    j51 j51Var = (j51) rawType.getAnnotation(j51.class);
                    if (j51Var != null) {
                        Class value = j51Var.value();
                        if (lu2.class.isAssignableFrom(value)) {
                            lu2 lu2Var2 = (lu2) l51Var.f8808.m7578(yv2.get(value), true).mo3545();
                            lu2 lu2Var3 = (lu2) concurrentHashMap.putIfAbsent(rawType, lu2Var2);
                            if (lu2Var3 != null) {
                                lu2Var2 = lu2Var3;
                            }
                        }
                    }
                    it = y92Var.f16656.iterator();
                    boolean z = false;
                    while (true) {
                        if (!it.hasNext()) {
                            lu2 lu2Var4 = (lu2) it.next();
                            if (z) {
                                ku2 mo4791 = lu2Var4.mo4791(y92Var, yv2Var);
                                if (mo4791 != null) {
                                    ku2Var = mo4791;
                                    break;
                                }
                            } else if (lu2Var4 == ph0Var) {
                                z = true;
                            }
                        } else {
                            if (z) {
                                vk0.m9707(yv2Var, "GSON cannot serialize or deserialize ");
                                return;
                            }
                            ku2Var = y92Var.m10088(yv2Var);
                        }
                    }
                    this.f10728 = ku2Var;
                }
            }
            ph0Var = l51Var;
            it = y92Var.f16656.iterator();
            boolean z2 = false;
            while (true) {
                if (!it.hasNext()) {
                }
            }
            this.f10728 = ku2Var;
        }
        ku2Var.mo3552(jsonWriter, obj);
    }
}
