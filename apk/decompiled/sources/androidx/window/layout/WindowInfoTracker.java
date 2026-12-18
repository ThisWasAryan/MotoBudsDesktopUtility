package androidx.window.layout;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.WindowSdkExtensions;
import androidx.window.WindowSdkExtensionsDecorator;
import androidx.window.core.Version;
import androidx.window.layout.adapter.WindowBackend;
import androidx.window.layout.adapter.sidecar.SidecarCompat;
import androidx.window.layout.adapter.sidecar.SidecarWindowBackend;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/window/layout/WindowInfoTracker;", "", "Companion", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public interface WindowInfoTracker {
    public static final Companion a = Companion.a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/layout/WindowInfoTracker$Companion;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
        public static final Lazy b;
        public static final WindowInfoTrackerDecorator c;

        static {
            Reflection.a(WindowInfoTracker.class).j();
            b = LazyKt.b(WindowInfoTracker$Companion$extensionBackend$2.g);
            c = EmptyDecorator.a;
        }

        public static WindowInfoTrackerImpl a(Context context) {
            context.getClass();
            WindowBackend windowBackend = (WindowBackend) b.getValue();
            if (windowBackend == null) {
                SidecarWindowBackend sidecarWindowBackend = SidecarWindowBackend.c;
                if (SidecarWindowBackend.c == null) {
                    ReentrantLock reentrantLock = SidecarWindowBackend.d;
                    reentrantLock.lock();
                    try {
                        if (SidecarWindowBackend.c == null) {
                            SidecarCompat sidecarCompat = null;
                            try {
                                Version versionC = SidecarCompat.Companion.c();
                                if (versionC != null) {
                                    Version version = Version.k;
                                    version.getClass();
                                    Object value = versionC.j.getValue();
                                    value.getClass();
                                    Object value2 = version.j.getValue();
                                    value2.getClass();
                                    if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                        SidecarCompat sidecarCompat2 = new SidecarCompat(context);
                                        if (sidecarCompat2.f()) {
                                            sidecarCompat = sidecarCompat2;
                                        }
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                            SidecarWindowBackend.c = new SidecarWindowBackend(sidecarCompat);
                        }
                        reentrantLock.unlock();
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
                windowBackend = SidecarWindowBackend.c;
                windowBackend.getClass();
            }
            WindowMetricsCalculatorCompat windowMetricsCalculatorCompat = new WindowMetricsCalculatorCompat();
            WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.b;
            WindowInfoTrackerImpl windowInfoTrackerImpl = new WindowInfoTrackerImpl(windowMetricsCalculatorCompat, windowBackend, WindowSdkExtensions.Companion.a());
            ((EmptyDecorator) c).getClass();
            return windowInfoTrackerImpl;
        }
    }
}
