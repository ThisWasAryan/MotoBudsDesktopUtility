package androidx.navigation.serialization;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.StructureKind;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"navigation-common_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RouteSerializerKt {
    public static final boolean a(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return Intrinsics.a(serialDescriptor.getB(), StructureKind.CLASS.a) && serialDescriptor.getL() && serialDescriptor.getC() == 1;
    }
}
