package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class IndicationKt {
    public static final StaticProvidableCompositionLocal a = new StaticProvidableCompositionLocal(IndicationKt$LocalIndication$1.g);

    public static final Modifier a(Modifier modifier, final InteractionSource interactionSource, final Indication indication) {
        return ComposedModifierKt.a(modifier, InspectableValueKt.a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.IndicationKt$indication$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object g(Object obj, Object obj2, Object obj3) {
                Composer composer = (Composer) obj2;
                ((Number) obj3).intValue();
                composer.e(-353972293);
                Indication indication2 = indication;
                if (indication2 == null) {
                    indication2 = NoIndication.a;
                }
                IndicationInstance indicationInstanceA = indication2.a(interactionSource, composer);
                composer.e(1157296644);
                boolean zI = composer.I(indicationInstanceA);
                Object objF = composer.f();
                if (zI || objF == Composer.Companion.a) {
                    objF = new IndicationModifier(indicationInstanceA);
                    composer.C(objF);
                }
                composer.G();
                IndicationModifier indicationModifier = (IndicationModifier) objF;
                composer.G();
                return indicationModifier;
            }
        });
    }
}
