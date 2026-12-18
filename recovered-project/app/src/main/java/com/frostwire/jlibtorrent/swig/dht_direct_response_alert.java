package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class dht_direct_response_alert extends alert {
    private transient long swigCPtr;
    public static final alert_priority priority = alert_priority.swigToEnum(libtorrent_jni.dht_direct_response_alert_priority_get());
    public static final int alert_type = libtorrent_jni.dht_direct_response_alert_alert_type_get();
    public static final alert_category_t static_category = new alert_category_t(libtorrent_jni.dht_direct_response_alert_static_category_get(), false);

    public dht_direct_response_alert(long j, boolean z) {
        super(libtorrent_jni.dht_direct_response_alert_SWIGUpcast(j), z);
        this.swigCPtr = j;
    }

    public static long getCPtr(dht_direct_response_alert dht_direct_response_alertVar) {
        if (dht_direct_response_alertVar == null) {
            return 0L;
        }
        return dht_direct_response_alertVar.swigCPtr;
    }

    public static long swigRelease(dht_direct_response_alert dht_direct_response_alertVar) {
        if (dht_direct_response_alertVar == null) {
            return 0L;
        }
        if (!dht_direct_response_alertVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = dht_direct_response_alertVar.swigCPtr;
        dht_direct_response_alertVar.swigCMemOwn = false;
        dht_direct_response_alertVar.delete();
        return j;
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public alert_category_t category() {
        return new alert_category_t(libtorrent_jni.dht_direct_response_alert_category(this.swigCPtr, this), true);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_dht_direct_response_alert(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public udp_endpoint get_endpoint() {
        return new udp_endpoint(libtorrent_jni.dht_direct_response_alert_get_endpoint(this.swigCPtr, this), true);
    }

    public client_data_t get_userdata() {
        return new client_data_t(libtorrent_jni.dht_direct_response_alert_get_userdata(this.swigCPtr, this), true);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public String message() {
        return libtorrent_jni.dht_direct_response_alert_message(this.swigCPtr, this);
    }

    public bdecode_node response() {
        return new bdecode_node(libtorrent_jni.dht_direct_response_alert_response(this.swigCPtr, this), true);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public int type() {
        return libtorrent_jni.dht_direct_response_alert_type(this.swigCPtr, this);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public String what() {
        return libtorrent_jni.dht_direct_response_alert_what(this.swigCPtr, this);
    }
}
