package j$.util;

import j$.time.Instant;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class DateRetargetClass {
    public static Instant toInstant(Date date) {
        long time = date.getTime();
        Instant instant = Instant.c;
        return Instant.r(Math.floorDiv(time, 1000L), ((int) Math.floorMod(time, 1000L)) * 1000000);
    }
}
