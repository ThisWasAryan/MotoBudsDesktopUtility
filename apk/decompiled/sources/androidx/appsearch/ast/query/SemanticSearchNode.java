package androidx.appsearch.ast.query;

import androidx.appsearch.app.ExperimentalAppSearchApi;
import androidx.appsearch.ast.FunctionNode;
import androidx.appsearch.flags.FlaggedApi;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalAppSearchApi
@FlaggedApi
public final class SemanticSearchNode implements FunctionNode {
    public static void a(StringBuilder sb) {
        sb.append(", ");
        if (Float.isFinite(0.0f)) {
            sb.append(0.0f);
        } else {
            sb.append(Float.MAX_VALUE);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SemanticSearchNode.class == obj.getClass()) {
            if (Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Float fValueOf = Float.valueOf(0.0f);
        return Objects.hash(0, fValueOf, fValueOf, 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("semanticSearch");
        sb.append("(getEmbeddingParameter(0)");
        a(sb);
        a(sb);
        sb.append(")");
        return sb.toString();
    }
}
