package coil3.intercept;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.EventListener;
import coil3.request.ImageRequest;
import coil3.request.ImageResult;
import coil3.request.NullRequestData;
import coil3.size.Size;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/intercept/RealInterceptorChain;", "Lcoil3/intercept/Interceptor$Chain;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class RealInterceptorChain implements Interceptor.Chain {
    public final ImageRequest a;
    public final List b;
    public final int c;
    public final ImageRequest d;
    public final Size e;
    public final EventListener f;
    public final boolean g;

    public RealInterceptorChain(ImageRequest imageRequest, List list, int i, ImageRequest imageRequest2, Size size, EventListener eventListener, boolean z) {
        this.a = imageRequest;
        this.b = list;
        this.c = i;
        this.d = imageRequest2;
        this.e = size;
        this.f = eventListener;
        this.g = z;
    }

    @Override // coil3.intercept.Interceptor.Chain
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ImageRequest getD() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) {
        RealInterceptorChain$proceed$1 realInterceptorChain$proceed$1;
        Interceptor interceptor;
        Object objA;
        if (continuationImpl instanceof RealInterceptorChain$proceed$1) {
            realInterceptorChain$proceed$1 = (RealInterceptorChain$proceed$1) continuationImpl;
            int i = realInterceptorChain$proceed$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                realInterceptorChain$proceed$1.m = i - Integer.MIN_VALUE;
            } else {
                realInterceptorChain$proceed$1 = new RealInterceptorChain$proceed$1(this, continuationImpl);
            }
        } else {
            realInterceptorChain$proceed$1 = new RealInterceptorChain$proceed$1(this, continuationImpl);
        }
        Object obj = realInterceptorChain$proceed$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = realInterceptorChain$proceed$1.m;
        if (i2 == 0) {
            ResultKt.b(obj);
            List list = this.b;
            int i3 = this.c;
            interceptor = (Interceptor) list.get(i3);
            EventListener eventListener = this.f;
            boolean z = this.g;
            RealInterceptorChain realInterceptorChain = new RealInterceptorChain(this.a, this.b, i3 + 1, this.d, this.e, eventListener, z);
            realInterceptorChain$proceed$1.i = this;
            realInterceptorChain$proceed$1.j = interceptor;
            realInterceptorChain$proceed$1.m = 1;
            objA = interceptor.a(realInterceptorChain, realInterceptorChain$proceed$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Interceptor interceptor2 = realInterceptorChain$proceed$1.j;
            RealInterceptorChain realInterceptorChain2 = realInterceptorChain$proceed$1.i;
            ResultKt.b(obj);
            interceptor = interceptor2;
            this = realInterceptorChain2;
            objA = obj;
        }
        ImageResult imageResult = (ImageResult) objA;
        ImageRequest b = imageResult.getB();
        this.getClass();
        Context context = b.a;
        ImageRequest imageRequest = this.a;
        if (context != imageRequest.a) {
            j.j(interceptor, "' cannot modify the request's context.", "Interceptor '");
            return null;
        }
        if (b.b == NullRequestData.a) {
            j.j(interceptor, "' cannot set the request's data to null.", "Interceptor '");
            return null;
        }
        if (b.c != imageRequest.c) {
            j.j(interceptor, "' cannot modify the request's target.", "Interceptor '");
            return null;
        }
        if (b.p == imageRequest.p) {
            return imageResult;
        }
        j.j(interceptor, "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.", "Interceptor '");
        return null;
    }
}
