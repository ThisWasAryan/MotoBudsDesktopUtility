package androidx.appfunctions.metadata;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionBooleanTypeMetadata;", "Landroidx/appfunctions/metadata/AppFunctionDataTypeMetadata;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AppFunctionBooleanTypeMetadata extends AppFunctionDataTypeMetadata {
    @Override // androidx.appfunctions.metadata.AppFunctionDataTypeMetadata
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AppFunctionBooleanTypeMetadata) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // androidx.appfunctions.metadata.AppFunctionDataTypeMetadata
    public final String toString() {
        StringBuilder sb = new StringBuilder("AppFunctionBooleanTypeMetadata(isNullable=");
        sb.append(this.a);
        sb.append(", description=");
        return l.o(sb, this.b, ')');
    }
}
