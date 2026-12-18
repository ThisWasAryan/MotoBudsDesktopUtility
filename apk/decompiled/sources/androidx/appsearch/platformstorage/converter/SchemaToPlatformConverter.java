package androidx.appsearch.platformstorage.converter;

import android.annotation.SuppressLint;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.AppSearchSchema;
import androidx.appsearch.safeparcel.PropertyConfigParcel;
import androidx.core.util.Preconditions;
import defpackage.b1;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public final class SchemaToPlatformConverter {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    @SuppressLint({"NewApi"})
    public static class ApiHelperForB {
        @DoNotInline
        @SuppressLint({"WrongConstant"})
        public static AppSearchSchema.EmbeddingPropertyConfig a(android.app.appsearch.AppSearchSchema.EmbeddingPropertyConfig embeddingPropertyConfig) {
            String name = embeddingPropertyConfig.getName();
            AppSearchSchema.EmbeddingPropertyConfig.Builder builder = new AppSearchSchema.EmbeddingPropertyConfig.Builder();
            builder.a = 2;
            name.getClass();
            int cardinality = embeddingPropertyConfig.getCardinality();
            Preconditions.c("cardinality", cardinality, 1, 3);
            builder.a = cardinality;
            int indexingType = embeddingPropertyConfig.getIndexingType();
            Preconditions.c("indexingType", indexingType, 0, 1);
            return new AppSearchSchema.EmbeddingPropertyConfig(new PropertyConfigParcel(name, 7, builder.a, null, new PropertyConfigParcel.EmbeddingIndexingConfigParcel(indexingType)));
        }

        @DoNotInline
        @SuppressLint({"WrongConstant"})
        public static android.app.appsearch.AppSearchSchema.PropertyConfig b(AppSearchSchema.EmbeddingPropertyConfig embeddingPropertyConfig) {
            b1.C();
            android.app.appsearch.AppSearchSchema.EmbeddingPropertyConfig.Builder builderG = b1.g(embeddingPropertyConfig.a.f);
            PropertyConfigParcel propertyConfigParcel = embeddingPropertyConfig.a;
            android.app.appsearch.AppSearchSchema.EmbeddingPropertyConfig.Builder cardinality = builderG.setCardinality(propertyConfigParcel.h);
            PropertyConfigParcel.EmbeddingIndexingConfigParcel embeddingIndexingConfigParcel = propertyConfigParcel.k;
            return cardinality.setIndexingType(embeddingIndexingConfigParcel == null ? 0 : embeddingIndexingConfigParcel.f).build();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForU {
        @DoNotInline
        @SuppressLint({"WrongConstant"})
        public static int a(android.app.appsearch.AppSearchSchema.LongPropertyConfig longPropertyConfig) {
            return longPropertyConfig.getIndexingType();
        }

        @DoNotInline
        @SuppressLint({"WrongConstant"})
        public static int b(android.app.appsearch.AppSearchSchema.StringPropertyConfig stringPropertyConfig) {
            return stringPropertyConfig.getJoinableValueType();
        }

        @DoNotInline
        public static void c(android.app.appsearch.AppSearchSchema.LongPropertyConfig.Builder builder, int i) {
            builder.setIndexingType(i);
        }

        @DoNotInline
        public static void d(android.app.appsearch.AppSearchSchema.StringPropertyConfig.Builder builder, int i) {
            builder.setJoinableValueType(i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForV {
        @DoNotInline
        public static void a(android.app.appsearch.AppSearchSchema.DocumentPropertyConfig.Builder builder, Collection<String> collection) {
            builder.addIndexableNestedProperties(collection);
        }

        @DoNotInline
        @SuppressLint({"NewApi"})
        public static void b(android.app.appsearch.AppSearchSchema.Builder builder, String str) {
            builder.addParentType(str);
        }

        @DoNotInline
        public static List<String> c(android.app.appsearch.AppSearchSchema.DocumentPropertyConfig documentPropertyConfig) {
            return documentPropertyConfig.getIndexableNestedProperties();
        }

        @DoNotInline
        public static List<String> d(android.app.appsearch.AppSearchSchema appSearchSchema) {
            return appSearchSchema.getParentTypes();
        }
    }
}
