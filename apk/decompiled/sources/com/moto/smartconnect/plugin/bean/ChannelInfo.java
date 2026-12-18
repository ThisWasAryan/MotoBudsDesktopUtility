package com.moto.smartconnect.plugin.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.moto.smartconnect.plugin.utils.IpV4Utils;
import defpackage.l;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ChannelInfo implements Parcelable {
    public static final Parcelable.Creator<ChannelInfo> CREATOR = new AnonymousClass1();
    public static final int VERSION_CONNECTED_REMOTE_IP = 1;
    private int connectType;
    private String connectedRemoteIp;
    private String localId;
    private List<String> localIp;
    private String remoteId;
    private List<String> remoteIp;
    private int state;
    private int version;

    /* JADX INFO: renamed from: com.moto.smartconnect.plugin.bean.ChannelInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements Parcelable.Creator<ChannelInfo> {
        @Override // android.os.Parcelable.Creator
        public final ChannelInfo createFromParcel(Parcel parcel) {
            return new ChannelInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final ChannelInfo[] newArray(int i) {
            return new ChannelInfo[i];
        }
    }

    public ChannelInfo(Parcel parcel) {
        this.version = 1;
        this.localId = parcel.readString();
        this.remoteId = parcel.readString();
        this.localIp = parcel.createStringArrayList();
        this.remoteIp = parcel.createStringArrayList();
        this.connectType = parcel.readInt();
        this.state = parcel.readInt();
        this.version = parcel.readInt();
        this.connectedRemoteIp = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getConnectType() {
        return this.connectType;
    }

    public String getConnectedRemoteIp() {
        List<String> list;
        char c;
        if (this.version == 0 && (list = this.localIp) != null && !list.isEmpty()) {
            Iterator<String> it = this.localIp.iterator();
            while (it.hasNext()) {
                String next = it.next();
                Iterator<String> it2 = this.remoteIp.iterator();
                while (it2.hasNext()) {
                    String next2 = it2.next();
                    int i = IpV4Utils.f;
                    int iA = IpV4Utils.a(next);
                    int[] iArr = IpV4Utils.c;
                    if (iA < iArr[0] || iA > iArr[1]) {
                        int[] iArr2 = IpV4Utils.b;
                        if (iA < iArr2[0] || iA > iArr2[1]) {
                            int[] iArr3 = IpV4Utils.a;
                            c = (iA < iArr3[0] || iA > iArr3[1]) ? (char) 4 : (char) 1;
                        } else {
                            c = 2;
                        }
                    } else {
                        c = 3;
                    }
                    if (c == 1) {
                        i = IpV4Utils.d;
                    } else if (c == 2) {
                        i = IpV4Utils.e;
                    }
                    if (next == null ? false : Pattern.matches("((\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3})", next.trim())) {
                        if (!(next2 != null ? Pattern.matches("((\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3})", next2.trim()) : false)) {
                            continue;
                        } else if ((IpV4Utils.a(next) & i) == (IpV4Utils.a(next2) & i)) {
                            return next;
                        }
                    }
                }
            }
        }
        return this.connectedRemoteIp;
    }

    public String getLocalId() {
        return this.localId;
    }

    public List<String> getLocalIp() {
        return this.localIp;
    }

    public String getRemoteId() {
        return this.remoteId;
    }

    public List<String> getRemoteIp() {
        return this.remoteIp;
    }

    public int getState() {
        return this.state;
    }

    public int getVersion() {
        return this.version;
    }

    public void setConnectType(int i) {
        this.connectType = i;
    }

    public void setConnectedRemoteIp(String str) {
        this.connectedRemoteIp = str;
    }

    public void setLocalId(String str) {
        this.localId = str;
    }

    public void setLocalIp(List<String> list) {
        this.localIp = list;
    }

    public void setRemoteId(String str) {
        this.remoteId = str;
    }

    public void setRemoteIp(List<String> list) {
        this.remoteIp = list;
    }

    public void setState(int i) {
        this.state = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChannelInfo{version='");
        sb.append(this.version);
        sb.append("', localId='");
        sb.append(this.localId);
        sb.append("', remoteId='");
        sb.append(this.remoteId);
        sb.append("', localIp=");
        sb.append(this.localIp);
        sb.append(", remoteIp=");
        sb.append(this.remoteIp);
        sb.append(", connectedRemoteIp=");
        sb.append(getConnectedRemoteIp());
        sb.append(", connectType=");
        sb.append(this.connectType);
        sb.append(", state=");
        return l.n(sb, this.state, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeString(this.localId);
        parcel.writeString(this.remoteId);
        parcel.writeStringList(this.localIp);
        parcel.writeStringList(this.remoteIp);
        parcel.writeInt(this.connectType);
        parcel.writeInt(this.state);
        parcel.writeString(this.connectedRemoteIp);
    }

    public ChannelInfo() {
        this.version = 1;
    }
}
