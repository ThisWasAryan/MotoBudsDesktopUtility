package androidx.appsearch.safeparcel;

import androidx.annotation.RestrictTo;
import defpackage.wa;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
@SafeParcelable.Class
public final class PropertyConfigParcel extends AbstractSafeParcelable {
    public final String f;
    public final int g;
    public final int h;
    public final IntegerIndexingConfigParcel i;
    public final String j;
    public final EmbeddingIndexingConfigParcel k;
    public Integer l;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @SafeParcelable.Class
    public static class DocumentIndexingConfigParcel extends AbstractSafeParcelable {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DocumentIndexingConfigParcel)) {
                return false;
            }
            Object obj2 = Boolean.FALSE;
            return obj2.equals(obj2);
        }

        public final int hashCode() {
            return Objects.hash(Boolean.FALSE, null);
        }

        public final String toString() {
            return "{indexNestedProperties: false, indexableNestedPropertiesList: null}";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @SafeParcelable.Class
    public static class EmbeddingIndexingConfigParcel extends AbstractSafeParcelable {
        public final int f;

        public EmbeddingIndexingConfigParcel(int i) {
            this.f = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof EmbeddingIndexingConfigParcel) && this.f == ((EmbeddingIndexingConfigParcel) obj).f;
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.f), 0);
        }

        public final String toString() {
            return wa.g(new StringBuilder("{indexingType: "), this.f, ", quantizationType: 0}");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @SafeParcelable.Class
    public static class IntegerIndexingConfigParcel extends AbstractSafeParcelable {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IntegerIndexingConfigParcel);
        }

        public final int hashCode() {
            Integer num = 0;
            return num.hashCode();
        }

        public final String toString() {
            return "{indexingType: 0}";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @SafeParcelable.Class
    public static class JoinableConfigParcel extends AbstractSafeParcelable {
        public final boolean equals(Object obj) {
            Object obj2 = 0;
            if (this == obj) {
                return true;
            }
            if (obj instanceof JoinableConfigParcel) {
                return obj2.equals(obj2);
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(0, 0);
        }

        public final String toString() {
            return "{joinableValueType: 0, deletePropagationType: 0}";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @SafeParcelable.Class
    public static class StringIndexingConfigParcel extends AbstractSafeParcelable {
        public final boolean equals(Object obj) {
            Object obj2 = 0;
            if (this == obj) {
                return true;
            }
            if (obj instanceof StringIndexingConfigParcel) {
                return obj2.equals(obj2);
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(0, 0);
        }

        public final String toString() {
            return "{indexingType: 0, tokenizerType: 0}";
        }
    }

    public PropertyConfigParcel(String str, int i, int i2, IntegerIndexingConfigParcel integerIndexingConfigParcel, EmbeddingIndexingConfigParcel embeddingIndexingConfigParcel) {
        Objects.requireNonNull(str);
        this.f = str;
        this.g = i;
        this.h = i2;
        this.i = integerIndexingConfigParcel;
        this.j = "";
        this.k = embeddingIndexingConfigParcel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PropertyConfigParcel)) {
            return false;
        }
        PropertyConfigParcel propertyConfigParcel = (PropertyConfigParcel) obj;
        return Objects.equals(this.f, propertyConfigParcel.f) && Objects.equals(this.j, propertyConfigParcel.j) && Integer.valueOf(this.g).equals(Integer.valueOf(propertyConfigParcel.g)) && Integer.valueOf(this.h).equals(Integer.valueOf(propertyConfigParcel.h)) && Objects.equals(this.i, propertyConfigParcel.i) && Objects.equals(this.k, propertyConfigParcel.k);
    }

    public final int hashCode() {
        if (this.l == null) {
            this.l = Integer.valueOf(Objects.hash(this.f, this.j, Integer.valueOf(this.g), Integer.valueOf(this.h), null, null, null, this.i, null, this.k, Boolean.FALSE));
        }
        return this.l.intValue();
    }

    public final String toString() {
        return "{name: " + this.f + ", description: " + this.j + ", dataType: " + this.g + ", cardinality: " + this.h + ", schemaType: null, stringIndexingConfigParcel: null, documentIndexingConfigParcel: null, integerIndexingConfigParcel: " + this.i + ", joinableConfigParcel: null, embeddingIndexingConfigParcel: " + this.k + ", isScoringEnabled: false}";
    }
}
