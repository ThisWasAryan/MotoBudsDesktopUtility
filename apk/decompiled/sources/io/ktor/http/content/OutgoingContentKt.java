package io.ktor.http.content;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class OutgoingContentKt {
    public static final boolean a(OutgoingContent outgoingContent) {
        outgoingContent.getClass();
        if (outgoingContent instanceof OutgoingContent.NoContent) {
            return true;
        }
        if (outgoingContent instanceof OutgoingContent.ContentWrapper) {
            return a(((OutgoingContent.ContentWrapper) outgoingContent).a);
        }
        return false;
    }
}
