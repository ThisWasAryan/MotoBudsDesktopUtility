package coil3.network;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.fetch.SourceFetchResult;
import com.motorola.uxcore.sdk.model.JsonConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcoil3/fetch/SourceFetchResult;", JsonConstants.KEY_RESPONSE, "Lcoil3/network/NetworkResponse;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "coil3.network.NetworkFetcher$fetch$fetchResult$1", f = "NetworkFetcher.kt", l = {76, 87}, m = "invokeSuspend")
final class NetworkFetcher$fetch$fetchResult$1 extends SuspendLambda implements Function2<NetworkResponse, Continuation<? super SourceFetchResult>, Object> {
    public Ref.ObjectRef j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Ref.ObjectRef m;
    public final /* synthetic */ NetworkFetcher n;
    public final /* synthetic */ Ref.ObjectRef o;
    public final /* synthetic */ NetworkRequest p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkFetcher$fetch$fetchResult$1(Ref.ObjectRef objectRef, NetworkFetcher networkFetcher, Ref.ObjectRef objectRef2, NetworkRequest networkRequest, Continuation continuation) {
        super(2, continuation);
        this.m = objectRef;
        this.n = networkFetcher;
        this.o = objectRef2;
        this.p = networkRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NetworkFetcher$fetch$fetchResult$1 networkFetcher$fetch$fetchResult$1 = new NetworkFetcher$fetch$fetchResult$1(this.m, this.n, this.o, this.p, continuation);
        networkFetcher$fetch$fetchResult$1.l = obj;
        return networkFetcher$fetch$fetchResult$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NetworkFetcher$fetch$fetchResult$1) create((NetworkResponse) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0097, code lost:
    
        if (r15 == r0) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Exception {
        /*
            r14 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r14.k
            r2 = 2
            r3 = 1
            r4 = 0
            kotlin.jvm.internal.Ref$ObjectRef r5 = r14.o
            kotlin.jvm.internal.Ref$ObjectRef r6 = r14.m
            coil3.network.NetworkFetcher r7 = r14.n
            if (r1 == 0) goto L2e
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1c
            java.lang.Object r14 = r14.l
            coil3.network.NetworkResponse r14 = (coil3.network.NetworkResponse) r14
            kotlin.ResultKt.b(r15)
            goto L9a
        L1c:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r14)
            return r4
        L22:
            kotlin.jvm.internal.Ref$ObjectRef r1 = r14.j
            java.lang.Object r3 = r14.l
            coil3.network.NetworkResponse r3 = (coil3.network.NetworkResponse) r3
            kotlin.ResultKt.b(r15)
            r13 = r14
            r14 = r3
            goto L54
        L2e:
            kotlin.ResultKt.b(r15)
            java.lang.Object r15 = r14.l
            r12 = r15
            coil3.network.NetworkResponse r12 = (coil3.network.NetworkResponse) r12
            java.lang.Object r15 = r6.f
            r9 = r15
            coil3.disk.DiskCache$Snapshot r9 = (coil3.disk.DiskCache.Snapshot) r9
            java.lang.Object r15 = r5.f
            r10 = r15
            coil3.network.NetworkResponse r10 = (coil3.network.NetworkResponse) r10
            r14.l = r12
            r14.j = r6
            r14.k = r3
            coil3.network.NetworkFetcher r8 = r14.n
            coil3.network.NetworkRequest r11 = r14.p
            r13 = r14
            java.lang.Object r15 = coil3.network.NetworkFetcher.c(r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L52
            goto L99
        L52:
            r1 = r6
            r14 = r12
        L54:
            r1.f = r15
            java.lang.Object r15 = r6.f
            if (r15 == 0) goto L89
            coil3.disk.DiskCache$Snapshot r15 = (coil3.disk.DiskCache.Snapshot) r15
            coil3.network.NetworkResponse r14 = r7.i(r15)
            r5.f = r14
            coil3.fetch.SourceFetchResult r14 = new coil3.fetch.SourceFetchResult
            java.lang.Object r15 = r6.f
            r15.getClass()
            coil3.disk.DiskCache$Snapshot r15 = (coil3.disk.DiskCache.Snapshot) r15
            coil3.decode.FileImageSource r15 = r7.h(r15)
            java.lang.String r0 = r7.a
            java.lang.Object r1 = r5.f
            coil3.network.NetworkResponse r1 = (coil3.network.NetworkResponse) r1
            if (r1 == 0) goto L7f
            coil3.network.NetworkHeaders r1 = r1.d
            if (r1 == 0) goto L7f
            java.lang.String r4 = r1.a()
        L7f:
            java.lang.String r0 = coil3.network.NetworkFetcher.f(r0, r4)
            coil3.decode.DataSource r1 = coil3.decode.DataSource.i
            r14.<init>(r15, r0, r1)
            return r14
        L89:
            coil3.network.NetworkResponseBody r15 = r14.e
            if (r15 == 0) goto Lc2
            r13.l = r14
            r13.j = r4
            r13.k = r2
            java.lang.Object r15 = coil3.network.internal.UtilsKt.a(r15, r13)
            if (r15 != r0) goto L9a
        L99:
            return r0
        L9a:
            okio.Buffer r15 = (okio.Buffer) r15
            long r0 = r15.g
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto Lc1
            coil3.fetch.SourceFetchResult r0 = new coil3.fetch.SourceFetchResult
            okio.FileSystem r1 = r7.e()
            coil3.decode.SourceImageSource r2 = new coil3.decode.SourceImageSource
            r2.<init>(r15, r1, r4)
            java.lang.String r15 = r7.a
            coil3.network.NetworkHeaders r14 = r14.d
            java.lang.String r14 = r14.a()
            java.lang.String r14 = coil3.network.NetworkFetcher.f(r15, r14)
            coil3.decode.DataSource r15 = coil3.decode.DataSource.i
            r0.<init>(r2, r14, r15)
            return r0
        Lc1:
            return r4
        Lc2:
            java.lang.String r14 = "body == null"
            defpackage.j.m(r14)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.network.NetworkFetcher$fetch$fetchResult$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
