package androidx.compose.material3;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ProgressIndicatorKt$LinearProgressIndicator$3 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ Modifier h;
    public final /* synthetic */ long i;
    public final /* synthetic */ long j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressIndicatorKt$LinearProgressIndicator$3(Function0 function0, Modifier modifier, long j, long j2, int i) {
        super(2);
        this.g = function0;
        this.h = modifier;
        this.i = j;
        this.j = j2;
        this.k = i;
    }

    /* JADX WARN: Failed to calculate best type for var: r1v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v2 ??, new type: androidx.compose.runtime.ComposerImpl
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v2 androidx.compose.runtime.ComposerImpl, new type: androidx.compose.runtime.ComposerImpl
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        final long j;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.k | 1);
        Modifier modifier = ProgressIndicatorKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(-1796992155);
        int i2 = iA & 6;
        final Function0 function0 = this.g;
        if (i2 == 0) {
            i = (composerImplO.k(function0) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        Modifier modifier2 = this.h;
        if (i3 == 0) {
            i |= composerImplO.I(modifier2) ? 32 : 16;
        }
        int i4 = iA & 384;
        long j2 = this.i;
        if (i4 == 0) {
            i |= composerImplO.i(j2) ? 256 : 128;
        }
        int i5 = iA & 3072;
        final long j3 = this.j;
        if (i5 == 0) {
            i |= composerImplO.i(j3) ? 2048 : 1024;
        }
        if ((iA & 24576) == 0) {
            i |= composerImplO.h(0) ? 16384 : 8192;
        }
        if ((i & 9363) == 9362 && composerImplO.r()) {
            composerImplO.v();
            j = j2;
        } else {
            composerImplO.n0();
            if ((iA & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            composerImplO.e(-1348540816);
            boolean z = (i & 14) == 4;
            Object objF = composerImplO.f();
            Object obj3 = Composer.Companion.a;
            if (z || objF == obj3) {
                objF = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(RangesKt.b(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                    }
                };
                composerImplO.C(objF);
            }
            final Function0 function1 = (Function0) objF;
            composerImplO.T(false);
            Modifier modifierK = modifier2.K(ProgressIndicatorKt.a);
            composerImplO.e(-1348540664);
            boolean zI = composerImplO.I(function1);
            Object objF2 = composerImplO.f();
            if (zI || objF2 == obj3) {
                objF2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj4) {
                        SemanticsPropertiesKt.p((SemanticsPropertyReceiver) obj4, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.g(0.0f, 1.0f), 0));
                        return Unit.a;
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            Modifier modifierL = SizeKt.l(SemanticsModifierKt.b(modifierK, true, (Function1) objF2), ProgressIndicatorKt.b, ProgressIndicatorKt.c);
            composerImplO.e(-1348540492);
            boolean zI2 = ((((i & 896) ^ 384) > 256 && composerImplO.i(j2)) || (i & 384) == 256) | ((57344 & i) == 16384) | ((((i & 7168) ^ 3072) > 2048 && composerImplO.i(j3)) || (i & 3072) == 2048) | composerImplO.I(function1);
            Object objF3 = composerImplO.f();
            if (zI2 || objF3 == obj3) {
                j = j2;
                Function1<DrawScope, Unit> function2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj4) {
                        DrawScope drawScope = (DrawScope) obj4;
                        float fB = Size.b(drawScope.t());
                        ProgressIndicatorKt.c(drawScope, 0.0f, 1.0f, j3, fB, 0);
                        ProgressIndicatorKt.c(drawScope, 0.0f, ((Number) function1.invoke()).floatValue(), j, fB, 0);
                        return Unit.a;
                    }
                };
                composerImplO.C(function2);
                objF3 = function2;
            } else {
                j = j2;
            }
            composerImplO.T(r12);
            CanvasKt.a(modifierL, (Function1) objF3, composerImplO, 0);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new ProgressIndicatorKt$LinearProgressIndicator$3(function0, modifier2, j, j3, iA);
        }
        return Unit.a;
    }
}
