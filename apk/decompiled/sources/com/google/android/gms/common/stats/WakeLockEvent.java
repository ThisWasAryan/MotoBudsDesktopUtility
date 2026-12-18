package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.e3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
@SafeParcelable.Class
@Deprecated
public final class WakeLockEvent extends StatsEvent {

    @NonNull
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new zza();
    public final int f;
    public final long g;
    public final int h;
    public final String i;
    public final String j;
    public final String k;
    public final int l;
    public final List m;
    public final String n;
    public final long o;
    public final int p;
    public final String q;
    public final float r;
    public final long s;
    public final boolean t;

    public WakeLockEvent(int i, long j, int i2, String str, int i3, ArrayList arrayList, String str2, long j2, int i4, String str3, String str4, float f, long j3, String str5, boolean z) {
        this.f = i;
        this.g = j;
        this.h = i2;
        this.i = str;
        this.j = str3;
        this.k = str5;
        this.l = i3;
        this.m = arrayList;
        this.n = str2;
        this.o = j2;
        this.p = i4;
        this.q = str4;
        this.r = f;
        this.s = j3;
        this.t = z;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int d() {
        return this.h;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long e() {
        return this.g;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String f() {
        List list = this.m;
        String strJoin = list == null ? "" : TextUtils.join(",", list);
        StringBuilder sbQ = e3.q("\t", this.l, this.i, "\t", "\t");
        e3.B(sbQ, strJoin, "\t", this.p, "\t");
        String str = this.j;
        if (str == null) {
            str = "";
        }
        sbQ.append(str);
        sbQ.append("\t");
        String str2 = this.q;
        if (str2 == null) {
            str2 = "";
        }
        sbQ.append(str2);
        sbQ.append("\t");
        sbQ.append(this.r);
        sbQ.append("\t");
        String str3 = this.k;
        sbQ.append(str3 != null ? str3 : "");
        sbQ.append("\t");
        sbQ.append(this.t);
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iG = SafeParcelWriter.g(parcel, 20293);
        SafeParcelWriter.i(parcel, 1, 4);
        parcel.writeInt(this.f);
        SafeParcelWriter.i(parcel, 2, 8);
        parcel.writeLong(this.g);
        SafeParcelWriter.d(parcel, 4, this.i);
        SafeParcelWriter.i(parcel, 5, 4);
        parcel.writeInt(this.l);
        List<String> list = this.m;
        if (list != null) {
            int iG2 = SafeParcelWriter.g(parcel, 6);
            parcel.writeStringList(list);
            SafeParcelWriter.h(parcel, iG2);
        }
        SafeParcelWriter.i(parcel, 8, 8);
        parcel.writeLong(this.o);
        SafeParcelWriter.d(parcel, 10, this.j);
        SafeParcelWriter.i(parcel, 11, 4);
        parcel.writeInt(this.h);
        SafeParcelWriter.d(parcel, 12, this.n);
        SafeParcelWriter.d(parcel, 13, this.q);
        SafeParcelWriter.i(parcel, 14, 4);
        parcel.writeInt(this.p);
        SafeParcelWriter.i(parcel, 15, 4);
        parcel.writeFloat(this.r);
        SafeParcelWriter.i(parcel, 16, 8);
        parcel.writeLong(this.s);
        SafeParcelWriter.d(parcel, 17, this.k);
        SafeParcelWriter.i(parcel, 18, 4);
        parcel.writeInt(this.t ? 1 : 0);
        SafeParcelWriter.h(parcel, iG);
    }
}
