package androidx.appsearch.app;

import androidx.annotation.OptIn;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class AppSearchResult<ValueType> {
    public final int a;
    public final Object b;
    public final String c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @OptIn
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ResultCode {
    }

    public AppSearchResult(int i, String str, Object obj) {
        this.a = i;
        this.b = obj;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppSearchResult)) {
            return false;
        }
        AppSearchResult appSearchResult = (AppSearchResult) obj;
        return this.a == appSearchResult.a && Objects.equals(this.b, appSearchResult.b) && Objects.equals(this.c, appSearchResult.c);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), this.b, this.c);
    }

    public final String toString() {
        int i = this.a;
        if (i == 0) {
            return "[SUCCESS]: " + this.b;
        }
        return "[FAILURE(" + i + ")]: " + this.c;
    }
}
