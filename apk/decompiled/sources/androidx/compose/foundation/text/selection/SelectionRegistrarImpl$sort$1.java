package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "a", "Landroidx/compose/foundation/text/selection/Selectable;", "b", "invoke", "(Landroidx/compose/foundation/text/selection/Selectable;Landroidx/compose/foundation/text/selection/Selectable;)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class SelectionRegistrarImpl$sort$1 extends Lambda implements Function2<Selectable, Selectable, Integer> {
    public final /* synthetic */ LayoutCoordinates g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionRegistrarImpl$sort$1(LayoutCoordinates layoutCoordinates) {
        super(2);
        this.g = layoutCoordinates;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutCoordinates layoutCoordinatesG = ((Selectable) obj).g();
        LayoutCoordinates layoutCoordinatesG2 = ((Selectable) obj2).g();
        LayoutCoordinates layoutCoordinates = this.g;
        long j = layoutCoordinatesG != null ? layoutCoordinates.j(layoutCoordinatesG, Offset.b) : Offset.b;
        long j2 = layoutCoordinatesG2 != null ? layoutCoordinates.j(layoutCoordinatesG2, Offset.b) : Offset.b;
        return Integer.valueOf(Offset.e(j) == Offset.e(j2) ? ComparisonsKt.a(Float.valueOf(Offset.d(j)), Float.valueOf(Offset.d(j2))) : ComparisonsKt.a(Float.valueOf(Offset.e(j)), Float.valueOf(Offset.e(j2))));
    }
}
