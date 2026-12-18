package com.motorola.motobuds.dolby.dolbytuningprovider;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class BluetoothTuningInfo {
    public String a;
    public int b;
    public int c;
    public String d;
    public String e;
    public String f;

    public BluetoothTuningInfo(String str) {
        String[] strArrSplit = str.split(":");
        this.a = strArrSplit[0];
        this.b = Integer.parseInt(strArrSplit[1]);
        this.c = Integer.parseInt(strArrSplit[2]);
        this.d = strArrSplit[3];
        if (strArrSplit.length > 4) {
            this.e = strArrSplit[4];
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(":");
        sb.append(this.b);
        sb.append(":");
        sb.append(this.c);
        sb.append(":");
        sb.append(this.d);
        sb.append(":");
        sb.append(this.e);
        if (this.f == null) {
            str = "";
        } else {
            str = "," + this.f;
        }
        sb.append(str);
        return sb.toString();
    }
}
