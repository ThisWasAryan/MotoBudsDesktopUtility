package androidx.appsearch.ast.query;

import androidx.appsearch.app.ExperimentalAppSearchApi;
import androidx.appsearch.ast.FunctionNode;
import androidx.appsearch.flags.FlaggedApi;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalAppSearchApi
@FlaggedApi
public final class GetSearchStringParameterNode implements FunctionNode {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GetSearchStringParameterNode.class != obj.getClass()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(0);
    }

    public final String toString() {
        return "getSearchStringParameter(0)";
    }
}
