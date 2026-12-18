package androidx.appfunctions.metadata;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionObjectTypeMetadata;", "Landroidx/appfunctions/metadata/AppFunctionDataTypeMetadata;", "Companion", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AppFunctionObjectTypeMetadata extends AppFunctionDataTypeMetadata {
    public final Map c;
    public final List d;
    public final String e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionObjectTypeMetadata$Companion;", "", "", "TYPE", "I", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppFunctionObjectTypeMetadata(Map map, List list, String str, boolean z, String str2) {
        super(str2, z);
        list.getClass();
        this.c = map;
        this.d = list;
        this.e = str;
    }

    @Override // androidx.appfunctions.metadata.AppFunctionDataTypeMetadata
    public final boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof AppFunctionObjectTypeMetadata)) {
            return false;
        }
        AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata = (AppFunctionObjectTypeMetadata) obj;
        return Intrinsics.a(this.c, appFunctionObjectTypeMetadata.c) && Intrinsics.a(this.d, appFunctionObjectTypeMetadata.d) && Intrinsics.a(this.e, appFunctionObjectTypeMetadata.e);
    }

    @Override // androidx.appfunctions.metadata.AppFunctionDataTypeMetadata
    public final int hashCode() {
        int iHashCode = this.d.hashCode() + ((this.c.hashCode() + (super.hashCode() * 31)) * 31);
        String str = this.e;
        if (str == null) {
            return iHashCode;
        }
        return str.hashCode() + (iHashCode * 31);
    }

    @Override // androidx.appfunctions.metadata.AppFunctionDataTypeMetadata
    public final String toString() {
        StringBuilder sb = new StringBuilder("AppFunctionObjectTypeMetadata(properties=");
        sb.append(this.c);
        sb.append(", required=");
        sb.append(this.d);
        sb.append(", qualifiedName=");
        sb.append(this.e);
        sb.append(", isNullable=");
        sb.append(this.a);
        sb.append(",description=");
        return l.o(sb, this.b, ')');
    }
}
