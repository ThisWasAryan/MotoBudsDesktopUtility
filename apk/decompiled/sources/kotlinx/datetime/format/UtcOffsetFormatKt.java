package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-datetime"}, k = 2, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class UtcOffsetFormatKt {
    public static final Lazy a = LazyKt.b(UtcOffsetFormatKt$ISO_OFFSET$2.g);
    public static final Lazy b = LazyKt.b(UtcOffsetFormatKt$ISO_OFFSET_BASIC$2.g);
    public static final Lazy c = LazyKt.b(UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2.g);
    public static final IncompleteUtcOffset d = new IncompleteUtcOffset(null, null, null, null);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[WhenToOutput.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                WhenToOutput[] whenToOutputArr = WhenToOutput.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                WhenToOutput[] whenToOutputArr2 = WhenToOutput.f;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
