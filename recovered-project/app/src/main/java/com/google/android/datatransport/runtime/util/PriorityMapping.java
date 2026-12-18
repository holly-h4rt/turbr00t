package com.google.android.datatransport.runtime.util;

import android.util.SparseArray;
import com.google.android.datatransport.Priority;
import i.f30;
import i.jk;
import i.jw0;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class PriorityMapping {
    private static HashMap<Priority, Integer> PRIORITY_INT_MAP;
    private static SparseArray<Priority> PRIORITY_MAP = new SparseArray<>();

    static {
        HashMap<Priority, Integer> hashMap = new HashMap<>();
        PRIORITY_INT_MAP = hashMap;
        hashMap.put(Priority.DEFAULT, 0);
        PRIORITY_INT_MAP.put(Priority.VERY_LOW, 1);
        PRIORITY_INT_MAP.put(Priority.HIGHEST, 2);
        for (Priority priority : PRIORITY_INT_MAP.keySet()) {
            PRIORITY_MAP.append(PRIORITY_INT_MAP.get(priority).intValue(), priority);
        }
    }

    public static int toInt(Priority priority) {
        Integer num = PRIORITY_INT_MAP.get(priority);
        if (num != null) {
            return num.intValue();
        }
        jw0.m6364(priority, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static Priority valueOf(int i2) {
        Priority priority = PRIORITY_MAP.get(i2);
        if (priority != null) {
            return priority;
        }
        jk.m6316(f30.m5276(i2, "Unknown Priority for value "));
        return null;
    }
}
