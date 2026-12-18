package androidx.appsearch.app;

import android.os.Bundle;
import androidx.appsearch.safeparcel.AbstractSafeParcelable;
import androidx.appsearch.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class
public final class GetByDocumentIdRequest extends AbstractSafeParcelable {
    public final String f;
    public final List g;
    public final Bundle h;
    public Set i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
        public final String a;
        public ArrayList b = new ArrayList();
        public Bundle c = new Bundle();
        public boolean d = false;

        public Builder(String str) {
            this.a = str;
        }
    }

    public GetByDocumentIdRequest(String str, ArrayList arrayList, Bundle bundle) {
        Objects.requireNonNull(str);
        this.f = str;
        Objects.requireNonNull(arrayList);
        this.g = arrayList;
        Objects.requireNonNull(bundle);
        this.h = bundle;
    }
}
