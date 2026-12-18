package io.ktor.client.call;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SavedCallKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(HttpClientCall httpClientCall, ContinuationImpl continuationImpl) {
        SavedCallKt$save$1 savedCallKt$save$1;
        if (continuationImpl instanceof SavedCallKt$save$1) {
            savedCallKt$save$1 = (SavedCallKt$save$1) continuationImpl;
            int i = savedCallKt$save$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                savedCallKt$save$1.k = i - Integer.MIN_VALUE;
            } else {
                savedCallKt$save$1 = new SavedCallKt$save$1(continuationImpl);
            }
        } else {
            savedCallKt$save$1 = new SavedCallKt$save$1(continuationImpl);
        }
        Object objY = savedCallKt$save$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = savedCallKt$save$1.k;
        if (i2 == 0) {
            ResultKt.b(objY);
            if (httpClientCall instanceof SavedHttpCall) {
                return httpClientCall;
            }
            ByteReadChannel l = httpClientCall.e().getL();
            savedCallKt$save$1.i = httpClientCall;
            savedCallKt$save$1.k = 1;
            objY = ByteReadChannelOperationsKt.y(l, savedCallKt$save$1);
            if (objY == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpClientCall = savedCallKt$save$1.i;
            ResultKt.b(objY);
        }
        return new SavedHttpCall(httpClientCall.f, httpClientCall.d(), httpClientCall.e(), SourcesKt.b((Source) objY));
    }
}
