package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* synthetic */ class UserAgentKt$UserAgent$2 extends AdaptedFunctionReference implements Function0<UserAgentConfig> {
    public static final UserAgentKt$UserAgent$2 m = new UserAgentKt$UserAgent$2(UserAgentConfig.class, "<init>(Ljava/lang/String;)V");

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UserAgentConfig userAgentConfig = new UserAgentConfig();
        userAgentConfig.a = "Ktor http-client";
        return userAgentConfig;
    }
}
