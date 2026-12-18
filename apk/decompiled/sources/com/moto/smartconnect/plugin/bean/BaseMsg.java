package com.moto.smartconnect.plugin.bean;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class BaseMsg<D> {
    private int cmd;
    private D data;
    private String deviceId;

    public BaseMsg(int i, String str, D d) {
        this.cmd = i;
        this.deviceId = str;
        this.data = d;
    }

    public int getCmd() {
        return this.cmd;
    }

    public D getData() {
        return this.data;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setCmd(int i) {
        this.cmd = i;
    }

    public void setData(D d) {
        this.data = d;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public BaseMsg(int i, String str) {
        this.cmd = i;
        this.deviceId = str;
    }

    public BaseMsg(int i) {
        this.cmd = i;
    }
}
