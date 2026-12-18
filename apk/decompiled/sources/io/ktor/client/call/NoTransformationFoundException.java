package io.ktor.client.call;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.statement.HttpResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/call/NoTransformationFoundException;", "Ljava/lang/UnsupportedOperationException;", "Lkotlin/UnsupportedOperationException;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class NoTransformationFoundException extends UnsupportedOperationException {
    public final String f;

    public NoTransformationFoundException(HttpResponse httpResponse, ClassReference classReference, KClass kClass) {
        this.f = StringsKt.i0("\n        Expected response body of the type '" + kClass + "' but was '" + classReference + "'\n        In response from `" + httpResponse.getF().d().getG() + "`\n        Response status `" + httpResponse.getH() + "`\n        Response header `ContentType: " + httpResponse.getI().c("Content-Type") + "` \n        Request header `Accept: " + httpResponse.getF().d().getI().c("Accept") + "`\n        \n        You can read how to resolve NoTransformationFoundException at FAQ: \n        https://ktor.io/docs/faq.html#no-transformation-found-exception\n    ");
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f;
    }
}
