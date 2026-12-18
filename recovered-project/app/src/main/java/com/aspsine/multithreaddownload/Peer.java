package com.aspsine.multithreaddownload;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import com.frostwire.jlibtorrent.PeerInfo;
import com.frostwire.jlibtorrent.Vectors;
import com.frostwire.jlibtorrent.swig.address;
import com.frostwire.jlibtorrent.swig.byte_vector;
import com.frostwire.jlibtorrent.swig.peer_flags_t;
import com.frostwire.jlibtorrent.swig.peer_info;
import com.frostwire.jlibtorrent.swig.tcp_endpoint;
import i.d43;
import i.t2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class Peer implements Parcelable {
    public static final Parcelable.Creator<Peer> CREATOR = new t2(12);
    public String client;
    public String ip;
    public volatile int payloadDownSpeed;
    public volatile int payloadUpSpeed;
    public volatile int progress;
    public volatile float progressFloat;
    public volatile boolean seed;
    public volatile long totalDownload;
    public volatile long totalUpload;

    public Peer(Parcel parcel) {
        this.ip = parcel.readString();
        this.client = parcel.readString();
        this.totalDownload = parcel.readLong();
        this.totalUpload = parcel.readLong();
        this.progress = parcel.readInt();
        this.progressFloat = parcel.readFloat();
        this.payloadDownSpeed = parcel.readInt();
        this.payloadUpSpeed = parcel.readInt();
        this.seed = parcel.readByte() != 0;
    }

    public Peer(PeerInfo peerInfo) {
        if (peerInfo == null || peerInfo.ip() == null) {
            return;
        }
        this.client = peerInfo.client();
        this.ip = peerInfo.ip();
        this.totalDownload = peerInfo.totalDownload();
        this.totalUpload = peerInfo.totalUpload();
        this.progressFloat = peerInfo.progress();
        this.progress = (int) (this.progressFloat * 100.0f);
        this.payloadDownSpeed = peerInfo.downSpeed();
        this.payloadUpSpeed = peerInfo.upSpeed();
        int flags = peerInfo.flags();
        peer_flags_t peer_flags_tVar = peer_info.seed;
        this.seed = (flags & peer_flags_tVar.to_int()) == peer_flags_tVar.to_int();
    }

    public Peer(peer_info peer_infoVar) {
        if (peer_infoVar != null) {
            byte_vector byte_vectorVar = peer_infoVar.get_client();
            try {
                this.client = Vectors.byte_vector2utf8(byte_vectorVar);
                byte_vectorVar.delete();
                tcp_endpoint ip = peer_infoVar.getIp();
                address address = ip.address();
                try {
                    String str = address.to_string();
                    StringBuilder sb = new StringBuilder();
                    if (!address.is_v4()) {
                        str = "[" + str + "]";
                    }
                    sb.append(str);
                    sb.append(":");
                    sb.append(ip.port());
                    String sb2 = sb.toString();
                    address.delete();
                    this.ip = sb2;
                    this.totalDownload = peer_infoVar.getTotal_download();
                    this.totalUpload = peer_infoVar.getTotal_upload();
                    this.progressFloat = peer_infoVar.getProgress();
                    this.progress = (int) (this.progressFloat * 100.0f);
                    this.payloadUpSpeed = peer_infoVar.getUp_speed();
                    this.payloadDownSpeed = peer_infoVar.getDown_speed();
                    int i2 = peer_infoVar.get_flags();
                    peer_flags_t peer_flags_tVar = peer_info.seed;
                    this.seed = (i2 & peer_flags_tVar.to_int()) == peer_flags_tVar.to_int();
                } catch (Throwable th) {
                    address.delete();
                    throw th;
                }
            } catch (Throwable th2) {
                byte_vectorVar.delete();
                throw th2;
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getClient() {
        return this.client;
    }

    public String getIp() {
        return this.ip;
    }

    public int getPayloadDownSpeed() {
        return this.payloadDownSpeed;
    }

    public int getPayloadUpSpeed() {
        return this.payloadUpSpeed;
    }

    public int getProgress() {
        return this.progress;
    }

    public CharSequence getProgressAndSpeedText() {
        return Html.fromHtml(this.progress + "% | " + d43.m4674(this.payloadDownSpeed, true) + "/s<big>↓</big> " + d43.m4674(this.payloadUpSpeed, true) + "/s<big>↑</big>");
    }

    public float getProgressFloat() {
        return this.progressFloat;
    }

    public long getTotalDownload() {
        return this.totalDownload;
    }

    public long getTotalUpload() {
        return this.totalUpload;
    }

    public boolean isSeed() {
        return this.seed;
    }

    public void setClient(String str) {
        this.client = str;
    }

    public void setIp(String str) {
        this.ip = str;
    }

    public void setPayloadDownSpeed(int i2) {
        this.payloadDownSpeed = i2;
    }

    public void setPayloadUpSpeed(int i2) {
        this.payloadUpSpeed = i2;
    }

    public void setProgress(int i2) {
        this.progress = i2;
    }

    public void setProgressFloat(float f) {
        this.progressFloat = f;
    }

    public void setSeed(boolean z) {
        this.seed = z;
    }

    public void setTotalDownload(long j) {
        this.totalDownload = j;
    }

    public void setTotalUpload(long j) {
        this.totalUpload = j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.ip);
        parcel.writeString(this.client);
        parcel.writeLong(this.totalDownload);
        parcel.writeLong(this.totalUpload);
        parcel.writeInt(this.progress);
        parcel.writeFloat(this.progressFloat);
        parcel.writeInt(this.payloadDownSpeed);
        parcel.writeInt(this.payloadUpSpeed);
        parcel.writeByte(this.seed ? (byte) 1 : (byte) 0);
    }
}
