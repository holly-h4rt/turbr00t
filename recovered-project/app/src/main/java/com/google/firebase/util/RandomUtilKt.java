package com.google.firebase.util;

import i.b23;
import i.f30;
import i.g12;
import i.jk;
import i.lr;
import i.nr;
import i.q21;
import i.r21;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0006\u001a\u00020\u00038\u0002X\u0082T¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Li/g12;", "", "length", "", "nextAlphanumericString", "(Li/g12;I)Ljava/lang/String;", "ALPHANUMERIC_ALPHABET", "Ljava/lang/String;", "getALPHANUMERIC_ALPHABET$annotations", "()V", "com.google.firebase-firebase-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RandomUtilKt {
    private static final String ALPHANUMERIC_ALPHABET = "23456789abcdefghjkmnpqrstvwxyz";

    private static /* synthetic */ void getALPHANUMERIC_ALPHABET$annotations() {
    }

    public static final String nextAlphanumericString(g12 g12Var, int i2) {
        g12Var.getClass();
        if (i2 < 0) {
            jk.m6317(f30.m5276(i2, "invalid length: "));
            return null;
        }
        r21 m3648 = b23.m3648(0, i2);
        ArrayList arrayList = new ArrayList(nr.m7566(m3648, 10));
        Iterator it = m3648.iterator();
        while (true) {
            q21 q21Var = (q21) it;
            if (!q21Var.f11955) {
                return lr.m6817(arrayList, "", null, null, null, 62);
            }
            q21Var.nextInt();
            arrayList.add(Character.valueOf(ALPHANUMERIC_ALPHABET.charAt(g12Var.mo5252(30))));
        }
    }
}
