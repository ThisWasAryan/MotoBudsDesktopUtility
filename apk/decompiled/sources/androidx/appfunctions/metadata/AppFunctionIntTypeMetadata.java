package androidx.appfunctions.metadata;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionIntTypeMetadata;", "Landroidx/appfunctions/metadata/AppFunctionDataTypeMetadata;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AppFunctionIntTypeMetadata extends AppFunctionDataTypeMetadata {
    public final Set c;

    public AppFunctionIntTypeMetadata(boolean z, String str, Set set) {
        super(str, z);
        this.c = set;
        if (set == null || !set.isEmpty()) {
            return;
        }
        j.x("If specified, enumValues cannot be empty.");
        throw null;
    }

    @Override // androidx.appfunctions.metadata.AppFunctionDataTypeMetadata
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof AppFunctionIntTypeMetadata) && super.equals(obj)) {
            if (Intrinsics.a(this.c, ((AppFunctionIntTypeMetadata) obj).c)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appfunctions.metadata.AppFunctionDataTypeMetadata
    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }

    @Override // androidx.appfunctions.metadata.AppFunctionDataTypeMetadata
    public final String toString() {
        return "AppFunctionIntTypeMetadata(isNullable=" + this.a + ", description=" + this.b + ", enumValues=" + this.c + ')';
    }
}
