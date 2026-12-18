package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import defpackage.h9;
import defpackage.wa;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public interface MeasureScope extends IntrinsicMeasureScope {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    default MeasureResult V(final int i, final int i2, final Map map, final Function1 function1) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new MeasureResult(i, i2, map, this, function1) { // from class: androidx.compose.ui.layout.MeasureScope$layout$1
                public final int a;
                public final int b;
                public final Map c;
                public final /* synthetic */ int d;
                public final /* synthetic */ MeasureScope e;
                public final /* synthetic */ Function1 f;

                {
                    this.d = i;
                    this.e = this;
                    this.f = function1;
                    this.a = i;
                    this.b = i2;
                    this.c = map;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                /* JADX INFO: renamed from: b, reason: from getter */
                public final int getB() {
                    return this.b;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                /* JADX INFO: renamed from: c, reason: from getter */
                public final int getA() {
                    return this.a;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                /* JADX INFO: renamed from: g, reason: from getter */
                public final Map getC() {
                    return this.c;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                public final void h() {
                    MeasureScope measureScope = this.e;
                    boolean z = measureScope instanceof LookaheadCapablePlaceable;
                    Function1 function2 = this.f;
                    if (z) {
                        function2.i(((LookaheadCapablePlaceable) measureScope).m);
                    } else {
                        function2.i(new SimplePlacementScope(this.d, measureScope.getLayoutDirection()));
                    }
                }
            };
        }
        h9.g(wa.d(i, i2, "Size(", " x ", ") is out of range. Each dimension must be between 0 and 16777215."));
        return null;
    }
}
