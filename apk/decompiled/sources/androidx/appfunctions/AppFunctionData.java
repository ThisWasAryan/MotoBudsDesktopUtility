package androidx.appfunctions;

import android.app.appsearch.GenericDocument;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ext.SdkExtensions;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import defpackage.y5;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt$asList$3;
import kotlin.collections.ArraysKt___ArraysJvmKt$asList$5;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/appfunctions/AppFunctionData;", "", "Builder", "Companion", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AppFunctionData {
    public static final AppFunctionData e;
    public final AppFunctionDataSpec a;
    public final GenericDocument b;
    public final Bundle c;
    public final String d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/appfunctions/AppFunctionData$Companion;", "", "", "DEFAULT_BOOLEAN", "Z", "", "DEFAULT_FLOAT", "F", "", "DEFAULT_DOUBLE", "D", "", "DEFAULT_INT", "I", "", "DEFAULT_LONG", "J", "", "LEGACY_ID_FIELD_KEY", "Ljava/lang/String;", "Landroidx/appfunctions/AppFunctionData;", "EMPTY", "Landroidx/appfunctions/AppFunctionData;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final String a(int i, String str) {
            AppFunctionData appFunctionData = AppFunctionData.e;
            return "property/" + str + '[' + i + ']';
        }

        public static final String b(String str) {
            AppFunctionData appFunctionData = AppFunctionData.e;
            return l.j("property/", str);
        }

        public static Class c(String str) {
            try {
                return Class.forName(str);
            } catch (Exception e) {
                Log.d("AppFunctions", "Unable to find serializable class " + str, e);
                j.x(l.j("Unable to find serializable class ", str));
                return null;
            }
        }

        public static AppFunctionSerializableFactory d(Class cls) {
            String packageName;
            if (ArraysKt.Z(new String[]{Reflection.a(LocalDateTime.class).j(), Reflection.a(Uri.class).j()}).contains(cls.getSimpleName())) {
                packageName = "androidx.appfunctions.internal.serializableproxies";
            } else {
                packageName = cls.getPackageName();
                packageName.getClass();
            }
            String name = cls.getName();
            try {
                Object objNewInstance = Class.forName(packageName + '.' + l.k("$", StringsKt.W('.', name, name), "Factory")).getDeclaredConstructor(null).newInstance(null);
                objNewInstance.getClass();
                return (AppFunctionSerializableFactory) objNewInstance;
            } catch (Exception e) {
                Log.d("AppFunctions", "Unable to create AppFunctionSerializableFactory for " + cls, e);
                y5.p(cls, "Unable to create AppFunctionSerializableFactory for ");
                return null;
            }
        }

        public static AppFunctionData e(Object obj, String str) {
            obj.getClass();
            str.getClass();
            Class clsC = c(str);
            try {
                return d(clsC).toAppFunctionData(obj);
            } catch (Exception e) {
                Log.d("AppFunctions", "Something went wrong while serialize " + obj + " of class " + clsC, e);
                y5.o(clsC, ". Is the class annotated with @AppFunctionSerializable?", "Unable to serialize ");
                return null;
            }
        }
    }

    static {
        GenericDocument genericDocumentBuild = new GenericDocument.Builder("", "", "").build();
        genericDocumentBuild.getClass();
        Bundle bundle = Bundle.EMPTY;
        bundle.getClass();
        e = new AppFunctionData(null, genericDocumentBuild, bundle);
    }

    public AppFunctionData(AppFunctionDataSpec appFunctionDataSpec, GenericDocument genericDocument, Bundle bundle) {
        genericDocument.getClass();
        bundle.getClass();
        this.a = appFunctionDataSpec;
        this.b = genericDocument;
        this.c = bundle;
        bundle.setClassLoader(AppFunctionData.class.getClassLoader());
        String id = genericDocument.getId();
        id.getClass();
        this.d = id;
    }

    public static boolean r(double d) {
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            return true;
        }
        return d <= 3.4028234663852886E38d && d >= -3.4028234663852886E38d;
    }

    public final Object a(Class cls) {
        try {
            return Companion.d(cls).fromAppFunctionData(this);
        } catch (Exception e2) {
            Log.d("AppFunctions", "Something went wrong while deserialize " + this + " to " + cls, e2);
            y5.o(cls, ". Is the class annotated with @AppFunctionSerializable?", "Unable to deserialize ");
            return null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final AppFunctionData b(String str) {
        str.getClass();
        GenericDocument[] genericDocumentArr = (GenericDocument[]) s(GenericDocument[].class, str);
        AppFunctionData appFunctionData = null;
        AppFunctionDataSpec appFunctionDataSpecF = null;
        appFunctionData = null;
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (genericDocumentArr != null && genericDocumentArr.length != 0) {
            if (appFunctionDataSpec != null) {
                String schemaType = genericDocumentArr[0].getSchemaType();
                schemaType.getClass();
                appFunctionDataSpecF = appFunctionDataSpec.f(str, schemaType);
            }
            GenericDocument genericDocument = genericDocumentArr[0];
            Bundle bundle = this.c.getBundle(Companion.b(str));
            if (bundle == null) {
                bundle = Bundle.EMPTY;
            }
            bundle.getClass();
            appFunctionData = new AppFunctionData(appFunctionDataSpecF, genericDocument, bundle);
        }
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, AppFunctionData.class, false, appFunctionData);
        }
        return appFunctionData;
    }

    public final ArrayList c(String str) {
        AppFunctionDataSpec appFunctionDataSpecF;
        str.getClass();
        GenericDocument[] genericDocumentArr = (GenericDocument[]) s(GenericDocument[].class, str);
        ArrayList arrayList = null;
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (genericDocumentArr != null) {
            ArrayList arrayList2 = new ArrayList(genericDocumentArr.length);
            int length = genericDocumentArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                GenericDocument genericDocument = genericDocumentArr[i];
                int i3 = i2 + 1;
                if (appFunctionDataSpec != null) {
                    String schemaType = genericDocument.getSchemaType();
                    schemaType.getClass();
                    appFunctionDataSpecF = appFunctionDataSpec.f(str, schemaType);
                } else {
                    appFunctionDataSpecF = null;
                }
                Bundle bundle = this.c.getBundle(Companion.a(i2, str));
                if (bundle == null) {
                    bundle = Bundle.EMPTY;
                }
                bundle.getClass();
                arrayList2.add(new AppFunctionData(appFunctionDataSpecF, genericDocument, bundle));
                i++;
                i2 = i3;
            }
            arrayList = arrayList2;
        }
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, AppFunctionData.class, true, arrayList);
        }
        return arrayList;
    }

    public final boolean[] d(String str) {
        str.getClass();
        boolean[] zArr = (boolean[]) s(boolean[].class, str);
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, Boolean.TYPE, true, zArr);
        }
        return zArr;
    }

    public final Boolean e(String str) {
        str.getClass();
        boolean[] zArr = (boolean[]) s(boolean[].class, str);
        Boolean boolValueOf = (zArr == null || zArr.length == 0) ? null : Boolean.valueOf(zArr[0]);
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, Boolean.TYPE, false, boolValueOf);
        }
        return boolValueOf;
    }

    public final byte[] f(String str) {
        str.getClass();
        byte[][] bArr = (byte[][]) s(byte[][].class, str);
        byte[] bArr2 = (bArr == null || bArr.length == 0) ? null : bArr[0];
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, Byte.TYPE, true, bArr2);
        }
        return bArr2;
    }

    public final double[] g(String str) {
        str.getClass();
        double[] dArr = (double[]) s(double[].class, str);
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, Double.TYPE, true, dArr);
        }
        return dArr;
    }

    public final Double h(String str) {
        str.getClass();
        double[] dArr = (double[]) s(double[].class, str);
        Double dValueOf = (dArr == null || dArr.length == 0) ? null : Double.valueOf(dArr[0]);
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, Double.TYPE, false, dValueOf);
        }
        return dValueOf;
    }

    public final float[] i(String str) {
        str.getClass();
        double[] dArr = (double[]) s(double[].class, str);
        float[] fArrH0 = null;
        if (dArr != null) {
            ArrayList arrayList = new ArrayList(dArr.length);
            for (double d : dArr) {
                if (!r(d)) {
                    j.m(l.k("One of the value associated with ", str, " is not within the range of Float"));
                    return null;
                }
                arrayList.add(Float.valueOf((float) d));
            }
            fArrH0 = CollectionsKt.h0(arrayList);
        }
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, Float.TYPE, true, fArrH0);
        }
        return fArrH0;
    }

    public final Float j(String str) {
        str.getClass();
        double[] dArr = (double[]) s(double[].class, str);
        Double dValueOf = (dArr == null || dArr.length == 0) ? null : Double.valueOf(dArr[0]);
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, Float.TYPE, false, dValueOf);
        }
        if (dValueOf != null && !r(dValueOf.doubleValue())) {
            j.m(l.k("The value associated with ", str, " is not within the range of Float"));
            return null;
        }
        if (dValueOf != null) {
            return Float.valueOf((float) dValueOf.doubleValue());
        }
        return null;
    }

    public final int[] k(String str) {
        str.getClass();
        long[] jArr = (long[]) s(long[].class, str);
        int[] iArrJ0 = null;
        if (jArr != null) {
            ArrayList arrayList = new ArrayList(jArr.length);
            for (long j : jArr) {
                if (j < -2147483648L || j > 2147483647L) {
                    j.m(l.k("One of the value associated with ", str, " is not within the range of Int"));
                    return null;
                }
                arrayList.add(Integer.valueOf((int) j));
            }
            iArrJ0 = CollectionsKt.j0(arrayList);
        }
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, Integer.TYPE, true, iArrJ0);
        }
        return iArrJ0;
    }

    public final Integer l(String str) {
        str.getClass();
        long[] jArr = (long[]) s(long[].class, str);
        Long lValueOf = (jArr == null || jArr.length == 0) ? null : Long.valueOf(jArr[0]);
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (jLongValue < -2147483648L || jLongValue > 2147483647L) {
                j.m(l.k("The value associated with ", str, " is not within the range of Int"));
                return null;
            }
        }
        Integer numValueOf = lValueOf != null ? Integer.valueOf((int) lValueOf.longValue()) : null;
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, Integer.TYPE, false, numValueOf);
        }
        return numValueOf;
    }

    public final long[] m(String str) {
        str.getClass();
        long[] jArr = (long[]) s(long[].class, str);
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, Long.TYPE, true, jArr);
        }
        return jArr;
    }

    public final Long n(String str) {
        str.getClass();
        long[] jArr = (long[]) s(long[].class, str);
        Long lValueOf = (jArr == null || jArr.length == 0) ? null : Long.valueOf(jArr[0]);
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, Long.TYPE, false, lValueOf);
        }
        return lValueOf;
    }

    public final ArrayList o(Class cls, String str) {
        str.getClass();
        ClassLoader classLoader = cls.getClassLoader();
        Bundle bundle = this.c;
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(Companion.b(str), cls);
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, cls, true, parcelableArrayList);
        }
        if (parcelableArrayList == null) {
            return null;
        }
        if (!parcelableArrayList.isEmpty()) {
            int size = parcelableArrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = parcelableArrayList.get(i);
                i++;
                if (!cls.isInstance((Parcelable) obj)) {
                    return null;
                }
            }
        }
        return parcelableArrayList;
    }

    public final List p(String str) {
        List listAsList;
        str.getClass();
        String[] strArr = (String[]) s(String[].class, str);
        if (strArr != null) {
            listAsList = Arrays.asList(strArr);
            listAsList.getClass();
        } else {
            listAsList = null;
        }
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, String.class, true, listAsList);
        }
        return listAsList;
    }

    public final String q(String str) {
        str.getClass();
        String[] strArr = (String[]) s(String[].class, str);
        String str2 = null;
        if (str.equals("id")) {
            String str3 = this.d;
            if (str3.length() != 0) {
                str2 = str3;
            } else if (strArr != null) {
                if (strArr.length == 0) {
                    strArr = null;
                }
                if (strArr != null) {
                    str2 = strArr[0];
                }
            }
        } else if (strArr != null && strArr.length != 0) {
            str2 = strArr[0];
        }
        AppFunctionDataSpec appFunctionDataSpec = this.a;
        if (appFunctionDataSpec != null) {
            appFunctionDataSpec.i(str, String.class, false, str2);
        }
        return str2;
    }

    public final Object s(Class cls, String str) {
        try {
            Object property = this.b.getProperty(str);
            if (property != null) {
                return cls.cast(property);
            }
            return null;
        } catch (ClassCastException e2) {
            throw new IllegalArgumentException(l.k("Found the property under [", str, "] but data type does not match with the request."), e2);
        }
    }

    public final void t(Function1 function1) {
        AppFunctionUriGrant appFunctionUriGrant;
        GenericDocument genericDocument = this.b;
        String schemaType = genericDocument.getSchemaType();
        schemaType.getClass();
        if (schemaType.equals(AppFunctionUriGrant.class.getCanonicalName())) {
            try {
                appFunctionUriGrant = (AppFunctionUriGrant) a(AppFunctionUriGrant.class);
            } catch (Exception e2) {
                Log.d("AppFunctions", "Unexpected error while visiting AppFunctionUriGrant", e2);
                appFunctionUriGrant = null;
            }
            if (appFunctionUriGrant != null) {
                function1.i(appFunctionUriGrant);
            }
        }
        for (String str : genericDocument.getPropertyNames()) {
            try {
                str.getClass();
                AppFunctionData appFunctionDataB = b(str);
                if (appFunctionDataB != null) {
                    appFunctionDataB.t(function1);
                }
            } catch (Exception unused) {
            }
            try {
                str.getClass();
                List listC = c(str);
                if (listC == null) {
                    listC = EmptyList.f;
                }
                Iterator it = listC.iterator();
                while (it.hasNext()) {
                    ((AppFunctionData) it.next()).t(function1);
                }
            } catch (Exception unused2) {
            }
        }
    }

    public final String toString() {
        return "AppFunctionData(genericDocument=" + this.b + ", extras=" + this.c + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/AppFunctionData$Builder;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Builder {
        public final String a;
        public final AppFunctionDataSpec b;
        public final GenericDocument.Builder c;
        public final Bundle d;

        public Builder(AppFunctionDataSpec appFunctionDataSpec) {
            this.d = new Bundle();
            this.b = appFunctionDataSpec;
            this.a = appFunctionDataSpec.d();
            this.c = new GenericDocument.Builder("", "", appFunctionDataSpec.d());
        }

        public final AppFunctionData a() {
            Set<String> setKeySet;
            GenericDocument genericDocumentBuild = this.c.build();
            genericDocumentBuild.getClass();
            Bundle bundle = this.d;
            AppFunctionDataSpec appFunctionDataSpec = this.b;
            AppFunctionData appFunctionData = new AppFunctionData(appFunctionDataSpec, genericDocumentBuild, bundle);
            if (appFunctionDataSpec != null && (setKeySet = ((AppFunctionDataSpec.ObjectSpec) appFunctionDataSpec).a.c.keySet()) != null) {
                for (String str : setKeySet) {
                    if (appFunctionDataSpec.g(str)) {
                        AppFunctionDataSpec appFunctionDataSpec2 = appFunctionData.a;
                        if (appFunctionDataSpec2 != null && appFunctionDataSpec2.c(str) == null) {
                            j.x("There is no metadata associated with ".concat(str));
                            return null;
                        }
                        if (!str.equals("id") && appFunctionData.b.getProperty(str) == null) {
                            Bundle bundle2 = appFunctionData.c;
                            if (bundle2.containsKey(str)) {
                                continue;
                            } else {
                                AppFunctionData appFunctionData2 = AppFunctionData.e;
                                if (!bundle2.containsKey(Companion.b(str))) {
                                    j.x(l.o(l.s("Missing required property: '", str, "' for object '"), this.a, '\''));
                                    return null;
                                }
                            }
                        }
                    }
                }
            }
            return appFunctionData;
        }

        public final void b(AppFunctionData appFunctionData, String str) {
            appFunctionData.getClass();
            GenericDocument genericDocument = appFunctionData.b;
            Bundle bundle = appFunctionData.c;
            AppFunctionDataSpec appFunctionDataSpec = this.b;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j(str, AppFunctionData.class, false, appFunctionData);
            }
            if (appFunctionDataSpec != null) {
                String schemaType = genericDocument.getSchemaType();
                schemaType.getClass();
                appFunctionDataSpec.f(str, schemaType);
            }
            this.c.setPropertyDocument(str, genericDocument);
            if (bundle.isEmpty()) {
                return;
            }
            AppFunctionData appFunctionData2 = AppFunctionData.e;
            this.d.putBundle(Companion.b(str), bundle);
        }

        public final void c(String str, ArrayList arrayList) {
            AppFunctionDataSpec appFunctionDataSpec = this.b;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j(str, AppFunctionData.class, true, arrayList);
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.o(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                arrayList2.add(((AppFunctionData) obj).b);
            }
            GenericDocument[] genericDocumentArr = (GenericDocument[]) arrayList2.toArray(new GenericDocument[0]);
            this.c.setPropertyDocument(str, (GenericDocument[]) Arrays.copyOf(genericDocumentArr, genericDocumentArr.length));
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt.e0();
                    throw null;
                }
                AppFunctionData appFunctionData = (AppFunctionData) obj2;
                if (appFunctionDataSpec != null) {
                    String schemaType = appFunctionData.b.getSchemaType();
                    schemaType.getClass();
                    appFunctionDataSpec.f(str, schemaType);
                }
                if (!appFunctionData.c.isEmpty()) {
                    AppFunctionData appFunctionData2 = AppFunctionData.e;
                    this.d.putBundle(Companion.a(i, str), appFunctionData.c);
                }
                i = i4;
            }
        }

        public final void d(String str, boolean z) {
            AppFunctionDataSpec appFunctionDataSpec = this.b;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j(str, Boolean.TYPE, false, Boolean.valueOf(z));
            }
            this.c.setPropertyBoolean(str, z);
        }

        public final void e(String str, double d) {
            AppFunctionDataSpec appFunctionDataSpec = this.b;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j(str, Double.TYPE, false, Double.valueOf(d));
            }
            this.c.setPropertyDouble(str, d);
        }

        public final void f(String str, float[] fArr) {
            fArr.getClass();
            AppFunctionDataSpec appFunctionDataSpec = this.b;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j(str, Float.TYPE, true, fArr);
            }
            ArraysKt___ArraysJvmKt$asList$5 arraysKt___ArraysJvmKt$asList$5 = new ArraysKt___ArraysJvmKt$asList$5(fArr);
            ArrayList arrayList = new ArrayList(CollectionsKt.o(arraysKt___ArraysJvmKt$asList$5, 10));
            Iterator it = arraysKt___ArraysJvmKt$asList$5.iterator();
            while (it.hasNext()) {
                arrayList.add(Double.valueOf(((Number) it.next()).floatValue()));
            }
            double[] dArrG0 = CollectionsKt.g0(arrayList);
            this.c.setPropertyDouble(str, Arrays.copyOf(dArrG0, dArrG0.length));
        }

        public final void g(int i, String str) {
            AppFunctionDataSpec appFunctionDataSpec = this.b;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j(str, Integer.TYPE, false, Integer.valueOf(i));
            }
            this.c.setPropertyLong(str, i);
        }

        public final void h(String str, int[] iArr) {
            iArr.getClass();
            AppFunctionDataSpec appFunctionDataSpec = this.b;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j(str, Integer.TYPE, true, iArr);
            }
            ArraysKt___ArraysJvmKt$asList$3 arraysKt___ArraysJvmKt$asList$3 = new ArraysKt___ArraysJvmKt$asList$3(iArr);
            ArrayList arrayList = new ArrayList(CollectionsKt.o(arraysKt___ArraysJvmKt$asList$3, 10));
            Iterator it = arraysKt___ArraysJvmKt$asList$3.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((Number) it.next()).intValue()));
            }
            long[] jArrL0 = CollectionsKt.l0(arrayList);
            this.c.setPropertyLong(str, Arrays.copyOf(jArrL0, jArrL0.length));
        }

        public final void i(long j, String str) {
            AppFunctionDataSpec appFunctionDataSpec = this.b;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j(str, Long.TYPE, false, Long.valueOf(j));
            }
            this.c.setPropertyLong(str, j);
        }

        public final void j(String str, String str2) {
            str2.getClass();
            AppFunctionDataSpec appFunctionDataSpec = this.b;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j(str, String.class, false, str2);
            }
            GenericDocument.Builder builder = this.c;
            builder.setPropertyString(str, str2);
            if (str.equals("id")) {
                if (SdkExtensions.getExtensionVersion(33) >= 13) {
                    builder.setId(str2);
                } else {
                    Log.wtf("AppFunctions", "setId method in GenericDocument isn't supported on the current device.");
                }
            }
        }

        public final void k(String str, List list) {
            list.getClass();
            AppFunctionDataSpec appFunctionDataSpec = this.b;
            if (appFunctionDataSpec != null) {
                appFunctionDataSpec.j(str, new String().getClass(), true, list);
            }
            String[] strArr = (String[]) list.toArray(new String[0]);
            this.c.setPropertyString(str, (String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public Builder(String str) {
            str.getClass();
            this.d = new Bundle();
            this.a = str;
            this.b = null;
            this.c = new GenericDocument.Builder("", "", str);
        }
    }
}
