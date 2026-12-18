package i;

import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class la2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8899;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f8900;

    public /* synthetic */ la2(Object obj, int i2) {
        this.f8899 = i2;
        this.f8900 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0132, code lost:
    
        if (r10 != null) goto L72;
     */
    @Override // i.oq0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        ut1 ut1Var;
        Object obj4;
        int i2 = this.f8899;
        Object obj5 = this.f8900;
        a51 a51Var = null;
        if (i2 == 0) {
            int intValue = ((Integer) obj).intValue();
            ix ixVar = (ix) obj2;
            jx key = ixVar.getKey();
            ix mo5993 = ((ia2) obj5).f7124.mo5993(key);
            if (key != p12.f11460) {
                if (ixVar != mo5993) {
                    intValue = Integer.MIN_VALUE;
                }
                intValue++;
            } else {
                a51 a51Var2 = (a51) mo5993;
                a51 a51Var3 = (a51) ixVar;
                while (a51Var3 != null) {
                    if (a51Var3 == a51Var2 || !(a51Var3 instanceof ac2)) {
                        a51Var = a51Var3;
                        break;
                    }
                    dq m5999 = ((ac2) a51Var3).m5999();
                    a51Var3 = m5999 != null ? m5999.getParent() : null;
                }
                if (a51Var != a51Var2) {
                    throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + a51Var + ", expected child of " + a51Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                }
            }
            return Integer.valueOf(intValue);
        }
        if (i2 == 1) {
            CharSequence charSequence = (CharSequence) obj;
            int intValue2 = ((Integer) obj2).intValue();
            charSequence.getClass();
            int m3988 = cj2.m3988(charSequence, (char[]) obj5, intValue2, false);
            if (m3988 >= 0) {
                return new ut1(Integer.valueOf(m3988), 1);
            }
            return null;
        }
        List list = (List) obj5;
        CharSequence charSequence2 = (CharSequence) obj;
        int intValue3 = ((Integer) obj2).intValue();
        charSequence2.getClass();
        if (list.size() == 1) {
            String str = (String) lr.m6843(list);
            int m3987 = cj2.m3987(str, intValue3, 4, charSequence2);
            if (m3987 >= 0) {
                ut1Var = new ut1(Integer.valueOf(m3987), str);
            }
            ut1Var = null;
        } else {
            if (intValue3 < 0) {
                intValue3 = 0;
            }
            p21 p21Var = new p21(intValue3, charSequence2.length(), 1);
            boolean z = charSequence2 instanceof String;
            int i3 = p21Var.f11477;
            int i4 = p21Var.f11476;
            if (z) {
                if ((i3 > 0 && intValue3 <= i4) || (i3 < 0 && i4 <= intValue3)) {
                    while (true) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj4 = null;
                                break;
                            }
                            obj4 = it.next();
                            String str2 = (String) obj4;
                            if (str2.regionMatches(0, (String) charSequence2, intValue3, str2.length())) {
                                break;
                            }
                        }
                        String str3 = (String) obj4;
                        if (str3 == null) {
                            if (intValue3 == i4) {
                                break;
                            }
                            intValue3 += i3;
                        } else {
                            ut1Var = new ut1(Integer.valueOf(intValue3), str3);
                            break;
                        }
                    }
                }
                ut1Var = null;
            } else {
                if ((i3 > 0 && intValue3 <= i4) || (i3 < 0 && i4 <= intValue3)) {
                    int i5 = intValue3;
                    while (true) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj3 = null;
                                break;
                            }
                            obj3 = it2.next();
                            String str4 = (String) obj3;
                            if (cj2.m4004(str4, 0, charSequence2, i5, str4.length(), false)) {
                                break;
                            }
                        }
                        String str5 = (String) obj3;
                        if (str5 == null) {
                            if (i5 == i4) {
                                break;
                            }
                            i5 += i3;
                        } else {
                            ut1Var = new ut1(Integer.valueOf(i5), str5);
                            break;
                        }
                    }
                }
                ut1Var = null;
            }
        }
        if (ut1Var != null) {
            return new ut1(ut1Var.f14851, Integer.valueOf(((String) ut1Var.f14852).length()));
        }
        return null;
    }
}
