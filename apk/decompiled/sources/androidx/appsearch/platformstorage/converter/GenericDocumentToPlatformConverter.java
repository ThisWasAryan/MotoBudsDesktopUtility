package androidx.appsearch.platformstorage.converter;

import android.annotation.SuppressLint;
import android.app.appsearch.EmbeddingVector;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.platformstorage.util.AppSearchVersionUtil;
import androidx.appsearch.safeparcel.GenericDocumentParcel;
import androidx.appsearch.safeparcel.PropertyParcel;
import androidx.collection.ArrayMap;
import defpackage.b1;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public final class GenericDocumentToPlatformConverter {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForB {
        @DoNotInline
        @SuppressLint({"NewApi"})
        public static void a(GenericDocument.Builder<GenericDocument.Builder<?>> builder, String str, EmbeddingVector[] embeddingVectorArr) {
            int length = embeddingVectorArr.length;
            androidx.appsearch.app.EmbeddingVector[] embeddingVectorArr2 = new androidx.appsearch.app.EmbeddingVector[length];
            for (int i = 0; i < embeddingVectorArr.length; i++) {
                embeddingVectorArr2[i] = new androidx.appsearch.app.EmbeddingVector(embeddingVectorArr[i].getModelSignature(), embeddingVectorArr[i].getValues());
            }
            builder.getClass();
            str.getClass();
            GenericDocument.Builder.b(str);
            for (int i2 = 0; i2 < length; i2++) {
                if (embeddingVectorArr2[i2] == null) {
                    j.x(e3.j("The EmbeddingVector at ", i2, " is null."));
                    return;
                }
            }
            GenericDocumentParcel.Builder builder2 = builder.a;
            builder2.getClass();
            PropertyParcel.Builder builder3 = new PropertyParcel.Builder();
            builder3.a = str;
            builder3.h = embeddingVectorArr2;
            builder2.g.put(str, builder3.a());
        }

        @DoNotInline
        @SuppressLint({"NewApi"})
        public static void b(android.app.appsearch.GenericDocument.Builder<android.app.appsearch.GenericDocument.Builder<?>> builder, String str, androidx.appsearch.app.EmbeddingVector[] embeddingVectorArr) {
            EmbeddingVector[] embeddingVectorArr2 = new EmbeddingVector[embeddingVectorArr.length];
            for (int i = 0; i < embeddingVectorArr.length; i++) {
                b1.B();
                androidx.appsearch.app.EmbeddingVector embeddingVector = embeddingVectorArr[i];
                embeddingVectorArr2[i] = b1.i(embeddingVector.g, embeddingVector.f);
            }
            builder.setPropertyEmbedding(str, embeddingVectorArr2);
        }
    }

    public static GenericDocument a(android.app.appsearch.GenericDocument genericDocument) {
        genericDocument.getClass();
        GenericDocument.Builder builder = new GenericDocument.Builder(genericDocument.getNamespace(), genericDocument.getId(), genericDocument.getSchemaType());
        int score = genericDocument.getScore();
        if (score < 0) {
            j.x("Document score cannot be negative.");
            return null;
        }
        GenericDocumentParcel.Builder builder2 = builder.a;
        builder2.f = score;
        ArrayMap arrayMap = builder2.g;
        long ttlMillis = genericDocument.getTtlMillis();
        if (ttlMillis < 0) {
            j.x("Document ttlMillis cannot be negative.");
            return null;
        }
        if (ttlMillis < 0) {
            j.x("Document ttlMillis cannot be negative.");
            return null;
        }
        builder2.e = ttlMillis;
        builder2.d = genericDocument.getCreationTimestampMillis();
        for (String str : genericDocument.getPropertyNames()) {
            Object property = genericDocument.getProperty(str);
            if (!str.equals("$$__AppSearch__parentTypes")) {
                int i = 0;
                if (property instanceof String[]) {
                    String[] strArr = (String[]) property;
                    GenericDocument.Builder.b(str);
                    while (i < strArr.length) {
                        if (strArr[i] == null) {
                            j.x(e3.j("The String at ", i, " is null."));
                            return null;
                        }
                        i++;
                    }
                    PropertyParcel.Builder builder3 = new PropertyParcel.Builder();
                    builder3.a = str;
                    builder3.b = strArr;
                    arrayMap.put(str, builder3.a());
                } else if (property instanceof long[]) {
                    GenericDocument.Builder.b(str);
                    PropertyParcel.Builder builder4 = new PropertyParcel.Builder();
                    builder4.a = str;
                    builder4.c = (long[]) property;
                    arrayMap.put(str, builder4.a());
                } else if (property instanceof double[]) {
                    GenericDocument.Builder.b(str);
                    PropertyParcel.Builder builder5 = new PropertyParcel.Builder();
                    builder5.a = str;
                    builder5.d = (double[]) property;
                    arrayMap.put(str, builder5.a());
                } else if (property instanceof boolean[]) {
                    GenericDocument.Builder.b(str);
                    PropertyParcel.Builder builder6 = new PropertyParcel.Builder();
                    builder6.a = str;
                    builder6.e = (boolean[]) property;
                    arrayMap.put(str, builder6.a());
                } else if (property instanceof byte[][]) {
                    byte[][] bArr = (byte[][]) property;
                    GenericDocument.Builder.b(str);
                    while (i < bArr.length) {
                        if (bArr[i] == null) {
                            j.x(e3.j("The byte[] at ", i, " is null."));
                            return null;
                        }
                        i++;
                    }
                    PropertyParcel.Builder builder7 = new PropertyParcel.Builder();
                    builder7.a = str;
                    builder7.f = bArr;
                    arrayMap.put(str, builder7.a());
                } else if (property instanceof android.app.appsearch.GenericDocument[]) {
                    android.app.appsearch.GenericDocument[] genericDocumentArr = (android.app.appsearch.GenericDocument[]) property;
                    GenericDocument[] genericDocumentArr2 = new GenericDocument[genericDocumentArr.length];
                    while (i < genericDocumentArr.length) {
                        genericDocumentArr2[i] = a(genericDocumentArr[i]);
                        i++;
                    }
                    builder.a(str, genericDocumentArr2);
                } else {
                    if (!AppSearchVersionUtil.b() || !(property instanceof EmbeddingVector[])) {
                        j.m(l.l("Property \"", str, "\" has unsupported value type ", property.getClass().toString()));
                        return null;
                    }
                    ApiHelperForB.a(builder, str, (EmbeddingVector[]) property);
                }
            } else {
                if (!(property instanceof String[])) {
                    j.m(l.j("Parents list must be of String[] type, but got ", property.getClass().toString()));
                    return null;
                }
                List listAsList = Arrays.asList((String[]) property);
                if (listAsList == null) {
                    builder2.h = null;
                } else {
                    builder2.h = new ArrayList(listAsList);
                }
            }
        }
        return new GenericDocument(builder2.a());
    }
}
