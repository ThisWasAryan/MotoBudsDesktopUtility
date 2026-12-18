package okhttp3.internal.platform;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.startup.Initializer;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/platform/PlatformInitializer;", "Landroidx/startup/Initializer;", "Lokhttp3/internal/platform/Platform;", "<init>", "()V", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class PlatformInitializer implements Initializer<Platform> {
    @Override // androidx.startup.Initializer
    public final List a() {
        return EmptyList.f;
    }

    @Override // androidx.startup.Initializer
    public final Object b(Context context) {
        context.getClass();
        Android10Platform android10Platform = Platform.a;
        Android10Platform android10Platform2 = Platform.a;
        if (android10Platform2 == null) {
            android10Platform2 = null;
        }
        if (android10Platform2 != null) {
            android10Platform2.a(context);
        }
        return Platform.a;
    }
}
