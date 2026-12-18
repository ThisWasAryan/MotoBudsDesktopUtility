package androidx.appsearch.platformstorage.converter;

import android.app.appsearch.GetSchemaResponse;
import android.app.appsearch.PackageIdentifier;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.SchemaVisibilityConfig;
import androidx.appsearch.app.VisibilityPermissionConfig;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import defpackage.a1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public final class GetSchemaResponseToPlatformConverter {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForT {
        @DoNotInline
        public static Map<String, Set<Set<Integer>>> a(GetSchemaResponse getSchemaResponse) {
            return getSchemaResponse.getRequiredPermissionsForSchemaTypeVisibility();
        }

        @DoNotInline
        public static Set<String> b(GetSchemaResponse getSchemaResponse) {
            return getSchemaResponse.getSchemaTypesNotDisplayedBySystem();
        }

        @DoNotInline
        public static Map<String, Set<PackageIdentifier>> c(GetSchemaResponse getSchemaResponse) {
            return getSchemaResponse.getSchemaTypesVisibleToPackages();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForV {
        @DoNotInline
        public static Map<String, androidx.appsearch.app.PackageIdentifier> a(GetSchemaResponse getSchemaResponse) {
            Map publiclyVisibleSchemas = getSchemaResponse.getPubliclyVisibleSchemas();
            if (publiclyVisibleSchemas.isEmpty()) {
                return Collections.EMPTY_MAP;
            }
            ArrayMap arrayMap = new ArrayMap(publiclyVisibleSchemas.size());
            for (Map.Entry entry : publiclyVisibleSchemas.entrySet()) {
                arrayMap.put((String) entry.getKey(), new androidx.appsearch.app.PackageIdentifier(((PackageIdentifier) entry.getValue()).getPackageName(), ((PackageIdentifier) entry.getValue()).getSha256Certificate()));
            }
            return arrayMap;
        }

        @DoNotInline
        public static Map<String, Set<SchemaVisibilityConfig>> b(GetSchemaResponse getSchemaResponse) {
            Map schemaTypesVisibleToConfigs = getSchemaResponse.getSchemaTypesVisibleToConfigs();
            if (schemaTypesVisibleToConfigs.isEmpty()) {
                return Collections.EMPTY_MAP;
            }
            ArrayMap arrayMap = new ArrayMap(schemaTypesVisibleToConfigs.size());
            for (Map.Entry entry : schemaTypesVisibleToConfigs.entrySet()) {
                ArraySet arraySet = new ArraySet(((Set) entry.getValue()).size());
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    android.app.appsearch.SchemaVisibilityConfig schemaVisibilityConfigD = a1.d(it.next());
                    schemaVisibilityConfigD.getClass();
                    SchemaVisibilityConfig.Builder builder = new SchemaVisibilityConfig.Builder();
                    builder.a = new ArrayList();
                    builder.b = new ArrayList();
                    List allowedPackages = schemaVisibilityConfigD.getAllowedPackages();
                    for (int i = 0; i < allowedPackages.size(); i++) {
                        androidx.appsearch.app.PackageIdentifier packageIdentifier = new androidx.appsearch.app.PackageIdentifier(((PackageIdentifier) allowedPackages.get(i)).getPackageName(), ((PackageIdentifier) allowedPackages.get(i)).getSha256Certificate());
                        builder.a();
                        builder.a.add(packageIdentifier.a);
                    }
                    for (Set set : schemaVisibilityConfigD.getRequiredPermissions()) {
                        Objects.requireNonNull(set);
                        builder.a();
                        builder.b.add(new VisibilityPermissionConfig(set));
                    }
                    PackageIdentifier publiclyVisibleTargetPackage = schemaVisibilityConfigD.getPubliclyVisibleTargetPackage();
                    if (publiclyVisibleTargetPackage != null) {
                        androidx.appsearch.app.PackageIdentifier packageIdentifier2 = new androidx.appsearch.app.PackageIdentifier(publiclyVisibleTargetPackage.getPackageName(), publiclyVisibleTargetPackage.getSha256Certificate());
                        builder.a();
                        builder.c = packageIdentifier2.a;
                    }
                    builder.d = true;
                    arraySet.add(new SchemaVisibilityConfig(builder.a, builder.b, builder.c));
                }
                arrayMap.put((String) entry.getKey(), arraySet);
            }
            return arrayMap;
        }
    }
}
