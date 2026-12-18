package okhttp3.internal.publicsuffix;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import okhttp3.internal.platform.Android10Platform;
import okhttp3.internal.platform.Platform;
import okio.Okio;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/publicsuffix/AssetPublicSuffixList;", "Lokhttp3/internal/publicsuffix/BasePublicSuffixList;", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class AssetPublicSuffixList extends BasePublicSuffixList {
    public final String f = "PublicSuffixDatabase.list";

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/publicsuffix/AssetPublicSuffixList$Companion;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // okhttp3.internal.publicsuffix.BasePublicSuffixList
    public final Source b() throws IOException {
        Android10Platform android10Platform = Platform.a;
        Android10Platform android10Platform2 = Platform.a;
        if (android10Platform2 == null) {
            android10Platform2 = null;
        }
        Context b = android10Platform2 != null ? android10Platform2.getB() : null;
        AssetManager assets = b != null ? b.getAssets() : null;
        if (assets != null) {
            InputStream inputStreamOpen = assets.open(this.f);
            inputStreamOpen.getClass();
            return Okio.f(inputStreamOpen);
        }
        if (Build.FINGERPRINT == null) {
            y5.j("Platform applicationContext not initialized. Possibly running Android unit test without Robolectric. Android tests should run with Robolectric and call OkHttp.initialize before test");
            return null;
        }
        y5.j("Platform applicationContext not initialized. Startup Initializer possibly disabled, call OkHttp.initialize before test.");
        return null;
    }
}
