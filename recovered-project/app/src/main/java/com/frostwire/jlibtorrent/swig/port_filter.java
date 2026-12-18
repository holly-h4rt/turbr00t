package com.frostwire.jlibtorrent.swig;

import i.ab2;
import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class port_filter {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class access_flags {
        public static final access_flags blocked;
        private static int swigNext;
        private static access_flags[] swigValues;
        private final String swigName;
        private final int swigValue;

        static {
            access_flags access_flagsVar = new access_flags("blocked", libtorrent_jni.port_filter_blocked_get());
            blocked = access_flagsVar;
            swigValues = new access_flags[]{access_flagsVar};
            swigNext = 0;
        }

        private access_flags(String str) {
            this.swigName = str;
            int i2 = swigNext;
            swigNext = i2 + 1;
            this.swigValue = i2;
        }

        private access_flags(String str, int i2) {
            this.swigName = str;
            this.swigValue = i2;
            swigNext = i2 + 1;
        }

        private access_flags(String str, access_flags access_flagsVar) {
            this.swigName = str;
            int i2 = access_flagsVar.swigValue;
            this.swigValue = i2;
            swigNext = i2 + 1;
        }

        public static access_flags swigToEnum(int i2) {
            access_flags[] access_flagsVarArr = swigValues;
            if (i2 < access_flagsVarArr.length && i2 >= 0) {
                access_flags access_flagsVar = access_flagsVarArr[i2];
                if (access_flagsVar.swigValue == i2) {
                    return access_flagsVar;
                }
            }
            int i3 = 0;
            while (true) {
                access_flags[] access_flagsVarArr2 = swigValues;
                if (i3 >= access_flagsVarArr2.length) {
                    ab2.AnonymousClass0.m(access_flags.class, "No enum ", " with value ", i2);
                    return null;
                }
                access_flags access_flagsVar2 = access_flagsVarArr2[i3];
                if (access_flagsVar2.swigValue == i2) {
                    return access_flagsVar2;
                }
                i3++;
            }
        }

        public final int swigValue() {
            return this.swigValue;
        }

        public String toString() {
            return this.swigName;
        }
    }

    public port_filter() {
        this(libtorrent_jni.new_port_filter__SWIG_0(), true);
    }

    public port_filter(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public port_filter(port_filter port_filterVar) {
        this(libtorrent_jni.new_port_filter__SWIG_1(getCPtr(port_filterVar), port_filterVar), true);
    }

    public static long getCPtr(port_filter port_filterVar) {
        if (port_filterVar == null) {
            return 0L;
        }
        return port_filterVar.swigCPtr;
    }

    public static long swigRelease(port_filter port_filterVar) {
        if (port_filterVar == null) {
            return 0L;
        }
        if (!port_filterVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = port_filterVar.swigCPtr;
        port_filterVar.swigCMemOwn = false;
        port_filterVar.delete();
        return j;
    }

    public long access(int i2) {
        return libtorrent_jni.port_filter_access(this.swigCPtr, this, i2);
    }

    public void add_rule(int i2, int i3, long j) {
        libtorrent_jni.port_filter_add_rule(this.swigCPtr, this, i2, i3, j);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_port_filter(j);
            }
            this.swigCPtr = 0L;
        }
    }
}
