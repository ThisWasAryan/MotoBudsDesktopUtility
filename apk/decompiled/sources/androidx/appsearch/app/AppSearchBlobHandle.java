package androidx.appsearch.app;

import androidx.appsearch.flags.FlaggedApi;
import androidx.appsearch.safeparcel.AbstractSafeParcelable;
import androidx.appsearch.safeparcel.SafeParcelable;
import androidx.appsearch.util.IndentingStringBuilder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalAppSearchApi
@FlaggedApi
@SafeParcelable.Class
public final class AppSearchBlobHandle extends AbstractSafeParcelable {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof AppSearchBlobHandle) && Arrays.equals((byte[]) null, (byte[]) null)) {
            throw null;
        }
        return false;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        IndentingStringBuilder indentingStringBuilder = new IndentingStringBuilder();
        indentingStringBuilder.a("{\n");
        indentingStringBuilder.c();
        indentingStringBuilder.a("packageName: \"");
        indentingStringBuilder.a(null);
        throw null;
    }
}
