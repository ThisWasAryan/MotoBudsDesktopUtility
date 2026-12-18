package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Trace;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.work.DirectExecutor;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.messaging.EnhancedIntentService;
import com.motorola.cn.cta.ctadialog.MotoCtaAdvanceDialog;
import com.motorola.motobuds.R;
import com.motorola.motobuds.databinding.FragmentAddNewDeviceBinding;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.fragment.AddNewDeviceFragment;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements OnApplyWindowInsetsListener, ComponentFactory, OnCompleteListener, SynchronizationGuard.CriticalSection, CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ p(Object obj, int i, Object obj2) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public Object a(ComponentContainer componentContainer) {
        String str = (String) this.g;
        Component component = (Component) this.h;
        try {
            Trace.beginSection(str);
            return component.f.a(componentContainer);
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public Object b(CallbackToFutureAdapter.Completer completer) {
        Executor executor = (Executor) this.g;
        Function0 function0 = (Function0) this.h;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        y8 y8Var = new y8(atomicBoolean, 1);
        ResolvableFuture resolvableFuture = completer.c;
        if (resolvableFuture != null) {
            resolvableFuture.x0(y8Var, DirectExecutor.f);
        }
        executor.execute(new z8(atomicBoolean, completer, function0, 1));
        return Unit.a;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void e(Task task) {
        EnhancedIntentService enhancedIntentService = (EnhancedIntentService) this.g;
        Intent intent = (Intent) this.h;
        int i = EnhancedIntentService.k;
        enhancedIntentService.a(intent);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x016c  */
    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat g(View view, WindowInsetsCompat windowInsetsCompat) {
        PostureState postureStateB;
        boolean z;
        StateFlow stateFlow;
        WindowInsetsCompat windowInsetsCompatK;
        int i = this.f;
        Object obj = this.h;
        Object obj2 = this.g;
        switch (i) {
            case 0:
                AddNewDeviceFragment addNewDeviceFragment = (AddNewDeviceFragment) obj;
                String str = AddNewDeviceFragment.G0;
                view.getClass();
                windowInsetsCompat.e(7).getClass();
                int i2 = 0;
                for (Object obj3 : (List) obj2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.e0();
                        throw null;
                    }
                    MaterialButton materialButton = (MaterialButton) obj3;
                    ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
                    ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        FragmentActivity fragmentActivityE = addNewDeviceFragment.e();
                        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
                        if (baseActivity == null || (stateFlow = baseActivity.H().j) == null || (postureStateB = (PostureState) stateFlow.getValue()) == null) {
                            MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
                            postureStateB = ParkerPostureRepository.b();
                        }
                        boolean zD = postureStateB.d();
                        ViewDataBinding viewDataBinding = addNewDeviceFragment.l0;
                        viewDataBinding.getClass();
                        if (materialButton.equals(((FragmentAddNewDeviceBinding) viewDataBinding).G.z)) {
                            z = true;
                        } else {
                            ViewDataBinding viewDataBinding2 = addNewDeviceFragment.l0;
                            viewDataBinding2.getClass();
                            if (materialButton.equals(((FragmentAddNewDeviceBinding) viewDataBinding2).E.D)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (zD && z) ? 0 : zD ? addNewDeviceFragment.w().getDimensionPixelSize(R.dimen.margin_16dp) : addNewDeviceFragment.w().getDimensionPixelSize(R.dimen.margin_32dp);
                        if (zD && z) {
                            int dimensionPixelSize = addNewDeviceFragment.w().getDimensionPixelSize(R.dimen.screen_button_horizontal_padding_parker_fold);
                            layoutParams2.setMarginStart(dimensionPixelSize);
                            layoutParams2.setMarginEnd(dimensionPixelSize);
                        }
                        materialButton.setLayoutParams(layoutParams2);
                    }
                    i2 = i3;
                }
                return windowInsetsCompat;
            default:
                MotoCtaAdvanceDialog motoCtaAdvanceDialog = (MotoCtaAdvanceDialog) obj2;
                Rect rect = (Rect) obj;
                int i4 = MotoCtaAdvanceDialog.v;
                view.setPadding(rect.left, rect.top, rect.right, rect.bottom + Math.max(windowInsetsCompat.e(7).d, windowInsetsCompat.e(128).d));
                Window window = motoCtaAdvanceDialog.getWindow();
                if (window != null) {
                    Activity ownerActivity = motoCtaAdvanceDialog.getOwnerActivity();
                    int width = motoCtaAdvanceDialog.getContext().getResources().getDisplayMetrics().widthPixels;
                    if (ownerActivity != null) {
                        View decorView = ownerActivity.getWindow().getDecorView();
                        windowInsetsCompatK = ViewCompat.k(decorView);
                        if (windowInsetsCompatK == null) {
                            windowInsetsCompatK = windowInsetsCompat;
                        }
                        if (decorView.getWidth() > 0) {
                            width = decorView.getWidth();
                        }
                    } else {
                        windowInsetsCompatK = windowInsetsCompat;
                    }
                    Insets insetsE = windowInsetsCompatK.e(135);
                    Context context = motoCtaAdvanceDialog.getContext();
                    int i5 = 560;
                    if (context != null && context.getResources().getConfiguration().screenWidthDp >= 720) {
                        i5 = 600;
                    }
                    int iApplyDimension = (int) TypedValue.applyDimension(1, i5, motoCtaAdvanceDialog.getContext().getResources().getDisplayMetrics());
                    int i6 = insetsE.a;
                    int i7 = insetsE.c;
                    int i8 = (width - i6) - i7;
                    int iMax = Math.max(0, i8);
                    int iMin = Math.min(Math.max(0, i8), iApplyDimension);
                    int i9 = iMax > iMin ? ((iMax - iMin) / 2) + i6 : i6;
                    int i10 = width - iMin;
                    if (i10 > Math.max(i6, i7) * 2) {
                        i9 = i10 / 2;
                    }
                    int i11 = motoCtaAdvanceDialog.getContext().getResources().getDisplayMetrics().densityDpi;
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    if (attributes.width != iMin || attributes.x != i9 || attributes.gravity != 8388691) {
                        attributes.width = iMin;
                        attributes.x = i9;
                        attributes.gravity = 8388691;
                        window.setAttributes(attributes);
                    }
                }
                return windowInsetsCompat;
        }
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object l() {
        int i = this.f;
        Object obj = this.h;
        Uploader uploader = (Uploader) this.g;
        switch (i) {
            case 4:
                uploader.c.B((Iterable) obj);
                break;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    uploader.i.e(((Integer) entry.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) entry.getKey());
                }
                break;
        }
        return null;
    }
}
