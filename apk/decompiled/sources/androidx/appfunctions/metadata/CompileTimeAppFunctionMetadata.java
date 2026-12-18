package androidx.appfunctions.metadata;

import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/CompileTimeAppFunctionMetadata;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
@SourceDebugExtension
public final /* data */ class CompileTimeAppFunctionMetadata {
    public final String a;
    public final boolean b;
    public final AppFunctionSchemaMetadata c;
    public final List d;
    public final AppFunctionResponseMetadata e;
    public final AppFunctionComponentsMetadata f;
    public final String g;

    public CompileTimeAppFunctionMetadata(String str, AppFunctionSchemaMetadata appFunctionSchemaMetadata, List list, AppFunctionResponseMetadata appFunctionResponseMetadata) {
        AppFunctionComponentsMetadata appFunctionComponentsMetadata = new AppFunctionComponentsMetadata();
        this.a = str;
        this.b = true;
        this.c = appFunctionSchemaMetadata;
        this.d = list;
        this.e = appFunctionResponseMetadata;
        this.f = appFunctionComponentsMetadata;
        this.g = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompileTimeAppFunctionMetadata)) {
            return false;
        }
        CompileTimeAppFunctionMetadata compileTimeAppFunctionMetadata = (CompileTimeAppFunctionMetadata) obj;
        return Intrinsics.a(this.a, compileTimeAppFunctionMetadata.a) && this.b == compileTimeAppFunctionMetadata.b && Intrinsics.a(this.c, compileTimeAppFunctionMetadata.c) && Intrinsics.a(this.d, compileTimeAppFunctionMetadata.d) && Intrinsics.a(this.e, compileTimeAppFunctionMetadata.e) && Intrinsics.a(this.f, compileTimeAppFunctionMetadata.f) && Intrinsics.a(this.g, compileTimeAppFunctionMetadata.g);
    }

    public final int hashCode() {
        int iC = l.c(this.a.hashCode() * 31, 31, this.b);
        AppFunctionSchemaMetadata appFunctionSchemaMetadata = this.c;
        return l.e(this.g, (Objects.hashCode(this.f.a) + ((this.e.hashCode() + l.f(this.d, (iC + (appFunctionSchemaMetadata == null ? 0 : appFunctionSchemaMetadata.hashCode())) * 31, 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompileTimeAppFunctionMetadata(id=");
        sb.append(this.a);
        sb.append(", isEnabledByDefault=");
        sb.append(this.b);
        sb.append(", schema=");
        sb.append(this.c);
        sb.append(", parameters=");
        sb.append(this.d);
        sb.append(", response=");
        sb.append(this.e);
        sb.append(", components=");
        sb.append(this.f);
        sb.append(", description=");
        return l.p(sb, this.g, ", deprecation=null)");
    }
}
