package com.motorola.motobuds.ui.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.method.TextKeyListener;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.UpdateType;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.databinding.DialogWarningDualConnectionBinding;
import com.motorola.motobuds.iotsdk.SCBottomSheetFragment;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.dialog.AdaptiveDialogManager;
import com.motorola.motobuds.ui.fragment.GestureNodBottomSheetFragment;
import com.motorola.motobuds.ui.fragment.GestureSettingsDialog;
import com.motorola.motobuds.ui.fragment.SupportedBudsBottomSheetFragment;
import com.motorola.motobuds.ui.fragment.UpdateDetectionBottomSheetFragment;
import com.motorola.motobuds.ui.fragment.UserAppRatingBottomSheetFragment;
import com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.ad;
import defpackage.ia;
import defpackage.j;
import defpackage.l;
import defpackage.m0;
import defpackage.q;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/activity/TransparentActivity;", "Lcom/motorola/motobuds/ui/activity/BaseActivity;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class TransparentActivity extends Hilt_TransparentActivity {
    public static final /* synthetic */ int d0 = 0;
    public FrameLayout T;
    public FrameLayout U;
    public DialogFragment X;
    public TransparentActivity$ensureSheetLifecycleCallbacks$callbacks$1 Y;
    public boolean Z;
    public int a0;
    public m0 c0;
    public boolean S = true;
    public final ViewModelLazy V = new ViewModelLazy(Reflection.a(BudsActivityViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.TransparentActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.TransparentActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.TransparentActivity$special$$inlined$viewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public final ViewModelLazy W = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.TransparentActivity$special$$inlined$viewModels$default$5
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.TransparentActivity$special$$inlined$viewModels$default$4
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.TransparentActivity$special$$inlined$viewModels$default$6
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public boolean b0 = true;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004¨\u0006\u0014"}, d2 = {"Lcom/motorola/motobuds/ui/activity/TransparentActivity$Companion;", "", "", "KEY_WAS_KEYBOARD_OPEN", "Ljava/lang/String;", "EXTRA_SHEET_TYPE", "SHEET_TYPE_SUPPORTED_BUDS", "SHEET_TYPE_UPDATE_DETECTION", "SHEET_TYPE_SMART_CONNECT", "SHEET_TYPE_USER_APP_RATING", "SHEET_TYPE_TUTORIAL", "SHEET_TYPE_GESTURE_NOD", "SHEET_TYPE_GESTURE_SETTINGS", "EXTRA_UPDATE_TYPE", "EXTRA_VERSION_CODE", "EXTRA_GESTURE_TYPE", "EXTRA_MODEL_ID", "EXTRA_TITLE", "EXTRA_GESTURE_ACTION", "EXTRA_INITIAL_SELECTION", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static Intent a(Context context, String str, Bundle bundle) {
            Intent intent = new Intent(context, (Class<?>) TransparentActivity.class);
            intent.putExtra("EXTRA_SHEET_TYPE", str);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            return intent;
        }
    }

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.TransparentActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.activity.TransparentActivity$onCreate$1", f = "TransparentActivity.kt", l = {136}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;

        /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.TransparentActivity$onCreate$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.ui.activity.TransparentActivity$onCreate$1$1", f = "TransparentActivity.kt", l = {137}, m = "invokeSuspend", v = 2)
        final class C00941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int j;
            public final /* synthetic */ TransparentActivity k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00941(TransparentActivity transparentActivity, Continuation continuation) {
                super(2, continuation);
                this.k = transparentActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00941(this.k, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((C00941) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                return CoroutineSingletons.f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i = this.j;
                if (i == 0) {
                    ResultKt.b(obj);
                    final TransparentActivity transparentActivity = this.k;
                    StateFlow stateFlow = transparentActivity.H().h;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.activity.TransparentActivity.onCreate.1.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            TransparentActivity transparentActivity2 = transparentActivity;
                            transparentActivity2.S((WindowStateManager.WindowState) obj2, transparentActivity2.S);
                            return Unit.a;
                        }
                    };
                    this.j = 1;
                    if (stateFlow.b(flowCollector, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.b(obj);
                }
                j.t();
                return null;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TransparentActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                Lifecycle.State state = Lifecycle.State.f;
                TransparentActivity transparentActivity = TransparentActivity.this;
                C00941 c00941 = new C00941(transparentActivity, null);
                this.j = 1;
                if (RepeatOnLifecycleKt.b(transparentActivity, c00941, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.TransparentActivity$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.activity.TransparentActivity$onCreate$2", f = "TransparentActivity.kt", l = {145}, m = "invokeSuspend", v = 2)
    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ AdaptiveAlertDialog l;

        /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.TransparentActivity$onCreate$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.ui.activity.TransparentActivity$onCreate$2$1", f = "TransparentActivity.kt", l = {146}, m = "invokeSuspend", v = 2)
        final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int j;
            public final /* synthetic */ TransparentActivity k;
            public final /* synthetic */ AdaptiveAlertDialog l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(TransparentActivity transparentActivity, AdaptiveAlertDialog adaptiveAlertDialog, Continuation continuation) {
                super(2, continuation);
                this.k = transparentActivity;
                this.l = adaptiveAlertDialog;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.k, this.l, continuation);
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
                final TransparentActivity transparentActivity = this.k;
                SharedFlowImpl sharedFlowImpl = ((BudsActivityViewModel) transparentActivity.V.getValue()).B;
                final AdaptiveAlertDialog adaptiveAlertDialog = this.l;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.activity.TransparentActivity.onCreate.2.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        if (((BudsActivityViewModel.DialogType) obj2) == BudsActivityViewModel.DialogType.f) {
                            int i2 = TransparentActivity.d0;
                            transparentActivity.N(adaptiveAlertDialog);
                        }
                        return Unit.a;
                    }
                };
                this.j = 1;
                sharedFlowImpl.getClass();
                SharedFlowImpl.n(sharedFlowImpl, flowCollector, this);
                return coroutineSingletons;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AdaptiveAlertDialog adaptiveAlertDialog, Continuation continuation) {
            super(2, continuation);
            this.l = adaptiveAlertDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TransparentActivity.this.new AnonymousClass2(this.l, continuation);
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
                AdaptiveAlertDialog adaptiveAlertDialog = this.l;
                TransparentActivity transparentActivity = TransparentActivity.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(transparentActivity, adaptiveAlertDialog, null);
                this.j = 1;
                if (RepeatOnLifecycleKt.b(transparentActivity, anonymousClass1, this) == coroutineSingletons) {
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

    public static void P(View view) {
        if (view instanceof EditText) {
            try {
                TextKeyListener.clear(((EditText) view).getText());
                ((EditText) view).setKeyListener(null);
            } catch (Exception unused) {
            }
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.getClass();
                P(childAt);
            }
        }
    }

    public final void M(AdaptiveAlertDialog adaptiveAlertDialog) throws Throwable {
        Context contextCreateConfigurationContext;
        Throwable th;
        View viewInflate;
        Q();
        FrameLayout frameLayout = this.T;
        if (frameLayout == null) {
            Intrinsics.f("contentContainer");
            throw null;
        }
        frameLayout.removeAllViews();
        int i = getResources().getConfiguration().smallestScreenWidthDp;
        Integer num = adaptiveAlertDialog.d;
        String str = adaptiveAlertDialog.g;
        String str2 = adaptiveAlertDialog.f;
        String str3 = adaptiveAlertDialog.b;
        String str4 = adaptiveAlertDialog.a;
        if (num != null && num.intValue() == R.layout.dialog_ai_gesture && i >= 552 && i < 600) {
            Configuration configuration = new Configuration(getResources().getConfiguration());
            configuration.smallestScreenWidthDp = 600;
            contextCreateConfigurationContext = createConfigurationContext(configuration);
        } else {
            contextCreateConfigurationContext = this;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(contextCreateConfigurationContext);
        int i2 = 1;
        if (num != null) {
            int iIntValue = num.intValue();
            FrameLayout frameLayout2 = this.T;
            if (frameLayout2 == null) {
                Intrinsics.f("contentContainer");
                throw null;
            }
            viewInflate = layoutInflaterFrom.inflate(iIntValue, (ViewGroup) frameLayout2, false);
            Function1 function1 = adaptiveAlertDialog.e;
            if (function1 != null) {
                viewInflate.getClass();
                function1.i(viewInflate);
            }
            viewInflate.getClass();
            th = null;
        } else {
            boolean z = adaptiveAlertDialog.c;
            FrameLayout frameLayout3 = this.T;
            if (!z) {
                th = null;
                if (frameLayout3 == null) {
                    Intrinsics.f("contentContainer");
                    throw null;
                }
                viewInflate = layoutInflaterFrom.inflate(R.layout.dialog_standard_adaptive, (ViewGroup) frameLayout3, false);
                TextView textView = (TextView) viewInflate.findViewById(R.id.tv_title);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_sub_text);
                MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.btn_positive);
                MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.btn_negative);
                if (str4 == null) {
                    str4 = "";
                }
                textView.setText(str4);
                if (str3 == null) {
                    str3 = "";
                }
                textView2.setText(str3);
                if (str2 != null) {
                    materialButton.setText(str2);
                    materialButton.setOnClickListener(new ad(adaptiveAlertDialog, this, 3));
                } else {
                    materialButton.setVisibility(8);
                }
                if (str != null) {
                    materialButton2.setText(str);
                    materialButton2.setOnClickListener(new ad(adaptiveAlertDialog, this, 4));
                } else {
                    materialButton2.setVisibility(8);
                }
            } else {
                if (frameLayout3 == null) {
                    Intrinsics.f("contentContainer");
                    throw null;
                }
                int i3 = DialogWarningDualConnectionBinding.D;
                DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.a;
                DialogWarningDualConnectionBinding dialogWarningDualConnectionBinding = (DialogWarningDualConnectionBinding) ViewDataBinding.m(layoutInflaterFrom, R.layout.dialog_warning_dual_connection, frameLayout3, false, null);
                dialogWarningDualConnectionBinding.getClass();
                MaterialButton materialButton3 = dialogWarningDualConnectionBinding.z;
                MaterialButton materialButton4 = dialogWarningDualConnectionBinding.A;
                th = null;
                AppCompatTextView appCompatTextView = dialogWarningDualConnectionBinding.C;
                if (str4 == null) {
                    str4 = "";
                }
                appCompatTextView.setText(str4);
                AppCompatTextView appCompatTextView2 = dialogWarningDualConnectionBinding.B;
                if (str3 == null) {
                    str3 = "";
                }
                appCompatTextView2.setText(str3);
                if (str2 != null) {
                    materialButton4.setText(str2);
                    materialButton4.setOnClickListener(new ad(adaptiveAlertDialog, this, i2));
                } else {
                    materialButton4.setVisibility(8);
                }
                if (str != null) {
                    materialButton3.setText(str);
                    materialButton3.setOnClickListener(new ad(adaptiveAlertDialog, this, 2));
                } else {
                    materialButton3.setVisibility(8);
                }
                viewInflate = dialogWarningDualConnectionBinding.j;
                viewInflate.getClass();
            }
        }
        FrameLayout frameLayout4 = this.T;
        if (frameLayout4 == null) {
            Intrinsics.f("contentContainer");
            throw th;
        }
        frameLayout4.addView(viewInflate);
        FrameLayout frameLayout5 = this.T;
        if (frameLayout5 == null) {
            Intrinsics.f("contentContainer");
            throw th;
        }
        frameLayout5.setVisibility(0);
        FrameLayout frameLayout6 = this.U;
        if (frameLayout6 == null) {
            Intrinsics.f("rootContainer");
            throw th;
        }
        frameLayout6.setBackgroundColor(getColor(R.color.dynamic_scrim_heavy));
        if (num != null && num.intValue() == R.layout.dialog_rename_device_custom) {
            EditText editText = (EditText) viewInflate.findViewById(R.id.edittext);
            Q();
            this.c0 = new m0(this, 1);
            getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(this.c0);
            if (this.b0) {
                getWindow().setSoftInputMode(37);
                if (editText != null) {
                    editText.post(new q(this, 23, editText));
                }
            } else {
                getWindow().setSoftInputMode(35);
                if (editText != null) {
                    editText.clearFocus();
                }
                O();
            }
        }
        S((WindowStateManager.WindowState) H().h.getValue(), adaptiveAlertDialog.i);
    }

    public final void N(AdaptiveAlertDialog adaptiveAlertDialog) {
        if (this.Z) {
            return;
        }
        this.Z = true;
        O();
        Q();
        FrameLayout frameLayout = this.U;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(null);
        }
        FrameLayout frameLayout2 = this.T;
        if (frameLayout2 != null) {
            frameLayout2.removeAllViews();
        }
        try {
            FrameLayout frameLayout3 = this.U;
            if (frameLayout3 != null) {
                P(frameLayout3);
            }
        } catch (Exception unused) {
        }
        adaptiveAlertDialog.b();
    }

    public final void O() {
        try {
            View currentFocus = getCurrentFocus();
            if (currentFocus != null) {
                currentFocus.clearFocus();
            }
            Object systemService = getSystemService("input_method");
            View decorView = null;
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            View currentFocus2 = getCurrentFocus();
            if (currentFocus2 == null) {
                Window window = getWindow();
                if (window != null) {
                    decorView = window.getDecorView();
                }
            } else {
                decorView = currentFocus2;
            }
            if (decorView == null || inputMethodManager == null) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(decorView.getWindowToken(), 0);
        } catch (Exception unused) {
        }
    }

    public final void Q() {
        m0 m0Var = this.c0;
        if (m0Var != null) {
            try {
                getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(m0Var);
            } catch (Exception unused) {
            }
            this.c0 = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x012a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks, com.motorola.motobuds.ui.activity.TransparentActivity$ensureSheetLifecycleCallbacks$callbacks$1] */
    public final void R(String str, Bundle bundle) throws Throwable {
        Object failure;
        UpdateType updateType;
        FrameLayout frameLayout = this.T;
        DialogFragment sCBottomSheetFragment = null;
        sCBottomSheetFragment = null;
        sCBottomSheetFragment = null;
        sCBottomSheetFragment = null;
        sCBottomSheetFragment = null;
        sCBottomSheetFragment = null;
        sCBottomSheetFragment = null;
        sCBottomSheetFragment = null;
        if (frameLayout == null) {
            Intrinsics.f("contentContainer");
            throw null;
        }
        frameLayout.setVisibility(8);
        FrameLayout frameLayout2 = this.U;
        if (frameLayout2 == null) {
            Intrinsics.f("rootContainer");
            throw null;
        }
        frameLayout2.setBackgroundColor(getColor(android.R.color.transparent));
        String stringExtra = getIntent().getStringExtra("macAddress");
        ViewModelLazy viewModelLazy = this.W;
        if (stringExtra != null) {
            try {
                ((BudsDetailedInfoViewModel) viewModelLazy.getValue()).T(stringExtra);
            } catch (Exception unused) {
            }
        }
        String stringExtra2 = getIntent().getStringExtra("EXTRA_MODEL_ID");
        if (stringExtra2 != null) {
            ((BudsDetailedInfoViewModel) viewModelLazy.getValue()).n1.e(stringExtra2);
        }
        if (this.Y == null) {
            ?? r0 = new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.motorola.motobuds.ui.activity.TransparentActivity$ensureSheetLifecycleCallbacks$callbacks$1
                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void a(FragmentManager fragmentManager, Fragment fragment) {
                    fragment.getClass();
                    TransparentActivity transparentActivity = this.a;
                    if (fragment != transparentActivity.X) {
                        return;
                    }
                    transparentActivity.X = null;
                    if (transparentActivity.isChangingConfigurations()) {
                        return;
                    }
                    transparentActivity.finish();
                    transparentActivity.overridePendingTransition(0, 0);
                }

                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void b(FragmentManager fragmentManager, Fragment fragment) {
                    fragment.getClass();
                    TransparentActivity transparentActivity = this.a;
                    if (fragment == transparentActivity.X && (fragment instanceof DialogFragment)) {
                        DialogFragment dialogFragment = (DialogFragment) fragment;
                        Dialog dialog = dialogFragment.s0;
                        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? (BottomSheetDialog) dialog : null;
                        if (bottomSheetDialog != null) {
                            Utils.a(bottomSheetDialog, fragment instanceof SupportedBudsBottomSheetFragment);
                        }
                        Dialog dialog2 = dialogFragment.s0;
                        if (dialog2 != null) {
                            dialog2.setOnDismissListener(new ia(2, transparentActivity));
                        }
                    }
                }
            };
            this.Y = r0;
            y().c0(r0);
        }
        if (bundle != null) {
            Fragment fragmentH = y().H(str);
            DialogFragment dialogFragment = fragmentH instanceof DialogFragment ? (DialogFragment) fragmentH : null;
            if (dialogFragment != null) {
                this.X = dialogFragment;
                return;
            }
        }
        DialogFragment dialogFragment2 = this.X;
        if (dialogFragment2 != null) {
            dialogFragment2.n0();
        }
        this.X = null;
        switch (str.hashCode()) {
            case -1428044322:
                if (str.equals("SHEET_TYPE_GESTURE_SETTINGS")) {
                    GestureSettingsDialog gestureSettingsDialog = new GestureSettingsDialog();
                    gestureSettingsDialog.h0(getIntent().getExtras());
                    sCBottomSheetFragment = gestureSettingsDialog;
                }
                break;
            case -752226860:
                if (str.equals("SHEET_TYPE_UPDATE_DETECTION")) {
                    String stringExtra3 = getIntent().getStringExtra("EXTRA_UPDATE_TYPE");
                    if (stringExtra3 != null) {
                        try {
                            failure = UpdateType.valueOf(stringExtra3);
                        } catch (Throwable th) {
                            failure = new Result.Failure(th);
                        }
                        updateType = (UpdateType) (failure instanceof Result.Failure ? null : failure);
                        if (updateType == null) {
                            updateType = UpdateType.f;
                        }
                    } else {
                        updateType = UpdateType.f;
                    }
                    String stringExtra4 = getIntent().getStringExtra("EXTRA_VERSION_CODE");
                    if (stringExtra4 == null) {
                        stringExtra4 = "";
                    }
                    UpdateDetectionBottomSheetFragment updateDetectionBottomSheetFragment = new UpdateDetectionBottomSheetFragment();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("arg_version_code", stringExtra4);
                    bundle2.putString("arg_update_type", updateType.name());
                    updateDetectionBottomSheetFragment.h0(bundle2);
                    sCBottomSheetFragment = updateDetectionBottomSheetFragment;
                }
                break;
            case -618157048:
                if (str.equals("SHEET_TYPE_GESTURE_NOD")) {
                    GestureNodBottomSheetFragment gestureNodBottomSheetFragment = new GestureNodBottomSheetFragment();
                    gestureNodBottomSheetFragment.h0(getIntent().getExtras());
                    sCBottomSheetFragment = gestureNodBottomSheetFragment;
                }
                break;
            case -402178321:
                if (str.equals("SHEET_TYPE_SMART_CONNECT")) {
                    sCBottomSheetFragment = new SCBottomSheetFragment();
                }
                break;
            case -89607542:
                if (str.equals("SHEET_TYPE_USER_APP_RATING")) {
                    sCBottomSheetFragment = new UserAppRatingBottomSheetFragment();
                }
                break;
            case 1317203416:
                if (str.equals("SHEET_TYPE_SUPPORTED_BUDS")) {
                    sCBottomSheetFragment = new SupportedBudsBottomSheetFragment();
                }
                break;
            case 1564468163:
                if (str.equals("SHEET_TYPE_TUTORIAL")) {
                    TutorialBottomSheetFragment tutorialBottomSheetFragment = new TutorialBottomSheetFragment();
                    String stringExtra5 = getIntent().getStringExtra("EXTRA_GESTURE_TYPE");
                    if (stringExtra5 == null) {
                        stringExtra5 = tutorialBottomSheetFragment.M0;
                    }
                    stringExtra5.getClass();
                    tutorialBottomSheetFragment.K0 = stringExtra5;
                    tutorialBottomSheetFragment.h0(getIntent().getExtras());
                    sCBottomSheetFragment = tutorialBottomSheetFragment;
                }
                break;
        }
        if (sCBottomSheetFragment == null) {
            finish();
            overridePendingTransition(0, 0);
        } else {
            this.X = sCBottomSheetFragment;
            sCBottomSheetFragment.s0(y(), str);
        }
    }

    public final void S(WindowStateManager.WindowState windowState, boolean z) {
        Set set = Utils.a;
        boolean z2 = windowState.o && !Utils.o(this);
        FrameLayout frameLayout = this.T;
        if (frameLayout == null) {
            Intrinsics.f("contentContainer");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.getClass();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (z2) {
            layoutParams2.gravity = 81;
            layoutParams2.width = getResources().getDimensionPixelSize(R.dimen.dialog_width);
            layoutParams2.height = -2;
            layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bottom_padding_bottom_sheet_adaptive);
        } else {
            layoutParams2.gravity = z ? 81 : 17;
            layoutParams2.width = -1;
            layoutParams2.height = -2;
            layoutParams2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.margin_24dp));
            layoutParams2.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.margin_24dp));
            layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dialog_padding);
        }
        FrameLayout frameLayout2 = this.T;
        if (frameLayout2 == null) {
            Intrinsics.f("contentContainer");
            throw null;
        }
        frameLayout2.setLayoutParams(layoutParams2);
        FrameLayout frameLayout3 = this.T;
        if (frameLayout3 == null) {
            Intrinsics.f("contentContainer");
            throw null;
        }
        frameLayout3.setBackgroundResource(R.drawable.bg_dialog_adaptive);
        FrameLayout frameLayout4 = this.T;
        if (frameLayout4 == null) {
            Intrinsics.f("contentContainer");
            throw null;
        }
        frameLayout4.setVisibility(0);
        FrameLayout frameLayout5 = this.U;
        if (frameLayout5 != null) {
            frameLayout5.setBackgroundColor(getColor(R.color.dynamic_scrim_heavy));
        } else {
            Intrinsics.f("rootContainer");
            throw null;
        }
    }

    @Override // com.motorola.motobuds.ui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        if (configuration.smallestScreenWidthDp != this.a0) {
            recreate();
        }
    }

    @Override // com.motorola.motobuds.ui.activity.Hilt_TransparentActivity, com.motorola.motobuds.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        this.b0 = bundle != null ? bundle.getBoolean("key_was_keyboard_open") : true;
        setContentView(R.layout.activity_transparent);
        int i = 0;
        BaseActivity.G(this, false);
        this.a0 = getResources().getConfiguration().smallestScreenWidthDp;
        overridePendingTransition(0, 0);
        View viewFindViewById = findViewById(R.id.root_container);
        viewFindViewById.getClass();
        this.U = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.content_container);
        viewFindViewById2.getClass();
        this.T = (FrameLayout) viewFindViewById2;
        String stringExtra = getIntent().getStringExtra("EXTRA_SHEET_TYPE");
        if (stringExtra != null) {
            R(stringExtra, bundle);
            return;
        }
        AdaptiveDialogManager.b = new WeakReference(this);
        AdaptiveAlertDialog adaptiveAlertDialogA = AdaptiveDialogManager.a();
        if (adaptiveAlertDialogA == null) {
            finish();
            return;
        }
        this.S = adaptiveAlertDialogA.i;
        BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new AnonymousClass1(null), 3);
        BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new AnonymousClass2(adaptiveAlertDialogA, null), 3);
        M(adaptiveAlertDialogA);
        getH().a(this, new OnBackPressedCallback() { // from class: com.motorola.motobuds.ui.activity.TransparentActivity.onCreate.3
            @Override // androidx.activity.OnBackPressedCallback
            public final void e() {
                AdaptiveAlertDialog adaptiveAlertDialogA2 = AdaptiveDialogManager.a();
                TransparentActivity transparentActivity = TransparentActivity.this;
                if (adaptiveAlertDialogA2 == null) {
                    transparentActivity.finish();
                } else if (adaptiveAlertDialogA2.h) {
                    int i2 = TransparentActivity.d0;
                    transparentActivity.N(adaptiveAlertDialogA2);
                }
            }
        });
        FrameLayout frameLayout = this.U;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new ad(adaptiveAlertDialogA, this, i));
        } else {
            Intrinsics.f("rootContainer");
            throw null;
        }
    }

    @Override // com.motorola.motobuds.ui.activity.Hilt_TransparentActivity, com.motorola.motobuds.ui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Dialog dialog;
        AdaptiveAlertDialog adaptiveAlertDialogA;
        Function0 function0;
        if (getIntent().getStringExtra("EXTRA_SHEET_TYPE") == null) {
            if (!isChangingConfigurations()) {
                if (!this.Z && (adaptiveAlertDialogA = AdaptiveDialogManager.a()) != null && (function0 = adaptiveAlertDialogA.l) != null) {
                    function0.invoke();
                }
                AdaptiveAlertDialog adaptiveAlertDialogA2 = AdaptiveDialogManager.a();
                if (adaptiveAlertDialogA2 != null) {
                    adaptiveAlertDialogA2.a();
                }
                AdaptiveDialogManager.a = null;
            }
            AdaptiveDialogManager.b = null;
        }
        O();
        try {
            FrameLayout frameLayout = this.U;
            if (frameLayout != null) {
                P(frameLayout);
            }
        } catch (Exception unused) {
        }
        FrameLayout frameLayout2 = this.T;
        if (frameLayout2 != null) {
            frameLayout2.removeAllViews();
        }
        FrameLayout frameLayout3 = this.U;
        if (frameLayout3 != null) {
            frameLayout3.setOnClickListener(null);
        }
        TransparentActivity$ensureSheetLifecycleCallbacks$callbacks$1 transparentActivity$ensureSheetLifecycleCallbacks$callbacks$1 = this.Y;
        if (transparentActivity$ensureSheetLifecycleCallbacks$callbacks$1 != null) {
            y().s0(transparentActivity$ensureSheetLifecycleCallbacks$callbacks$1);
            this.Y = null;
        }
        try {
            DialogFragment dialogFragment = this.X;
            if (dialogFragment != null && (dialog = dialogFragment.s0) != null) {
                dialog.setOnDismissListener(null);
            }
        } catch (Exception unused2) {
        }
        Q();
        this.X = null;
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) throws Throwable {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        String stringExtra = intent.getStringExtra("EXTRA_SHEET_TYPE");
        if (stringExtra != null) {
            R(stringExtra, null);
            return;
        }
        AdaptiveAlertDialog adaptiveAlertDialogA = AdaptiveDialogManager.a();
        if (adaptiveAlertDialogA != null) {
            this.Z = false;
            this.S = adaptiveAlertDialogA.i;
            M(adaptiveAlertDialogA);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        Rect rect = new Rect();
        getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int height = getWindow().getDecorView().getRootView().getHeight();
        double d = height - rect.bottom;
        double d2 = ((double) height) * 0.15d;
        boolean z = true;
        if (d <= d2) {
            try {
                WindowInsetsCompat windowInsetsCompatK = ViewCompat.k(getWindow().getDecorView());
                if (windowInsetsCompatK == null || !windowInsetsCompatK.o(8)) {
                    z = false;
                }
            } catch (Exception unused) {
            }
        }
        bundle.putBoolean("key_was_keyboard_open", z);
    }
}
