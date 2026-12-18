package androidx.appfunctions.service.internal;

import android.os.Parcelable;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.metadata.AppFunctionArrayTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionBooleanTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionBytesTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionDataTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionDoubleTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionFloatTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionIntTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionLongTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionObjectTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionParcelableTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionReferenceTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionStringTypeMetadata;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import defpackage.yb;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"appfunctions-service"}, k = 2, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AppFunctionDataParameterExtractorKt {
    public static final Object a(AppFunctionData appFunctionData, String str, AppFunctionArrayTypeMetadata appFunctionArrayTypeMetadata, boolean z, boolean z2) {
        AppFunctionDataTypeMetadata appFunctionDataTypeMetadata = appFunctionArrayTypeMetadata.c;
        int i = 0;
        if (appFunctionDataTypeMetadata instanceof AppFunctionIntTypeMetadata) {
            if (z2 || z) {
                return appFunctionData.k(str);
            }
            int[] iArrK = appFunctionData.k(str);
            return iArrK == null ? new int[0] : iArrK;
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionLongTypeMetadata) {
            if (z2 || z) {
                return appFunctionData.m(str);
            }
            long[] jArrM = appFunctionData.m(str);
            return jArrM == null ? new long[0] : jArrM;
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionFloatTypeMetadata) {
            if (z2 || z) {
                return appFunctionData.i(str);
            }
            float[] fArrI = appFunctionData.i(str);
            return fArrI == null ? new float[0] : fArrI;
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionDoubleTypeMetadata) {
            if (z2 || z) {
                return appFunctionData.g(str);
            }
            double[] dArrG = appFunctionData.g(str);
            return dArrG == null ? new double[0] : dArrG;
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionBooleanTypeMetadata) {
            if (z2 || z) {
                return appFunctionData.d(str);
            }
            boolean[] zArrD = appFunctionData.d(str);
            return zArrD == null ? new boolean[0] : zArrD;
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionBytesTypeMetadata) {
            j.m("List<ByteArray> is not supported");
            return null;
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionStringTypeMetadata) {
            if (z2 || z) {
                return appFunctionData.p(str);
            }
            List listP = appFunctionData.p(str);
            if (listP != null) {
                return listP;
            }
        } else if (appFunctionDataTypeMetadata instanceof AppFunctionParcelableTypeMetadata) {
            Class clsB = b(((AppFunctionParcelableTypeMetadata) appFunctionDataTypeMetadata).c);
            if (z2 || z) {
                return appFunctionData.o(clsB, str);
            }
            ArrayList arrayListO = appFunctionData.o(clsB, str);
            if (arrayListO != null) {
                return arrayListO;
            }
        } else if (appFunctionDataTypeMetadata instanceof AppFunctionObjectTypeMetadata) {
            if (z2 || z) {
                ArrayList arrayListC = appFunctionData.c(str);
                if (arrayListC != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt.o(arrayListC, 10));
                    int size = arrayListC.size();
                    while (i < size) {
                        Object obj = arrayListC.get(i);
                        i++;
                        AppFunctionData appFunctionData2 = (AppFunctionData) obj;
                        String str2 = ((AppFunctionObjectTypeMetadata) appFunctionDataTypeMetadata).e;
                        if (str2 == null) {
                            j.m("Required value was null.");
                            return null;
                        }
                        appFunctionData2.getClass();
                        arrayList.add(appFunctionData2.a(AppFunctionData.Companion.c(str2)));
                    }
                    return arrayList;
                }
                return null;
            }
            ArrayList arrayListC2 = appFunctionData.c(str);
            if (arrayListC2 != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt.o(arrayListC2, 10));
                int size2 = arrayListC2.size();
                while (i < size2) {
                    Object obj2 = arrayListC2.get(i);
                    i++;
                    AppFunctionData appFunctionData3 = (AppFunctionData) obj2;
                    String str3 = ((AppFunctionObjectTypeMetadata) appFunctionDataTypeMetadata).e;
                    if (str3 == null) {
                        j.m("Required value was null.");
                        return null;
                    }
                    appFunctionData3.getClass();
                    arrayList2.add(appFunctionData3.a(AppFunctionData.Companion.c(str3)));
                }
                return arrayList2;
            }
        } else {
            if (!(appFunctionDataTypeMetadata instanceof AppFunctionReferenceTypeMetadata)) {
                yb.j(appFunctionDataTypeMetadata.getClass(), "Unknown item DataTypeMetadata: ");
                return null;
            }
            if (z2 || z) {
                ArrayList arrayListC3 = appFunctionData.c(str);
                if (arrayListC3 != null) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.o(arrayListC3, 10));
                    int size3 = arrayListC3.size();
                    while (i < size3) {
                        Object obj3 = arrayListC3.get(i);
                        i++;
                        AppFunctionData appFunctionData4 = (AppFunctionData) obj3;
                        String str4 = ((AppFunctionReferenceTypeMetadata) appFunctionDataTypeMetadata).c;
                        if (str4 == null) {
                            j.m("Required value was null.");
                            return null;
                        }
                        appFunctionData4.getClass();
                        arrayList3.add(appFunctionData4.a(AppFunctionData.Companion.c(str4)));
                    }
                    return arrayList3;
                }
                return null;
            }
            ArrayList arrayListC4 = appFunctionData.c(str);
            if (arrayListC4 != null) {
                ArrayList arrayList4 = new ArrayList(CollectionsKt.o(arrayListC4, 10));
                int size4 = arrayListC4.size();
                while (i < size4) {
                    Object obj4 = arrayListC4.get(i);
                    i++;
                    AppFunctionData appFunctionData5 = (AppFunctionData) obj4;
                    String str5 = ((AppFunctionReferenceTypeMetadata) appFunctionDataTypeMetadata).c;
                    if (str5 == null) {
                        j.m("Required value was null.");
                        return null;
                    }
                    appFunctionData5.getClass();
                    arrayList4.add(appFunctionData5.a(AppFunctionData.Companion.c(str5)));
                }
                return arrayList4;
            }
        }
        return EmptyList.f;
    }

    public static final Class b(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (Parcelable.class.isAssignableFrom(cls)) {
                return cls;
            }
            j.m(l.k("Class '", str, "' is not a Parcelable."));
            return null;
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(l.k("Class '", str, "' could not be found."), e);
        }
    }
}
