package androidx.activity.compose;

import androidx.activity.FullyDrawnReporter;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import defpackage.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class ReportDrawnComposition$checkReporter$1 extends FunctionReferenceImpl implements Function1<Function0<? extends Boolean>, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        boolean z;
        Function0 function0 = (Function0) obj;
        ReportDrawnComposition reportDrawnComposition = (ReportDrawnComposition) this.g;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        reportDrawnComposition.h.e(function0, reportDrawnComposition.i, new ReportDrawnComposition$observeReporter$1(booleanRef, function0));
        if (booleanRef.f) {
            reportDrawnComposition.h.c(ReportDrawnKt$ReportDrawn$1.g);
            FullyDrawnReporter fullyDrawnReporter = reportDrawnComposition.f;
            synchronized (fullyDrawnReporter.c) {
                z = fullyDrawnReporter.f;
            }
            if (!z) {
                fullyDrawnReporter.b();
            }
            SnapshotStateObserver snapshotStateObserver = reportDrawnComposition.h;
            snapshotStateObserver.b();
            f fVar = snapshotStateObserver.g;
            if (fVar != null) {
                fVar.b();
            }
        }
        return Unit.a;
    }
}
