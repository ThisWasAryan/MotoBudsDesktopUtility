package androidx.compose.ui.platform;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.text.input.PlatformTextInputService;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/ui/text/input/PlatformTextInputService;", "it", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class AndroidComposeView_androidKt$platformTextInputServiceInterceptor$1 extends Lambda implements Function1<PlatformTextInputService, PlatformTextInputService> {
    public static final AndroidComposeView_androidKt$platformTextInputServiceInterceptor$1 g = new AndroidComposeView_androidKt$platformTextInputServiceInterceptor$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        return (PlatformTextInputService) obj;
    }
}
