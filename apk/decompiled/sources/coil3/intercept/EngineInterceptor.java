package coil3.intercept;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.EventListener;
import coil3.Image;
import coil3.RealImageLoader;
import coil3.Uri;
import coil3.decode.DataSource;
import coil3.map.Mapper;
import coil3.memory.MemoryCache;
import coil3.memory.MemoryCacheService;
import coil3.request.AndroidRequestService;
import coil3.request.ImageRequest;
import coil3.request.Options;
import coil3.request.SuccessResult;
import coil3.size.Scale;
import coil3.size.Size;
import coil3.util.AndroidSystemCallbacks;
import coil3.util.UtilsKt;
import defpackage.j;
import defpackage.l;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/intercept/EngineInterceptor;", "Lcoil3/intercept/Interceptor;", "ExecuteResult", "Companion", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class EngineInterceptor implements Interceptor {
    public final RealImageLoader a;
    public final AndroidSystemCallbacks b;
    public final AndroidRequestService c;
    public final MemoryCacheService d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcoil3/intercept/EngineInterceptor$Companion;", "", "", "TAG", "Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/intercept/EngineInterceptor$ExecuteResult;", "", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ExecuteResult {
        public final Image a;
        public final boolean b;
        public final DataSource c;
        public final String d;

        public ExecuteResult(Image image, boolean z, DataSource dataSource, String str) {
            this.a = image;
            this.b = z;
            this.c = dataSource;
            this.d = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ExecuteResult)) {
                return false;
            }
            ExecuteResult executeResult = (ExecuteResult) obj;
            return Intrinsics.a(this.a, executeResult.a) && this.b == executeResult.b && this.c == executeResult.c && Intrinsics.a(this.d, executeResult.d);
        }

        public final int hashCode() {
            int iHashCode = (this.c.hashCode() + l.c(this.a.hashCode() * 31, 31, this.b)) * 31;
            String str = this.d;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ExecuteResult(image=");
            sb.append(this.a);
            sb.append(", isSampled=");
            sb.append(this.b);
            sb.append(", dataSource=");
            sb.append(this.c);
            sb.append(", diskCacheKey=");
            return l.o(sb, this.d, ')');
        }
    }

    public EngineInterceptor(RealImageLoader realImageLoader, AndroidSystemCallbacks androidSystemCallbacks, AndroidRequestService androidRequestService) {
        this.a = realImageLoader;
        this.b = androidSystemCallbacks;
        this.c = androidRequestService;
        this.d = new MemoryCacheService(realImageLoader, androidRequestService);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0061  */
    /* JADX WARN: Code duplicated, block: B:20:0x007f A[LOOP:0: B:16:0x005f->B:20:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00ad -> B:26:0x00b0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(coil3.intercept.EngineInterceptor r7, coil3.fetch.SourceFetchResult r8, coil3.ComponentRegistry r9, coil3.request.ImageRequest r10, java.lang.Object r11, coil3.request.Options r12, coil3.EventListener r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.intercept.EngineInterceptor.b(coil3.intercept.EngineInterceptor, coil3.fetch.SourceFetchResult, coil3.ComponentRegistry, coil3.request.ImageRequest, java.lang.Object, coil3.request.Options, coil3.EventListener, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0178  */
    /* JADX WARN: Code duplicated, block: B:64:0x017b  */
    /* JADX WARN: Code duplicated, block: B:66:0x017e  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01a7, code lost:
    
        if (r1 == r7) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [coil3.request.ImageRequest, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(coil3.intercept.EngineInterceptor r23, coil3.request.ImageRequest r24, java.lang.Object r25, coil3.request.Options r26, coil3.EventListener r27, kotlin.coroutines.jvm.internal.ContinuationImpl r28) {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.intercept.EngineInterceptor.c(coil3.intercept.EngineInterceptor, coil3.request.ImageRequest, java.lang.Object, coil3.request.Options, coil3.EventListener, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // coil3.intercept.Interceptor
    public final Object a(RealInterceptorChain realInterceptorChain, ContinuationImpl continuationImpl) throws Throwable {
        EngineInterceptor$intercept$1 engineInterceptor$intercept$1;
        RealInterceptorChain realInterceptorChain2 = realInterceptorChain;
        MemoryCacheService memoryCacheService = this.d;
        if (continuationImpl instanceof EngineInterceptor$intercept$1) {
            engineInterceptor$intercept$1 = (EngineInterceptor$intercept$1) continuationImpl;
            int i = engineInterceptor$intercept$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                engineInterceptor$intercept$1.l = i - Integer.MIN_VALUE;
            } else {
                engineInterceptor$intercept$1 = new EngineInterceptor$intercept$1(this, continuationImpl);
            }
        } else {
            engineInterceptor$intercept$1 = new EngineInterceptor$intercept$1(this, continuationImpl);
        }
        EngineInterceptor$intercept$1 engineInterceptor$intercept$2 = engineInterceptor$intercept$1;
        Object obj = engineInterceptor$intercept$2.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = engineInterceptor$intercept$2.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            try {
                ImageRequest imageRequest = realInterceptorChain2.d;
                Object obj2 = imageRequest.b;
                Size size = realInterceptorChain2.e;
                Function1 function1 = UtilsKt.a;
                EventListener eventListener = realInterceptorChain2.f;
                Options optionsC = this.c.c(imageRequest, size);
                Scale scale = optionsC.c;
                List list = this.a.d.b;
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Pair pair = (Pair) list.get(i3);
                    Mapper mapper = (Mapper) pair.f;
                    if (((KClass) pair.g).p(obj2)) {
                        mapper.getClass();
                        Uri uriA = mapper.a(obj2, optionsC);
                        if (uriA != null) {
                            obj2 = uriA;
                        }
                    }
                }
                MemoryCache.Key keyB = memoryCacheService.b(imageRequest, obj2, optionsC, eventListener);
                MemoryCache.Value valueA = keyB != null ? memoryCacheService.a(imageRequest, keyB, size, scale) : null;
                if (valueA == null) {
                    CoroutineContext coroutineContext = imageRequest.h;
                    EngineInterceptor$intercept$2 engineInterceptor$intercept$3 = new EngineInterceptor$intercept$2(this, imageRequest, obj2, optionsC, eventListener, keyB, realInterceptorChain2, null);
                    engineInterceptor$intercept$2.i = realInterceptorChain2;
                    engineInterceptor$intercept$2.l = 1;
                    Object objF = BuildersKt.f(coroutineContext, engineInterceptor$intercept$3, engineInterceptor$intercept$2);
                    return objF == coroutineSingletons ? coroutineSingletons : objF;
                }
                Map map = valueA.b;
                Image image = valueA.a;
                DataSource dataSource = DataSource.f;
                Object obj3 = map.get("coil#disk_cache_key");
                String str = obj3 instanceof String ? (String) obj3 : null;
                Object obj4 = map.get("coil#is_sampled");
                Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
                return new SuccessResult(image, imageRequest, dataSource, keyB, str, bool != null ? bool.booleanValue() : false, realInterceptorChain2.g);
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            RealInterceptorChain realInterceptorChain3 = engineInterceptor$intercept$2.i;
            try {
                ResultKt.b(obj);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                realInterceptorChain2 = realInterceptorChain3;
            }
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        return UtilsKt.a(realInterceptorChain2.getD(), th);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0076  */
    /* JADX WARN: Code duplicated, block: B:25:0x008f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b5 -> B:28:0x00b8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(coil3.ComponentRegistry r10, coil3.request.ImageRequest r11, java.lang.Object r12, coil3.request.Options r13, coil3.EventListener r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.intercept.EngineInterceptor.d(coil3.ComponentRegistry, coil3.request.ImageRequest, java.lang.Object, coil3.request.Options, coil3.EventListener, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
