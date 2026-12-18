package androidx.appsearch.app;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.appsearch.safeparcel.GenericDocumentParcel;
import androidx.appsearch.safeparcel.PropertyParcel;
import androidx.appsearch.util.IndentingStringBuilder;
import androidx.collection.ArrayMap;
import defpackage.e3;
import defpackage.j;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class GenericDocument {
    public final GenericDocumentParcel a;

    static {
        new GenericDocument(new Builder("", "", "").a.a());
    }

    public GenericDocument(GenericDocumentParcel genericDocumentParcel) {
        Objects.requireNonNull(genericDocumentParcel);
        this.a = genericDocumentParcel;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    public static Object i(PropertyPath propertyPath, int i, Map map) {
        GenericDocumentParcel[] genericDocumentParcelArr;
        ArrayList arrayList = propertyPath.f;
        Objects.requireNonNull(map);
        while (i < arrayList.size()) {
            PropertyPath.PathSegment pathSegment = (PropertyPath.PathSegment) arrayList.get(i);
            Object objCopyOfRange = map.get(pathSegment.a);
            if (objCopyOfRange == null) {
                break;
            }
            int i2 = pathSegment.b;
            if (i2 != -1) {
                PropertyParcel propertyParcel = (PropertyParcel) objCopyOfRange;
                String[] strArr = propertyParcel.g;
                if (strArr == null) {
                    long[] jArr = propertyParcel.h;
                    if (jArr == null) {
                        double[] dArr = propertyParcel.i;
                        if (dArr == null) {
                            boolean[] zArr = propertyParcel.j;
                            if (zArr == null) {
                                byte[][] bArr = propertyParcel.k;
                                if (bArr == null) {
                                    Object[] objArr = propertyParcel.l;
                                    if (objArr == null) {
                                        EmbeddingVector[] embeddingVectorArr = propertyParcel.m;
                                        if (embeddingVectorArr == null) {
                                            j.m(e3.h(objCopyOfRange, "Unsupported value type: "));
                                            return null;
                                        }
                                        if (i2 < embeddingVectorArr.length) {
                                            objCopyOfRange = Arrays.copyOfRange(embeddingVectorArr, i2, i2 + 1);
                                        } else {
                                            objCopyOfRange = null;
                                        }
                                    } else if (i2 < objArr.length) {
                                        objCopyOfRange = objArr[i2];
                                    } else {
                                        objCopyOfRange = null;
                                    }
                                } else if (i2 < bArr.length) {
                                    objCopyOfRange = Arrays.copyOfRange(bArr, i2, i2 + 1);
                                } else {
                                    objCopyOfRange = null;
                                }
                            } else if (i2 < zArr.length) {
                                objCopyOfRange = Arrays.copyOfRange(zArr, i2, i2 + 1);
                            } else {
                                objCopyOfRange = null;
                            }
                        } else if (i2 < dArr.length) {
                            objCopyOfRange = Arrays.copyOfRange(dArr, i2, i2 + 1);
                        } else {
                            objCopyOfRange = null;
                        }
                    } else if (i2 < jArr.length) {
                        objCopyOfRange = Arrays.copyOfRange(jArr, i2, i2 + 1);
                    } else {
                        objCopyOfRange = null;
                    }
                } else if (i2 < strArr.length) {
                    objCopyOfRange = Arrays.copyOfRange(strArr, i2, i2 + 1);
                } else {
                    objCopyOfRange = null;
                }
            }
            if (objCopyOfRange == null || i == arrayList.size() - 1) {
                if (objCopyOfRange == null || !(objCopyOfRange instanceof PropertyParcel)) {
                    return objCopyOfRange;
                }
                PropertyParcel propertyParcel2 = (PropertyParcel) objCopyOfRange;
                String[] strArr2 = propertyParcel2.g;
                if (strArr2 != null) {
                    return strArr2;
                }
                long[] jArr2 = propertyParcel2.h;
                if (jArr2 != null) {
                    return jArr2;
                }
                double[] dArr2 = propertyParcel2.i;
                if (dArr2 != null) {
                    return dArr2;
                }
                boolean[] zArr2 = propertyParcel2.j;
                if (zArr2 != null) {
                    return zArr2;
                }
                byte[][] bArr2 = propertyParcel2.k;
                if (bArr2 != null) {
                    return bArr2;
                }
                GenericDocumentParcel[] genericDocumentParcelArr2 = propertyParcel2.l;
                if (genericDocumentParcelArr2 != null) {
                    return genericDocumentParcelArr2;
                }
                EmbeddingVector[] embeddingVectorArr2 = propertyParcel2.m;
                if (embeddingVectorArr2 != null) {
                    return embeddingVectorArr2;
                }
                return null;
            }
            if (objCopyOfRange instanceof GenericDocumentParcel) {
                map = ((GenericDocumentParcel) objCopyOfRange).n;
            } else {
                if (!(objCopyOfRange instanceof PropertyParcel) || (genericDocumentParcelArr = ((PropertyParcel) objCopyOfRange).l) == null) {
                    Log.e("AppSearchGenericDocumen", "Failed to apply path to document; no nested value found: " + propertyPath);
                    return null;
                }
                if (genericDocumentParcelArr.length != 1) {
                    ArrayList arrayList2 = new ArrayList(genericDocumentParcelArr.length);
                    for (GenericDocumentParcel genericDocumentParcel : genericDocumentParcelArr) {
                        Object objI = i(propertyPath, i + 1, genericDocumentParcel.n);
                        if (objI != null) {
                            arrayList2.add(objI);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        break;
                    }
                    Object obj = arrayList2.get(0);
                    if (obj instanceof String[]) {
                        int length = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            length += ((String[]) arrayList2.get(i3)).length;
                        }
                        String[] strArr3 = new String[length];
                        int length2 = 0;
                        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                            String[] strArr4 = (String[]) arrayList2.get(i4);
                            System.arraycopy(strArr4, 0, strArr3, length2, strArr4.length);
                            length2 += strArr4.length;
                        }
                        return strArr3;
                    }
                    if (obj instanceof long[]) {
                        int length3 = 0;
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            length3 += ((long[]) arrayList2.get(i5)).length;
                        }
                        long[] jArr3 = new long[length3];
                        int length4 = 0;
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            long[] jArr4 = (long[]) arrayList2.get(i6);
                            System.arraycopy(jArr4, 0, jArr3, length4, jArr4.length);
                            length4 += jArr4.length;
                        }
                        return jArr3;
                    }
                    if (obj instanceof double[]) {
                        int length5 = 0;
                        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                            length5 += ((double[]) arrayList2.get(i7)).length;
                        }
                        double[] dArr3 = new double[length5];
                        int length6 = 0;
                        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                            double[] dArr4 = (double[]) arrayList2.get(i8);
                            System.arraycopy(dArr4, 0, dArr3, length6, dArr4.length);
                            length6 += dArr4.length;
                        }
                        return dArr3;
                    }
                    if (obj instanceof boolean[]) {
                        int length7 = 0;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            length7 += ((boolean[]) arrayList2.get(i9)).length;
                        }
                        boolean[] zArr3 = new boolean[length7];
                        int length8 = 0;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            boolean[] zArr4 = (boolean[]) arrayList2.get(i10);
                            System.arraycopy(zArr4, 0, zArr3, length8, zArr4.length);
                            length8 += zArr4.length;
                        }
                        return zArr3;
                    }
                    if (obj instanceof byte[][]) {
                        int length9 = 0;
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            length9 += ((byte[][]) arrayList2.get(i11)).length;
                        }
                        byte[][] bArr3 = new byte[length9][];
                        int length10 = 0;
                        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                            byte[][] bArr4 = (byte[][]) arrayList2.get(i12);
                            System.arraycopy(bArr4, 0, bArr3, length10, bArr4.length);
                            length10 += bArr4.length;
                        }
                        return bArr3;
                    }
                    if (!(obj instanceof GenericDocumentParcel[])) {
                        j.m(e3.h(obj, "Unexpected property type: "));
                        return null;
                    }
                    int length11 = 0;
                    for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                        length11 += ((GenericDocumentParcel[]) arrayList2.get(i13)).length;
                    }
                    GenericDocumentParcel[] genericDocumentParcelArr3 = new GenericDocumentParcel[length11];
                    int length12 = 0;
                    for (int i14 = 0; i14 < arrayList2.size(); i14++) {
                        GenericDocumentParcel[] genericDocumentParcelArr4 = (GenericDocumentParcel[]) arrayList2.get(i14);
                        System.arraycopy(genericDocumentParcelArr4, 0, genericDocumentParcelArr3, length12, genericDocumentParcelArr4.length);
                        length12 += genericDocumentParcelArr4.length;
                    }
                    return genericDocumentParcelArr3;
                }
                map = genericDocumentParcelArr[0].n;
            }
            i++;
        }
        return null;
    }

    public static Object j(String str, Object obj, Class cls) {
        if (obj == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException e) {
            Log.w("AppSearchGenericDocumen", "Error casting to requested type for path \"" + str + "\"", e);
            return null;
        }
    }

    public static void l(String str, int i, String str2) {
        if (i > 1) {
            StringBuilder sbQ = e3.q("The value for \"", i, str2, "\" contains ", " elements. Only the first one will be returned from getProperty");
            sbQ.append(str);
            sbQ.append("(). Try getProperty");
            sbQ.append(str);
            sbQ.append("Array().");
            Log.w("AppSearchGenericDocumen", sbQ.toString());
        }
    }

    public final void a(IndentingStringBuilder indentingStringBuilder) {
        indentingStringBuilder.a("{\n");
        indentingStringBuilder.c();
        indentingStringBuilder.a("namespace: \"");
        GenericDocumentParcel genericDocumentParcel = this.a;
        indentingStringBuilder.a(genericDocumentParcel.f);
        indentingStringBuilder.a("\",\n");
        indentingStringBuilder.a("id: \"");
        indentingStringBuilder.a(genericDocumentParcel.g);
        indentingStringBuilder.a("\",\n");
        indentingStringBuilder.a("score: ");
        indentingStringBuilder.a(Integer.valueOf(genericDocumentParcel.k).toString());
        indentingStringBuilder.a(",\n");
        indentingStringBuilder.a("schemaType: \"");
        indentingStringBuilder.a(genericDocumentParcel.h);
        indentingStringBuilder.a("\",\n");
        List list = genericDocumentParcel.m;
        List listUnmodifiableList = list == null ? null : Collections.unmodifiableList(list);
        if (listUnmodifiableList != null) {
            indentingStringBuilder.a("parentTypes: ");
            indentingStringBuilder.a(listUnmodifiableList.toString());
            indentingStringBuilder.a("\n");
        }
        indentingStringBuilder.a("creationTimestampMillis: ");
        indentingStringBuilder.a(Long.valueOf(genericDocumentParcel.i).toString());
        indentingStringBuilder.a(",\n");
        indentingStringBuilder.a("timeToLiveMillis: ");
        indentingStringBuilder.a(Long.valueOf(genericDocumentParcel.j).toString());
        indentingStringBuilder.a(",\n");
        indentingStringBuilder.a("properties: {\n");
        String[] strArr = (String[]) Collections.unmodifiableSet(genericDocumentParcel.n.keySet()).toArray(new String[0]);
        Arrays.sort(strArr);
        for (int i = 0; i < strArr.length; i++) {
            Object objB = b(strArr[i]);
            objB.getClass();
            indentingStringBuilder.c();
            String str = strArr[i];
            str.getClass();
            indentingStringBuilder.a("\"");
            indentingStringBuilder.a(str);
            indentingStringBuilder.a("\": [");
            if (objB instanceof GenericDocument[]) {
                GenericDocument[] genericDocumentArr = (GenericDocument[]) objB;
                for (int i2 = 0; i2 < genericDocumentArr.length; i2++) {
                    indentingStringBuilder.a("\n");
                    indentingStringBuilder.c();
                    genericDocumentArr[i2].a(indentingStringBuilder);
                    if (i2 != genericDocumentArr.length - 1) {
                        indentingStringBuilder.a(",");
                    }
                    indentingStringBuilder.a("\n");
                    indentingStringBuilder.b();
                }
            } else {
                int length = Array.getLength(objB);
                for (int i3 = 0; i3 < length; i3++) {
                    Object obj = Array.get(objB, i3);
                    if (obj instanceof String) {
                        indentingStringBuilder.a("\"");
                        indentingStringBuilder.a((String) obj);
                        indentingStringBuilder.a("\"");
                    } else if (obj instanceof byte[]) {
                        indentingStringBuilder.a(Arrays.toString((byte[]) obj));
                    } else if (obj != null) {
                        indentingStringBuilder.a(obj.toString());
                    }
                    if (i3 != length - 1) {
                        indentingStringBuilder.a(", ");
                    }
                }
            }
            indentingStringBuilder.a("]");
            if (i != strArr.length - 1) {
                indentingStringBuilder.a(",\n");
            }
            indentingStringBuilder.b();
        }
        indentingStringBuilder.a("\n");
        indentingStringBuilder.a("}");
        indentingStringBuilder.b();
        indentingStringBuilder.a("\n");
        indentingStringBuilder.a("}");
    }

    public final Object b(String str) {
        Objects.requireNonNull(str);
        Object objI = i(new PropertyPath(str), 0, this.a.n);
        if (objI instanceof GenericDocumentParcel) {
            return new GenericDocument[]{new GenericDocument((GenericDocumentParcel) objI)};
        }
        if (!(objI instanceof GenericDocumentParcel[])) {
            return objI;
        }
        GenericDocumentParcel[] genericDocumentParcelArr = (GenericDocumentParcel[]) objI;
        GenericDocument[] genericDocumentArr = new GenericDocument[genericDocumentParcelArr.length];
        for (int i = 0; i < genericDocumentParcelArr.length; i++) {
            GenericDocumentParcel genericDocumentParcel = genericDocumentParcelArr[i];
            if (genericDocumentParcel == null) {
                Log.e("AppSearchGenericDocumen", "The inner parcel is null at " + i + ", for path: " + str);
            } else {
                genericDocumentArr[i] = new GenericDocument(genericDocumentParcel);
            }
        }
        return genericDocumentArr;
    }

    public final boolean c(String str) {
        boolean[] zArr = (boolean[]) j(str, b(str), boolean[].class);
        if (zArr == null || zArr.length == 0) {
            return false;
        }
        l("Boolean", zArr.length, str);
        return zArr[0];
    }

    public final GenericDocument d(String str) {
        str.getClass();
        GenericDocument[] genericDocumentArrE = e(str);
        if (genericDocumentArrE == null || genericDocumentArrE.length == 0) {
            return null;
        }
        l("Document", genericDocumentArrE.length, str);
        return genericDocumentArrE[0];
    }

    public final GenericDocument[] e(String str) {
        str.getClass();
        return (GenericDocument[]) j(str, b(str), GenericDocument[].class);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GenericDocument) {
            return this.a.equals(((GenericDocument) obj).a);
        }
        return false;
    }

    public final long f(String str) {
        long[] jArr = (long[]) j(str, b(str), long[].class);
        if (jArr == null || jArr.length == 0) {
            return 0L;
        }
        l("Long", jArr.length, str);
        return jArr[0];
    }

    public final String g(String str) {
        String[] strArrH = h(str);
        if (strArrH == null || strArrH.length == 0) {
            return null;
        }
        l("String", strArrH.length, str);
        return strArrH[0];
    }

    public final String[] h(String str) {
        return (String[]) j(str, b(str), String[].class);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final Object k(Class cls, DocumentClassMappingContext documentClassMappingContext) {
        List listUnmodifiableList;
        documentClassMappingContext.getClass();
        DocumentClassFactoryRegistry documentClassFactoryRegistryA = DocumentClassFactoryRegistry.a();
        Map map = documentClassMappingContext.a;
        Map map2 = documentClassMappingContext.b;
        if (!map.isEmpty()) {
            GenericDocumentParcel genericDocumentParcel = this.a;
            String str = genericDocumentParcel.h;
            Class clsB = AppSearchDocumentClassMap.b(map, str, cls);
            if (clsB != null) {
                cls = clsB;
            } else {
                if (map2.containsKey(str)) {
                    listUnmodifiableList = (List) map2.get(str);
                } else {
                    List list = genericDocumentParcel.m;
                    listUnmodifiableList = list == null ? null : Collections.unmodifiableList(list);
                }
                if (listUnmodifiableList != null) {
                    for (int i = 0; i < listUnmodifiableList.size(); i++) {
                        Class clsB2 = AppSearchDocumentClassMap.b(map, (String) listUnmodifiableList.get(i), cls);
                        if (clsB2 != null) {
                            cls = clsB2;
                        }
                    }
                    Log.w("AppSearchGenericDocumen", "Cannot find any compatible target class to deserialize. Perhaps the annotation processor was not run or the generated document class map was proguarded out?\nTry to deserialize to " + cls.getCanonicalName() + " directly.");
                } else {
                    Log.w("AppSearchGenericDocumen", "Cannot find any compatible target class to deserialize. Perhaps the annotation processor was not run or the generated document class map was proguarded out?\nTry to deserialize to " + cls.getCanonicalName() + " directly.");
                }
            }
        }
        return documentClassFactoryRegistryA.b(cls).a(this, documentClassMappingContext);
    }

    public final String toString() {
        IndentingStringBuilder indentingStringBuilder = new IndentingStringBuilder();
        a(indentingStringBuilder);
        return indentingStringBuilder.a.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @SuppressLint({"StaticFinalBuilder"})
    public static class Builder<BuilderType extends Builder> {
        public final GenericDocumentParcel.Builder a;

        public Builder(GenericDocument genericDocument) {
            GenericDocumentParcel genericDocumentParcel = genericDocument.a;
            GenericDocumentParcel.Builder builder = new GenericDocumentParcel.Builder();
            Objects.requireNonNull(genericDocumentParcel);
            builder.a = genericDocumentParcel.f;
            builder.b = genericDocumentParcel.g;
            builder.c = genericDocumentParcel.h;
            builder.d = genericDocumentParcel.i;
            builder.e = genericDocumentParcel.j;
            builder.f = genericDocumentParcel.k;
            ArrayMap arrayMap = genericDocumentParcel.n;
            builder.g = new ArrayMap(arrayMap.h);
            for (PropertyParcel propertyParcel : arrayMap.values()) {
                builder.g.put(propertyParcel.f, propertyParcel);
            }
            builder.h = genericDocumentParcel.m;
            this.a = builder;
        }

        public static void b(String str) {
            if (str.isEmpty()) {
                j.x("Property name cannot be blank.");
            }
        }

        public final void a(String str, GenericDocument... genericDocumentArr) {
            b(str);
            GenericDocumentParcel[] genericDocumentParcelArr = new GenericDocumentParcel[genericDocumentArr.length];
            for (int i = 0; i < genericDocumentArr.length; i++) {
                GenericDocument genericDocument = genericDocumentArr[i];
                if (genericDocument == null) {
                    j.x(e3.j("The document at ", i, " is null."));
                    return;
                }
                genericDocumentParcelArr[i] = genericDocument.a;
            }
            GenericDocumentParcel.Builder builder = this.a;
            builder.getClass();
            PropertyParcel.Builder builder2 = new PropertyParcel.Builder();
            builder2.a = str;
            builder2.g = genericDocumentParcelArr;
            builder.g.put(str, builder2.a());
        }

        public Builder(String str, String str2, String str3) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            this.a = new GenericDocumentParcel.Builder(str, str2, str3);
        }
    }
}
