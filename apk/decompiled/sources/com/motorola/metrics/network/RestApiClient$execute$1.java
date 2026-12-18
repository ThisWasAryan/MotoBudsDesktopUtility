package com.motorola.metrics.network;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.metrics.network.RestApiClient", f = "RestApiClient.kt", l = {79}, m = "execute", v = 2)
final class RestApiClient$execute$1 extends ContinuationImpl {
    public /* synthetic */ Object i;
    public final /* synthetic */ RestApiClient j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestApiClient$execute$1(RestApiClient restApiClient, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.j = restApiClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        Lazy lazy = RestApiClient.b;
        return this.j.b(null, null, null, null, this);
    }
}
