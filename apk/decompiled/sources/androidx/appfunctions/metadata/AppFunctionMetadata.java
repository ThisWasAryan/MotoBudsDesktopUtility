package androidx.appfunctions.metadata;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionMetadata;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class AppFunctionMetadata {
    public final String a;
    public final String b;
    public final boolean c;
    public final AppFunctionSchemaMetadata d;
    public final List e;
    public final AppFunctionResponseMetadata f;
    public final AppFunctionComponentsMetadata g;
    public final String h;
    public final AppFunctionDeprecationMetadata i;
    public final AppFunctionName j;
    public final AppFunctionPackageMetadata k;

    public AppFunctionMetadata(AppFunctionName appFunctionName, AppFunctionSchemaMetadata appFunctionSchemaMetadata, List list, AppFunctionResponseMetadata appFunctionResponseMetadata, AppFunctionPackageMetadata appFunctionPackageMetadata, boolean z, String str, AppFunctionDeprecationMetadata appFunctionDeprecationMetadata) {
        list.getClass();
        appFunctionResponseMetadata.getClass();
        str.getClass();
        String str2 = appFunctionName.b;
        String str3 = appFunctionName.a;
        AppFunctionComponentsMetadata appFunctionComponentsMetadata = appFunctionPackageMetadata.c;
        str2.getClass();
        str3.getClass();
        appFunctionComponentsMetadata.getClass();
        this.a = str2;
        this.b = str3;
        this.c = z;
        this.d = appFunctionSchemaMetadata;
        this.e = list;
        this.f = appFunctionResponseMetadata;
        this.g = appFunctionComponentsMetadata;
        this.h = str;
        this.i = appFunctionDeprecationMetadata;
        this.j = appFunctionName;
        this.k = appFunctionPackageMetadata;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AppFunctionMetadata.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        AppFunctionMetadata appFunctionMetadata = (AppFunctionMetadata) obj;
        return Intrinsics.a(this.a, appFunctionMetadata.a) && this.c == appFunctionMetadata.c && Intrinsics.a(this.b, appFunctionMetadata.b) && Intrinsics.a(this.d, appFunctionMetadata.d) && Intrinsics.a(this.e, appFunctionMetadata.e) && Intrinsics.a(this.f, appFunctionMetadata.f) && Intrinsics.a(this.g, appFunctionMetadata.g) && Intrinsics.a(this.h, appFunctionMetadata.h) && Intrinsics.a(this.i, appFunctionMetadata.i) && this.j.equals(appFunctionMetadata.j) && this.k.equals(appFunctionMetadata.k);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.c), this.a, this.b, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppFunctionMetadata(");
        sb.append("id='" + this.a + "', ");
        sb.append("packageName='" + this.b + "', ");
        sb.append("isEnabled=" + this.c + ", ");
        sb.append("schema=" + this.d + ", ");
        sb.append("parameters=" + this.e + ", ");
        sb.append("response=" + this.f + ", ");
        sb.append("components=" + this.g + ", ");
        sb.append("description='" + this.h + "', ");
        sb.append("deprecation=" + this.i + ", ");
        sb.append("packageMetadata=" + this.k + ", ");
        StringBuilder sb2 = new StringBuilder("name=");
        sb2.append(this.j);
        sb.append(sb2.toString());
        sb.append(")");
        return sb.toString();
    }
}
