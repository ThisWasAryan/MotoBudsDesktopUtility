package androidx.appfunctions.internal;

import android.app.appsearch.AppSearchManager;
import android.content.Context;
import androidx.appsearch.platformstorage.PlatformStorage;
import androidx.appsearch.platformstorage.a;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.concurrent.futures.ResolvableFuture;
import defpackage.e1;
import defpackage.j;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.guava.ListenableFutureKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"appfunctions"}, k = 2, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AppSearchUtilsKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Context context, ContinuationImpl continuationImpl) throws Throwable {
        AppSearchUtilsKt$createSearchSession$1 appSearchUtilsKt$createSearchSession$1;
        if (continuationImpl instanceof AppSearchUtilsKt$createSearchSession$1) {
            appSearchUtilsKt$createSearchSession$1 = (AppSearchUtilsKt$createSearchSession$1) continuationImpl;
            int i = appSearchUtilsKt$createSearchSession$1.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                appSearchUtilsKt$createSearchSession$1.j = i - Integer.MIN_VALUE;
            } else {
                appSearchUtilsKt$createSearchSession$1 = new AppSearchUtilsKt$createSearchSession$1(continuationImpl);
            }
        } else {
            appSearchUtilsKt$createSearchSession$1 = new AppSearchUtilsKt$createSearchSession$1(continuationImpl);
        }
        Object objA = appSearchUtilsKt$createSearchSession$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = appSearchUtilsKt$createSearchSession$1.j;
        if (i2 == 0) {
            ResultKt.b(objA);
            context.getClass();
            e1 e1Var = new e1(0);
            PlatformStorage.GlobalSearchContext globalSearchContext = new PlatformStorage.GlobalSearchContext(context, e1Var);
            ExecutorService executorService = PlatformStorage.a;
            AppSearchManager appSearchManager = (AppSearchManager) context.getSystemService(AppSearchManager.class);
            ResolvableFuture resolvableFuture = new ResolvableFuture();
            appSearchManager.createGlobalSearchSession(e1Var, new a(resolvableFuture, globalSearchContext));
            appSearchUtilsKt$createSearchSession$1.j = 1;
            objA = ListenableFutureKt.a(resolvableFuture, appSearchUtilsKt$createSearchSession$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:26:0x008c A[LOOP:0: B:24:0x0086->B:26:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x009f A[LOOP:1: B:28:0x009d->B:29:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00be -> B:34:0x00c1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.io.Serializable b(androidx.appsearch.app.SearchResults r9, kotlin.jvm.functions.Function1 r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appfunctions.internal.AppSearchUtilsKt.b(androidx.appsearch.app.SearchResults, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.io.Serializable");
    }
}
