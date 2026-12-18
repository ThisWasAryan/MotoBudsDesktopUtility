package androidx.window.layout;

import android.app.Activity;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.WindowSdkExtensions$Companion$getInstance$1;
import androidx.window.layout.adapter.WindowBackend;
import defpackage.h9;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/layout/WindowInfoTrackerImpl;", "Landroidx/window/layout/WindowInfoTracker;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class WindowInfoTrackerImpl implements WindowInfoTracker {
    public final WindowBackend b;

    public WindowInfoTrackerImpl(WindowMetricsCalculatorCompat windowMetricsCalculatorCompat, WindowBackend windowBackend, WindowSdkExtensions$Companion$getInstance$1 windowSdkExtensions$Companion$getInstance$1) {
        this.b = windowBackend;
    }

    public final Flow a(Activity activity) {
        Flow flowE = FlowKt.e(new WindowInfoTrackerImpl$windowLayoutInfo$2(this, activity, null));
        DefaultScheduler defaultScheduler = Dispatchers.a;
        MainCoroutineDispatcher mainCoroutineDispatcher = MainDispatcherLoader.a;
        if (mainCoroutineDispatcher.F(Job.Key.f) == null) {
            return mainCoroutineDispatcher.equals(EmptyCoroutineContext.f) ? flowE : FusibleFlow.d((FusibleFlow) flowE, mainCoroutineDispatcher, 0, null, 6);
        }
        h9.w(mainCoroutineDispatcher, "Flow context cannot contain job in it. Had ");
        return null;
    }
}
