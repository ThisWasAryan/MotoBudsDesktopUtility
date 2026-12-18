package androidx.appsearch.platformstorage.converter;

import android.app.appsearch.GenericDocument;
import android.app.appsearch.Migrator;
import android.app.appsearch.SetSchemaRequest;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.PackageIdentifier;
import androidx.appsearch.app.SchemaVisibilityConfig;
import androidx.appsearch.app.VisibilityPermissionConfig;
import androidx.appsearch.safeparcel.PackageIdentifierParcel;
import androidx.collection.ArraySet;
import androidx.collection.IndexBasedArrayIterator;
import defpackage.a1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public final class SetSchemaRequestToPlatformConverter {

    /* JADX INFO: renamed from: androidx.appsearch.platformstorage.converter.SetSchemaRequestToPlatformConverter$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends Migrator {
        @Override // android.app.appsearch.Migrator
        public final GenericDocument onDowngrade(int i, int i2, GenericDocument genericDocument) {
            GenericDocumentToPlatformConverter.a(genericDocument);
            throw null;
        }

        @Override // android.app.appsearch.Migrator
        public final GenericDocument onUpgrade(int i, int i2, GenericDocument genericDocument) {
            GenericDocumentToPlatformConverter.a(genericDocument);
            throw null;
        }

        @Override // android.app.appsearch.Migrator
        public final boolean shouldMigrate(int i, int i2) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForT {
        @DoNotInline
        public static void a(SetSchemaRequest.Builder builder, String str, Set<Integer> set) {
            builder.addRequiredPermissionsForSchemaTypeVisibility(str, set);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForV {
        @DoNotInline
        public static void a(SetSchemaRequest.Builder builder, String str, Set<SchemaVisibilityConfig> set) {
            ArraySet arraySet;
            for (SchemaVisibilityConfig schemaVisibilityConfig : set) {
                schemaVisibilityConfig.getClass();
                android.app.appsearch.SchemaVisibilityConfig.Builder builderB = a1.b();
                List list = schemaVisibilityConfig.f;
                if (schemaVisibilityConfig.j == null) {
                    schemaVisibilityConfig.j = new ArrayList(list.size());
                    for (int i = 0; i < list.size(); i++) {
                        schemaVisibilityConfig.j.add(new PackageIdentifier((PackageIdentifierParcel) list.get(i)));
                    }
                }
                ArrayList arrayList = schemaVisibilityConfig.j;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    builderB.addAllowedPackage(new android.app.appsearch.PackageIdentifier(((PackageIdentifier) arrayList.get(i2)).a.f, ((PackageIdentifier) arrayList.get(i2)).a.g));
                }
                List list2 = schemaVisibilityConfig.g;
                if (schemaVisibilityConfig.k == null) {
                    schemaVisibilityConfig.k = new ArraySet(list2.size());
                    for (int i3 = 0; i3 < list2.size(); i3++) {
                        int[] iArr = ((VisibilityPermissionConfig) list2.get(i3)).f;
                        if (iArr == null) {
                            arraySet = null;
                        } else {
                            arraySet = new ArraySet(iArr.length);
                            for (int i4 : iArr) {
                                arraySet.add(Integer.valueOf(i4));
                            }
                        }
                        ArraySet arraySet2 = schemaVisibilityConfig.k;
                        if (arraySet2 != null && arraySet != null) {
                            arraySet2.add(arraySet);
                        }
                    }
                }
                ArraySet arraySet3 = schemaVisibilityConfig.k;
                Objects.requireNonNull(arraySet3);
                Iterator it = arraySet3.iterator();
                while (true) {
                    IndexBasedArrayIterator indexBasedArrayIterator = (IndexBasedArrayIterator) it;
                    if (!indexBasedArrayIterator.hasNext()) {
                        break;
                    } else {
                        builderB.addRequiredPermissions((Set) indexBasedArrayIterator.next());
                    }
                }
                PackageIdentifierParcel packageIdentifierParcel = schemaVisibilityConfig.h;
                PackageIdentifier packageIdentifier = packageIdentifierParcel != null ? new PackageIdentifier(packageIdentifierParcel) : null;
                if (packageIdentifier != null) {
                    PackageIdentifierParcel packageIdentifierParcel2 = packageIdentifier.a;
                    builderB.setPubliclyVisibleTargetPackage(new android.app.appsearch.PackageIdentifier(packageIdentifierParcel2.f, packageIdentifierParcel2.g));
                }
                builder.addSchemaTypeVisibleToConfig(str, builderB.build());
            }
        }

        @DoNotInline
        public static void b(SetSchemaRequest.Builder builder, String str, android.app.appsearch.PackageIdentifier packageIdentifier) {
            builder.setPubliclyVisibleSchema(str, packageIdentifier);
        }
    }
}
