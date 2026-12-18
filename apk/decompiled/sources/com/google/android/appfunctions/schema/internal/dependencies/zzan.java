package com.google.android.appfunctions.schema.internal.dependencies;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import defpackage.y5;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzan {
    public final zzcu a = new zzcu();
    public boolean b;
    public boolean c;

    static {
        new zzan(0);
    }

    public zzan(int i) {
        a();
        a();
    }

    public static int d(zzam zzamVar, Object obj) {
        int iA;
        int iB;
        zzamVar.getClass();
        int iC = 0;
        int iB2 = zzac.b(0);
        if (zzdr.f == null) {
            iB2 += iB2;
        }
        zzdr zzdrVar = zzdr.f;
        zzds zzdsVar = zzds.f;
        Enum r1 = null;
        switch (r1.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                boolean z = zzac.b;
                iC = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                boolean z2 = zzac.b;
                iC = 4;
                break;
            case 2:
                iC = zzac.c(((Long) obj).longValue());
                break;
            case 3:
                iC = zzac.c(((Long) obj).longValue());
                break;
            case 4:
                iC = zzac.c(((Integer) obj).intValue());
                break;
            case 5:
                ((Long) obj).getClass();
                boolean z3 = zzac.b;
                iC = 8;
                break;
            case 6:
                ((Integer) obj).getClass();
                boolean z4 = zzac.b;
                iC = 4;
                break;
            case 7:
                ((Boolean) obj).getClass();
                boolean z5 = zzac.b;
                iC = 1;
                break;
            case 8:
                if (obj instanceof zzt) {
                    boolean z6 = zzac.b;
                    iA = ((zzt) obj).c();
                    iB = zzac.b(iA);
                } else {
                    boolean z7 = zzac.b;
                    iA = zzdq.a((String) obj);
                    iB = zzac.b(iA);
                }
                iC = iA + iB;
                break;
            case 9:
                iC = ((zzce) obj).c();
                break;
            case 10:
                if (obj instanceof zzbo) {
                    iA = ((zzbo) obj).a();
                    iB = zzac.b(iA);
                } else {
                    boolean z8 = zzac.b;
                    iA = ((zzce) obj).c();
                    iB = zzac.b(iA);
                }
                iC = iA + iB;
                break;
            case 11:
                if (obj instanceof zzt) {
                    boolean z9 = zzac.b;
                    iA = ((zzt) obj).c();
                    iB = zzac.b(iA);
                } else {
                    boolean z10 = zzac.b;
                    iA = ((byte[]) obj).length;
                    iB = zzac.b(iA);
                }
                iC = iA + iB;
                break;
            case 12:
                iC = zzac.b(((Integer) obj).intValue());
                break;
            case 13:
                iC = !(obj instanceof zzbb) ? zzac.c(((Integer) obj).intValue()) : zzac.c(((zzbb) obj).g());
                break;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                ((Integer) obj).getClass();
                boolean z11 = zzac.b;
                iC = 4;
                break;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                ((Long) obj).getClass();
                boolean z12 = zzac.b;
                iC = 8;
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iC = zzac.b((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iC = zzac.c((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
            default:
                y5.u("There is no way to get here, but the compiler thinks otherwise.");
                break;
        }
        return iB2 + iC;
    }

    public static final int e(Map.Entry entry) {
        zzam zzamVar = (zzam) entry.getKey();
        entry.getValue();
        zzamVar.f();
        throw null;
    }

    public final void a() {
        if (this.b) {
            return;
        }
        zzcu zzcuVar = this.a;
        int i = zzcuVar.g;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((zzcv) zzcuVar.b(i2)).g;
            if (obj instanceof zzax) {
                zzax zzaxVar = (zzax) obj;
                zzco.c.a(zzaxVar.getClass()).b(zzaxVar);
                zzaxVar.l();
            }
        }
        Iterator it = zzcuVar.c().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof zzax) {
                zzax zzaxVar2 = (zzax) value;
                zzco.c.a(zzaxVar2.getClass()).b(zzaxVar2);
                zzaxVar2.l();
            }
        }
        zzcuVar.a();
        this.b = true;
    }

    public final Iterator b() {
        zzcu zzcuVar = this.a;
        if (zzcuVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.c ? new zzbn(((zzcx) zzcuVar.entrySet()).iterator()) : ((zzcx) zzcuVar.entrySet()).iterator();
    }

    public final void c(zzam zzamVar, Object obj) {
        zzamVar.getClass();
        zzamVar.getClass();
        byte[] bArr = zzbi.a;
        obj.getClass();
        zzdr zzdrVar = zzdr.f;
        zzds zzdsVar = zzds.f;
        throw null;
    }

    public final Object clone() {
        zzan zzanVar = new zzan();
        zzcu zzcuVar = this.a;
        if (zzcuVar.g > 0) {
            zzcv zzcvVar = (zzcv) zzcuVar.b(0);
            zzanVar.c((zzam) zzcvVar.f, zzcvVar.g);
            throw null;
        }
        Iterator it = zzcuVar.c().iterator();
        if (!it.hasNext()) {
            zzanVar.c = this.c;
            return zzanVar;
        }
        Map.Entry entry = (Map.Entry) it.next();
        zzanVar.c((zzam) entry.getKey(), entry.getValue());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzan) {
            return this.a.equals(((zzan) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public zzan() {
    }
}
