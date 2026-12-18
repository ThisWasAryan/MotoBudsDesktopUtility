package androidx.appfunctions.metadata;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionAllOfTypeMetadata;", "Landroidx/appfunctions/metadata/AppFunctionDataTypeMetadata;", "Companion", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AppFunctionAllOfTypeMetadata extends AppFunctionDataTypeMetadata {
    public final ArrayList c;
    public final String d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionAllOfTypeMetadata$Companion;", "", "", "TYPE", "I", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public AppFunctionAllOfTypeMetadata(ArrayList arrayList, String str, boolean z, String str2) {
        super(str2, z);
        this.c = arrayList;
        this.d = str;
    }

    public final AppFunctionObjectTypeMetadata a(AppFunctionComponentsMetadata appFunctionComponentsMetadata) {
        appFunctionComponentsMetadata.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            AppFunctionDataTypeMetadata appFunctionDataTypeMetadata = (AppFunctionDataTypeMetadata) obj;
            if (appFunctionDataTypeMetadata instanceof AppFunctionReferenceTypeMetadata) {
                Map map = appFunctionComponentsMetadata.a;
                String str = ((AppFunctionReferenceTypeMetadata) appFunctionDataTypeMetadata).c;
                AppFunctionDataTypeMetadata appFunctionDataTypeMetadata2 = (AppFunctionDataTypeMetadata) map.get(str);
                if (appFunctionDataTypeMetadata2 == null) {
                    j.m(l.j("Unable to resolve the ", str));
                    return null;
                }
                if (appFunctionDataTypeMetadata2 instanceof AppFunctionObjectTypeMetadata) {
                    AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata = (AppFunctionObjectTypeMetadata) appFunctionDataTypeMetadata2;
                    linkedHashMap.putAll(appFunctionObjectTypeMetadata.c);
                    linkedHashSet.addAll(appFunctionObjectTypeMetadata.d);
                }
            } else if (appFunctionDataTypeMetadata instanceof AppFunctionObjectTypeMetadata) {
                AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata2 = (AppFunctionObjectTypeMetadata) appFunctionDataTypeMetadata;
                linkedHashMap.putAll(appFunctionObjectTypeMetadata2.c);
                linkedHashSet.addAll(appFunctionObjectTypeMetadata2.d);
            } else if (appFunctionDataTypeMetadata instanceof AppFunctionAllOfTypeMetadata) {
                AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadataA = ((AppFunctionAllOfTypeMetadata) appFunctionDataTypeMetadata).a(appFunctionComponentsMetadata);
                linkedHashMap.putAll(appFunctionObjectTypeMetadataA.c);
                linkedHashSet.addAll(appFunctionObjectTypeMetadataA.d);
            }
        }
        return new AppFunctionObjectTypeMetadata(linkedHashMap, CollectionsKt.k0(linkedHashSet), this.d, false, "");
    }

    @Override // androidx.appfunctions.metadata.AppFunctionDataTypeMetadata
    public final boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof AppFunctionAllOfTypeMetadata)) {
            return false;
        }
        AppFunctionAllOfTypeMetadata appFunctionAllOfTypeMetadata = (AppFunctionAllOfTypeMetadata) obj;
        if (Intrinsics.a(this.d, appFunctionAllOfTypeMetadata.d)) {
            return Intrinsics.a(this.c, appFunctionAllOfTypeMetadata.c);
        }
        return false;
    }

    @Override // androidx.appfunctions.metadata.AppFunctionDataTypeMetadata
    public final int hashCode() {
        int iHashCode = this.c.hashCode() + (super.hashCode() * 31);
        String str = this.d;
        if (str == null) {
            return iHashCode;
        }
        return str.hashCode() + (iHashCode * 31);
    }

    @Override // androidx.appfunctions.metadata.AppFunctionDataTypeMetadata
    public final String toString() {
        StringBuilder sb = new StringBuilder("AppFunctionAllOfTypeMetadata(matchAll=");
        sb.append(this.c);
        sb.append(", isNullable=");
        sb.append(this.a);
        sb.append(", description=");
        return l.o(sb, this.b, ')');
    }
}
