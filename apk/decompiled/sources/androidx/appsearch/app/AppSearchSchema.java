package androidx.appsearch.app;

import androidx.annotation.OptIn;
import androidx.annotation.RestrictTo;
import androidx.appsearch.flags.FlaggedApi;
import androidx.appsearch.safeparcel.AbstractSafeParcelable;
import androidx.appsearch.safeparcel.PropertyConfigParcel;
import androidx.appsearch.safeparcel.SafeParcelable;
import androidx.appsearch.util.IndentingStringBuilder;
import androidx.collection.ArraySet;
import defpackage.d1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class
public final class AppSearchSchema extends AbstractSafeParcelable {
    public final String f;
    public final List g;
    public final ArrayList h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @ExperimentalAppSearchApi
    @FlaggedApi
    public static final class BlobHandlePropertyConfig extends PropertyConfig {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @FlaggedApi
        public static final class Builder {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class BooleanPropertyConfig extends PropertyConfig {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class Builder {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
        public ArrayList b = new ArrayList();
        public LinkedHashSet c = new LinkedHashSet();
        public final ArraySet d = new ArraySet(0);
        public boolean e = false;
        public final String a = "VisibilityPermissionType";
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class BytesPropertyConfig extends PropertyConfig {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class Builder {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class DocumentPropertyConfig extends PropertyConfig {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class Builder {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class DoublePropertyConfig extends PropertyConfig {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class Builder {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @FlaggedApi
    public static final class EmbeddingPropertyConfig extends PropertyConfig {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @OptIn
        @FlaggedApi
        public static final class Builder {
            public int a;
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface IndexingType {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @ExperimentalAppSearchApi
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface QuantizationType {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class LongPropertyConfig extends PropertyConfig {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class Builder {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface IndexingType {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class PropertyConfig {
        public final PropertyConfigParcel a;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface Cardinality {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface DataType {
        }

        public PropertyConfig(PropertyConfigParcel propertyConfigParcel) {
            this.a = propertyConfigParcel;
        }

        public final void a(IndentingStringBuilder indentingStringBuilder) {
            indentingStringBuilder.a("{\n");
            indentingStringBuilder.c();
            indentingStringBuilder.a("name: \"");
            PropertyConfigParcel propertyConfigParcel = this.a;
            indentingStringBuilder.a(propertyConfigParcel.f);
            indentingStringBuilder.a("\",\n");
            indentingStringBuilder.a("description: \"");
            indentingStringBuilder.a(propertyConfigParcel.j);
            indentingStringBuilder.a("\",\n");
            if (this instanceof StringPropertyConfig) {
                indentingStringBuilder.a("indexingType: INDEXING_TYPE_NONE,\n");
                indentingStringBuilder.a("tokenizerType: TOKENIZER_TYPE_NONE,\n");
                indentingStringBuilder.a("joinableValueType: JOINABLE_VALUE_TYPE_NONE,\n");
                indentingStringBuilder.a("deletePropagationType: DELETE_PROPAGATION_TYPE_NONE,\n");
            } else {
                if (this instanceof DocumentPropertyConfig) {
                    List list = Collections.EMPTY_LIST;
                    indentingStringBuilder.a("shouldIndexNestedProperties: ");
                    indentingStringBuilder.a(Boolean.FALSE.toString());
                    indentingStringBuilder.a(",\n");
                    indentingStringBuilder.a("indexableNestedProperties: ");
                    indentingStringBuilder.a(list.toString());
                    indentingStringBuilder.a(",\n");
                    indentingStringBuilder.a("schemaType: \"");
                    throw null;
                }
                if (this instanceof LongPropertyConfig) {
                    indentingStringBuilder.a("indexingType: INDEXING_TYPE_NONE,\n");
                }
            }
            int i = propertyConfigParcel.h;
            if (i == 1) {
                indentingStringBuilder.a("cardinality: CARDINALITY_REPEATED,\n");
            } else if (i == 2) {
                indentingStringBuilder.a("cardinality: CARDINALITY_OPTIONAL,\n");
            } else if (i != 3) {
                indentingStringBuilder.a("cardinality: CARDINALITY_UNKNOWN,\n");
            } else {
                indentingStringBuilder.a("cardinality: CARDINALITY_REQUIRED,\n");
            }
            switch (propertyConfigParcel.g) {
                case 1:
                    indentingStringBuilder.a("dataType: DATA_TYPE_STRING,\n");
                    break;
                case 2:
                    indentingStringBuilder.a("dataType: DATA_TYPE_LONG,\n");
                    break;
                case 3:
                    indentingStringBuilder.a("dataType: DATA_TYPE_DOUBLE,\n");
                    break;
                case 4:
                    indentingStringBuilder.a("dataType: DATA_TYPE_BOOLEAN,\n");
                    break;
                case 5:
                    indentingStringBuilder.a("dataType: DATA_TYPE_BYTES,\n");
                    break;
                case 6:
                    indentingStringBuilder.a("dataType: DATA_TYPE_DOCUMENT,\n");
                    break;
                case 7:
                    indentingStringBuilder.a("dataType: DATA_TYPE_EMBEDDING,\n");
                    break;
                default:
                    indentingStringBuilder.a("dataType: DATA_TYPE_UNKNOWN,\n");
                    break;
            }
            indentingStringBuilder.b();
            indentingStringBuilder.a("}");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PropertyConfig) {
                return this.a.equals(((PropertyConfig) obj).a);
            }
            return false;
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            IndentingStringBuilder indentingStringBuilder = new IndentingStringBuilder();
            a(indentingStringBuilder);
            return indentingStringBuilder.a.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class StringPropertyConfig extends PropertyConfig {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @OptIn
        public static final class Builder {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @ExperimentalAppSearchApi
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface DeletePropagationType {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface IndexingType {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface JoinableValueType {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface TokenizerType {
        }
    }

    public AppSearchSchema(String str, ArrayList arrayList, ArrayList arrayList2) {
        str.getClass();
        this.f = str;
        arrayList.getClass();
        this.g = arrayList;
        this.h = arrayList2;
    }

    public final List a() {
        Object stringPropertyConfig;
        List list = this.g;
        if (list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            PropertyConfigParcel propertyConfigParcel = (PropertyConfigParcel) list.get(i);
            propertyConfigParcel.getClass();
            int i2 = propertyConfigParcel.g;
            switch (i2) {
                case 1:
                    stringPropertyConfig = new StringPropertyConfig(propertyConfigParcel);
                    break;
                case 2:
                    stringPropertyConfig = new LongPropertyConfig(propertyConfigParcel);
                    break;
                case 3:
                    stringPropertyConfig = new DoublePropertyConfig(propertyConfigParcel);
                    break;
                case 4:
                    stringPropertyConfig = new BooleanPropertyConfig(propertyConfigParcel);
                    break;
                case 5:
                    stringPropertyConfig = new BytesPropertyConfig(propertyConfigParcel);
                    break;
                case 6:
                    stringPropertyConfig = new DocumentPropertyConfig(propertyConfigParcel);
                    break;
                case 7:
                    stringPropertyConfig = new EmbeddingPropertyConfig(propertyConfigParcel);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported property bundle of type " + i2 + "; contents: " + propertyConfigParcel);
            }
            arrayList.add(stringPropertyConfig);
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppSearchSchema)) {
            return false;
        }
        AppSearchSchema appSearchSchema = (AppSearchSchema) obj;
        if (this.f.equals(appSearchSchema.f) && Collections.unmodifiableList(this.h).equals(Collections.unmodifiableList(appSearchSchema.h))) {
            return a().equals(appSearchSchema.a());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f, a(), Collections.unmodifiableList(this.h), "");
    }

    public final String toString() {
        IndentingStringBuilder indentingStringBuilder = new IndentingStringBuilder();
        indentingStringBuilder.a("{\n");
        indentingStringBuilder.c();
        indentingStringBuilder.a("schemaType: \"");
        indentingStringBuilder.a(this.f);
        indentingStringBuilder.a("\",\n");
        indentingStringBuilder.a("description: \"");
        indentingStringBuilder.a("");
        indentingStringBuilder.a("\",\n");
        indentingStringBuilder.a("properties: [\n");
        int i = 0;
        PropertyConfig[] propertyConfigArr = (PropertyConfig[]) a().toArray(new PropertyConfig[0]);
        Arrays.sort(propertyConfigArr, new d1(i));
        while (i < propertyConfigArr.length) {
            PropertyConfig propertyConfig = propertyConfigArr[i];
            indentingStringBuilder.c();
            propertyConfig.a(indentingStringBuilder);
            if (i != propertyConfigArr.length - 1) {
                indentingStringBuilder.a(",\n");
            }
            indentingStringBuilder.b();
            i++;
        }
        indentingStringBuilder.a("\n");
        indentingStringBuilder.a("]\n");
        indentingStringBuilder.b();
        indentingStringBuilder.a("}");
        return indentingStringBuilder.a.toString();
    }
}
