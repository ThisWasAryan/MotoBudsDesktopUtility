package com.motorola.otalib.common.utils;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.common.utils.NetworkUtils$publicIPFetcher$2", f = "NetworkUtils.kt", l = {82}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class NetworkUtils$publicIPFetcher$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public /* synthetic */ Object j;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NetworkUtils$publicIPFetcher$2 networkUtils$publicIPFetcher$2 = new NetworkUtils$publicIPFetcher$2(2, continuation);
        networkUtils$publicIPFetcher$2.j = obj;
        return networkUtils$publicIPFetcher$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NetworkUtils$publicIPFetcher$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        try {
            Map map = NetworkUtils.a;
            failure = "invalid";
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        String str = (String) failure;
        String string = str != null ? StringsKt.f0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        return StringsKt.B(string) ? "invalid" : string;
    }
}
