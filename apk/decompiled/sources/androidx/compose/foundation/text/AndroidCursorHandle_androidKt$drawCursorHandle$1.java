package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;", "invoke", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class AndroidCursorHandle_androidKt$drawCursorHandle$1 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    public static final AndroidCursorHandle_androidKt$drawCursorHandle$1 g = new AndroidCursorHandle_androidKt$drawCursorHandle$1(3);

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        Modifier modifier = (Modifier) obj;
        Composer composer = (Composer) obj2;
        ((Number) obj3).intValue();
        composer.e(-2126899193);
        final long j = ((TextSelectionColors) composer.w(TextSelectionColorsKt.a)).a;
        composer.e(2068318685);
        boolean zI = composer.i(j);
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            objF = new Function1<CacheDrawScope, DrawResult>() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$drawCursorHandle$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj4) {
                    CacheDrawScope cacheDrawScope = (CacheDrawScope) obj4;
                    final float fD = Size.d(cacheDrawScope.f.t()) / 2.0f;
                    final ImageBitmap imageBitmapD = AndroidSelectionHandles_androidKt.d(cacheDrawScope, fD);
                    final BlendModeColorFilter blendModeColorFilterA = ColorFilter.Companion.a(j, 5);
                    return cacheDrawScope.b(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$drawCursorHandle$1$1$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj5) {
                            ContentDrawScope contentDrawScope = (ContentDrawScope) obj5;
                            contentDrawScope.v1();
                            CanvasDrawScope$drawContext$1 g2 = contentDrawScope.getG();
                            long jB = g2.b();
                            g2.a().i();
                            CanvasDrawScopeKt$asDrawTransform$1 canvasDrawScopeKt$asDrawTransform$1 = g2.a;
                            canvasDrawScopeKt$asDrawTransform$1.e(fD, 0.0f);
                            canvasDrawScopeKt$asDrawTransform$1.c(45.0f, Offset.b);
                            DrawScope.j1(contentDrawScope, imageBitmapD, blendModeColorFilterA);
                            g2.a().r();
                            g2.f(jB);
                            return Unit.a;
                        }
                    });
                }
            };
            composer.C(objF);
        }
        composer.G();
        Modifier modifierK = modifier.K(DrawModifierKt.c(Modifier.Companion.f, (Function1) objF));
        composer.G();
        return modifierK;
    }
}
