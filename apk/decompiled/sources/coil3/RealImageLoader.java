package coil3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.Lifecycle;
import coil3.decode.BitmapFactoryDecoder;
import coil3.decode.ExifOrientationStrategy;
import coil3.decode.StaticImageDecoder;
import coil3.fetch.AssetUriFetcher;
import coil3.fetch.BitmapFetcher;
import coil3.fetch.ByteArrayFetcher;
import coil3.fetch.ByteBufferFetcher;
import coil3.fetch.ContentUriFetcher;
import coil3.fetch.DrawableFetcher;
import coil3.fetch.FileUriFetcher;
import coil3.fetch.JarFileFetcher;
import coil3.fetch.ResourceUriFetcher;
import coil3.intercept.EngineInterceptor;
import coil3.key.AndroidResourceUriKeyer;
import coil3.key.FileUriKeyer;
import coil3.key.UriKeyer;
import coil3.map.AndroidUriMapper;
import coil3.map.FileMapper;
import coil3.map.PathMapper;
import coil3.map.ResourceIntMapper;
import coil3.map.StringMapper;
import coil3.memory.MemoryCache;
import coil3.request.AndroidRequestService;
import coil3.request.BaseRequestDelegate;
import coil3.request.Disposable;
import coil3.request.ErrorResult;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_androidKt;
import coil3.request.ImageResult;
import coil3.request.LifecycleRequestDelegate;
import coil3.request.NullRequestData;
import coil3.request.NullRequestDataException;
import coil3.request.OneShotDisposable;
import coil3.request.RequestDelegate;
import coil3.request.SuccessResult;
import coil3.request.ViewTargetDisposable;
import coil3.request.ViewTargetRequestDelegate;
import coil3.request.ViewTargetRequestManager;
import coil3.request.ViewTargetRequestManagerKt;
import coil3.size.Precision;
import coil3.size.RealViewSizeResolver;
import coil3.size.Scale;
import coil3.size.Size;
import coil3.size.SizeResolver;
import coil3.size.ViewSizeResolver;
import coil3.target.Target;
import coil3.target.ViewTarget;
import coil3.transition.NoneTransition;
import coil3.transition.Transition;
import coil3.transition.TransitionTarget;
import coil3.util.AndroidSystemCallbacks;
import coil3.util.UtilsKt;
import coil3.util.Utils_androidKt;
import defpackage.j;
import defpackage.m4;
import defpackage.p9;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004R\u000b\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¨\u0006\u0005"}, d2 = {"Lcoil3/RealImageLoader;", "Lcoil3/ImageLoader;", "Lkotlinx/atomicfu/AtomicBoolean;", "shutdown", "Options", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealImageLoader implements ImageLoader {
    public static final /* synthetic */ int f = 0;
    public final Options a;
    public final ContextScope b;
    public final AndroidRequestService c;
    public final ComponentRegistry d;
    public volatile /* synthetic */ int e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/RealImageLoader$Options;", "", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class Options {
        public final Context a;
        public final ImageRequest.Defaults b;
        public final Lazy c;
        public final Lazy d;
        public final ComponentRegistry e;

        public Options(Context context, ImageRequest.Defaults defaults, Lazy lazy, Lazy lazy2, ComponentRegistry componentRegistry) {
            this.a = context;
            this.b = defaults;
            this.c = lazy;
            this.d = lazy2;
            this.e = componentRegistry;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Options) {
                Options options = (Options) obj;
                return Intrinsics.a(this.a, options.a) && this.b.equals(options.b) && this.c == options.c && this.d == options.d && this.e == options.e;
            }
            return false;
        }

        public final int hashCode() {
            return (this.e.hashCode() + ((EventListener.Factory.c.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        }

        public final String toString() {
            return "Options(application=" + this.a + ", defaults=" + this.b + ", memoryCacheLazy=" + this.c + ", diskCacheLazy=" + this.d + ", eventListenerFactory=" + EventListener.Factory.c + ", componentRegistry=" + this.e + ", logger=null)";
        }
    }

    static {
        AtomicIntegerFieldUpdater.newUpdater(RealImageLoader.class, "e");
    }

    public RealImageLoader(Options options) {
        Object obj = ExifOrientationStrategy.a;
        this.a = options;
        Job jobB = SupervisorKt.b();
        DefaultScheduler defaultScheduler = Dispatchers.a;
        this.b = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c((JobSupport) jobB, MainDispatcherLoader.a.T0()).G(new RealImageLoaderKt$CoroutineScope$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key.f)));
        AndroidSystemCallbacks androidSystemCallbacks = new AndroidSystemCallbacks(this);
        AndroidRequestService androidRequestService = new AndroidRequestService(this, androidSystemCallbacks);
        this.c = androidRequestService;
        ComponentRegistry.Builder builder = new ComponentRegistry.Builder(options.e);
        Object obj2 = options.b.n.a.get(ImageLoadersKt.a);
        if (((Boolean) (obj2 == null ? Boolean.TRUE : obj2)).booleanValue()) {
            builder.d.add(new p9(13));
            builder.e.add(new p9(14));
        }
        builder.b(new AndroidUriMapper(), Reflection.a(android.net.Uri.class));
        builder.b(new ResourceIntMapper(), Reflection.a(Integer.class));
        builder.c.add(new Pair(new AndroidResourceUriKeyer(), Reflection.a(Uri.class)));
        builder.a(new AssetUriFetcher.Factory(), Reflection.a(Uri.class));
        builder.a(new ContentUriFetcher.Factory(), Reflection.a(Uri.class));
        builder.a(new ResourceUriFetcher.Factory(), Reflection.a(Uri.class));
        builder.a(new DrawableFetcher.Factory(), Reflection.a(Drawable.class));
        builder.a(new BitmapFetcher.Factory(), Reflection.a(Bitmap.class));
        Extras.Key key = ImageLoaders_androidKt.a;
        Object obj3 = options.b.n.a.get(ImageLoaders_androidKt.a);
        Semaphore semaphoreA = SemaphoreKt.a(((Number) (obj3 == null ? 4 : obj3)).intValue());
        Extras extras = options.b.n;
        Extras.Key key2 = ImageLoaders_androidKt.b;
        Object obj4 = extras.a.get(key2);
        ExifOrientationStrategy exifOrientationStrategy = (ExifOrientationStrategy) (obj4 == null ? obj : obj4);
        int i = 1;
        if (exifOrientationStrategy.equals(obj) || exifOrientationStrategy.equals(ExifOrientationStrategy.b)) {
            builder.e.add(new m4(new StaticImageDecoder.Factory(semaphoreA), i));
        }
        Object obj5 = options.b.n.a.get(key2);
        builder.e.add(new m4(new BitmapFactoryDecoder.Factory(semaphoreA, (ExifOrientationStrategy) (obj5 != null ? obj5 : obj)), i));
        builder.b(new FileMapper(), Reflection.a(File.class));
        builder.a(new JarFileFetcher.Factory(), Reflection.a(Uri.class));
        builder.a(new ByteBufferFetcher.Factory(), Reflection.a(ByteBuffer.class));
        builder.b(new StringMapper(), Reflection.a(String.class));
        builder.b(new PathMapper(), Reflection.a(Path.class));
        builder.c.add(new Pair(new FileUriKeyer(), Reflection.a(Uri.class)));
        builder.c.add(new Pair(new UriKeyer(), Reflection.a(Uri.class)));
        builder.a(new FileUriFetcher.Factory(), Reflection.a(Uri.class));
        builder.a(new ByteArrayFetcher.Factory(), Reflection.a(byte[].class));
        builder.a.add(new EngineInterceptor(this, androidSystemCallbacks, androidRequestService));
        this.d = builder.c();
        this.e = 0;
    }

    @Override // coil3.ImageLoader
    public final Disposable a(ImageRequest imageRequest) {
        Deferred deferredA = BuildersKt.a(this.b, null, new RealImageLoader$enqueue$job$1(this, imageRequest, null), 3);
        Target target = imageRequest.c;
        if (!(target instanceof ViewTarget)) {
            return new OneShotDisposable(deferredA);
        }
        ViewTargetRequestManager viewTargetRequestManagerA = ViewTargetRequestManagerKt.a(((ViewTarget) target).d());
        synchronized (viewTargetRequestManagerA) {
            ViewTargetDisposable viewTargetDisposable = viewTargetRequestManagerA.g;
            if (viewTargetDisposable != null) {
                Bitmap.Config[] configArr = Utils_androidKt.a;
                if (Intrinsics.a(Looper.myLooper(), Looper.getMainLooper()) && viewTargetRequestManagerA.j) {
                    viewTargetRequestManagerA.j = false;
                    viewTargetDisposable.b = deferredA;
                    return viewTargetDisposable;
                }
            }
            Job job = viewTargetRequestManagerA.h;
            if (job != null) {
                job.i(null);
            }
            viewTargetRequestManagerA.h = null;
            ViewTargetDisposable viewTargetDisposable2 = new ViewTargetDisposable(viewTargetRequestManagerA.f, deferredA);
            viewTargetRequestManagerA.g = viewTargetDisposable2;
            return viewTargetDisposable2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x018b  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b8 A[Catch: all -> 0x01b5, PHI: r1 r2 r3 r4
  0x01b8: PHI (r1v14 coil3.RealImageLoader) = (r1v3 coil3.RealImageLoader), (r1v15 coil3.RealImageLoader), (r1v16 coil3.RealImageLoader) binds: [B:28:0x0075, B:110:0x01a2, B:112:0x01b2] A[DONT_GENERATE, DONT_INLINE]
  0x01b8: PHI (r2v14 coil3.request.RequestDelegate) = (r2v5 coil3.request.RequestDelegate), (r2v34 coil3.request.RequestDelegate), (r2v35 coil3.request.RequestDelegate) binds: [B:28:0x0075, B:110:0x01a2, B:112:0x01b2] A[DONT_GENERATE, DONT_INLINE]
  0x01b8: PHI (r3v13 coil3.request.ImageRequest) = (r3v41 coil3.request.ImageRequest), (r3v42 coil3.request.ImageRequest), (r3v43 coil3.request.ImageRequest) binds: [B:28:0x0075, B:110:0x01a2, B:112:0x01b2] A[DONT_GENERATE, DONT_INLINE]
  0x01b8: PHI (r4v13 coil3.EventListener) = (r4v3 coil3.EventListener), (r4v27 coil3.EventListener), (r4v28 coil3.EventListener) binds: [B:28:0x0075, B:110:0x01a2, B:112:0x01b2] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x01b5, blocks: (B:116:0x01b8, B:118:0x01bf, B:120:0x01c9, B:121:0x01d3, B:122:0x01d6, B:107:0x0195, B:109:0x019f, B:111:0x01a4, B:148:0x0251, B:149:0x0258), top: B:164:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01bf A[Catch: all -> 0x01b5, TryCatch #2 {all -> 0x01b5, blocks: (B:116:0x01b8, B:118:0x01bf, B:120:0x01c9, B:121:0x01d3, B:122:0x01d6, B:107:0x0195, B:109:0x019f, B:111:0x01a4, B:148:0x0251, B:149:0x0258), top: B:164:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01c9 A[Catch: all -> 0x01b5, TryCatch #2 {all -> 0x01b5, blocks: (B:116:0x01b8, B:118:0x01bf, B:120:0x01c9, B:121:0x01d3, B:122:0x01d6, B:107:0x0195, B:109:0x019f, B:111:0x01a4, B:148:0x0251, B:149:0x0258), top: B:164:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:131:0x021b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0223 A[Catch: all -> 0x022c, TryCatch #5 {all -> 0x022c, blocks: (B:132:0x021d, B:134:0x0223, B:137:0x0231, B:139:0x0235, B:142:0x0241, B:143:0x0246), top: B:168:0x021d }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0231 A[Catch: all -> 0x022c, TryCatch #5 {all -> 0x022c, blocks: (B:132:0x021d, B:134:0x0223, B:137:0x0231, B:139:0x0235, B:142:0x0241, B:143:0x0246), top: B:168:0x021d }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0235 A[Catch: all -> 0x022c, TRY_LEAVE, TryCatch #5 {all -> 0x022c, blocks: (B:132:0x021d, B:134:0x0223, B:137:0x0231, B:139:0x0235, B:142:0x0241, B:143:0x0246), top: B:168:0x021d }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0241 A[Catch: all -> 0x022c, TRY_ENTER, TryCatch #5 {all -> 0x022c, blocks: (B:132:0x021d, B:134:0x0223, B:137:0x0231, B:139:0x0235, B:142:0x0241, B:143:0x0246), top: B:168:0x021d }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8, types: [coil3.RealImageLoader, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [coil3.request.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v5, types: [coil3.request.ImageRequest, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object b(ImageRequest imageRequest, int i, ContinuationImpl continuationImpl) {
        RealImageLoader$execute$3 realImageLoader$execute$3;
        ?? r2;
        EventListener eventListener;
        ?? r1;
        RequestDelegate requestDelegate;
        EventListener eventListener2;
        RealImageLoader realImageLoader;
        ?? r3;
        Image image;
        EventListener eventListener3;
        ImageRequest imageRequest2;
        RequestDelegate requestDelegate2;
        RealImageLoader realImageLoader2;
        RealImageLoader realImageLoader3;
        RequestDelegate requestDelegate3;
        ImageRequest imageRequest3;
        EventListener eventListener4;
        ImageResult imageResult;
        EventListener eventListener5;
        ImageRequest imageRequest4;
        Target target;
        Object objE;
        Image image2;
        RequestDelegate lifecycleRequestDelegate;
        SizeResolver realViewSizeResolver;
        Precision precision;
        Scale scale;
        ImageView.ScaleType scaleType;
        RealImageLoader realImageLoader4 = this;
        if (continuationImpl instanceof RealImageLoader$execute$3) {
            realImageLoader$execute$3 = (RealImageLoader$execute$3) continuationImpl;
            int i2 = realImageLoader$execute$3.p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                realImageLoader$execute$3.p = i2 - Integer.MIN_VALUE;
            } else {
                realImageLoader$execute$3 = new RealImageLoader$execute$3(realImageLoader4, continuationImpl);
            }
        } else {
            realImageLoader$execute$3 = new RealImageLoader$execute$3(realImageLoader4, continuationImpl);
        }
        RealImageLoader$execute$3 realImageLoader$execute$4 = realImageLoader$execute$3;
        Object objF = realImageLoader$execute$4.n;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = realImageLoader$execute$4.p;
        if (i3 != 0) {
            try {
                if (i3 == 1) {
                    EventListener eventListener6 = realImageLoader$execute$4.l;
                    ImageRequest imageRequest5 = realImageLoader$execute$4.k;
                    RequestDelegate requestDelegate4 = realImageLoader$execute$4.j;
                    RealImageLoader realImageLoader5 = realImageLoader$execute$4.i;
                    ResultKt.b(objF);
                    requestDelegate = requestDelegate4;
                    eventListener2 = eventListener6;
                    realImageLoader = realImageLoader5;
                    imageRequest4 = imageRequest5;
                    imageRequest4.getClass();
                    target = imageRequest4.c;
                    if (target != null) {
                        image2 = (Image) imageRequest4.m.i(imageRequest4);
                        if (image2 == null) {
                            image2 = (Image) imageRequest4.u.h.i(imageRequest4);
                        }
                        target.b(image2);
                    }
                    eventListener2.getClass();
                    SizeResolver sizeResolver = imageRequest4.p;
                    realImageLoader$execute$4.i = realImageLoader;
                    realImageLoader$execute$4.j = requestDelegate;
                    realImageLoader$execute$4.k = imageRequest4;
                    realImageLoader$execute$4.l = eventListener2;
                    realImageLoader$execute$4.m = null;
                    realImageLoader$execute$4.p = 2;
                    objE = sizeResolver.e(realImageLoader$execute$4);
                    if (objE != coroutineSingletons) {
                        realImageLoader2 = realImageLoader;
                        imageRequest2 = imageRequest4;
                        eventListener3 = eventListener2;
                        image = null;
                        requestDelegate2 = requestDelegate;
                        objF = objE;
                        eventListener3.getClass();
                        CoroutineContext coroutineContext = imageRequest2.g;
                        RealImageLoader$execute$result$1 realImageLoader$execute$result$1 = new RealImageLoader$execute$result$1(imageRequest2, realImageLoader2, (Size) objF, eventListener3, image, null);
                        eventListener5 = eventListener3;
                        realImageLoader$execute$4.i = realImageLoader2;
                        realImageLoader$execute$4.j = requestDelegate2;
                        realImageLoader$execute$4.k = imageRequest2;
                        realImageLoader$execute$4.l = eventListener5;
                        realImageLoader$execute$4.m = null;
                        realImageLoader$execute$4.p = 3;
                        objF = BuildersKt.f(coroutineContext, realImageLoader$execute$result$1, realImageLoader$execute$4);
                        if (objF != coroutineSingletons) {
                            eventListener4 = eventListener5;
                            imageRequest3 = imageRequest2;
                            requestDelegate3 = requestDelegate2;
                            realImageLoader3 = realImageLoader2;
                            imageResult = (ImageResult) objF;
                            if (imageResult instanceof SuccessResult) {
                                realImageLoader3.e((SuccessResult) imageResult, imageRequest3.c, eventListener4);
                            } else {
                                if (!(imageResult instanceof ErrorResult)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                realImageLoader3.d((ErrorResult) imageResult, imageRequest3.c, eventListener4);
                            }
                            requestDelegate3.e();
                            return imageResult;
                        }
                    }
                    return coroutineSingletons;
                }
                if (i3 == 2) {
                    Image image3 = realImageLoader$execute$4.m;
                    EventListener eventListener7 = realImageLoader$execute$4.l;
                    ImageRequest imageRequest6 = realImageLoader$execute$4.k;
                    RequestDelegate requestDelegate5 = realImageLoader$execute$4.j;
                    RealImageLoader realImageLoader6 = realImageLoader$execute$4.i;
                    try {
                        ResultKt.b(objF);
                        image = image3;
                        eventListener3 = eventListener7;
                        imageRequest2 = imageRequest6;
                        requestDelegate2 = requestDelegate5;
                        realImageLoader2 = realImageLoader6;
                        try {
                            eventListener3.getClass();
                            CoroutineContext coroutineContext2 = imageRequest2.g;
                            RealImageLoader$execute$result$1 realImageLoader$execute$result$2 = new RealImageLoader$execute$result$1(imageRequest2, realImageLoader2, (Size) objF, eventListener3, image, null);
                            eventListener5 = eventListener3;
                            try {
                                realImageLoader$execute$4.i = realImageLoader2;
                                realImageLoader$execute$4.j = requestDelegate2;
                                realImageLoader$execute$4.k = imageRequest2;
                                realImageLoader$execute$4.l = eventListener5;
                                realImageLoader$execute$4.m = null;
                                realImageLoader$execute$4.p = 3;
                                objF = BuildersKt.f(coroutineContext2, realImageLoader$execute$result$2, realImageLoader$execute$4);
                                if (objF != coroutineSingletons) {
                                    eventListener4 = eventListener5;
                                    imageRequest3 = imageRequest2;
                                    requestDelegate3 = requestDelegate2;
                                    realImageLoader3 = realImageLoader2;
                                    imageResult = (ImageResult) objF;
                                    if (imageResult instanceof SuccessResult) {
                                        realImageLoader3.e((SuccessResult) imageResult, imageRequest3.c, eventListener4);
                                    } else {
                                        if (!(imageResult instanceof ErrorResult)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        realImageLoader3.d((ErrorResult) imageResult, imageRequest3.c, eventListener4);
                                    }
                                    requestDelegate3.e();
                                    return imageResult;
                                }
                                return coroutineSingletons;
                            } catch (Throwable th) {
                                th = th;
                                r2 = requestDelegate2;
                                r1 = realImageLoader2;
                                eventListener = eventListener5;
                                r3 = imageRequest2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            eventListener5 = eventListener3;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        eventListener = eventListener7;
                        r3 = imageRequest6;
                        r2 = requestDelegate5;
                        r1 = realImageLoader6;
                    }
                } else {
                    if (i3 != 3) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    EventListener eventListener8 = realImageLoader$execute$4.l;
                    ImageRequest imageRequest7 = realImageLoader$execute$4.k;
                    RequestDelegate requestDelegate6 = realImageLoader$execute$4.j;
                    RealImageLoader realImageLoader7 = realImageLoader$execute$4.i;
                    ResultKt.b(objF);
                    realImageLoader3 = realImageLoader7;
                    eventListener4 = eventListener8;
                    imageRequest3 = imageRequest7;
                    requestDelegate3 = requestDelegate6;
                    try {
                        imageResult = (ImageResult) objF;
                        if (imageResult instanceof SuccessResult) {
                            realImageLoader3.e((SuccessResult) imageResult, imageRequest3.c, eventListener4);
                        } else {
                            if (!(imageResult instanceof ErrorResult)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            realImageLoader3.d((ErrorResult) imageResult, imageRequest3.c, eventListener4);
                        }
                        requestDelegate3.e();
                        return imageResult;
                    } catch (Throwable th4) {
                        th = th4;
                        r2 = requestDelegate3;
                        eventListener = eventListener4;
                        r1 = realImageLoader3;
                        r3 = imageRequest3;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                r2 = imageRequest;
                eventListener = realImageLoader4;
                r1 = -2147483648;
                r3 = i3;
            }
        } else {
            ResultKt.b(objF);
            Job jobG = JobKt.g(realImageLoader$execute$4.getJ());
            boolean z = i == 0;
            AndroidRequestService androidRequestService = realImageLoader4.c;
            androidRequestService.getClass();
            Target target2 = imageRequest.c;
            if (target2 instanceof ViewTarget) {
                Lifecycle lifecycleA = (Lifecycle) ExtrasKt.a(imageRequest, ImageRequests_androidKt.f);
                if (lifecycleA == null) {
                    lifecycleA = AndroidRequestService.a(imageRequest);
                }
                lifecycleRequestDelegate = new ViewTargetRequestDelegate(androidRequestService.a, imageRequest, (ViewTarget) target2, lifecycleA, jobG);
            } else {
                Lifecycle lifecycleA2 = (Lifecycle) ExtrasKt.a(imageRequest, ImageRequests_androidKt.f);
                if (lifecycleA2 == null) {
                    lifecycleA2 = z ? AndroidRequestService.a(imageRequest) : null;
                }
                lifecycleRequestDelegate = lifecycleA2 != null ? new LifecycleRequestDelegate(lifecycleA2, jobG) : new BaseRequestDelegate(jobG);
            }
            lifecycleRequestDelegate.h();
            androidRequestService.getClass();
            Context context = imageRequest.a;
            Target target3 = imageRequest.c;
            ImageRequest.Builder builder = new ImageRequest.Builder(imageRequest, context);
            builder.b = androidRequestService.a.a.b;
            ImageRequest.Defined defined = imageRequest.t;
            SizeResolver sizeResolver2 = defined.d;
            if (sizeResolver2 == null) {
                if (target3 instanceof ViewTarget) {
                    View viewD = ((ViewTarget) target3).d();
                    realViewSizeResolver = (viewD == null || !((scaleType = ((ImageView) viewD).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? new RealViewSizeResolver(viewD) : SizeResolver.a;
                } else {
                    realViewSizeResolver = SizeResolver.a;
                }
                builder.j = realViewSizeResolver;
            } else {
                realViewSizeResolver = sizeResolver2;
            }
            if (defined.e == null) {
                ViewTarget viewTarget = target3 instanceof ViewTarget ? (ViewTarget) target3 : null;
                View viewD2 = viewTarget != null ? viewTarget.d() : null;
                ImageView imageView = viewD2 instanceof ImageView ? (ImageView) viewD2 : null;
                if (imageView != null) {
                    Bitmap.Config[] configArr = Utils_androidKt.a;
                    ImageView.ScaleType scaleType2 = imageView.getScaleType();
                    int i4 = scaleType2 == null ? -1 : Utils_androidKt.WhenMappings.a[scaleType2.ordinal()];
                    scale = (i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4) ? Scale.g : Scale.f;
                } else {
                    scale = imageRequest.q;
                }
                builder.k = scale;
            }
            if (defined.f == null) {
                if (sizeResolver2 == null && Intrinsics.a(realViewSizeResolver, SizeResolver.a)) {
                    precision = Precision.g;
                } else if ((target3 instanceof ViewTarget) && (realViewSizeResolver instanceof ViewSizeResolver)) {
                    ViewTarget viewTarget2 = (ViewTarget) target3;
                    if (viewTarget2.d() == null || viewTarget2.d() != ((ViewSizeResolver) realViewSizeResolver).getB()) {
                        precision = Precision.f;
                    } else {
                        precision = Precision.g;
                    }
                } else {
                    precision = Precision.f;
                }
                builder.l = precision;
            }
            ImageRequest imageRequestA = builder.a();
            EventListener$Companion$NONE$1 eventListener$Companion$NONE$1 = EventListener.a;
            try {
                if (imageRequestA.b.equals(NullRequestData.a)) {
                    throw new NullRequestDataException("The request's data is null.");
                }
                lifecycleRequestDelegate.start();
                realImageLoader = realImageLoader4;
                requestDelegate = lifecycleRequestDelegate;
                imageRequest4 = imageRequestA;
                eventListener2 = eventListener$Companion$NONE$1;
                if (i == 0) {
                    realImageLoader$execute$4.i = realImageLoader4;
                    realImageLoader$execute$4.j = lifecycleRequestDelegate;
                    realImageLoader$execute$4.k = imageRequestA;
                    realImageLoader$execute$4.l = eventListener$Companion$NONE$1;
                    realImageLoader$execute$4.p = 1;
                    Object objG = lifecycleRequestDelegate.g(realImageLoader$execute$4);
                    realImageLoader = realImageLoader4;
                    requestDelegate = lifecycleRequestDelegate;
                    imageRequest4 = imageRequestA;
                    eventListener2 = eventListener$Companion$NONE$1;
                    if (objG != coroutineSingletons) {
                        imageRequest4.getClass();
                        target = imageRequest4.c;
                        if (target != null) {
                            image2 = (Image) imageRequest4.m.i(imageRequest4);
                            if (image2 == null) {
                                image2 = (Image) imageRequest4.u.h.i(imageRequest4);
                            }
                            target.b(image2);
                        }
                        eventListener2.getClass();
                        SizeResolver sizeResolver3 = imageRequest4.p;
                        realImageLoader$execute$4.i = realImageLoader;
                        realImageLoader$execute$4.j = requestDelegate;
                        realImageLoader$execute$4.k = imageRequest4;
                        realImageLoader$execute$4.l = eventListener2;
                        realImageLoader$execute$4.m = null;
                        realImageLoader$execute$4.p = 2;
                        objE = sizeResolver3.e(realImageLoader$execute$4);
                        if (objE != coroutineSingletons) {
                            realImageLoader2 = realImageLoader;
                            imageRequest2 = imageRequest4;
                            eventListener3 = eventListener2;
                            image = null;
                            requestDelegate2 = requestDelegate;
                            objF = objE;
                            eventListener3.getClass();
                            CoroutineContext coroutineContext3 = imageRequest2.g;
                            RealImageLoader$execute$result$1 realImageLoader$execute$result$3 = new RealImageLoader$execute$result$1(imageRequest2, realImageLoader2, (Size) objF, eventListener3, image, null);
                            eventListener5 = eventListener3;
                            realImageLoader$execute$4.i = realImageLoader2;
                            realImageLoader$execute$4.j = requestDelegate2;
                            realImageLoader$execute$4.k = imageRequest2;
                            realImageLoader$execute$4.l = eventListener5;
                            realImageLoader$execute$4.m = null;
                            realImageLoader$execute$4.p = 3;
                            objF = BuildersKt.f(coroutineContext3, realImageLoader$execute$result$3, realImageLoader$execute$4);
                            if (objF != coroutineSingletons) {
                                eventListener4 = eventListener5;
                                imageRequest3 = imageRequest2;
                                requestDelegate3 = requestDelegate2;
                                realImageLoader3 = realImageLoader2;
                                imageResult = (ImageResult) objF;
                                if (imageResult instanceof SuccessResult) {
                                    realImageLoader3.e((SuccessResult) imageResult, imageRequest3.c, eventListener4);
                                } else {
                                    if (!(imageResult instanceof ErrorResult)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    realImageLoader3.d((ErrorResult) imageResult, imageRequest3.c, eventListener4);
                                }
                                requestDelegate3.e();
                                return imageResult;
                            }
                        }
                    }
                } else {
                    imageRequest4.getClass();
                    target = imageRequest4.c;
                    if (target != null) {
                        image2 = (Image) imageRequest4.m.i(imageRequest4);
                        if (image2 == null) {
                            image2 = (Image) imageRequest4.u.h.i(imageRequest4);
                        }
                        target.b(image2);
                    }
                    eventListener2.getClass();
                    SizeResolver sizeResolver4 = imageRequest4.p;
                    realImageLoader$execute$4.i = realImageLoader;
                    realImageLoader$execute$4.j = requestDelegate;
                    realImageLoader$execute$4.k = imageRequest4;
                    realImageLoader$execute$4.l = eventListener2;
                    realImageLoader$execute$4.m = null;
                    realImageLoader$execute$4.p = 2;
                    objE = sizeResolver4.e(realImageLoader$execute$4);
                    if (objE != coroutineSingletons) {
                        realImageLoader2 = realImageLoader;
                        imageRequest2 = imageRequest4;
                        eventListener3 = eventListener2;
                        image = null;
                        requestDelegate2 = requestDelegate;
                        objF = objE;
                        eventListener3.getClass();
                        CoroutineContext coroutineContext4 = imageRequest2.g;
                        RealImageLoader$execute$result$1 realImageLoader$execute$result$4 = new RealImageLoader$execute$result$1(imageRequest2, realImageLoader2, (Size) objF, eventListener3, image, null);
                        eventListener5 = eventListener3;
                        realImageLoader$execute$4.i = realImageLoader2;
                        realImageLoader$execute$4.j = requestDelegate2;
                        realImageLoader$execute$4.k = imageRequest2;
                        realImageLoader$execute$4.l = eventListener5;
                        realImageLoader$execute$4.m = null;
                        realImageLoader$execute$4.p = 3;
                        objF = BuildersKt.f(coroutineContext4, realImageLoader$execute$result$4, realImageLoader$execute$4);
                        if (objF != coroutineSingletons) {
                            eventListener4 = eventListener5;
                            imageRequest3 = imageRequest2;
                            requestDelegate3 = requestDelegate2;
                            realImageLoader3 = realImageLoader2;
                            imageResult = (ImageResult) objF;
                            if (imageResult instanceof SuccessResult) {
                                realImageLoader3.e((SuccessResult) imageResult, imageRequest3.c, eventListener4);
                            } else {
                                if (!(imageResult instanceof ErrorResult)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                realImageLoader3.d((ErrorResult) imageResult, imageRequest3.c, eventListener4);
                            }
                            requestDelegate3.e();
                            return imageResult;
                        }
                    }
                }
                return coroutineSingletons;
            } catch (Throwable th6) {
                th = th6;
                r1 = realImageLoader4;
                r2 = lifecycleRequestDelegate;
                r3 = imageRequestA;
                eventListener = eventListener$Companion$NONE$1;
            }
        }
        try {
            if (th instanceof CancellationException) {
                r1.getClass();
                eventListener.getClass();
                r3.getClass();
                throw th;
            }
            ErrorResult errorResultA = UtilsKt.a(r3, th);
            r1.d(errorResultA, r3.c, eventListener);
            r2.e();
            return errorResultA;
        } catch (Throwable th7) {
            r2.e();
            throw th7;
        }
    }

    public final MemoryCache c() {
        return (MemoryCache) this.a.c.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final void d(ErrorResult errorResult, Target target, EventListener eventListener) {
        ImageRequest imageRequest = errorResult.b;
        Image image = errorResult.a;
        if (target instanceof TransitionTarget) {
            Transition transitionA = ((Transition.Factory) ExtrasKt.a(imageRequest, ImageRequests_androidKt.b)).a((TransitionTarget) target, errorResult);
            if (transitionA instanceof NoneTransition) {
                target.a(image);
            } else {
                eventListener.getClass();
                transitionA.a();
            }
        } else if (target != null) {
            target.a(image);
        }
        eventListener.getClass();
        imageRequest.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final void e(SuccessResult successResult, Target target, EventListener eventListener) {
        ImageRequest imageRequest = successResult.b;
        Image image = successResult.a;
        if (target instanceof TransitionTarget) {
            Transition transitionA = ((Transition.Factory) ExtrasKt.a(imageRequest, ImageRequests_androidKt.b)).a((TransitionTarget) target, successResult);
            if (transitionA instanceof NoneTransition) {
                target.e(image);
            } else {
                eventListener.getClass();
                transitionA.a();
            }
        } else if (target != null) {
            target.e(image);
        }
        eventListener.getClass();
    }
}
