package androidx.compose.ui.platform;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.node.DelegatableNodeKt;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PlatformTextInputModifierNodeKt {
    public static final StaticProvidableCompositionLocal a = new StaticProvidableCompositionLocal(PlatformTextInputModifierNodeKt$LocalPlatformTextInputMethodOverride$1.g);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(PlatformTextInputModifierNode platformTextInputModifierNode, Function2 function2, ContinuationImpl continuationImpl) {
        PlatformTextInputModifierNodeKt$establishTextInputSession$1 platformTextInputModifierNodeKt$establishTextInputSession$1;
        if (continuationImpl instanceof PlatformTextInputModifierNodeKt$establishTextInputSession$1) {
            platformTextInputModifierNodeKt$establishTextInputSession$1 = (PlatformTextInputModifierNodeKt$establishTextInputSession$1) continuationImpl;
            int i = platformTextInputModifierNodeKt$establishTextInputSession$1.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                platformTextInputModifierNodeKt$establishTextInputSession$1.j = i - Integer.MIN_VALUE;
            } else {
                platformTextInputModifierNodeKt$establishTextInputSession$1 = new PlatformTextInputModifierNodeKt$establishTextInputSession$1(continuationImpl);
            }
        } else {
            platformTextInputModifierNodeKt$establishTextInputSession$1 = new PlatformTextInputModifierNodeKt$establishTextInputSession$1(continuationImpl);
        }
        Object obj = platformTextInputModifierNodeKt$establishTextInputSession$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = platformTextInputModifierNodeKt$establishTextInputSession$1.j;
        if (i2 != 0) {
            if (i2 == 1) {
                throw l.u(obj);
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return;
        }
        ResultKt.b(obj);
        if (!platformTextInputModifierNode.getF().r) {
            j.x("establishTextInputSession called from an unattached node");
            return;
        }
        PlatformTextInputSessionHandler platformTextInputSessionHandlerF = (PlatformTextInputSessionHandler) DelegatableNodeKt.e(platformTextInputModifierNode).B.a(a);
        if (platformTextInputSessionHandlerF == null) {
            platformTextInputSessionHandlerF = DelegatableNodeKt.f(platformTextInputModifierNode);
        }
        platformTextInputModifierNodeKt$establishTextInputSession$1.j = 1;
        platformTextInputSessionHandlerF.q(function2, platformTextInputModifierNodeKt$establishTextInputSession$1);
    }
}
