package androidx.appsearch.app;

import androidx.appsearch.flags.FlaggedApi;
import androidx.appsearch.safeparcel.AbstractSafeParcelable;
import androidx.appsearch.safeparcel.PackageIdentifierParcel;
import androidx.appsearch.safeparcel.SafeParcelable;
import androidx.collection.ArraySet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@FlaggedApi
@SafeParcelable.Class
public final class SchemaVisibilityConfig extends AbstractSafeParcelable {
    public final List f;
    public final List g;
    public final PackageIdentifierParcel h;
    public Integer i;
    public ArrayList j;
    public ArraySet k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @FlaggedApi
    public static final class Builder {
        public ArrayList a;
        public ArrayList b;
        public PackageIdentifierParcel c;
        public boolean d;

        public final void a() {
            if (this.d) {
                this.a = new ArrayList(this.a);
                this.b = new ArrayList(this.b);
                this.d = false;
            }
        }
    }

    public SchemaVisibilityConfig(List list, List list2, PackageIdentifierParcel packageIdentifierParcel) {
        Objects.requireNonNull(list);
        this.f = list;
        Objects.requireNonNull(list2);
        this.g = list2;
        this.h = packageIdentifierParcel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SchemaVisibilityConfig)) {
            return false;
        }
        SchemaVisibilityConfig schemaVisibilityConfig = (SchemaVisibilityConfig) obj;
        return Objects.equals(this.f, schemaVisibilityConfig.f) && Objects.equals(this.g, schemaVisibilityConfig.g) && Objects.equals(this.h, schemaVisibilityConfig.h);
    }

    public final int hashCode() {
        if (this.i == null) {
            this.i = Integer.valueOf(Objects.hash(this.f, this.g, this.h));
        }
        return this.i.intValue();
    }
}
