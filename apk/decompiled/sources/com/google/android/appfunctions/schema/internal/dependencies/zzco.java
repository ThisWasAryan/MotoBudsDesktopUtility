package com.google.android.appfunctions.schema.internal.dependencies;

import defpackage.h9;
import defpackage.j;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzco {
    public static final zzco c = new zzco();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final zzbw a = new zzbw();

    public final zzcs a(Class cls) {
        zzcs zzcsVarN;
        byte[] bArr = zzbi.a;
        zzaj zzajVar = null;
        if (cls == null) {
            h9.l("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        zzcs zzcsVar = (zzcs) concurrentHashMap.get(cls);
        if (zzcsVar != null) {
            return zzcsVar;
        }
        zzbw zzbwVar = this.a;
        zzbwVar.getClass();
        Class cls2 = zzct.a;
        if (!zzax.class.isAssignableFrom(cls)) {
            Class cls3 = zzf.a;
            Class cls4 = zzct.a;
            if (cls4 != null && !cls4.isAssignableFrom(cls)) {
                j.x("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
        }
        zzcb zzcbVarB = zzbwVar.a.b(cls);
        if (zzcbVarB.a()) {
            Class cls5 = zzf.a;
            if (zzax.class.isAssignableFrom(cls)) {
                zzcsVarN = new zzci(zzct.c, zzal.a, zzcbVarB.i());
            } else {
                zzdc zzdcVar = zzct.b;
                zzaj zzajVar2 = zzal.b;
                if (zzajVar2 == null) {
                    j.m("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                zzcsVarN = new zzci(zzdcVar, zzajVar2, zzcbVarB.i());
            }
        } else {
            Class cls6 = zzf.a;
            if (zzax.class.isAssignableFrom(cls)) {
                int i = zzcl.a;
                int i2 = zzbs.a;
                zzde zzdeVar = zzct.c;
                zzajVar = zzcbVarB.f() + (-1) != 1 ? zzal.a : null;
                int i3 = zzca.a;
                zzcsVarN = zzch.n(zzcbVarB, zzdeVar, zzajVar);
            } else {
                int i4 = zzcl.a;
                int i5 = zzbs.a;
                zzdc zzdcVar2 = zzct.b;
                if (zzcbVarB.f() - 1 != 1) {
                    zzaj zzajVar3 = zzal.b;
                    if (zzajVar3 == null) {
                        j.m("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                    zzajVar = zzajVar3;
                }
                int i6 = zzca.a;
                zzcsVarN = zzch.n(zzcbVarB, zzdcVar2, zzajVar);
            }
        }
        zzcs zzcsVar2 = (zzcs) concurrentHashMap.putIfAbsent(cls, zzcsVarN);
        return zzcsVar2 != null ? zzcsVar2 : zzcsVarN;
    }
}
