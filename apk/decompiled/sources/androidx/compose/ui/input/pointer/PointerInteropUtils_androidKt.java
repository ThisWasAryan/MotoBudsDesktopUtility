package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PointerInteropUtils_androidKt {
    public static final void a(PointerEvent pointerEvent, long j, Function1 function1, boolean z) {
        InternalPointerEvent internalPointerEvent = pointerEvent.b;
        MotionEvent motionEvent = internalPointerEvent != null ? internalPointerEvent.b.b : null;
        if (motionEvent == null) {
            j.x("The PointerEvent receiver cannot have a null MotionEvent.");
            return;
        }
        int action = motionEvent.getAction();
        if (z) {
            motionEvent.setAction(3);
        }
        motionEvent.offsetLocation(-Offset.d(j), -Offset.e(j));
        function1.i(motionEvent);
        motionEvent.offsetLocation(Offset.d(j), Offset.e(j));
        motionEvent.setAction(action);
    }
}
