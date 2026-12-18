package kotlin.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RegexKt$fromInt$1$1 implements Function1<Enum<Object>, Boolean> {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        FlagEnum flagEnum = (FlagEnum) ((Enum) obj);
        flagEnum.getClass();
        return Boolean.valueOf(flagEnum.getValue() == 0);
    }
}
