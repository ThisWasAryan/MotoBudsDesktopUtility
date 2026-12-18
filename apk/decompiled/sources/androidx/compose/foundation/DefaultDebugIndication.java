package androidx.compose.foundation;

import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/DefaultDebugIndication;", "Landroidx/compose/foundation/Indication;", "DefaultDebugIndicationInstance", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class DefaultDebugIndication implements Indication {
    public static final DefaultDebugIndication a = new DefaultDebugIndication();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/DefaultDebugIndication$DefaultDebugIndicationInstance;", "Landroidx/compose/foundation/IndicationInstance;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultDebugIndicationInstance implements IndicationInstance {
        public final State f;
        public final State g;
        public final State h;

        public DefaultDebugIndicationInstance(MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
            this.f = mutableState;
            this.g = mutableState2;
            this.h = mutableState3;
        }

        @Override // androidx.compose.foundation.IndicationInstance
        public final void a(LayoutNodeDrawScope layoutNodeDrawScope) {
            CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.f;
            layoutNodeDrawScope.v1();
            if (((Boolean) this.f.getF()).booleanValue()) {
                DrawScope.H(layoutNodeDrawScope, Color.b(0.3f, Color.b), 0L, canvasDrawScope.t(), 0.0f, null, 122);
            } else if (((Boolean) this.g.getF()).booleanValue() || ((Boolean) this.h.getF()).booleanValue()) {
                DrawScope.H(layoutNodeDrawScope, Color.b(0.1f, Color.b), 0L, canvasDrawScope.t(), 0.0f, null, 122);
            }
        }
    }

    @Override // androidx.compose.foundation.Indication
    public final IndicationInstance a(InteractionSource interactionSource, Composer composer) {
        composer.e(1683566979);
        MutableState mutableStateA = PressInteractionKt.a(interactionSource, composer, 0);
        MutableState mutableStateA2 = HoverInteractionKt.a(interactionSource, composer);
        MutableState mutableStateA3 = FocusInteractionKt.a(interactionSource, composer, 0);
        composer.e(1157296644);
        boolean zI = composer.I(interactionSource);
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            objF = new DefaultDebugIndicationInstance(mutableStateA, mutableStateA2, mutableStateA3);
            composer.C(objF);
        }
        composer.G();
        DefaultDebugIndicationInstance defaultDebugIndicationInstance = (DefaultDebugIndicationInstance) objF;
        composer.G();
        return defaultDebugIndicationInstance;
    }
}
