package androidx.appsearch.ast.operators;

import androidx.appsearch.app.ExperimentalAppSearchApi;
import androidx.appsearch.ast.Node;
import androidx.appsearch.flags.FlaggedApi;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalAppSearchApi
@FlaggedApi
public final class PropertyRestrictNode implements Node {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof PropertyRestrictNode);
    }

    public final int hashCode() {
        return Objects.hash(null, null);
    }

    public final String toString() {
        throw null;
    }
}
