package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt;
import androidx.compose.foundation.text.selection.HandleReferencePoint;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidCursorHandle_androidKt {
    public static final float a = (25.0f * 2.0f) / 2.4142137f;

    public static final void a(final long j, final Modifier modifier, Composer composer, final int i) {
        ComposerImpl composerImplO = composer.o(-5185995);
        if ((((composerImplO.i(j) ? 4 : 2) | i | (composerImplO.I(modifier) ? 32 : 16)) & 731) == 146 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(2068318109);
            boolean zI = composerImplO.i(j);
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                objF = new OffsetProvider() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$1$1
                    @Override // androidx.compose.foundation.text.selection.OffsetProvider
                    public final long b() {
                        return j;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            AndroidSelectionHandles_androidKt.a((OffsetProvider) objF, HandleReferencePoint.h, ComposableLambdaKt.b(composerImplO, -1458480226, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$2
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 11) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        composer2.e(1275643845);
                        AndroidCursorHandle_androidKt.b(modifier, composer2, 0);
                        composer2.G();
                    }
                    return Unit.a;
                }
            }), composerImplO, 432);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(j, modifier, i) { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$3
                public final /* synthetic */ long g;
                public final /* synthetic */ Modifier h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(385);
                    AndroidCursorHandle_androidKt.a(this.g, this.h, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final Modifier modifier, Composer composer, final int i) {
        ComposerImpl composerImplO = composer.o(694251107);
        if ((((composerImplO.I(modifier) ? 4 : 2) | i) & 11) == 2 && composerImplO.r()) {
            composerImplO.v();
        } else {
            SpacerKt.a(composerImplO, ComposedModifierKt.a(SizeKt.l(modifier, a, 25.0f), InspectableValueKt.a(), AndroidCursorHandle_androidKt$drawCursorHandle$1.g));
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(i) { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$DefaultCursorHandle$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(1);
                    AndroidCursorHandle_androidKt.b(this.g, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}
