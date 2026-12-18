package androidx.window.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.core.ConsumerAdapter;
import androidx.window.core.ExtensionsUtil;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.layout.adapter.WindowBackend;
import androidx.window.layout.adapter.extensions.ExtensionWindowBackendApi0;
import androidx.window.layout.adapter.extensions.ExtensionWindowBackendApi1;
import androidx.window.layout.adapter.extensions.ExtensionWindowBackendApi2;
import androidx.window.layout.adapter.extensions.ExtensionWindowBackendApi6;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/window/layout/adapter/WindowBackend;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class WindowInfoTracker$Companion$extensionBackend$2 extends Lambda implements Function0<WindowBackend> {
    public static final WindowInfoTracker$Companion$extensionBackend$2 g = new WindowInfoTracker$Companion$extensionBackend$2(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        WindowLayoutComponent windowLayoutComponentA;
        try {
            ClassLoader classLoader = WindowInfoTracker.class.getClassLoader();
            SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = classLoader != null ? new SafeWindowLayoutComponentProvider(classLoader, new ConsumerAdapter(classLoader)) : null;
            if (safeWindowLayoutComponentProvider == null || (windowLayoutComponentA = safeWindowLayoutComponentProvider.a()) == null) {
                return null;
            }
            classLoader.getClass();
            ConsumerAdapter consumerAdapter = new ConsumerAdapter(classLoader);
            int iA = ExtensionsUtil.a();
            if (iA >= 6) {
                return new ExtensionWindowBackendApi6(windowLayoutComponentA, consumerAdapter);
            }
            if (iA >= 2) {
                return new ExtensionWindowBackendApi2(windowLayoutComponentA, consumerAdapter);
            }
            return iA == 1 ? new ExtensionWindowBackendApi1(windowLayoutComponentA, consumerAdapter) : new ExtensionWindowBackendApi0();
        } catch (Throwable unused) {
            WindowInfoTracker.Companion companion = WindowInfoTracker.Companion.a;
            return null;
        }
    }
}
