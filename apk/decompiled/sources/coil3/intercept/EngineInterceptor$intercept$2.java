package coil3.intercept;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.EventListener;
import coil3.Image;
import coil3.RealImageLoader;
import coil3.decode.DataSource;
import coil3.memory.MemoryCache;
import coil3.memory.MemoryCacheService;
import coil3.request.ImageRequest;
import coil3.request.Options;
import coil3.request.SuccessResult;
import coil3.util.AndroidSystemCallbacks;
import coil3.util.UtilsKt;
import defpackage.j;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcoil3/request/SuccessResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "coil3.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", l = {66}, m = "invokeSuspend")
@SourceDebugExtension
final class EngineInterceptor$intercept$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SuccessResult>, Object> {
    public int j;
    public final /* synthetic */ EngineInterceptor k;
    public final /* synthetic */ ImageRequest l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Options n;
    public final /* synthetic */ EventListener o;
    public final /* synthetic */ MemoryCache.Key p;
    public final /* synthetic */ Interceptor.Chain q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$intercept$2(EngineInterceptor engineInterceptor, ImageRequest imageRequest, Object obj, Options options, EventListener eventListener, MemoryCache.Key key, Interceptor.Chain chain, Continuation continuation) {
        super(2, continuation);
        this.k = engineInterceptor;
        this.l = imageRequest;
        this.m = obj;
        this.n = options;
        this.o = eventListener;
        this.p = key;
        this.q = chain;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EngineInterceptor$intercept$2(this.k, this.l, this.m, this.n, this.o, this.p, this.q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EngineInterceptor$intercept$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EngineInterceptor$intercept$2 engineInterceptor$intercept$2;
        boolean z;
        MemoryCache memoryCacheC;
        MemoryCache.Key key = this.p;
        EngineInterceptor engineInterceptor = this.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            EngineInterceptor engineInterceptor2 = this.k;
            ImageRequest imageRequest = this.l;
            Object obj2 = this.m;
            Options options = this.n;
            EventListener eventListener = this.o;
            this.j = 1;
            engineInterceptor$intercept$2 = this;
            obj = EngineInterceptor.c(engineInterceptor2, imageRequest, obj2, options, eventListener, engineInterceptor$intercept$2);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
            engineInterceptor$intercept$2 = this;
        }
        EngineInterceptor.ExecuteResult executeResult = (EngineInterceptor.ExecuteResult) obj;
        AndroidSystemCallbacks androidSystemCallbacks = engineInterceptor.b;
        synchronized (androidSystemCallbacks) {
            try {
                RealImageLoader realImageLoader = (RealImageLoader) androidSystemCallbacks.f.get();
                if (realImageLoader == null) {
                    androidSystemCallbacks.a();
                } else if (androidSystemCallbacks.g == null) {
                    Context context = realImageLoader.a.a;
                    androidSystemCallbacks.g = context;
                    context.registerComponentCallbacks(androidSystemCallbacks);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        MemoryCacheService memoryCacheService = engineInterceptor.d;
        ImageRequest imageRequest2 = engineInterceptor$intercept$2.l;
        if (key == null || !imageRequest2.j.g || !executeResult.a.d() || (memoryCacheC = memoryCacheService.a.c()) == null) {
            z = false;
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("coil#is_sampled", Boolean.valueOf(executeResult.b));
            String str = executeResult.d;
            if (str != null) {
                linkedHashMap.put("coil#disk_cache_key", str);
            }
            memoryCacheC.d(key, new MemoryCache.Value(executeResult.a, linkedHashMap));
            z = true;
        }
        Image image = executeResult.a;
        ImageRequest imageRequest3 = engineInterceptor$intercept$2.l;
        DataSource dataSource = executeResult.c;
        MemoryCache.Key key2 = z ? key : null;
        EngineInterceptor$intercept$2 engineInterceptor$intercept$3 = engineInterceptor$intercept$2;
        String str2 = executeResult.d;
        boolean z2 = executeResult.b;
        Interceptor.Chain chain = engineInterceptor$intercept$3.q;
        Function1 function1 = UtilsKt.a;
        return new SuccessResult(image, imageRequest3, dataSource, key2, str2, z2, (chain instanceof RealInterceptorChain) && ((RealInterceptorChain) chain).g);
    }
}
