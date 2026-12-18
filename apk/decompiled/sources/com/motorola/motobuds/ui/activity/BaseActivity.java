package com.motorola.motobuds.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.method.TextKeyListener;
import android.util.Log;
import android.view.Window;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.activity.result.ActivityResultRegistry$register$2;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.window.layout.WindowLayoutInfo;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.motobuds.MotoBudsConnectivityManager;
import com.motorola.motobuds.MotoBudsConnectivityManager$mBluetoothStateReceiver$1;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.BaseViewModel;
import defpackage.c;
import defpackage.g;
import defpackage.j;
import defpackage.l;
import defpackage.o;
import defpackage.w9;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/ui/activity/BaseActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class BaseActivity extends AppCompatActivity {
    public static final String N;
    public MotoBudsConnectivityManager J;
    public ActivityResultRegistry$register$2 K;
    public WindowStateManager L;
    public final Lazy G = LazyKt.b(new o(6, this));
    public final Lazy H = LazyKt.b(new g(8));
    public final ViewModelLazy I = new ViewModelLazy(Reflection.a(BaseViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.BaseActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.BaseActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.BaseActivity$special$$inlined$viewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public final c M = new c(5, this);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/activity/BaseActivity$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.BaseActivity$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.activity.BaseActivity$onCreate$2", f = "BaseActivity.kt", l = {90}, m = "invokeSuspend", v = 2)
    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;

        /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.BaseActivity$onCreate$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.ui.activity.BaseActivity$onCreate$2$1", f = "BaseActivity.kt", l = {91}, m = "invokeSuspend", v = 2)
        final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int j;
            public final /* synthetic */ BaseActivity k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BaseActivity baseActivity, Continuation continuation) {
                super(2, continuation);
                this.k = baseActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.k, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                return CoroutineSingletons.f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i = this.j;
                if (i != 0) {
                    if (i == 1) {
                        throw l.u(obj);
                    }
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
                final BaseActivity baseActivity = this.k;
                WindowStateManager windowStateManager = baseActivity.L;
                if (windowStateManager == null) {
                    Intrinsics.f("windowStateManager");
                    throw null;
                }
                StateFlow stateFlow = windowStateManager.c;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.activity.BaseActivity.onCreate.2.1.1
                    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
                    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
                    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        boolean zA;
                        WindowStateManager.WindowState windowState = (WindowStateManager.WindowState) obj2;
                        Log.d(BaseActivity.N, "CurrentWindowState: " + windowState + " ");
                        BaseActivity baseActivity2 = baseActivity;
                        BaseViewModel baseViewModelH = baseActivity2.H();
                        windowState.getClass();
                        baseViewModelH.g.setValue(windowState);
                        boolean z = windowState.i;
                        boolean z2 = windowState.m;
                        boolean z3 = windowState.o;
                        MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
                        ParkerPostureRepository.e(windowState);
                        boolean zA2 = true;
                        boolean z4 = baseActivity2.getResources().getConfiguration().orientation == 2 || z2;
                        boolean z5 = windowState.b;
                        Set set = Utils.a;
                        if (Utils.o(baseActivity2) && z3) {
                            zA = true;
                        } else if (z4 || !baseActivity2.J() || z5) {
                            zA = false;
                        } else if (!z) {
                            zA = Intrinsics.a(ParkerPostureRepository.a(), Boolean.TRUE);
                        } else if (z3) {
                            zA = false;
                        } else {
                            zA = true;
                        }
                        PostureState postureStateA = PostureState.a(PostureState.Companion.a(baseActivity2, windowState), zA, z4, false, z5, 57);
                        baseActivity2.H().i.setValue(postureStateA);
                        ParkerPostureRepository.d(postureStateA);
                        if (baseActivity2.J()) {
                            if (Utils.o(baseActivity2) || baseActivity2.isInMultiWindowMode() || windowState.b) {
                                baseActivity2.E(true);
                            } else {
                                boolean zN = Utils.n(baseActivity2);
                                if (z2) {
                                    zA2 = false;
                                } else if (!z) {
                                    zA2 = Intrinsics.a(ParkerPostureRepository.a(), Boolean.TRUE);
                                } else if (z3) {
                                    zA2 = false;
                                }
                                if (zN || z2) {
                                    baseActivity2.E(false);
                                } else {
                                    baseActivity2.E(zA2);
                                }
                            }
                        }
                        return Unit.a;
                    }
                };
                this.j = 1;
                stateFlow.b(flowCollector, this);
                return coroutineSingletons;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BaseActivity.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                Lifecycle.State state = Lifecycle.State.f;
                BaseActivity baseActivity = BaseActivity.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(baseActivity, null);
                this.j = 1;
                if (RepeatOnLifecycleKt.b(baseActivity, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }
    }

    static {
        boolean z = Logger.a;
        N = Logger.Companion.a();
    }

    public static void G(BaseActivity baseActivity, boolean z) {
        Window window = baseActivity.getWindow();
        WindowCompat.a(window, false);
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(window, window.getDecorView());
        if (!z) {
            window.setNavigationBarColor(0);
        } else {
            windowInsetsControllerCompat.e();
            windowInsetsControllerCompat.a(7);
        }
    }

    public final void E(boolean z) {
        Set set = Utils.a;
        int i = (Utils.o(this) || z || isInMultiWindowMode()) ? 1 : -1;
        if (getRequestedOrientation() != i) {
            setRequestedOrientation(i);
        }
    }

    public final boolean F() {
        if (new PermissionUtils(getApplicationContext()).a(PermissionUtils.b)) {
            return true;
        }
        Intent intent = new Intent(this, (Class<?>) LandingPageActivity.class);
        finishAndRemoveTask();
        startActivity(intent);
        return false;
    }

    public final BaseViewModel H() {
        return (BaseViewModel) this.I.getValue();
    }

    public final MotoBudsConnectivityManager I() {
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.J;
        if (motoBudsConnectivityManager != null) {
            return motoBudsConnectivityManager;
        }
        Intrinsics.f("motoBudsConnectivityManager");
        throw null;
    }

    public final boolean J() {
        Set set = Utils.a;
        return Utils.m(this) || Utils.v(this) || DisplayUtil.a(this) || Utils.o(this);
    }

    public void K(Function1 function1) {
        MotoBudsConnectivityManager motoBudsConnectivityManagerI = I();
        motoBudsConnectivityManagerI.x = function1;
        ((Handler) motoBudsConnectivityManagerI.i.getValue()).post(new w9(motoBudsConnectivityManagerI, 1));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0081  */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean zA;
        configuration.getClass();
        WindowStateManager windowStateManager = this.L;
        if (windowStateManager == null) {
            Intrinsics.f("windowStateManager");
            throw null;
        }
        WindowLayoutInfo windowLayoutInfo = ((WindowStateManager.WindowState) windowStateManager.b.getValue()).l;
        if (windowLayoutInfo == null) {
            windowLayoutInfo = new WindowLayoutInfo(EmptyList.f);
        }
        windowStateManager.a(windowLayoutInfo);
        WindowStateManager windowStateManager2 = this.L;
        if (windowStateManager2 == null) {
            Intrinsics.f("windowStateManager");
            throw null;
        }
        WindowStateManager.WindowState windowState = (WindowStateManager.WindowState) windowStateManager2.c.getValue();
        BaseViewModel baseViewModelH = H();
        windowState.getClass();
        baseViewModelH.g.setValue(windowState);
        boolean z = windowState.o;
        MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
        ParkerPostureRepository.e(windowState);
        if (J()) {
            boolean z2 = getResources().getConfiguration().orientation == 2 || windowState.m;
            boolean z3 = windowState.b;
            Set set = Utils.a;
            boolean z4 = Utils.o(this) && z;
            if (z4) {
                zA = true;
            } else if (z2 || !J() || z3) {
                zA = false;
            } else if (!windowState.i) {
                zA = Intrinsics.a(ParkerPostureRepository.a(), Boolean.TRUE);
            } else if (z) {
                zA = false;
            } else {
                zA = true;
            }
            PostureState postureStateA = PostureState.a(PostureState.Companion.a(this, windowState), zA, z2, false, z3, 57);
            H().i.setValue(postureStateA);
            ParkerPostureRepository.d(postureStateA);
            if (z4 || z3) {
                E(true);
            } else if (z2) {
                E(false);
            } else {
                E(zA);
            }
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (J()) {
            Set set = Utils.a;
            if (Utils.o(this) || isInMultiWindowMode()) {
                E(true);
            } else {
                boolean z = getResources().getConfiguration().orientation == 2;
                boolean zN = Utils.n(this);
                if (z || zN) {
                    E(false);
                } else {
                    MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
                    Boolean boolA = ParkerPostureRepository.a();
                    if (boolA != null) {
                        E(boolA.booleanValue());
                    }
                }
            }
        }
        super.onCreate(bundle);
        this.K = (ActivityResultRegistry$register$2) x(new j(4), new ActivityResultContracts.StartActivityForResult());
        EdgeToEdge.a(this, SystemBarStyle.Companion.a(), SystemBarStyle.Companion.a());
        getWindow().setNavigationBarContrastEnforced(false);
        this.L = new WindowStateManager(this, LifecycleOwnerKt.a(this));
        BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new AnonymousClass2(null), 3);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.K = null;
        String str = N;
        if (Build.VERSION.SDK_INT >= 36) {
            try {
                for (TextKeyListener.Capitalize capitalize : TextKeyListener.Capitalize.values()) {
                    TextKeyListener.getInstance(true, capitalize).release();
                    TextKeyListener.getInstance(false, capitalize).release();
                }
            } catch (Exception e) {
                Log.e(str, "clearTextKeyListenerLeak: " + e.getMessage());
            } catch (NoSuchMethodError e2) {
                Log.e(str, "clearTextKeyListenerLeak: " + e2.getMessage());
            }
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        if (ContextCompat.a(this, "android.permission.BLUETOOTH_CONNECT") == 0) {
            K(null);
            MotoBudsConnectivityManager motoBudsConnectivityManagerI = I();
            Log.d(MotoBudsConnectivityManager.z, "stopListening: ");
            try {
                motoBudsConnectivityManagerI.a.unregisterReceiver(motoBudsConnectivityManagerI.y);
            } catch (Exception unused) {
            }
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (ContextCompat.a(this, "android.permission.BLUETOOTH_CONNECT") == 0) {
            MotoBudsConnectivityManager motoBudsConnectivityManagerI = I();
            Log.d(MotoBudsConnectivityManager.z, "startListening: ");
            MotoBudsConnectivityManager$mBluetoothStateReceiver$1 motoBudsConnectivityManager$mBluetoothStateReceiver$1 = motoBudsConnectivityManagerI.y;
            int i = Build.VERSION.SDK_INT;
            Context context = motoBudsConnectivityManagerI.a;
            if (i >= 33) {
                context.registerReceiver(motoBudsConnectivityManager$mBluetoothStateReceiver$1, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), 4);
            } else {
                context.registerReceiver(motoBudsConnectivityManager$mBluetoothStateReceiver$1, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
            }
            if (motoBudsConnectivityManagerI.g().getAdapter().isEnabled()) {
                motoBudsConnectivityManagerI.r();
            }
            ((Handler) motoBudsConnectivityManagerI.i.getValue()).post(new w9(motoBudsConnectivityManagerI, 2));
            motoBudsConnectivityManagerI.r();
            K(this.M);
        }
    }
}
