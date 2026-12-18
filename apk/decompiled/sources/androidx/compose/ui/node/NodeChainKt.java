package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NodeChainKt {
    public static final NodeChainKt$SentinelHead$1 a;

    static {
        NodeChainKt$SentinelHead$1 nodeChainKt$SentinelHead$1 = new NodeChainKt$SentinelHead$1();
        nodeChainKt$SentinelHead$1.i = -1;
        a = nodeChainKt$SentinelHead$1;
    }

    public static final int a(Modifier.Element element, Modifier.Element element2) {
        if (Intrinsics.a(element, element2)) {
            return 2;
        }
        if (Actual_jvmKt.a(element, element2)) {
            return 1;
        }
        return ((element instanceof ForceUpdateElement) && Actual_jvmKt.a(((ForceUpdateElement) element).f, element2)) ? 1 : 0;
    }
}
