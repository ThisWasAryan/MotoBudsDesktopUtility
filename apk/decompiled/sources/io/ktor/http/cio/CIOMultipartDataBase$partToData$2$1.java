package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.d8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class CIOMultipartDataBase$partToData$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        MultipartEvent.MultipartPart multipartPart = (MultipartEvent.MultipartPart) this.g;
        ((JobSupport) multipartPart.a).L0(new d8(10, multipartPart));
        BuildersKt.d(EmptyCoroutineContext.f, new MultipartJvmAndPosixKt$discardBlocking$1(multipartPart.b, null));
        return Unit.a;
    }
}
