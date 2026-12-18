package androidx.appfunctions.service;

import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appfunctions.AppFunctionAppUnknownException;
import androidx.appfunctions.AppFunctionException;
import androidx.appfunctions.AppFunctionService;
import androidx.appfunctions.ExecuteAppFunctionRequest;
import androidx.appfunctions.ExecuteAppFunctionResponse;
import androidx.appfunctions.internal.AggregatedAppFunctionInventory;
import androidx.appfunctions.internal.Dependencies;
import androidx.appfunctions.internal.Dispatchers;
import androidx.appfunctions.internal.TranslatorSelector;
import androidx.appfunctions.service.internal.AggregatedAppFunctionInvoker;
import androidx.appfunctions.service.internal.ServiceDependencies;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/appfunctions/service/PlatformAppFunctionService;", "Landroidx/appfunctions/AppFunctionService;", "<init>", "()V", "", "onCreate", "Landroidx/appfunctions/ExecuteAppFunctionRequest;", JsonConstants.KEY_REQUEST, "Landroidx/appfunctions/ExecuteAppFunctionResponse;", "executeFunction", "(Landroidx/appfunctions/ExecuteAppFunctionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appfunctions-service"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public final class PlatformAppFunctionService extends AppFunctionService {
    public AppFunctionServiceDelegate h;

    /* JADX INFO: renamed from: androidx.appfunctions.service.PlatformAppFunctionService$executeFunction$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.appfunctions.service.PlatformAppFunctionService", f = "PlatformAppFunctionService.kt", l = {53}, m = "executeFunction", v = 1)
    public static final class AnonymousClass1 extends ContinuationImpl {
        public /* synthetic */ Object i;
        public int k;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.i = obj;
            this.k |= Integer.MIN_VALUE;
            return PlatformAppFunctionService.this.executeFunction(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.appfunctions.AppFunctionService
    @Nullable
    public final Object executeFunction(@NotNull ExecuteAppFunctionRequest executeAppFunctionRequest, @NotNull Continuation<? super ExecuteAppFunctionResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.k = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objA = anonymousClass1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = anonymousClass1.k;
        try {
            if (i2 == 0) {
                ResultKt.b(objA);
                AppFunctionServiceDelegate appFunctionServiceDelegate = this.h;
                if (appFunctionServiceDelegate == null) {
                    Intrinsics.f("delegate");
                    throw null;
                }
                anonymousClass1.k = 1;
                objA = appFunctionServiceDelegate.a(executeAppFunctionRequest, anonymousClass1);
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
            return (ExecuteAppFunctionResponse) objA;
        } catch (AppFunctionException e) {
            return new ExecuteAppFunctionResponse.Error(e);
        } catch (Exception e2) {
            return new ExecuteAppFunctionResponse.Error(new AppFunctionAppUnknownException(e2.getMessage()));
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher) Dispatchers.a.getValue();
        AggregatedAppFunctionInventory aggregatedAppFunctionInventory = (AggregatedAppFunctionInventory) Dependencies.c.getValue();
        if (aggregatedAppFunctionInventory != null) {
            this.h = new AppFunctionServiceDelegate(this, coroutineDispatcher, aggregatedAppFunctionInventory, (AggregatedAppFunctionInvoker) ServiceDependencies.a.getValue(), (TranslatorSelector) Dependencies.a.getValue());
        } else {
            j.m("Required value was null.");
        }
    }
}
