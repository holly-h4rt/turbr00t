package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class external_ip_alert extends alert {
    private transient long swigCPtr;
    public static final alert_priority priority = alert_priority.swigToEnum(libtorrent_jni.external_ip_alert_priority_get());
    public static final int alert_type = libtorrent_jni.external_ip_alert_alert_type_get();
    public static final alert_category_t static_category = new alert_category_t(libtorrent_jni.external_ip_alert_static_category_get(), false);

    public external_ip_alert(long j, boolean z) {
        super(libtorrent_jni.external_ip_alert_SWIGUpcast(j), z);
        this.swigCPtr = j;
    }

    public static long getCPtr(external_ip_alert external_ip_alertVar) {
        if (external_ip_alertVar == null) {
            return 0L;
        }
        return external_ip_alertVar.swigCPtr;
    }

    public static long swigRelease(external_ip_alert external_ip_alertVar) {
        if (external_ip_alertVar == null) {
            return 0L;
        }
        if (!external_ip_alertVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = external_ip_alertVar.swigCPtr;
        external_ip_alertVar.swigCMemOwn = false;
        external_ip_alertVar.delete();
        return j;
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public alert_category_t category() {
        return new alert_category_t(libtorrent_jni.external_ip_alert_category(this.swigCPtr, this), true);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_external_ip_alert(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public address get_external_address() {
        return new address(libtorrent_jni.external_ip_alert_get_external_address(this.swigCPtr, this), true);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public String message() {
        return libtorrent_jni.external_ip_alert_message(this.swigCPtr, this);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public int type() {
        return libtorrent_jni.external_ip_alert_type(this.swigCPtr, this);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public String what() {
        return libtorrent_jni.external_ip_alert_what(this.swigCPtr, this);
    }
}
