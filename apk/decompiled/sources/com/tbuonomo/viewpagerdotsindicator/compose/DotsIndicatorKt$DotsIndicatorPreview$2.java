package com.tbuonomo.viewpagerdotsindicator.compose;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.tbuonomo.viewpagerdotsindicator.compose.type.BalloonIndicatorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DotsIndicatorKt$DotsIndicatorPreview$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DotsIndicatorKt$DotsIndicatorPreview$2(int i) {
        super(2);
        this.g = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.g | 1);
        ComposerImpl composerImplO = ((Composer) obj).o(2128547675);
        if (iA == 0 && composerImplO.r()) {
            composerImplO.v();
        } else {
            DotsIndicatorKt.a(null, 8.0f, new BalloonIndicatorType(), 0, DotsIndicatorKt$DotsIndicatorPreview$1.g, null, composerImplO, 221574, 66);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new DotsIndicatorKt$DotsIndicatorPreview$2(iA);
        }
        return Unit.a;
    }
}
