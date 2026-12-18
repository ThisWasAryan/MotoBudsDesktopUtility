package androidx.compose.foundation.layout;

import android.view.View;
import android.view.WindowInsetsAnimationController;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;", "invoke", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class WindowInsetsConnection_androidKt$imeNestedScroll$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        Modifier modifier = (Modifier) obj;
        Composer composer = (Composer) obj2;
        ((Number) obj3).intValue();
        composer.e(-369978792);
        WeakHashMap weakHashMap = WindowInsetsHolder.x;
        AndroidWindowInsets androidWindowInsets = WindowInsetsHolder.Companion.c(composer).c;
        float f = WindowInsetsConnection_androidKt.a;
        composer.e(-1011341039);
        SideCalculator.a.getClass();
        SideCalculator$Companion$RightSideCalculator$1 sideCalculator$Companion$RightSideCalculator$1 = SideCalculator.Companion.c;
        SideCalculator$Companion$LeftSideCalculator$1 sideCalculator$Companion$LeftSideCalculator$1 = SideCalculator.Companion.b;
        SideCalculator$Companion$BottomSideCalculator$1 sideCalculator$Companion$BottomSideCalculator$1 = SideCalculator.Companion.d;
        View view = (View) composer.w(AndroidCompositionLocals_androidKt.f);
        Density density = (Density) composer.w(CompositionLocalsKt.e);
        Object[] objArr = {androidWindowInsets, view, sideCalculator$Companion$BottomSideCalculator$1, density};
        composer.e(-568225417);
        boolean zI = false;
        for (int i = 0; i < 4; i++) {
            zI |= composer.I(objArr[i]);
        }
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            objF = new WindowInsetsNestedScrollConnection(androidWindowInsets, view, sideCalculator$Companion$BottomSideCalculator$1, density);
            composer.C(objF);
        }
        composer.G();
        final WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection = (WindowInsetsNestedScrollConnection) objF;
        EffectsKt.b(windowInsetsNestedScrollConnection, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj4) {
                final WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection2 = windowInsetsNestedScrollConnection;
                return new DisposableEffectResult() { // from class: androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void b() throws DispatchException {
                        WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection3 = windowInsetsNestedScrollConnection2;
                        CancellableContinuationImpl cancellableContinuationImpl = windowInsetsNestedScrollConnection3.o;
                        if (cancellableContinuationImpl != null) {
                            cancellableContinuationImpl.B(null, WindowInsetsNestedScrollConnection$dispose$1.g);
                        }
                        Job job = windowInsetsNestedScrollConnection3.n;
                        if (job != null) {
                            ((JobSupport) job).i(null);
                        }
                        WindowInsetsAnimationController windowInsetsAnimationController = windowInsetsNestedScrollConnection3.j;
                        if (windowInsetsAnimationController != null) {
                            windowInsetsAnimationController.finish(!Intrinsics.a(windowInsetsAnimationController.getCurrentInsets(), windowInsetsAnimationController.getHiddenStateInsets()));
                        }
                    }
                };
            }
        }, composer);
        composer.G();
        Modifier modifierA = NestedScrollModifierKt.a(modifier, windowInsetsNestedScrollConnection, null);
        composer.G();
        return modifierA;
    }
}
