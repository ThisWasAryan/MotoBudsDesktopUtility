package androidx.appfunctions.metadata;

import android.app.PendingIntent;
import androidx.appsearch.annotation.Document;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Document
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionDataTypeMetadataDocument;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final /* data */ class AppFunctionDataTypeMetadataDocument {
    public final String a;
    public final String b;
    public final int c;
    public final AppFunctionDataTypeMetadataDocument d;
    public final List e;
    public final List f;
    public final List g;
    public final List h;
    public final String i;
    public final boolean j;
    public final String k;
    public final String l;
    public final List m;

    public AppFunctionDataTypeMetadataDocument(String str, String str2, int i, AppFunctionDataTypeMetadataDocument appFunctionDataTypeMetadataDocument, List list, List list2, List list3, List list4, String str3, boolean z, String str4, String str5, List list5) {
        str.getClass();
        str2.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = appFunctionDataTypeMetadataDocument;
        this.e = list;
        this.f = list2;
        this.g = list3;
        this.h = list4;
        this.i = str3;
        this.j = z;
        this.k = str4;
        this.l = str5;
        this.m = list5;
    }

    public final AppFunctionDataTypeMetadata a() {
        String str;
        List list = this.m;
        String name = this.k;
        boolean z = this.j;
        String str2 = this.l;
        int i = this.c;
        switch (i) {
            case 0:
                return new AppFunctionUnitTypeMetadata(str2 != null ? str2 : "", z);
            case 1:
                return new AppFunctionBooleanTypeMetadata(str2 != null ? str2 : "", z);
            case 2:
                return new AppFunctionBytesTypeMetadata(str2 != null ? str2 : "", z);
            case 3:
                List<AppFunctionNamedDataTypeMetadataDocument> list2 = this.e;
                if (list2.isEmpty()) {
                    j.m("Properties must be present for object type can't be empty");
                    return null;
                }
                int iE = MapsKt.e(CollectionsKt.o(list2, 10));
                if (iE < 16) {
                    iE = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iE);
                for (AppFunctionNamedDataTypeMetadataDocument appFunctionNamedDataTypeMetadataDocument : list2) {
                    linkedHashMap.put(appFunctionNamedDataTypeMetadataDocument.c, appFunctionNamedDataTypeMetadataDocument.d.a());
                }
                return new AppFunctionObjectTypeMetadata(linkedHashMap, this.h, this.k, this.j, str2 == null ? "" : str2);
            case 4:
                return new AppFunctionDoubleTypeMetadata(str2 != null ? str2 : "", z);
            case 5:
                return new AppFunctionFloatTypeMetadata(str2 != null ? str2 : "", z);
            case 6:
                return new AppFunctionLongTypeMetadata(str2 != null ? str2 : "", z);
            case 7:
                str = str2 != null ? str2 : "";
                ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                }
                Set setO0 = CollectionsKt.o0(arrayList);
                return new AppFunctionIntTypeMetadata(z, str, setO0.isEmpty() ? null : setO0);
            case 8:
                str = str2 != null ? str2 : "";
                Set setO1 = CollectionsKt.o0(list);
                return new AppFunctionStringTypeMetadata(z, str, setO1.isEmpty() ? null : setO1);
            case 9:
            default:
                j.x(wa.e(i, "Unknown type: "));
                return null;
            case 10:
                AppFunctionDataTypeMetadataDocument appFunctionDataTypeMetadataDocument = this.d;
                if (appFunctionDataTypeMetadataDocument != null) {
                    return new AppFunctionArrayTypeMetadata(appFunctionDataTypeMetadataDocument.a(), z, str2 != null ? str2 : "");
                }
                j.m("Item type must be present for array type");
                return null;
            case 11:
                String str3 = this.i;
                if (str3 != null) {
                    return new AppFunctionReferenceTypeMetadata(str3, str2 != null ? str2 : "", z);
                }
                j.m("Data type reference must be present for reference type");
                return null;
            case 12:
                List list3 = this.f;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.o(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((AppFunctionDataTypeMetadataDocument) it2.next()).a());
                }
                return new AppFunctionAllOfTypeMetadata(arrayList2, name, z, str2 != null ? str2 : "");
            case 13:
                if (name == null) {
                    name = PendingIntent.class.getName();
                }
                return new AppFunctionParcelableTypeMetadata(name, str2 != null ? str2 : "", z);
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                List list4 = this.g;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.o(list4, 10));
                Iterator it3 = list4.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((AppFunctionDataTypeMetadataDocument) it3.next()).a());
                }
                if (name != null) {
                    return new AppFunctionOneOfTypeMetadata(arrayList3, name, z, str2 != null ? str2 : "");
                }
                j.m("Required value was null.");
                return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppFunctionDataTypeMetadataDocument)) {
            return false;
        }
        AppFunctionDataTypeMetadataDocument appFunctionDataTypeMetadataDocument = (AppFunctionDataTypeMetadataDocument) obj;
        return Intrinsics.a(this.a, appFunctionDataTypeMetadataDocument.a) && Intrinsics.a(this.b, appFunctionDataTypeMetadataDocument.b) && this.c == appFunctionDataTypeMetadataDocument.c && Intrinsics.a(this.d, appFunctionDataTypeMetadataDocument.d) && Intrinsics.a(this.e, appFunctionDataTypeMetadataDocument.e) && Intrinsics.a(this.f, appFunctionDataTypeMetadataDocument.f) && Intrinsics.a(this.g, appFunctionDataTypeMetadataDocument.g) && Intrinsics.a(this.h, appFunctionDataTypeMetadataDocument.h) && Intrinsics.a(this.i, appFunctionDataTypeMetadataDocument.i) && this.j == appFunctionDataTypeMetadataDocument.j && Intrinsics.a(this.k, appFunctionDataTypeMetadataDocument.k) && Intrinsics.a(this.l, appFunctionDataTypeMetadataDocument.l) && Intrinsics.a(this.m, appFunctionDataTypeMetadataDocument.m);
    }

    public final int hashCode() {
        int iA = l.a(this.c, l.e(this.b, this.a.hashCode() * 31, 31), 31);
        AppFunctionDataTypeMetadataDocument appFunctionDataTypeMetadataDocument = this.d;
        int iF = l.f(this.h, l.f(this.g, l.f(this.f, l.f(this.e, (iA + (appFunctionDataTypeMetadataDocument == null ? 0 : appFunctionDataTypeMetadataDocument.hashCode())) * 31, 31), 31), 31), 31);
        String str = this.i;
        int iC = l.c((iF + (str == null ? 0 : str.hashCode())) * 31, 31, this.j);
        String str2 = this.k;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.l;
        return this.m.hashCode() + ((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "AppFunctionDataTypeMetadataDocument(namespace=" + this.a + ", id=" + this.b + ", type=" + this.c + ", itemType=" + this.d + ", properties=" + this.e + ", allOf=" + this.f + ", oneOf=" + this.g + ", required=" + this.h + ", dataTypeReference=" + this.i + ", isNullable=" + this.j + ", objectQualifiedName=" + this.k + ", description=" + this.l + ", enumValues=" + this.m + ')';
    }
}
