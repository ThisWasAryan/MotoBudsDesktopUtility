package androidx.appsearch.app;

import androidx.appsearch.flags.FlaggedApi;
import androidx.appsearch.safeparcel.AbstractSafeParcelable;
import androidx.appsearch.safeparcel.SafeParcelable;
import defpackage.j;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@FlaggedApi
@SafeParcelable.Class
public final class EmbeddingVector extends AbstractSafeParcelable {
    public final float[] f;
    public final String g;
    public Integer h;

    public EmbeddingVector(String str, float[] fArr) {
        fArr.getClass();
        this.f = fArr;
        if (fArr.length == 0) {
            j.x("Embedding values cannot be empty.");
            throw null;
        }
        str.getClass();
        this.g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof EmbeddingVector)) {
            return false;
        }
        EmbeddingVector embeddingVector = (EmbeddingVector) obj;
        return Arrays.equals(this.f, embeddingVector.f) && this.g.equals(embeddingVector.g);
    }

    public final int hashCode() {
        if (this.h == null) {
            this.h = Integer.valueOf(Objects.hash(Integer.valueOf(Arrays.hashCode(this.f)), this.g));
        }
        return this.h.intValue();
    }
}
