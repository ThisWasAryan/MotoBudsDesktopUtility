package com.tbuonomo.viewpagerdotsindicator.compose;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import com.tbuonomo.viewpagerdotsindicator.compose.model.DotGraphic;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"viewpagerdotsindicator_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class DotKt {
    public static final void a(final DotGraphic dotGraphic, final Modifier modifier, Composer composer, final int i) {
        dotGraphic.getClass();
        Shape shape = dotGraphic.c;
        modifier.getClass();
        ComposerImpl composerImplO = composer.o(1695287159);
        if ((((composerImplO.I(dotGraphic) ? 4 : 2) | i | (composerImplO.I(modifier) ? 32 : 16)) & 91) == 18 && composerImplO.r()) {
            composerImplO.v();
        } else {
            BoxKt.a(SizeKt.k(BackgroundKt.a(modifier, dotGraphic.b, shape), dotGraphic.a), composerImplO, 0);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV == null) {
            return;
        }
        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(modifier, i) { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotKt$Dot$2
            public final /* synthetic */ Modifier h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                int iA = RecomposeScopeImplKt.a(1);
                DotKt.a(this.g, this.h, (Composer) obj, iA);
                return Unit.a;
            }
        };
    }
}
