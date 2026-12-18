package com.motorola.uxcore.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.content.ContextCompat;
import com.motorola.uxcore.sdk.actions.Actions;
import com.motorola.uxcore.sdk.model.MotoAIErrorMessage;
import defpackage.wa;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/uxcore/sdk/MotoAiServiceClient;", "", "MotoAiServiceListener", "ServiceConnectionImpl", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MotoAiServiceClient {
    public final Context a;
    public MotoAiManager$listener$1 c;
    public final ContextScope e;
    public final long f;
    public boolean g;
    public final ServiceConnectionImpl b = new ServiceConnectionImpl();
    public long d = -1;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/uxcore/sdk/MotoAiServiceClient$MotoAiServiceListener;", "", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public interface MotoAiServiceListener {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/uxcore/sdk/MotoAiServiceClient$ServiceConnectionImpl;", "Landroid/content/ServiceConnection;", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public final class ServiceConnectionImpl implements ServiceConnection {
        public ServiceConnectionImpl() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IUxCoreService iUxCoreService;
            StringBuilder sb = new StringBuilder("onServiceConnected: ");
            sb.append(componentName != null ? componentName.getClassName() : null);
            sb.append(" binder: ");
            sb.append(iBinder);
            Log.d("AI_M_SC", sb.toString());
            MotoAiServiceClient motoAiServiceClient = MotoAiServiceClient.this;
            Job job = (Job) motoAiServiceClient.e.f.F(Job.Key.f);
            if (job != null) {
                JobKt.e(job);
            }
            if (iBinder == null) {
                Log.e("AI_M_SC", "onServiceConnected: binder is null");
                MotoAiManager$listener$1 motoAiManager$listener$1 = motoAiServiceClient.c;
                if (motoAiManager$listener$1 != null) {
                    motoAiManager$listener$1.a(motoAiServiceClient.d, MotoAIErrorMessage.MOTO_AI_NOT_SUPPORTED.getMessage());
                    return;
                }
                return;
            }
            MotoAiManager$listener$1 motoAiManager$listener$2 = motoAiServiceClient.c;
            if (motoAiManager$listener$2 != null) {
                Log.d("AI_M_M", "UpgradeServiceListener onServiceConnected");
                MotoAiManager motoAiManager = motoAiManager$listener$2.a;
                int i = IUxCoreService.Stub.k;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.motorola.uxcore.sdk.IUxCoreService");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IUxCoreService)) {
                    IUxCoreService.Stub.Proxy proxy = new IUxCoreService.Stub.Proxy();
                    proxy.k = iBinder;
                    iUxCoreService = proxy;
                } else {
                    iUxCoreService = (IUxCoreService) iInterfaceQueryLocalInterface;
                }
                motoAiManager.b = iUxCoreService;
                String str = motoAiManager.d;
                if (str == null) {
                    Intrinsics.f("mSessionId");
                    throw null;
                }
                motoAiManager.g = iUxCoreService.L2(str, motoAiManager.i);
                Function1 function1 = motoAiManager.e;
                if (function1 != null) {
                    ((MotoAiManager$sendQueryToMotoAI$1) function1).i(Boolean.TRUE);
                }
                motoAiManager.e = null;
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            StringBuilder sb = new StringBuilder("onServiceDisconnected: ");
            sb.append(componentName != null ? componentName.getClassName() : null);
            Log.d("AI_M_SC", sb.toString());
            MotoAiServiceClient motoAiServiceClient = MotoAiServiceClient.this;
            Job job = (Job) motoAiServiceClient.e.f.F(Job.Key.f);
            if (job != null) {
                JobKt.e(job);
            }
            MotoAiManager$listener$1 motoAiManager$listener$1 = motoAiServiceClient.c;
            if (motoAiManager$listener$1 != null) {
                Log.d("AI_M_M", "UpgradeServiceListener onServiceDisconnected");
                MotoAiManager motoAiManager = motoAiManager$listener$1.a;
                motoAiManager.b = null;
                Function1 function1 = motoAiManager.e;
                if (function1 != null) {
                    ((MotoAiManager$sendQueryToMotoAI$1) function1).i(Boolean.FALSE);
                    motoAiManager.e = null;
                }
                motoAiManager.g = false;
            }
        }
    }

    public MotoAiServiceClient(Context context) {
        this.a = context;
        DefaultScheduler defaultScheduler = Dispatchers.a;
        MainCoroutineDispatcher mainCoroutineDispatcher = MainDispatcherLoader.a;
        JobImpl jobImplA = JobKt.a();
        mainCoroutineDispatcher.getClass();
        this.e = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(mainCoroutineDispatcher, jobImplA));
        this.f = 6000L;
    }

    public static int a(Context context, Intent intent, Actions actions) {
        Object next;
        ServiceInfo serviceInfo;
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 128);
        listQueryIntentServices.getClass();
        Iterator<T> it = listQueryIntentServices.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            serviceInfo = ((ResolveInfo) next).serviceInfo;
        } while (!Intrinsics.a(serviceInfo != null ? serviceInfo.packageName : null, actions.getPackageName()));
        ResolveInfo resolveInfo = (ResolveInfo) next;
        ServiceInfo serviceInfo2 = resolveInfo != null ? resolveInfo.serviceInfo : null;
        if (serviceInfo2 == null) {
            Log.i("AI_M_SC", "Queried for the action: " + intent.getAction() + " but no service found");
            return -1;
        }
        String str = serviceInfo2.permission;
        StringBuilder sb = new StringBuilder("Moto AI package name: ");
        sb.append(serviceInfo2.packageName);
        sb.append(", signature: ");
        String[] strArr = MotoAISDKUtil.a;
        String str2 = serviceInfo2.packageName;
        str2.getClass();
        sb.append(MotoAISDKUtil.a(context, str2));
        sb.append(" version: ");
        sb.append(packageManager.getPackageInfo(serviceInfo2.packageName, 0).versionName);
        sb.append(' ');
        Log.i("AI_M_SC", sb.toString());
        StringBuilder sb2 = new StringBuilder("Companion app package name: ");
        sb2.append(context.getPackageName());
        sb2.append(", signature: ");
        String packageName = context.getPackageName();
        packageName.getClass();
        sb2.append(MotoAISDKUtil.a(context, packageName));
        sb2.append(" SDK version: 8.02.0090");
        Log.i("AI_M_SC", sb2.toString());
        if (str == null || str.length() == 0) {
            Log.i("AI_M_SC", "Targeted service name: " + serviceInfo2.name + ", requiredPermission is none");
            return 0;
        }
        int iA = ContextCompat.a(context, str);
        StringBuilder sb3 = new StringBuilder("Targeted service name: ");
        wa.o(sb3, serviceInfo2.name, ", requiredPermission: ", str, " Permission grant status: ");
        sb3.append(iA);
        Log.i("AI_M_SC", sb3.toString());
        return iA;
    }

    public final void b() {
        Log.d("AI_M_SC", "unbindUpgradeService");
        if (this.g) {
            this.a.unbindService(this.b);
            this.g = false;
        }
        this.c = null;
        CoroutineScopeKt.b(this.e, null);
    }
}
