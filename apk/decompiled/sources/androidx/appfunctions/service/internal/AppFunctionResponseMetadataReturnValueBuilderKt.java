package androidx.appfunctions.service.internal;

import android.app.appsearch.GenericDocument;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.AppFunctionDataSpec;
import androidx.appfunctions.metadata.AppFunctionAllOfTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionArrayTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionBooleanTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionBytesTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionComponentsMetadata;
import androidx.appfunctions.metadata.AppFunctionDataTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionDoubleTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionFloatTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionIntTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionLongTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionObjectTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionParcelableTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionReferenceTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionResponseMetadata;
import androidx.appfunctions.metadata.AppFunctionStringTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionUnitTypeMetadata;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.yb;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"appfunctions-service"}, k = 2, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AppFunctionResponseMetadataReturnValueBuilderKt {
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final AppFunctionData a(AppFunctionDataTypeMetadata appFunctionDataTypeMetadata, Object obj, AppFunctionResponseMetadata appFunctionResponseMetadata, AppFunctionComponentsMetadata appFunctionComponentsMetadata) {
        appFunctionResponseMetadata.getClass();
        appFunctionComponentsMetadata.getClass();
        AppFunctionData.Builder builder = new AppFunctionData.Builder(AppFunctionDataSpec.Companion.b(appFunctionResponseMetadata, appFunctionComponentsMetadata));
        if (appFunctionDataTypeMetadata instanceof AppFunctionUnitTypeMetadata) {
            return AppFunctionData.e;
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionLongTypeMetadata) {
            obj.getClass();
            builder.i(((Long) obj).longValue(), "androidAppfunctionsReturnValue");
            return builder.a();
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionIntTypeMetadata) {
            obj.getClass();
            builder.g(((Integer) obj).intValue(), "androidAppfunctionsReturnValue");
            return builder.a();
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionDoubleTypeMetadata) {
            obj.getClass();
            builder.e("androidAppfunctionsReturnValue", ((Double) obj).doubleValue());
            return builder.a();
        }
        boolean z = appFunctionDataTypeMetadata instanceof AppFunctionFloatTypeMetadata;
        GenericDocument.Builder builder2 = builder.c;
        AppFunctionDataSpec appFunctionDataSpec = builder.b;
        if (z) {
            obj.getClass();
            Float f = (Float) obj;
            float fFloatValue = f.floatValue();
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j("androidAppfunctionsReturnValue", Float.TYPE, false, f);
            }
            builder2.setPropertyDouble("androidAppfunctionsReturnValue", fFloatValue);
            return builder.a();
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionBooleanTypeMetadata) {
            obj.getClass();
            builder.d("androidAppfunctionsReturnValue", ((Boolean) obj).booleanValue());
            return builder.a();
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionStringTypeMetadata) {
            obj.getClass();
            builder.j("androidAppfunctionsReturnValue", (String) obj);
            return builder.a();
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionBytesTypeMetadata) {
            j.m("Type of a single byte is not supported");
            return null;
        }
        boolean z2 = appFunctionDataTypeMetadata instanceof AppFunctionParcelableTypeMetadata;
        Bundle bundle = builder.d;
        if (z2) {
            obj.getClass();
            Parcelable parcelable = (Parcelable) obj;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j("androidAppfunctionsReturnValue", parcelable.getClass(), false, parcelable);
            }
            AppFunctionData appFunctionData = AppFunctionData.e;
            bundle.putParcelable(AppFunctionData.Companion.b("androidAppfunctionsReturnValue"), parcelable);
            return builder.a();
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionObjectTypeMetadata) {
            AppFunctionData appFunctionData2 = AppFunctionData.e;
            String str = ((AppFunctionObjectTypeMetadata) appFunctionDataTypeMetadata).e;
            if (str != null) {
                builder.b(AppFunctionData.Companion.e(obj, str), "androidAppfunctionsReturnValue");
                return builder.a();
            }
            j.m("Required value was null.");
            return null;
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionAllOfTypeMetadata) {
            AppFunctionData appFunctionData3 = AppFunctionData.e;
            String str2 = ((AppFunctionAllOfTypeMetadata) appFunctionDataTypeMetadata).d;
            if (str2 != null) {
                builder.b(AppFunctionData.Companion.e(obj, str2), "androidAppfunctionsReturnValue");
                return builder.a();
            }
            j.m("Required value was null.");
            return null;
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionReferenceTypeMetadata) {
            AppFunctionData appFunctionData4 = AppFunctionData.e;
            String str3 = ((AppFunctionReferenceTypeMetadata) appFunctionDataTypeMetadata).c;
            if (str3 != null) {
                builder.b(AppFunctionData.Companion.e(obj, str3), "androidAppfunctionsReturnValue");
                return builder.a();
            }
            j.m("Required value was null.");
            return null;
        }
        if (!(appFunctionDataTypeMetadata instanceof AppFunctionArrayTypeMetadata)) {
            yb.j(appFunctionDataTypeMetadata.getClass(), "Unknown DataTypeMetadata: ");
            return null;
        }
        AppFunctionDataTypeMetadata appFunctionDataTypeMetadata2 = ((AppFunctionArrayTypeMetadata) appFunctionDataTypeMetadata).c;
        if (appFunctionDataTypeMetadata2 instanceof AppFunctionLongTypeMetadata) {
            obj.getClass();
            long[] jArr = (long[]) obj;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j("androidAppfunctionsReturnValue", Long.TYPE, true, jArr);
            }
            builder2.setPropertyLong("androidAppfunctionsReturnValue", Arrays.copyOf(jArr, jArr.length));
            return builder.a();
        }
        if (appFunctionDataTypeMetadata2 instanceof AppFunctionIntTypeMetadata) {
            obj.getClass();
            builder.h("androidAppfunctionsReturnValue", (int[]) obj);
            return builder.a();
        }
        if (appFunctionDataTypeMetadata2 instanceof AppFunctionDoubleTypeMetadata) {
            obj.getClass();
            double[] dArr = (double[]) obj;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j("androidAppfunctionsReturnValue", Double.TYPE, true, dArr);
            }
            builder2.setPropertyDouble("androidAppfunctionsReturnValue", Arrays.copyOf(dArr, dArr.length));
            return builder.a();
        }
        if (appFunctionDataTypeMetadata2 instanceof AppFunctionFloatTypeMetadata) {
            obj.getClass();
            builder.f("androidAppfunctionsReturnValue", (float[]) obj);
            return builder.a();
        }
        if (appFunctionDataTypeMetadata2 instanceof AppFunctionBooleanTypeMetadata) {
            obj.getClass();
            boolean[] zArr = (boolean[]) obj;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j("androidAppfunctionsReturnValue", Boolean.TYPE, true, zArr);
            }
            builder2.setPropertyBoolean("androidAppfunctionsReturnValue", Arrays.copyOf(zArr, zArr.length));
            return builder.a();
        }
        if (appFunctionDataTypeMetadata2 instanceof AppFunctionStringTypeMetadata) {
            obj.getClass();
            builder.k("androidAppfunctionsReturnValue", (List) obj);
            return builder.a();
        }
        if (appFunctionDataTypeMetadata2 instanceof AppFunctionBytesTypeMetadata) {
            obj.getClass();
            byte[] bArr = (byte[]) obj;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j("androidAppfunctionsReturnValue", Byte.TYPE, true, bArr);
            }
            builder2.setPropertyBytes("androidAppfunctionsReturnValue", bArr);
            return builder.a();
        }
        if (appFunctionDataTypeMetadata2 instanceof AppFunctionParcelableTypeMetadata) {
            obj.getClass();
            List list = (List) obj;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j("androidAppfunctionsReturnValue", Parcelable.class, true, list);
            }
            AppFunctionData appFunctionData5 = AppFunctionData.e;
            bundle.putParcelableArrayList(AppFunctionData.Companion.b("androidAppfunctionsReturnValue"), new ArrayList<>(list));
            return builder.a();
        }
        if (appFunctionDataTypeMetadata2 instanceof AppFunctionObjectTypeMetadata) {
            obj.getClass();
            List list2 = (List) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.o(list2, 10));
            for (Object obj2 : list2) {
                AppFunctionData appFunctionData6 = AppFunctionData.e;
                String str4 = ((AppFunctionObjectTypeMetadata) appFunctionDataTypeMetadata2).e;
                if (str4 == null) {
                    j.m("Required value was null.");
                    return null;
                }
                arrayList.add(AppFunctionData.Companion.e(obj2, str4));
            }
            builder.c("androidAppfunctionsReturnValue", arrayList);
            return builder.a();
        }
        if (appFunctionDataTypeMetadata2 instanceof AppFunctionAllOfTypeMetadata) {
            obj.getClass();
            List list3 = (List) obj;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.o(list3, 10));
            for (Object obj3 : list3) {
                AppFunctionData appFunctionData7 = AppFunctionData.e;
                String str5 = ((AppFunctionAllOfTypeMetadata) appFunctionDataTypeMetadata2).d;
                if (str5 == null) {
                    j.m("Required value was null.");
                    return null;
                }
                arrayList2.add(AppFunctionData.Companion.e(obj3, str5));
            }
            builder.c("androidAppfunctionsReturnValue", arrayList2);
            return builder.a();
        }
        if (!(appFunctionDataTypeMetadata2 instanceof AppFunctionReferenceTypeMetadata)) {
            yb.j(appFunctionDataTypeMetadata2.getClass(), "Unknown item DataTypeMetadata: ");
            return null;
        }
        obj.getClass();
        List list4 = (List) obj;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.o(list4, 10));
        for (Object obj4 : list4) {
            AppFunctionData appFunctionData8 = AppFunctionData.e;
            String str6 = ((AppFunctionReferenceTypeMetadata) appFunctionDataTypeMetadata2).c;
            if (str6 == null) {
                j.m("Required value was null.");
                return null;
            }
            arrayList3.add(AppFunctionData.Companion.e(obj4, str6));
        }
        builder.c("androidAppfunctionsReturnValue", arrayList3);
        return builder.a();
    }
}
