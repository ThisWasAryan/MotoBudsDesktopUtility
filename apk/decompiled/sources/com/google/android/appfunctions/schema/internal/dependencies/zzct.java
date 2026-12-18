package com.google.android.appfunctions.schema.internal.dependencies;

import defpackage.wa;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzct {
    public static final Class a;
    public static final zzdc b;
    public static final zzde c;

    static {
        Class<?> cls;
        Class<?> cls2;
        Class cls3 = zzf.a;
        zzdc zzdcVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                zzdcVar = (zzdc) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = zzdcVar;
        c = new zzde();
    }

    public static int a(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzac.b(i << 3) + 4) * size;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzac.b(i << 3) + 8) * size;
    }

    public static int c(int i, Object obj, zzcs zzcsVar) {
        int i2 = i << 3;
        if (obj instanceof zzbp) {
            int iB = zzac.b(i2);
            int iA = ((zzbp) obj).a();
            return wa.a(iA, iA, iB);
        }
        int iB2 = zzac.b(i2);
        int iE = ((zzc) obj).e(zzcsVar);
        return wa.a(iE, iE, iB2);
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int e(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzbt)) {
            int iC = 0;
            while (i < size) {
                iC += zzac.c(((Long) list.get(i)).longValue());
                i++;
            }
            return iC;
        }
        zzbt zzbtVar = (zzbt) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += zzac.c(zzbtVar.c(i));
            i++;
        }
        return iC2;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzbt)) {
            int iC = 0;
            while (i < size) {
                iC += zzac.c(((Long) list.get(i)).longValue());
                i++;
            }
            return iC;
        }
        zzbt zzbtVar = (zzbt) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += zzac.c(zzbtVar.c(i));
            i++;
        }
        return iC2;
    }

    public static int g(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzbt)) {
            int iC = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iC += zzac.c((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iC;
        }
        zzbt zzbtVar = (zzbt) list;
        int iC2 = 0;
        while (i < size) {
            long jC = zzbtVar.c(i);
            iC2 += zzac.c((jC >> 63) ^ (jC + jC));
            i++;
        }
        return iC2;
    }

    public static int h(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzay)) {
            int iC = 0;
            while (i < size) {
                iC += zzac.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return iC;
        }
        zzay zzayVar = (zzay) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += zzac.c(zzayVar.c(i));
            i++;
        }
        return iC2;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzay)) {
            int iC = 0;
            while (i < size) {
                iC += zzac.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return iC;
        }
        zzay zzayVar = (zzay) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += zzac.c(zzayVar.c(i));
            i++;
        }
        return iC2;
    }

    public static int j(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzay)) {
            int iB = 0;
            while (i < size) {
                iB += zzac.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iB;
        }
        zzay zzayVar = (zzay) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += zzac.b(zzayVar.c(i));
            i++;
        }
        return iB2;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzay)) {
            int iB = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iB += zzac.b((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iB;
        }
        zzay zzayVar = (zzay) list;
        int iB2 = 0;
        while (i < size) {
            int iC = zzayVar.c(i);
            iB2 += zzac.b((iC >> 31) ^ (iC + iC));
            i++;
        }
        return iB2;
    }
}
