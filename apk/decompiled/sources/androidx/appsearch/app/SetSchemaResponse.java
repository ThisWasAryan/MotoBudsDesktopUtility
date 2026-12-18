package androidx.appsearch.app;

import androidx.appsearch.safeparcel.AbstractSafeParcelable;
import androidx.appsearch.safeparcel.SafeParcelable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class
public final class SetSchemaResponse extends AbstractSafeParcelable {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @SafeParcelable.Class
    public static class MigrationFailure extends AbstractSafeParcelable {
        public final String toString() {
            return "MigrationFailure { schemaType: null, namespace: null, documentId: null, appSearchResult: " + new AppSearchResult(0, null, null).toString() + "}";
        }
    }
}
