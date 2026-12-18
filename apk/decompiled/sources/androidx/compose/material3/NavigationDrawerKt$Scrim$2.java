package androidx.compose.material3;

import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class NavigationDrawerKt$Scrim$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Function0 h;
    public final /* synthetic */ Function0 i;
    public final /* synthetic */ long j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationDrawerKt$Scrim$2(boolean z, Function0 function0, Function0 function1, long j, int i) {
        super(2);
        this.g = z;
        this.h = function0;
        this.i = function1;
        this.j = j;
        this.k = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        ((Number) obj2).intValue();
        boolean z = true;
        int iA = RecomposeScopeImplKt.a(this.k | 1);
        TweenSpec tweenSpec = NavigationDrawerKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(2106487387);
        int i2 = iA & 6;
        boolean z2 = this.g;
        if (i2 == 0) {
            i = (composerImplO.c(z2) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        final Function0 function0 = this.h;
        if (i3 == 0) {
            i |= composerImplO.k(function0) ? 32 : 16;
        }
        int i4 = iA & 384;
        final Function0 function1 = this.i;
        if (i4 == 0) {
            i |= composerImplO.k(function1) ? 256 : 128;
        }
        int i5 = iA & 3072;
        final long j = this.j;
        if (i5 == 0) {
            i |= composerImplO.i(j) ? 2048 : 1024;
        }
        if ((i & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
        } else {
            final String strA = Strings_androidKt.a(com.motorola.motobuds.R.string.close_drawer, composerImplO);
            composerImplO.e(-1858700652);
            Modifier modifierB = Modifier.Companion.f;
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (z2) {
                composerImplO.e(-1858700588);
                int i6 = i & 112;
                boolean z3 = i6 == 32;
                Object objF = composerImplO.f();
                if (z3 || objF == composer$Companion$Empty$1) {
                    objF = new NavigationDrawerKt$Scrim$dismissDrawer$1$1(function0, null);
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                Modifier modifierA = SuspendingPointerInputFilterKt.a(modifierB, function0, (Function2) objF);
                composerImplO.e(-1858700504);
                boolean zI = composerImplO.I(strA) | (i6 == 32);
                Object objF2 = composerImplO.f();
                if (zI || objF2 == composer$Companion$Empty$1) {
                    objF2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationDrawerKt$Scrim$dismissDrawer$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj3) {
                            SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj3;
                            SemanticsPropertiesKt.k(semanticsPropertyReceiver, strA);
                            final Function0 function2 = function0;
                            SemanticsPropertiesKt.g(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.material3.NavigationDrawerKt$Scrim$dismissDrawer$2$1.1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    function2.invoke();
                                    return Boolean.TRUE;
                                }
                            });
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                z = true;
                modifierB = SemanticsModifierKt.b(modifierA, true, (Function1) objF2);
            }
            composerImplO.T(false);
            Modifier modifierK = SizeKt.c.K(modifierB);
            composerImplO.e(-1858700263);
            boolean z4 = (i & 7168) == 2048 ? z : false;
            if ((i & 896) != 256) {
                z = false;
            }
            boolean z5 = z4 | z;
            Object objF3 = composerImplO.f();
            if (z5 || objF3 == composer$Companion$Empty$1) {
                objF3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.NavigationDrawerKt$Scrim$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj3) {
                        DrawScope.H((DrawScope) obj3, j, 0L, 0L, ((Number) function1.invoke()).floatValue(), null, 118);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            CanvasKt.a(modifierK, (Function1) objF3, composerImplO, 0);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new NavigationDrawerKt$Scrim$2(z2, function0, function1, j, iA);
        }
        return Unit.a;
    }
}
