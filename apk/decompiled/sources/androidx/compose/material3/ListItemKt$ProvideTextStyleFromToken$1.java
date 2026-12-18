package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ListItemKt$ProvideTextStyleFromToken$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ long g;
    public final /* synthetic */ TypographyKeyTokens h;
    public final /* synthetic */ Function2 i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemKt$ProvideTextStyleFromToken$1(long j, TypographyKeyTokens typographyKeyTokens, Function2 function2, int i) {
        super(2);
        this.g = j;
        this.h = typographyKeyTokens;
        this.i = function2;
        this.j = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.j | 1);
        ComposerImpl composerImplO = ((Composer) obj).o(1133967795);
        int i2 = iA & 6;
        long j = this.g;
        if (i2 == 0) {
            i = (composerImplO.i(j) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        TypographyKeyTokens typographyKeyTokens = this.h;
        if (i3 == 0) {
            i |= composerImplO.I(typographyKeyTokens) ? 32 : 16;
        }
        int i4 = iA & 384;
        Function2 function2 = this.i;
        if (i4 == 0) {
            i |= composerImplO.k(function2) ? 256 : 128;
        }
        if ((i & 147) == 146 && composerImplO.r()) {
            composerImplO.v();
        } else {
            ProvideContentColorTextStyleKt.a(j, TypographyKt.a(MaterialTheme.b(composerImplO), typographyKeyTokens), function2, composerImplO, i & 910);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new ListItemKt$ProvideTextStyleFromToken$1(j, typographyKeyTokens, function2, iA);
        }
        return Unit.a;
    }
}
