package androidx.appsearch.app;

import androidx.annotation.RestrictTo;
import androidx.appsearch.exceptions.IllegalSchemaException;
import androidx.appsearch.safeparcel.AbstractSafeParcelable;
import androidx.appsearch.safeparcel.PropertyConfigParcel;
import androidx.appsearch.safeparcel.SafeParcelable;
import androidx.collection.ArraySet;
import androidx.core.util.Preconditions;
import defpackage.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
@SafeParcelable.Class
public final class VisibilityPermissionConfig extends AbstractSafeParcelable {
    public final int[] f;
    public Integer g;

    static {
        AppSearchSchema.Builder builder = new AppSearchSchema.Builder();
        Preconditions.c("cardinality", 1, 1, 3);
        PropertyConfigParcel propertyConfigParcel = new PropertyConfigParcel("allRequiredPermissions", 2, 1, new PropertyConfigParcel.IntegerIndexingConfigParcel(), null);
        if (builder.e) {
            builder.b = new ArrayList(builder.b);
            builder.c = new LinkedHashSet(builder.c);
            builder.e = false;
        }
        ArraySet arraySet = builder.d;
        String str = propertyConfigParcel.f;
        if (!arraySet.add(str)) {
            throw new IllegalSchemaException(l.j("Property defined more than once: ", str));
        }
        builder.b.add(propertyConfigParcel);
        builder.e = true;
        new AppSearchSchema(builder.a, builder.b, new ArrayList(builder.c));
    }

    public VisibilityPermissionConfig(Set set) {
        Set set2 = set;
        int[] iArr = new int[set2.size()];
        Iterator it = set2.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Integer) it.next()).intValue();
            i++;
        }
        this.f = iArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VisibilityPermissionConfig) {
            return Arrays.equals(this.f, ((VisibilityPermissionConfig) obj).f);
        }
        return false;
    }

    public final int hashCode() {
        if (this.g == null) {
            this.g = Integer.valueOf(Arrays.hashCode(this.f));
        }
        return this.g.intValue();
    }
}
