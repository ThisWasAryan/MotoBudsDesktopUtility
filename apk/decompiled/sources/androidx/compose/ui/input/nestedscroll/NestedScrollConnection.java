package androidx.compose.ui.input.nestedscroll;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public interface NestedScrollConnection {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    default long A0(long j, int i) {
        int i2 = Offset.e;
        return Offset.b;
    }

    default Object M(long j, long j2, Continuation continuation) {
        return new Velocity(Velocity.b);
    }

    default Object Q0(long j, Continuation continuation) {
        return new Velocity(Velocity.b);
    }

    default long X(long j, int i, long j2) {
        int i2 = Offset.e;
        return Offset.b;
    }
}
