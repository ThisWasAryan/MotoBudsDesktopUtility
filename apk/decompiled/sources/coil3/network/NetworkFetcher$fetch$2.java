package coil3.network;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.decode.DataSource;
import coil3.decode.ImageSource;
import coil3.fetch.SourceFetchResult;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcoil3/fetch/SourceFetchResult;", JsonConstants.KEY_RESPONSE, "Lcoil3/network/NetworkResponse;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "coil3.network.NetworkFetcher$fetch$2", f = "NetworkFetcher.kt", l = {104}, m = "invokeSuspend")
final class NetworkFetcher$fetch$2 extends SuspendLambda implements Function2<NetworkResponse, Continuation<? super SourceFetchResult>, Object> {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ NetworkFetcher l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkFetcher$fetch$2(NetworkFetcher networkFetcher, Continuation continuation) {
        super(2, continuation);
        this.l = networkFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NetworkFetcher$fetch$2 networkFetcher$fetch$2 = new NetworkFetcher$fetch$2(this.l, continuation);
        networkFetcher$fetch$2.k = obj;
        return networkFetcher$fetch$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NetworkFetcher$fetch$2) create((NetworkResponse) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NetworkResponse networkResponse;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        NetworkFetcher networkFetcher = this.l;
        if (i == 0) {
            ResultKt.b(obj);
            NetworkResponse networkResponse2 = (NetworkResponse) this.k;
            NetworkResponseBody networkResponseBody = networkResponse2.e;
            if (networkResponseBody == null) {
                j.m("body == null");
                return null;
            }
            this.k = networkResponse2;
            this.j = 1;
            Object objB = NetworkFetcher.b(networkFetcher, networkResponseBody, this);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objB;
            networkResponse = networkResponse2;
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            networkResponse = (NetworkResponse) this.k;
            ResultKt.b(obj);
        }
        return new SourceFetchResult((ImageSource) obj, NetworkFetcher.f(networkFetcher.a, networkResponse.d.a()), DataSource.i);
    }
}
