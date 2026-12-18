package com.moto.smartconnect.plugin.bean;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.l;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class PluginRemoteClient implements Parcelable, Cloneable {
    public static final Parcelable.Creator<PluginRemoteClient> CREATOR = new AnonymousClass1();
    private String id;
    private String name;
    private String sku;
    private int state;
    private int type;

    /* JADX INFO: renamed from: com.moto.smartconnect.plugin.bean.PluginRemoteClient$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements Parcelable.Creator<PluginRemoteClient> {
        @Override // android.os.Parcelable.Creator
        public final PluginRemoteClient createFromParcel(Parcel parcel) {
            return new PluginRemoteClient(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PluginRemoteClient[] newArray(int i) {
            return new PluginRemoteClient[i];
        }
    }

    public PluginRemoteClient(Parcel parcel) {
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.type = parcel.readInt();
        this.sku = parcel.readString();
        this.state = parcel.readInt();
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public PluginRemoteClient m2clone() {
        PluginRemoteClient pluginRemoteClient = new PluginRemoteClient();
        pluginRemoteClient.setId(this.id);
        pluginRemoteClient.setName(this.name);
        pluginRemoteClient.setType(this.type);
        pluginRemoteClient.setSku(this.sku);
        pluginRemoteClient.setState(this.state);
        return pluginRemoteClient;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getSku() {
        return this.sku;
    }

    public int getState() {
        return this.state;
    }

    public int getType() {
        return this.type;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSku(String str) {
        this.sku = str;
    }

    public void setState(int i) {
        this.state = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PluginRemoteClient{, id='");
        sb.append(this.id);
        sb.append("', name='");
        sb.append(this.name);
        sb.append("', type=");
        sb.append(this.type);
        sb.append(", sku='");
        sb.append(this.sku);
        sb.append("', state=");
        return l.n(sb, this.state, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeInt(this.type);
        parcel.writeString(this.sku);
        parcel.writeInt(this.state);
    }

    public PluginRemoteClient() {
    }
}
