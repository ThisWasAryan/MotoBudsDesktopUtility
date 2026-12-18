package androidx.window;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.core.ExtensionsUtil;
import defpackage.e3;
import defpackage.y5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/WindowSdkExtensions;", "", "Companion", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public abstract class WindowSdkExtensions {
    public static final WindowSdkExtensionsDecorator b = null;
    public final int a = ExtensionsUtil.a();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/window/WindowSdkExtensions$Companion;", "", "Landroidx/window/WindowSdkExtensionsDecorator;", "decorator", "Landroidx/window/WindowSdkExtensionsDecorator;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static WindowSdkExtensions$Companion$getInstance$1 a() {
            WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.b;
            return new WindowSdkExtensions$Companion$getInstance$1();
        }
    }

    public final void a(int i) {
        int i2 = this.a;
        if (i2 >= i) {
            return;
        }
        y5.s(e3.e(i, i2, "This API requires extension version ", ", but the device is on "));
    }
}
