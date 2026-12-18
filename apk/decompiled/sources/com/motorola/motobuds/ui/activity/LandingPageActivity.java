package com.motorola.motobuds.ui.activity;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.UserManager;
import android.text.Editable;
import android.text.Spannable;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.Patterns;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.SystemBarStyle;
import androidx.activity.result.ActivityResultRegistry$register$2;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.cn.cta.ctadialog.MotoCtaDialog;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.databinding.ActivityLandingPageBinding;
import com.motorola.motobuds.databinding.LayoutAppPermissionBinding;
import com.motorola.motobuds.databinding.NpsSurveyLayoutBinding;
import com.motorola.motobuds.databinding.UserConsentLayoutBinding;
import com.motorola.motobuds.databinding.UserNoticeScreenLayoutBinding;
import com.motorola.motobuds.layouts.AcrylicOutlineDrawable;
import com.motorola.motobuds.metrics.MetricsUtils;
import com.motorola.motobuds.moto.ai.MotoAICheckService;
import com.motorola.motobuds.ui.activity.LandingPageActivity;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.LandingPageViewModel;
import com.motorola.motobuds.widget.WidgetUtil;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.d8;
import defpackage.da;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import defpackage.l;
import defpackage.l8;
import defpackage.m8;
import defpackage.o8;
import defpackage.u7;
import defpackage.u8;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/activity/LandingPageActivity;", "Lcom/motorola/motobuds/ui/activity/BaseActivity;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class LandingPageActivity extends Hilt_LandingPageActivity {
    public static final String c0;
    public ActivityLandingPageBinding S;
    public MotoBudsPreferencesManager T;
    public PermissionUtils U;
    public final ViewModelLazy V = new ViewModelLazy(Reflection.a(LandingPageViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.LandingPageActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.LandingPageActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.LandingPageActivity$special$$inlined$viewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public AlertDialog W;
    public String[] X;
    public ActivityResultRegistry$register$2 Y;
    public MotoCtaDialog Z;
    public boolean a0;
    public int b0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/motorola/motobuds/ui/activity/LandingPageActivity$Companion;", "", "", "TAG", "Ljava/lang/String;", "PACKAGE", "TERMS_N_COND_URL", "", "isFadeInPlayedStatic", "Z", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LandingPageViewModel.DialogType.values().length];
            try {
                LandingPageViewModel.DialogType dialogType = LandingPageViewModel.DialogType.f;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                LandingPageViewModel.DialogType dialogType2 = LandingPageViewModel.DialogType.f;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.LandingPageActivity$onCreate$8, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.activity.LandingPageActivity$onCreate$8", f = "LandingPageActivity.kt", l = {319}, m = "invokeSuspend", v = 2)
    final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;

        /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.LandingPageActivity$onCreate$8$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.ui.activity.LandingPageActivity$onCreate$8$1", f = "LandingPageActivity.kt", l = {320}, m = "invokeSuspend", v = 2)
        final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int j;
            public final /* synthetic */ LandingPageActivity k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(LandingPageActivity landingPageActivity, Continuation continuation) {
                super(2, continuation);
                this.k = landingPageActivity;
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
                if (i == 0) {
                    ResultKt.b(obj);
                    final LandingPageActivity landingPageActivity = this.k;
                    StateFlow stateFlow = landingPageActivity.H().h;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.activity.LandingPageActivity.onCreate.8.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            WindowStateManager.WindowState windowState = (WindowStateManager.WindowState) obj2;
                            LandingPageActivity landingPageActivity2 = landingPageActivity;
                            ActivityLandingPageBinding activityLandingPageBinding = landingPageActivity2.S;
                            if (activityLandingPageBinding == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            ConstraintLayout constraintLayout = activityLandingPageBinding.z.B;
                            constraintLayout.getClass();
                            if (constraintLayout.getVisibility() == 0) {
                                landingPageActivity2.M(windowState);
                            } else {
                                landingPageActivity2.n0(windowState);
                            }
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

        public AnonymousClass8(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LandingPageActivity.this.new AnonymousClass8(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                Lifecycle.State state = Lifecycle.State.f;
                LandingPageActivity landingPageActivity = LandingPageActivity.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(landingPageActivity, null);
                this.j = 1;
                if (RepeatOnLifecycleKt.b(landingPageActivity, anonymousClass1, this) == coroutineSingletons) {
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
        c0 = Logger.Companion.a();
    }

    public LandingPageActivity() {
        new Handler(Looper.getMainLooper());
    }

    public static void N(View view, Integer num) {
        final int dimensionPixelSize;
        if (num != null) {
            dimensionPixelSize = view.getResources().getDimensionPixelSize(num.intValue());
        } else {
            dimensionPixelSize = 0;
        }
        ViewCompat.E(view, new OnApplyWindowInsetsListener() { // from class: p8
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat g(View view2, WindowInsetsCompat windowInsetsCompat) {
                String str = LandingPageActivity.c0;
                view2.getClass();
                int i = windowInsetsCompat.e(1).b;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return null;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = i + dimensionPixelSize;
                view2.setLayoutParams(marginLayoutParams);
                return windowInsetsCompat;
            }
        });
    }

    public static int S(String str) {
        int iZ = StringsKt.z(str, ".", 0, false, 6);
        return iZ == -1 ? StringsKt.z(str, "。", 0, false, 6) + 1 : iZ + 2;
    }

    public final void M(WindowStateManager.WindowState windowState) {
        int i;
        int i2;
        int i3;
        int i4;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        ConstraintSet constraintSet;
        int i5;
        Set set = Utils.a;
        if (Utils.m(this)) {
            boolean zM = Utils.m(this);
            boolean z = windowState.m;
            boolean zA = DisplayUtil.a(this);
            boolean zO = Utils.o(this);
            boolean zV = Utils.v(this);
            boolean z2 = (!zM || windowState.o || zO) ? false : true;
            E(z2);
            StringBuilder sb = new StringBuilder("adjustLayoutForFoldable: isBigScreenFoldable=");
            sb.append(zA);
            sb.append(", isParker=");
            e3.C(sb, zV, ", isGenericFlip=", zO, ", isDeviceFolded=");
            sb.append(z2);
            sb.append(", isFoldable=");
            sb.append(zM);
            String string = sb.toString();
            String str = c0;
            Log.d(str, string);
            boolean z3 = zA && !zV;
            boolean z4 = !z2 && z && zV;
            boolean z5 = (z2 || z || (!zV && !zO)) ? false : true;
            boolean z6 = z2 && zV;
            ActivityLandingPageBinding activityLandingPageBinding = this.S;
            if (activityLandingPageBinding == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            AppCompatImageView appCompatImageView = activityLandingPageBinding.z.C;
            appCompatImageView.getClass();
            ActivityLandingPageBinding activityLandingPageBinding2 = this.S;
            if (activityLandingPageBinding2 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            View view = activityLandingPageBinding2.z.G;
            view.getClass();
            ActivityLandingPageBinding activityLandingPageBinding3 = this.S;
            if (activityLandingPageBinding3 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            View view2 = activityLandingPageBinding3.z.D;
            view2.getClass();
            ActivityLandingPageBinding activityLandingPageBinding4 = this.S;
            if (activityLandingPageBinding4 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            ConstraintLayout constraintLayout = activityLandingPageBinding4.z.B;
            constraintLayout.getClass();
            ActivityLandingPageBinding activityLandingPageBinding5 = this.S;
            if (activityLandingPageBinding5 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            ConstraintLayout constraintLayout2 = activityLandingPageBinding5.z.K;
            constraintLayout2.getClass();
            ActivityLandingPageBinding activityLandingPageBinding6 = this.S;
            if (activityLandingPageBinding6 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            NestedScrollView nestedScrollView = activityLandingPageBinding6.z.A;
            nestedScrollView.getClass();
            ActivityLandingPageBinding activityLandingPageBinding7 = this.S;
            if (activityLandingPageBinding7 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            boolean z7 = z5;
            AppCompatImageView appCompatImageView2 = activityLandingPageBinding7.z.H;
            appCompatImageView2.getClass();
            ActivityLandingPageBinding activityLandingPageBinding8 = this.S;
            if (activityLandingPageBinding8 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            AppCompatTextView appCompatTextView = activityLandingPageBinding8.z.F;
            appCompatTextView.getClass();
            ActivityLandingPageBinding activityLandingPageBinding9 = this.S;
            if (activityLandingPageBinding9 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            boolean z8 = z3;
            AppCompatTextView appCompatTextView2 = activityLandingPageBinding9.z.E;
            appCompatTextView2.getClass();
            ActivityLandingPageBinding activityLandingPageBinding10 = this.S;
            if (activityLandingPageBinding10 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            MaterialCardView materialCardView = activityLandingPageBinding10.z.I;
            materialCardView.getClass();
            nestedScrollView.setFillViewport(true);
            try {
                appCompatTextView.setTypeface(ResourcesCompat.d(this, R.font.motosansapp_regular));
            } catch (Exception e) {
                Log.e(str, "Failed to apply motosansapp_regular typeface in adjustLayoutForFoldable: " + e.getMessage());
            }
            nestedScrollView.scrollTo(0, 0);
            nestedScrollView.setFitsSystemWindows(false);
            nestedScrollView.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
            if (layoutParams == null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            layoutParams.height = -2;
            constraintLayout2.setLayoutParams(layoutParams);
            constraintLayout2.setPadding(0, 0, 0, (DisplayUtil.c(this) && (z4 || z8)) ? getResources().getDimensionPixelSize(R.dimen.size_48dp) : 0);
            if (z8) {
                constraintLayout.setBackgroundColor(-16777216);
                appCompatImageView.setVisibility(0);
                appCompatImageView.setImageResource(R.drawable.vdl_onboard_img);
                appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                ViewGroup.LayoutParams layoutParams2 = appCompatImageView.getLayoutParams();
                if (layoutParams2 == null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                if (layoutParams2.width == 0 && layoutParams2.height == 0) {
                    i5 = 0;
                } else {
                    i5 = 0;
                    layoutParams2.width = 0;
                    layoutParams2.height = 0;
                }
                appCompatImageView.setLayoutParams(layoutParams2);
                view.setVisibility(8);
                view2.setVisibility(i5);
            } else if (z4) {
                constraintLayout.setBackgroundColor(ContextCompat.c(this, R.color.parker_surface_dark));
                appCompatImageView.setVisibility(0);
                appCompatImageView.setImageResource(R.drawable.parker_landscape);
                appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                ViewGroup.LayoutParams layoutParams3 = appCompatImageView.getLayoutParams();
                if (layoutParams3 == null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                if (layoutParams3.width == 0 && layoutParams3.height == 0) {
                    i4 = 0;
                } else {
                    i4 = 0;
                    layoutParams3.width = 0;
                    layoutParams3.height = 0;
                }
                appCompatImageView.setLayoutParams(layoutParams3);
                view.setVisibility(i4);
                view.setBackgroundResource(R.drawable.bg_gradient_overlay_parker_landscape);
                view2.setVisibility(8);
            } else if (z7) {
                constraintLayout.setBackgroundColor(-16777216);
                appCompatImageView.setVisibility(0);
                appCompatImageView.setImageResource(R.drawable.vdl_onboard_img);
                appCompatImageView.setScaleType(zO ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_CENTER);
                ViewGroup.LayoutParams layoutParams4 = appCompatImageView.getLayoutParams();
                if (layoutParams4 == null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                if (layoutParams4.width == 0 && layoutParams4.height == 0) {
                    i3 = 0;
                } else {
                    i3 = 0;
                    layoutParams4.width = 0;
                    layoutParams4.height = 0;
                }
                appCompatImageView.setLayoutParams(layoutParams4);
                view.setVisibility(8);
                view2.setVisibility(i3);
            } else if (z6) {
                constraintLayout.setBackgroundColor(-16777216);
                appCompatImageView.setVisibility(0);
                appCompatImageView.setImageResource(R.drawable.parker_close_state);
                appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                ViewGroup.LayoutParams layoutParams5 = appCompatImageView.getLayoutParams();
                if (layoutParams5 == null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                if (layoutParams5.width == 0 && layoutParams5.height == 0) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    layoutParams5.width = 0;
                    layoutParams5.height = 0;
                }
                appCompatImageView.setLayoutParams(layoutParams5);
                view.setVisibility(8);
                view2.setVisibility(i2);
            } else {
                constraintLayout.setBackgroundColor(-16777216);
                Log.d(str, "adjustLayoutForFoldable: horizon fold ");
                appCompatImageView.setVisibility(0);
                appCompatImageView.setImageResource(R.drawable.landing_page_image);
                appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                ViewGroup.LayoutParams layoutParams6 = appCompatImageView.getLayoutParams();
                if (layoutParams6 == null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                if (layoutParams6.width == 0 && layoutParams6.height == 0) {
                    i = 0;
                } else {
                    i = 0;
                    layoutParams6.width = 0;
                    layoutParams6.height = 0;
                }
                appCompatImageView.setLayoutParams(layoutParams6);
                view.setVisibility(8);
                view2.setVisibility(i);
            }
            ConstraintSet constraintSet2 = new ConstraintSet();
            constraintSet2.d(constraintLayout);
            constraintSet2.f(nestedScrollView.getId(), 6, 0, 6, 0);
            constraintSet2.f(nestedScrollView.getId(), 7, 0, 7, 0);
            constraintSet2.f(nestedScrollView.getId(), 3, 0, 3, 0);
            constraintSet2.f(nestedScrollView.getId(), 4, 0, 4, 0);
            constraintSet2.i(nestedScrollView.getId(), 0);
            constraintSet2.g(nestedScrollView.getId(), 0);
            constraintSet2.q(nestedScrollView.getId(), 6, 0);
            constraintSet2.q(nestedScrollView.getId(), 7, 0);
            if (view2.getVisibility() == 0) {
                constraintSet2.f(appCompatImageView.getId(), 6, 0, 6, 0);
                constraintSet2.f(appCompatImageView.getId(), 7, 0, 7, 0);
                constraintSet2.f(appCompatImageView.getId(), 3, 0, 3, 0);
                constraintSet2.i(appCompatImageView.getId(), 0);
                if (!zM || zO) {
                    StringBuilder sb2 = new StringBuilder("adjustLayoutForFoldable: horizon fold ");
                    sb2.append(!zM);
                    sb2.append(" || ");
                    sb2.append(zO);
                    Log.d(str, sb2.toString());
                    constraintSet2.f(appCompatImageView.getId(), 4, 0, 4, 0);
                    constraintSet2.g(appCompatImageView.getId(), 0);
                } else {
                    constraintSet2.c(appCompatImageView.getId(), 4);
                    constraintSet2.g(appCompatImageView.getId(), -2);
                }
            } else if (view.getVisibility() == 0) {
                constraintSet2.c(appCompatImageView.getId(), 6);
                constraintSet2.f(appCompatImageView.getId(), 7, 0, 7, 0);
                constraintSet2.f(appCompatImageView.getId(), 3, 0, 3, 0);
                constraintSet2.f(appCompatImageView.getId(), 4, 0, 4, 0);
                constraintSet2.i(appCompatImageView.getId(), -2);
                constraintSet2.g(appCompatImageView.getId(), 0);
            } else {
                constraintSet2.f(appCompatImageView.getId(), 6, 0, 6, 0);
                constraintSet2.f(appCompatImageView.getId(), 7, 0, 7, 0);
                constraintSet2.f(appCompatImageView.getId(), 3, 0, 3, 0);
                constraintSet2.f(appCompatImageView.getId(), 4, 0, 4, 0);
                constraintSet2.i(appCompatImageView.getId(), 0);
                constraintSet2.g(appCompatImageView.getId(), 0);
            }
            if (z7 && zV) {
                constraintSet2.f(view2.getId(), 6, 0, 6, 0);
                constraintSet2.f(view2.getId(), 7, 0, 7, 0);
                constraintSet2.f(view2.getId(), 3, 0, 3, 0);
                constraintSet2.f(view2.getId(), 4, 0, 4, 0);
                constraintSet2.i(view2.getId(), 0);
                constraintSet2.g(view2.getId(), 0);
                constraintSet2.l(view2.getId()).d.e0 = 0.8f;
                constraintSet2.r(view2.getId(), 1.0f);
            }
            constraintSet2.a(constraintLayout);
            ConstraintSet constraintSet3 = new ConstraintSet();
            constraintSet3.d(constraintLayout2);
            int i6 = this.b0;
            if (i6 <= 0) {
                WindowInsets rootWindowInsets = getWindow().getDecorView().getRootWindowInsets();
                Insets insets = rootWindowInsets != null ? rootWindowInsets.getInsets(WindowInsets.Type.navigationBars()) : null;
                if (insets == null || (i6 = insets.bottom) <= 0) {
                    i6 = 0;
                } else {
                    this.b0 = i6;
                }
            }
            if (z4) {
                dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.parker_landscape_button_bottom_margin);
            } else {
                if (z6) {
                    dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.margin_24dp);
                } else {
                    dimensionPixelSize = (z7 || z8) ? getResources().getDimensionPixelSize(R.dimen.margin_16dp) : getResources().getDimensionPixelSize(R.dimen.size_48dp);
                }
                dimensionPixelSize2 = dimensionPixelSize + i6;
            }
            int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.landing_page_start_margin);
            int dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.landing_page_text_end_margin);
            int dimensionPixelSize5 = getResources().getDimensionPixelSize(R.dimen.landing_page_button_end_margin);
            constraintSet3.f(appCompatImageView2.getId(), 6, 0, 6, dimensionPixelSize3);
            constraintSet3.c(appCompatImageView2.getId(), 7);
            constraintSet3.i(appCompatImageView2.getId(), -2);
            constraintSet3.q(appCompatImageView2.getId(), 6, dimensionPixelSize3);
            constraintSet3.q(appCompatImageView2.getId(), 7, 0);
            constraintSet3.f(appCompatTextView.getId(), 6, 0, 6, dimensionPixelSize3);
            constraintSet3.f(appCompatTextView.getId(), 7, 0, 7, dimensionPixelSize4);
            constraintSet3.i(appCompatTextView.getId(), 0);
            constraintSet3.q(appCompatTextView.getId(), 6, dimensionPixelSize3);
            constraintSet3.q(appCompatTextView.getId(), 7, dimensionPixelSize4);
            constraintSet3.f(appCompatTextView2.getId(), 6, 0, 6, dimensionPixelSize3);
            constraintSet3.f(appCompatTextView2.getId(), 7, 0, 7, dimensionPixelSize4);
            constraintSet3.i(appCompatTextView2.getId(), 0);
            constraintSet3.q(appCompatTextView2.getId(), 6, dimensionPixelSize3);
            constraintSet3.q(appCompatTextView2.getId(), 7, dimensionPixelSize4);
            constraintSet3.f(materialCardView.getId(), 6, 0, 6, dimensionPixelSize3);
            constraintSet3.f(materialCardView.getId(), 7, 0, 7, dimensionPixelSize5);
            constraintSet3.i(materialCardView.getId(), 0);
            constraintSet3.q(materialCardView.getId(), 6, dimensionPixelSize3);
            constraintSet3.q(materialCardView.getId(), 7, dimensionPixelSize5);
            constraintSet3.c(appCompatImageView2.getId(), 3);
            constraintSet3.c(appCompatImageView2.getId(), 4);
            constraintSet3.c(appCompatTextView.getId(), 3);
            constraintSet3.c(appCompatTextView.getId(), 4);
            constraintSet3.c(appCompatTextView2.getId(), 3);
            constraintSet3.c(appCompatTextView2.getId(), 4);
            constraintSet3.c(materialCardView.getId(), 3);
            constraintSet3.c(materialCardView.getId(), 4);
            int iApplyDimension = (int) TypedValue.applyDimension(1, 42.0f, getResources().getDisplayMetrics());
            int iApplyDimension2 = (int) TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics());
            int iApplyDimension3 = (int) TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics());
            int iApplyDimension4 = (int) TypedValue.applyDimension(1, 32.0f, getResources().getDisplayMetrics());
            constraintSet3.f(appCompatImageView2.getId(), 3, 0, 3, iApplyDimension);
            constraintSet3.f(appCompatImageView2.getId(), 4, appCompatTextView.getId(), 3, iApplyDimension2);
            constraintSet3.l(appCompatImageView2.getId()).d.W = 2;
            constraintSet3.r(appCompatImageView2.getId(), 1.0f);
            constraintSet3.f(appCompatTextView.getId(), 3, appCompatImageView2.getId(), 4, 0);
            constraintSet3.f(appCompatTextView.getId(), 4, appCompatTextView2.getId(), 3, iApplyDimension3);
            constraintSet3.f(appCompatTextView2.getId(), 3, appCompatTextView.getId(), 4, 0);
            constraintSet3.f(appCompatTextView2.getId(), 4, materialCardView.getId(), 3, iApplyDimension4);
            constraintSet3.f(materialCardView.getId(), 3, appCompatTextView2.getId(), 4, 0);
            constraintSet3.f(materialCardView.getId(), 4, 0, 4, dimensionPixelSize2);
            if (z8) {
                int dimensionPixelSize6 = getResources().getConfiguration().smallestScreenWidthDp < 550 ? getResources().getDimensionPixelSize(R.dimen.size_32dp) : getResources().getDimensionPixelSize(R.dimen.size_64dp);
                int iApplyDimension5 = (int) TypedValue.applyDimension(1, 420.0f, getResources().getDisplayMetrics());
                int iApplyDimension6 = (int) TypedValue.applyDimension(1, 48.0f, getResources().getDisplayMetrics());
                constraintSet3.f(appCompatImageView2.getId(), 6, 0, 6, dimensionPixelSize6);
                constraintSet3.c(appCompatImageView2.getId(), 7);
                constraintSet3.i(appCompatImageView2.getId(), -2);
                constraintSet3.q(appCompatImageView2.getId(), 6, dimensionPixelSize6);
                constraintSet3.q(appCompatImageView2.getId(), 7, 0);
                constraintSet3.f(appCompatTextView.getId(), 6, 0, 6, dimensionPixelSize6);
                constraintSet3.c(appCompatTextView.getId(), 7);
                constraintSet3.i(appCompatTextView.getId(), iApplyDimension5);
                constraintSet3.q(appCompatTextView.getId(), 6, dimensionPixelSize6);
                constraintSet3.q(appCompatTextView.getId(), 7, 0);
                constraintSet3.f(appCompatTextView2.getId(), 6, 0, 6, dimensionPixelSize6);
                constraintSet3.f(appCompatTextView2.getId(), 7, materialCardView.getId(), 6, dimensionPixelSize6);
                constraintSet3.l(appCompatTextView2.getId()).d.w = 0.0f;
                constraintSet3.i(appCompatTextView2.getId(), 0);
                constraintSet3.l(appCompatTextView2.getId()).d.Z = iApplyDimension5;
                constraintSet3.q(appCompatTextView2.getId(), 6, dimensionPixelSize6);
                constraintSet3.q(appCompatTextView2.getId(), 7, dimensionPixelSize6);
                constraintSet3.f(materialCardView.getId(), 7, 0, 7, dimensionPixelSize6);
                constraintSet3.c(materialCardView.getId(), 6);
                constraintSet3.i(materialCardView.getId(), -2);
                constraintSet3.q(materialCardView.getId(), 6, 0);
                constraintSet3.q(materialCardView.getId(), 7, dimensionPixelSize6);
                ViewGroup.LayoutParams layoutParams7 = materialCardView.getLayoutParams();
                if (layoutParams7 == null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                layoutParams7.width = -2;
                materialCardView.setLayoutParams(layoutParams7);
                constraintSet3.c(appCompatImageView2.getId(), 3);
                constraintSet3.c(appCompatImageView2.getId(), 4);
                constraintSet3.c(appCompatTextView.getId(), 3);
                constraintSet3.c(appCompatTextView.getId(), 4);
                constraintSet3.c(appCompatTextView2.getId(), 3);
                constraintSet3.c(appCompatTextView2.getId(), 4);
                constraintSet3.c(materialCardView.getId(), 3);
                constraintSet3.c(materialCardView.getId(), 4);
                constraintSet3.f(appCompatImageView2.getId(), 3, 0, 3, iApplyDimension);
                constraintSet3.f(appCompatImageView2.getId(), 4, appCompatTextView.getId(), 3, iApplyDimension6);
                constraintSet3.l(appCompatImageView2.getId()).d.W = 2;
                constraintSet3.r(appCompatImageView2.getId(), 1.0f);
                constraintSet3.f(appCompatTextView.getId(), 3, appCompatImageView2.getId(), 4, 0);
                constraintSet3.f(appCompatTextView.getId(), 4, appCompatTextView2.getId(), 3, iApplyDimension3);
                constraintSet3.f(appCompatTextView2.getId(), 3, appCompatTextView.getId(), 4, 0);
                constraintSet3.f(appCompatTextView2.getId(), 4, 0, 4, dimensionPixelSize2);
                constraintSet = constraintSet3;
                constraintSet.r(appCompatTextView2.getId(), 1.0f);
                constraintSet3.f(materialCardView.getId(), 3, appCompatTextView.getId(), 4, 0);
                constraintSet3.f(materialCardView.getId(), 4, 0, 4, dimensionPixelSize2);
                constraintSet.r(materialCardView.getId(), 1.0f);
            } else {
                constraintSet = constraintSet3;
                if (z4) {
                    int dimensionPixelSize7 = getResources().getDimensionPixelSize(R.dimen.parker_landscape_start_margin);
                    int dimensionPixelSize8 = getResources().getDimensionPixelSize(R.dimen.parker_landscape_column_width);
                    int dimensionPixelSize9 = DisplayUtil.c(this) ? getResources().getDimensionPixelSize(R.dimen.parker_landscape_button_bottom_margin) + i6 : getResources().getDimensionPixelSize(R.dimen.parker_landscape_button_bottom_margin);
                    constraintSet.f(appCompatImageView2.getId(), 6, 0, 6, dimensionPixelSize7);
                    constraintSet.c(appCompatImageView2.getId(), 7);
                    constraintSet.i(appCompatImageView2.getId(), -2);
                    constraintSet.q(appCompatImageView2.getId(), 6, dimensionPixelSize7);
                    constraintSet.q(appCompatImageView2.getId(), 7, 0);
                    constraintSet.f(appCompatTextView.getId(), 6, 0, 6, dimensionPixelSize7);
                    constraintSet.c(appCompatTextView.getId(), 7);
                    constraintSet.i(appCompatTextView.getId(), dimensionPixelSize8);
                    constraintSet.q(appCompatTextView.getId(), 6, dimensionPixelSize7);
                    constraintSet.q(appCompatTextView.getId(), 7, 0);
                    constraintSet.f(appCompatTextView2.getId(), 6, 0, 6, dimensionPixelSize7);
                    constraintSet.c(appCompatTextView2.getId(), 7);
                    constraintSet.i(appCompatTextView2.getId(), dimensionPixelSize8);
                    constraintSet.q(appCompatTextView2.getId(), 6, dimensionPixelSize7);
                    constraintSet.q(appCompatTextView2.getId(), 7, 0);
                    constraintSet.f(materialCardView.getId(), 6, 0, 6, dimensionPixelSize7);
                    constraintSet.c(materialCardView.getId(), 7);
                    constraintSet.i(materialCardView.getId(), -2);
                    constraintSet.q(materialCardView.getId(), 6, dimensionPixelSize7);
                    constraintSet.q(materialCardView.getId(), 7, 0);
                    ViewGroup.LayoutParams layoutParams8 = materialCardView.getLayoutParams();
                    if (layoutParams8 == null) {
                        h9.l("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        return;
                    }
                    layoutParams8.width = -2;
                    materialCardView.setLayoutParams(layoutParams8);
                    constraintSet.c(appCompatImageView2.getId(), 3);
                    constraintSet.c(appCompatImageView2.getId(), 4);
                    constraintSet.c(appCompatTextView.getId(), 3);
                    constraintSet.c(appCompatTextView.getId(), 4);
                    constraintSet.c(appCompatTextView2.getId(), 3);
                    constraintSet.c(appCompatTextView2.getId(), 4);
                    constraintSet.c(materialCardView.getId(), 3);
                    constraintSet.c(materialCardView.getId(), 4);
                    constraintSet.f(appCompatImageView2.getId(), 3, 0, 3, iApplyDimension);
                    constraintSet.f(appCompatImageView2.getId(), 4, appCompatTextView.getId(), 3, iApplyDimension2);
                    constraintSet.l(appCompatImageView2.getId()).d.W = 2;
                    constraintSet.r(appCompatImageView2.getId(), 0.5f);
                    constraintSet.f(appCompatTextView.getId(), 3, appCompatImageView2.getId(), 4, 0);
                    constraintSet.f(appCompatTextView.getId(), 4, appCompatTextView2.getId(), 3, iApplyDimension3);
                    constraintSet.f(appCompatTextView2.getId(), 3, appCompatTextView.getId(), 4, 0);
                    constraintSet.f(appCompatTextView2.getId(), 4, materialCardView.getId(), 3, iApplyDimension4);
                    constraintSet.f(materialCardView.getId(), 3, appCompatTextView2.getId(), 4, 0);
                    constraintSet.f(materialCardView.getId(), 4, 0, 4, dimensionPixelSize9);
                } else if (z7) {
                    int dimensionPixelSize10 = getResources().getConfiguration().smallestScreenWidthDp < 550 ? getResources().getDimensionPixelSize(R.dimen.size_32dp) : getResources().getDimensionPixelSize(R.dimen.size_64dp);
                    constraintSet.f(appCompatImageView2.getId(), 6, 0, 6, dimensionPixelSize10);
                    constraintSet.c(appCompatImageView2.getId(), 7);
                    constraintSet.i(appCompatImageView2.getId(), -2);
                    constraintSet.q(appCompatImageView2.getId(), 6, dimensionPixelSize10);
                    constraintSet.q(appCompatImageView2.getId(), 7, 0);
                    constraintSet.f(appCompatTextView.getId(), 6, 0, 6, dimensionPixelSize10);
                    constraintSet.f(appCompatTextView.getId(), 7, 0, 7, dimensionPixelSize10);
                    constraintSet.i(appCompatTextView.getId(), 0);
                    constraintSet.l(appCompatTextView.getId()).d.w = 0.5f;
                    constraintSet.q(appCompatTextView.getId(), 6, dimensionPixelSize10);
                    constraintSet.q(appCompatTextView.getId(), 7, dimensionPixelSize10);
                    constraintSet.f(appCompatTextView2.getId(), 6, 0, 6, dimensionPixelSize10);
                    constraintSet.f(appCompatTextView2.getId(), 7, 0, 7, dimensionPixelSize10);
                    constraintSet.i(appCompatTextView2.getId(), 0);
                    constraintSet.l(appCompatTextView2.getId()).d.w = 0.5f;
                    constraintSet.q(appCompatTextView2.getId(), 6, dimensionPixelSize10);
                    constraintSet.q(appCompatTextView2.getId(), 7, dimensionPixelSize10);
                    constraintSet.f(materialCardView.getId(), 6, 0, 6, dimensionPixelSize10);
                    constraintSet.f(materialCardView.getId(), 7, 0, 7, dimensionPixelSize10);
                    constraintSet.i(materialCardView.getId(), 0);
                    constraintSet.q(materialCardView.getId(), 6, dimensionPixelSize10);
                    constraintSet.q(materialCardView.getId(), 7, dimensionPixelSize10);
                    ViewGroup.LayoutParams layoutParams9 = materialCardView.getLayoutParams();
                    if (layoutParams9 == null) {
                        h9.l("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        return;
                    }
                    layoutParams9.width = 0;
                    materialCardView.setLayoutParams(layoutParams9);
                    int iApplyDimension7 = (int) TypedValue.applyDimension(1, 48.0f, getResources().getDisplayMetrics());
                    constraintSet.c(appCompatImageView2.getId(), 3);
                    constraintSet.c(appCompatImageView2.getId(), 4);
                    constraintSet.c(appCompatTextView.getId(), 3);
                    constraintSet.c(appCompatTextView.getId(), 4);
                    constraintSet.c(appCompatTextView2.getId(), 3);
                    constraintSet.c(appCompatTextView2.getId(), 4);
                    constraintSet.c(materialCardView.getId(), 3);
                    constraintSet.c(materialCardView.getId(), 4);
                    constraintSet.f(appCompatImageView2.getId(), 3, 0, 3, iApplyDimension);
                    constraintSet.f(appCompatImageView2.getId(), 4, appCompatTextView.getId(), 3, iApplyDimension7);
                    constraintSet.l(appCompatImageView2.getId()).d.W = 2;
                    constraintSet.r(appCompatImageView2.getId(), 1.0f);
                    constraintSet.f(appCompatTextView.getId(), 3, appCompatImageView2.getId(), 4, 0);
                    constraintSet.f(appCompatTextView.getId(), 4, appCompatTextView2.getId(), 3, iApplyDimension3);
                    constraintSet.f(appCompatTextView2.getId(), 3, appCompatTextView.getId(), 4, 0);
                    constraintSet.f(appCompatTextView2.getId(), 4, materialCardView.getId(), 3, iApplyDimension4);
                    constraintSet.f(materialCardView.getId(), 3, appCompatTextView2.getId(), 4, 0);
                    constraintSet.f(materialCardView.getId(), 4, 0, 4, dimensionPixelSize2);
                } else if (z6) {
                    Log.d(str, "adjustLayoutForFoldable: buttonBottomMargin=" + dimensionPixelSize2);
                    int dimensionPixelSize11 = getResources().getDimensionPixelSize(R.dimen.size_32dp);
                    Integer numValueOf = Integer.valueOf(appCompatImageView2.getId());
                    HashMap map = constraintSet.c;
                    map.remove(numValueOf);
                    map.remove(Integer.valueOf(appCompatTextView.getId()));
                    map.remove(Integer.valueOf(appCompatTextView2.getId()));
                    map.remove(Integer.valueOf(materialCardView.getId()));
                    constraintSet.f(appCompatImageView2.getId(), 6, 0, 6, dimensionPixelSize11);
                    constraintSet.i(appCompatImageView2.getId(), -2);
                    constraintSet.g(appCompatImageView2.getId(), -2);
                    constraintSet.f(appCompatTextView.getId(), 6, 0, 6, dimensionPixelSize11);
                    constraintSet.f(appCompatTextView.getId(), 7, 0, 7, dimensionPixelSize11);
                    constraintSet.i(appCompatTextView.getId(), 0);
                    constraintSet.g(appCompatTextView.getId(), -2);
                    constraintSet.f(appCompatTextView2.getId(), 6, 0, 6, dimensionPixelSize11);
                    constraintSet.f(appCompatTextView2.getId(), 7, 0, 7, dimensionPixelSize11);
                    constraintSet.i(appCompatTextView2.getId(), 0);
                    constraintSet.g(appCompatTextView2.getId(), -2);
                    boolean zC = DisplayUtil.c(this);
                    int iApplyDimension8 = (int) TypedValue.applyDimension(1, 56.0f, getResources().getDisplayMetrics());
                    constraintSet.f(materialCardView.getId(), 6, 0, 6, dimensionPixelSize11);
                    constraintSet.f(materialCardView.getId(), 7, 0, 7, dimensionPixelSize11);
                    constraintSet.i(materialCardView.getId(), 0);
                    if (zC) {
                        constraintSet.g(materialCardView.getId(), -2);
                        constraintSet.l(materialCardView.getId()).d.c0 = iApplyDimension8;
                        ViewGroup.LayoutParams layoutParams10 = materialCardView.getLayoutParams();
                        if (layoutParams10 == null) {
                            h9.l("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            return;
                        } else {
                            layoutParams10.width = 0;
                            layoutParams10.height = -2;
                            materialCardView.setLayoutParams(layoutParams10);
                        }
                    } else {
                        constraintSet.g(materialCardView.getId(), iApplyDimension8);
                        ViewGroup.LayoutParams layoutParams11 = materialCardView.getLayoutParams();
                        if (layoutParams11 == null) {
                            h9.l("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            return;
                        } else {
                            layoutParams11.width = 0;
                            layoutParams11.height = iApplyDimension8;
                            materialCardView.setLayoutParams(layoutParams11);
                        }
                    }
                    int iApplyDimension9 = (int) TypedValue.applyDimension(1, 12.0f, getResources().getDisplayMetrics());
                    int iApplyDimension10 = (int) TypedValue.applyDimension(1, 32.0f, getResources().getDisplayMetrics());
                    constraintSet.f(appCompatImageView2.getId(), 3, 0, 3, 0);
                    constraintSet.f(appCompatImageView2.getId(), 4, appCompatTextView.getId(), 3, iApplyDimension9);
                    constraintSet.l(appCompatImageView2.getId()).d.W = 2;
                    constraintSet.r(appCompatImageView2.getId(), 1.0f);
                    constraintSet.f(appCompatTextView.getId(), 3, appCompatImageView2.getId(), 4, 0);
                    constraintSet.f(appCompatTextView.getId(), 4, appCompatTextView2.getId(), 3, iApplyDimension9);
                    constraintSet.f(appCompatTextView2.getId(), 3, appCompatTextView.getId(), 4, 0);
                    constraintSet.f(appCompatTextView2.getId(), 4, materialCardView.getId(), 3, iApplyDimension10);
                    constraintSet.f(materialCardView.getId(), 3, appCompatTextView2.getId(), 4, 0);
                    constraintSet.f(materialCardView.getId(), 4, 0, 4, dimensionPixelSize2);
                }
            }
            constraintSet.a(constraintLayout2);
            constraintLayout2.requestLayout();
            constraintLayout.setAlpha(1.0f);
        }
    }

    public final void O() {
        ActivityLandingPageBinding activityLandingPageBinding = this.S;
        if (activityLandingPageBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        MaterialButton materialButton = activityLandingPageBinding.D.z;
        materialButton.getClass();
        ActivityLandingPageBinding activityLandingPageBinding2 = this.S;
        if (activityLandingPageBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        if (activityLandingPageBinding2.D.Q.isChecked()) {
            ActivityLandingPageBinding activityLandingPageBinding3 = this.S;
            if (activityLandingPageBinding3 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            if (activityLandingPageBinding3.D.J.isChecked()) {
                ActivityLandingPageBinding activityLandingPageBinding4 = this.S;
                if (activityLandingPageBinding4 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                if (activityLandingPageBinding4.D.C.isChecked()) {
                    ActivityLandingPageBinding activityLandingPageBinding5 = this.S;
                    if (activityLandingPageBinding5 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityLandingPageBinding5.D.z.setEnabled(true);
                    materialButton.setBackgroundColor(ContextCompat.c(this, R.color.dynamic_primary));
                    materialButton.setTextColor(ContextCompat.c(this, R.color.dynamic_on_primary));
                    return;
                }
            }
        }
        ActivityLandingPageBinding activityLandingPageBinding6 = this.S;
        if (activityLandingPageBinding6 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding6.D.z.setEnabled(false);
        materialButton.setBackgroundColor(ContextCompat.c(this, R.color.widget_gray));
        materialButton.setTextColor(ContextCompat.c(this, R.color.black));
    }

    public final MotoBudsPreferencesManager P() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.T;
        if (motoBudsPreferencesManager != null) {
            return motoBudsPreferencesManager;
        }
        Intrinsics.f("mMotoBudsPreferencesManager");
        throw null;
    }

    public final LandingPageViewModel Q() {
        return (LandingPageViewModel) this.V.getValue();
    }

    public final View R(ConstraintLayout constraintLayout) {
        View viewFindViewById = constraintLayout.findViewById(R.id.line_separator);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, 1.5f, getResources().getDisplayMetrics());
        if (iApplyDimension < 2) {
            iApplyDimension = 2;
        }
        View view = new View(constraintLayout.getContext());
        view.setId(R.id.line_separator);
        view.setBackground(ContextCompat.e(view.getContext(), R.drawable.bg_line_separator));
        view.setElevation(TypedValue.applyDimension(1, 10.0f, view.getResources().getDisplayMetrics()));
        view.setVisibility(8);
        constraintLayout.addView(view, new ConstraintLayout.LayoutParams(iApplyDimension, 0));
        return view;
    }

    public final void T() {
        i0(1);
        ActivityLandingPageBinding activityLandingPageBinding = this.S;
        if (activityLandingPageBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        MaterialToolbar materialToolbar = activityLandingPageBinding.B.O.A;
        materialToolbar.getClass();
        ActivityLandingPageBinding activityLandingPageBinding2 = this.S;
        if (activityLandingPageBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        CollapsingToolbarLayout collapsingToolbarLayout = activityLandingPageBinding2.B.O.z;
        collapsingToolbarLayout.getClass();
        h0(materialToolbar, collapsingToolbarLayout);
        ActivityLandingPageBinding activityLandingPageBinding3 = this.S;
        if (activityLandingPageBinding3 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        ImageView imageView = activityLandingPageBinding3.B.P;
        if (imageView != null) {
            N(imageView, Integer.valueOf(R.dimen.size_4dp));
        }
        ActivityLandingPageBinding activityLandingPageBinding4 = this.S;
        if (activityLandingPageBinding4 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding4.B.A.setVisibility(0);
        ActivityLandingPageBinding activityLandingPageBinding5 = this.S;
        if (activityLandingPageBinding5 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding5.B.K.setVisibility(0);
        m0();
        if (Build.VERSION.SDK_INT <= 31) {
            ActivityLandingPageBinding activityLandingPageBinding6 = this.S;
            if (activityLandingPageBinding6 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityLandingPageBinding6.B.K.setVisibility(8);
        }
        ActivityLandingPageBinding activityLandingPageBinding7 = this.S;
        if (activityLandingPageBinding7 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding7.B.z.setOnClickListener(new m8(5, this));
        ActivityLandingPageBinding activityLandingPageBinding8 = this.S;
        if (activityLandingPageBinding8 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding8.B.D.setOnClickListener(new m8(6, this));
        ActivityLandingPageBinding activityLandingPageBinding9 = this.S;
        if (activityLandingPageBinding9 != null) {
            activityLandingPageBinding9.B.E.setOnClickListener(new m8(7, this));
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    public final void U() {
        int i = 3;
        i0(3);
        ActivityLandingPageBinding activityLandingPageBinding = this.S;
        if (activityLandingPageBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        MaterialToolbar materialToolbar = activityLandingPageBinding.A.K.A;
        materialToolbar.getClass();
        ActivityLandingPageBinding activityLandingPageBinding2 = this.S;
        if (activityLandingPageBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        CollapsingToolbarLayout collapsingToolbarLayout = activityLandingPageBinding2.A.K.z;
        collapsingToolbarLayout.getClass();
        h0(materialToolbar, collapsingToolbarLayout);
        ActivityLandingPageBinding activityLandingPageBinding3 = this.S;
        if (activityLandingPageBinding3 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        ImageView imageView = activityLandingPageBinding3.A.L;
        if (imageView != null) {
            N(imageView, Integer.valueOf(R.dimen.size_4dp));
        }
        e0(Y((WindowStateManager.WindowState) H().h.getValue()));
        ActivityLandingPageBinding activityLandingPageBinding4 = this.S;
        if (activityLandingPageBinding4 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        final EditText editText = activityLandingPageBinding4.A.B;
        editText.getClass();
        ActivityLandingPageBinding activityLandingPageBinding5 = this.S;
        if (activityLandingPageBinding5 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        final TextView textView = activityLandingPageBinding5.A.D;
        textView.getClass();
        ActivityLandingPageBinding activityLandingPageBinding6 = this.S;
        if (activityLandingPageBinding6 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        final MaterialButton materialButton = activityLandingPageBinding6.A.J;
        materialButton.getClass();
        ActivityLandingPageBinding activityLandingPageBinding7 = this.S;
        if (activityLandingPageBinding7 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        final MaterialButton materialButton2 = activityLandingPageBinding7.A.O;
        materialButton2.getClass();
        final int iApplyDimension = (int) TypedValue.applyDimension(1, 6.0f, getResources().getDisplayMetrics());
        ActivityLandingPageBinding activityLandingPageBinding8 = this.S;
        if (activityLandingPageBinding8 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        ViewCompat.E(activityLandingPageBinding8.A.H, new OnApplyWindowInsetsListener() { // from class: r8
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat g(View view, WindowInsetsCompat windowInsetsCompat) {
                String str = LandingPageActivity.c0;
                view.getClass();
                androidx.core.graphics.Insets insetsE = windowInsetsCompat.e(8);
                insetsE.getClass();
                int i2 = insetsE.d;
                androidx.core.graphics.Insets insetsE2 = windowInsetsCompat.e(2);
                insetsE2.getClass();
                int i3 = 1;
                int i4 = 0;
                boolean z = windowInsetsCompat.o(8) && i2 > 0;
                LandingPageActivity landingPageActivity = this.f;
                int dimensionPixelSize = landingPageActivity.getResources().getDimensionPixelSize(R.dimen.padding_32dp);
                materialButton2.setVisibility(z ? 8 : 0);
                MaterialButton materialButton3 = materialButton;
                ViewGroup.LayoutParams layoutParams = materialButton3.getLayoutParams();
                if (layoutParams == null) {
                    h9.l("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    return null;
                }
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.weight = z ? 2.0f : 1.0f;
                layoutParams2.setMarginStart(z ? 0 : iApplyDimension);
                materialButton3.setLayoutParams(layoutParams2);
                Set set = Utils.a;
                boolean z2 = ((Utils.m(landingPageActivity) && !DisplayUtil.a(landingPageActivity)) || Utils.v(landingPageActivity)) && !((WindowStateManager.WindowState) landingPageActivity.H().h.getValue()).o;
                if (z) {
                    int i5 = i2 - insetsE2.d;
                    dimensionPixelSize = i5 < 0 ? 0 : i5;
                }
                ActivityLandingPageBinding activityLandingPageBinding9 = landingPageActivity.S;
                if (activityLandingPageBinding9 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                LinearLayout linearLayout = activityLandingPageBinding9.A.A;
                if (linearLayout != null) {
                    linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), dimensionPixelSize);
                }
                ActivityLandingPageBinding activityLandingPageBinding10 = landingPageActivity.S;
                if (z2) {
                    if (activityLandingPageBinding10 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    ImageView imageView2 = activityLandingPageBinding10.A.L;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                } else {
                    if (activityLandingPageBinding10 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    ImageView imageView3 = activityLandingPageBinding10.A.L;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                }
                ActivityLandingPageBinding activityLandingPageBinding11 = landingPageActivity.S;
                if (activityLandingPageBinding11 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ConstraintLayout constraintLayout = activityLandingPageBinding11.A.F;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                ActivityLandingPageBinding activityLandingPageBinding12 = landingPageActivity.S;
                if (activityLandingPageBinding12 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                LinearLayout linearLayout2 = activityLandingPageBinding12.A.E;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                ActivityLandingPageBinding activityLandingPageBinding13 = landingPageActivity.S;
                if (activityLandingPageBinding13 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityLandingPageBinding13.A.K.A.setTitle("");
                ActivityLandingPageBinding activityLandingPageBinding14 = landingPageActivity.S;
                if (z) {
                    if (activityLandingPageBinding14 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    NestedScrollView nestedScrollView = activityLandingPageBinding14.A.I;
                    if (nestedScrollView != null) {
                        nestedScrollView.post(new u8(i4, landingPageActivity));
                        return windowInsetsCompat;
                    }
                } else {
                    if (activityLandingPageBinding14 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    NestedScrollView nestedScrollView2 = activityLandingPageBinding14.A.I;
                    if (nestedScrollView2 != null) {
                        nestedScrollView2.post(new u8(i3, landingPageActivity));
                    }
                }
                return windowInsetsCompat;
            }
        });
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: s8
            /* JADX WARN: Code duplicated, block: B:8:0x001c  */
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                String str = LandingPageActivity.c0;
                EditText editText2 = editText;
                TextView textView2 = textView;
                if (z) {
                    Set set = Utils.a;
                    Utils.A(textView2);
                } else {
                    Editable text = editText2.getText();
                    text.getClass();
                    if (text.length() > 0) {
                        Set set2 = Utils.a;
                        Utils.A(textView2);
                    } else {
                        Set set3 = Utils.a;
                        Utils.C(textView2);
                    }
                }
                String string = editText2.getText().toString();
                LandingPageActivity landingPageActivity = this;
                landingPageActivity.o0(string, z);
                if (z) {
                    ActivityLandingPageBinding activityLandingPageBinding9 = landingPageActivity.S;
                    if (activityLandingPageBinding9 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    NestedScrollView nestedScrollView = activityLandingPageBinding9.A.I;
                    if (nestedScrollView != null) {
                        nestedScrollView.post(new u8(2, landingPageActivity));
                    }
                }
            }
        });
        o0("", false);
        editText.addTextChangedListener(new TextWatcher() { // from class: com.motorola.motobuds.ui.activity.LandingPageActivity$initializeNps$3
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                boolean zIsFocused = editText.isFocused();
                String str = LandingPageActivity.c0;
                this.f.o0(string, zIsFocused);
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }
        });
        ActivityLandingPageBinding activityLandingPageBinding9 = this.S;
        if (activityLandingPageBinding9 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding9.A.J.setOnClickListener(new m8(i, this));
        ActivityLandingPageBinding activityLandingPageBinding10 = this.S;
        if (activityLandingPageBinding10 != null) {
            activityLandingPageBinding10.A.O.setOnClickListener(new m8(4, this));
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    public final void V(final boolean z) {
        i0(2);
        ActivityLandingPageBinding activityLandingPageBinding = this.S;
        if (activityLandingPageBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        MaterialToolbar materialToolbar = activityLandingPageBinding.C.B.A;
        materialToolbar.getClass();
        ActivityLandingPageBinding activityLandingPageBinding2 = this.S;
        if (activityLandingPageBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        CollapsingToolbarLayout collapsingToolbarLayout = activityLandingPageBinding2.C.B.z;
        collapsingToolbarLayout.getClass();
        h0(materialToolbar, collapsingToolbarLayout);
        ActivityLandingPageBinding activityLandingPageBinding3 = this.S;
        if (activityLandingPageBinding3 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        ImageView imageView = activityLandingPageBinding3.C.C;
        if (imageView != null) {
            N(imageView, null);
        }
        ActivityLandingPageBinding activityLandingPageBinding4 = this.S;
        if (activityLandingPageBinding4 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        TextView textView = activityLandingPageBinding4.C.J;
        textView.getClass();
        String string = StringsKt.f0(textView.getText().toString()).toString();
        int iS = S(string);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(string, TextView.BufferType.SPANNABLE);
        CharSequence text = textView.getText();
        text.getClass();
        ((Spannable) text).setSpan(new ClickableSpan() { // from class: com.motorola.motobuds.ui.activity.LandingPageActivity$initializeUserConsent$myClickableSpan$1
            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                view.getClass();
                String str = LandingPageActivity.c0;
                this.f.k0();
            }
        }, iS, string.length(), 33);
        ActivityLandingPageBinding activityLandingPageBinding5 = this.S;
        if (activityLandingPageBinding5 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        final int i = 0;
        activityLandingPageBinding5.C.z.setOnClickListener(new View.OnClickListener(this) { // from class: n8
            public final /* synthetic */ LandingPageActivity g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                boolean z2 = z;
                LandingPageActivity landingPageActivity = this.g;
                switch (i2) {
                    case 0:
                        String str = LandingPageActivity.c0;
                        landingPageActivity.P().E("user_stats_granted");
                        landingPageActivity.P().f().edit().putBoolean("user_consent_state", true).apply();
                        MetricsUtils.a(landingPageActivity, true);
                        if (z2) {
                            landingPageActivity.T();
                        } else {
                            landingPageActivity.a0(false);
                        }
                        MetricsUtils.b(landingPageActivity, true);
                        break;
                    default:
                        String str2 = LandingPageActivity.c0;
                        landingPageActivity.P().f().edit().putBoolean("user_consent_state", true).apply();
                        landingPageActivity.P().E("user_stats_not_granted");
                        MetricsUtils.a(landingPageActivity, false);
                        MotoBudsPreferencesManager motoBudsPreferencesManagerP = landingPageActivity.P();
                        motoBudsPreferencesManagerP.f().edit().putInt("user_stats_count", landingPageActivity.P().f().getInt("user_stats_count", 0) + 1).apply();
                        if (landingPageActivity.P().f().getInt("user_stats_count", 0) >= 1) {
                            landingPageActivity.P().f().edit().putLong("user_stats_time", System.currentTimeMillis()).apply();
                        }
                        if (!z2) {
                            landingPageActivity.a0(false);
                        } else {
                            landingPageActivity.T();
                        }
                        break;
                }
            }
        });
        ActivityLandingPageBinding activityLandingPageBinding6 = this.S;
        if (activityLandingPageBinding6 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        final int i2 = 1;
        activityLandingPageBinding6.C.A.setOnClickListener(new View.OnClickListener(this) { // from class: n8
            public final /* synthetic */ LandingPageActivity g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                boolean z2 = z;
                LandingPageActivity landingPageActivity = this.g;
                switch (i3) {
                    case 0:
                        String str = LandingPageActivity.c0;
                        landingPageActivity.P().E("user_stats_granted");
                        landingPageActivity.P().f().edit().putBoolean("user_consent_state", true).apply();
                        MetricsUtils.a(landingPageActivity, true);
                        if (z2) {
                            landingPageActivity.T();
                        } else {
                            landingPageActivity.a0(false);
                        }
                        MetricsUtils.b(landingPageActivity, true);
                        break;
                    default:
                        String str2 = LandingPageActivity.c0;
                        landingPageActivity.P().f().edit().putBoolean("user_consent_state", true).apply();
                        landingPageActivity.P().E("user_stats_not_granted");
                        MetricsUtils.a(landingPageActivity, false);
                        MotoBudsPreferencesManager motoBudsPreferencesManagerP = landingPageActivity.P();
                        motoBudsPreferencesManagerP.f().edit().putInt("user_stats_count", landingPageActivity.P().f().getInt("user_stats_count", 0) + 1).apply();
                        if (landingPageActivity.P().f().getInt("user_stats_count", 0) >= 1) {
                            landingPageActivity.P().f().edit().putLong("user_stats_time", System.currentTimeMillis()).apply();
                        }
                        if (!z2) {
                            landingPageActivity.a0(false);
                        } else {
                            landingPageActivity.T();
                        }
                        break;
                }
            }
        });
    }

    public final void W() {
        final int i = 0;
        i0(0);
        ActivityLandingPageBinding activityLandingPageBinding = this.S;
        if (activityLandingPageBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        MaterialToolbar materialToolbar = activityLandingPageBinding.D.L.A;
        materialToolbar.getClass();
        ActivityLandingPageBinding activityLandingPageBinding2 = this.S;
        if (activityLandingPageBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        CollapsingToolbarLayout collapsingToolbarLayout = activityLandingPageBinding2.D.L.z;
        collapsingToolbarLayout.getClass();
        h0(materialToolbar, collapsingToolbarLayout);
        ActivityLandingPageBinding activityLandingPageBinding3 = this.S;
        if (activityLandingPageBinding3 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        ImageView imageView = activityLandingPageBinding3.D.M;
        if (imageView != null) {
            N(imageView, Integer.valueOf(R.dimen.size_4dp));
        }
        boolean zA = Intrinsics.a(P().h(), "user_stats_granted");
        ActivityLandingPageBinding activityLandingPageBinding4 = this.S;
        if (zA) {
            if (activityLandingPageBinding4 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityLandingPageBinding4.D.F.setVisibility(4);
        } else {
            if (activityLandingPageBinding4 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityLandingPageBinding4.D.F.setVisibility(0);
        }
        O();
        ActivityLandingPageBinding activityLandingPageBinding5 = this.S;
        if (activityLandingPageBinding5 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        TextView textView = activityLandingPageBinding5.D.R;
        textView.getClass();
        j0(textView, 0);
        ActivityLandingPageBinding activityLandingPageBinding6 = this.S;
        if (activityLandingPageBinding6 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        TextView textView2 = activityLandingPageBinding6.D.N;
        textView2.getClass();
        final int i2 = 1;
        j0(textView2, 1);
        ActivityLandingPageBinding activityLandingPageBinding7 = this.S;
        if (activityLandingPageBinding7 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        TextView textView3 = activityLandingPageBinding7.D.B;
        textView3.getClass();
        final int i3 = 2;
        j0(textView3, 2);
        ActivityLandingPageBinding activityLandingPageBinding8 = this.S;
        if (activityLandingPageBinding8 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding8.D.E.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i4 = i;
                LandingPageActivity landingPageActivity = this;
                switch (i4) {
                    case 0:
                        String str = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.P().f().edit().putBoolean("help_us_switch_state", z).apply();
                        break;
                    case 1:
                        String str2 = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.O();
                        landingPageActivity.P().f().edit().putBoolean("privacy_switch_state", z).apply();
                        break;
                    case 2:
                        String str3 = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.O();
                        landingPageActivity.P().f().edit().putBoolean("terms_n_cond_switch_state", z).apply();
                        break;
                    default:
                        String str4 = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.O();
                        landingPageActivity.P().f().edit().putBoolean("data_collection_state", z).apply();
                        break;
                }
            }
        });
        ActivityLandingPageBinding activityLandingPageBinding9 = this.S;
        if (activityLandingPageBinding9 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding9.D.J.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i4 = i2;
                LandingPageActivity landingPageActivity = this;
                switch (i4) {
                    case 0:
                        String str = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.P().f().edit().putBoolean("help_us_switch_state", z).apply();
                        break;
                    case 1:
                        String str2 = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.O();
                        landingPageActivity.P().f().edit().putBoolean("privacy_switch_state", z).apply();
                        break;
                    case 2:
                        String str3 = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.O();
                        landingPageActivity.P().f().edit().putBoolean("terms_n_cond_switch_state", z).apply();
                        break;
                    default:
                        String str4 = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.O();
                        landingPageActivity.P().f().edit().putBoolean("data_collection_state", z).apply();
                        break;
                }
            }
        });
        ActivityLandingPageBinding activityLandingPageBinding10 = this.S;
        if (activityLandingPageBinding10 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding10.D.Q.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i4 = i3;
                LandingPageActivity landingPageActivity = this;
                switch (i4) {
                    case 0:
                        String str = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.P().f().edit().putBoolean("help_us_switch_state", z).apply();
                        break;
                    case 1:
                        String str2 = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.O();
                        landingPageActivity.P().f().edit().putBoolean("privacy_switch_state", z).apply();
                        break;
                    case 2:
                        String str3 = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.O();
                        landingPageActivity.P().f().edit().putBoolean("terms_n_cond_switch_state", z).apply();
                        break;
                    default:
                        String str4 = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.O();
                        landingPageActivity.P().f().edit().putBoolean("data_collection_state", z).apply();
                        break;
                }
            }
        });
        ActivityLandingPageBinding activityLandingPageBinding11 = this.S;
        if (activityLandingPageBinding11 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        final int i4 = 3;
        activityLandingPageBinding11.D.C.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i5 = i4;
                LandingPageActivity landingPageActivity = this;
                switch (i5) {
                    case 0:
                        String str = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.P().f().edit().putBoolean("help_us_switch_state", z).apply();
                        break;
                    case 1:
                        String str2 = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.O();
                        landingPageActivity.P().f().edit().putBoolean("privacy_switch_state", z).apply();
                        break;
                    case 2:
                        String str3 = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.O();
                        landingPageActivity.P().f().edit().putBoolean("terms_n_cond_switch_state", z).apply();
                        break;
                    default:
                        String str4 = LandingPageActivity.c0;
                        compoundButton.getClass();
                        landingPageActivity.O();
                        landingPageActivity.P().f().edit().putBoolean("data_collection_state", z).apply();
                        break;
                }
            }
        });
        ActivityLandingPageBinding activityLandingPageBinding12 = this.S;
        if (activityLandingPageBinding12 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding12.D.z.setOnClickListener(new m8(9, this));
        ActivityLandingPageBinding activityLandingPageBinding13 = this.S;
        if (activityLandingPageBinding13 != null) {
            activityLandingPageBinding13.D.O.setOnClickListener(new m8(i, this));
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    public final boolean X() {
        Set set = Utils.a;
        if (!Utils.w() && !Intrinsics.a(P().h(), "user_stats_granted")) {
            int i = P().f().getInt("user_stats_count", 0);
            long jAbs = Math.abs(System.currentTimeMillis() - P().f().getLong("user_stats_time", 0L));
            if (i == 2 && jAbs >= 2592000000L) {
                P().f().edit().putInt("user_stats_count", 0).apply();
            }
            if (i < 2 || jAbs >= 2592000000L) {
                return true;
            }
        }
        return false;
    }

    public final boolean Y(WindowStateManager.WindowState windowState) {
        Rect bounds;
        Set set = Utils.a;
        Utils.m(this);
        boolean zA = DisplayUtil.a(this);
        boolean zV = Utils.v(this);
        if (!windowState.o && !((WindowStateManager.WindowState) H().h.getValue()).o && !DisplayUtil.b(this)) {
            return false;
        }
        if (zA) {
            return true;
        }
        if (!zV) {
            return false;
        }
        try {
            bounds = getWindowManager().getMaximumWindowMetrics().getBounds();
        } catch (Exception unused) {
            bounds = null;
        }
        boolean z = getResources().getConfiguration().orientation == 2 || windowState.m || (bounds != null && bounds.width() > bounds.height());
        Set set2 = Utils.a;
        return z && !Utils.n(this);
    }

    public final void Z() {
        if (P().f().getBoolean("welcome_screen_launch_state", false)) {
            b0();
            return;
        }
        ActivityLandingPageBinding activityLandingPageBinding = this.S;
        if (activityLandingPageBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding.z.B.setVisibility(0);
        EdgeToEdge.a(this, SystemBarStyle.Companion.b(), SystemBarStyle.Companion.b());
    }

    public final void a0(boolean z) {
        Intent intent = new Intent(this, (Class<?>) HomeActivity.class);
        if (z) {
            finishAndRemoveTask();
        }
        startActivity(intent);
    }

    public final void b0() {
        if (!P().f().getBoolean("user_notice_launch_state", false)) {
            W();
            return;
        }
        if (P().f().getBoolean("user_notice_launch_state", false) && !P().f().getBoolean("user_consent_state", false) && !P().f().getBoolean("help_us_switch_state", false)) {
            V(true);
            return;
        }
        if (P().f().getBoolean("user_notice_launch_state", false) && !P().f().getBoolean("app_permission_launch_state", false)) {
            T();
            return;
        }
        if (P().f().getBoolean("app_permission_launch_state", false) && !P().f().getBoolean("nps_state", false)) {
            U();
        } else if (X() && this.a0) {
            V(false);
        } else {
            a0(false);
        }
    }

    public final void c0() {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setFlags(268435456);
        intent.setData(Uri.parse("package:" + getApplicationContext().getPackageName()));
        startActivity(intent);
    }

    public final void d0(View view, ViewGroup viewGroup, ViewGroup viewGroup2, boolean z) {
        ViewGroup viewGroup3;
        if (view == null || viewGroup == null || viewGroup2 == null) {
            return;
        }
        if (!z) {
            if (view.getParent() != viewGroup2) {
                ViewParent parent = view.getParent();
                viewGroup3 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup3 != null) {
                    viewGroup3.removeView(view);
                }
                viewGroup2.addView(view, 0);
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = 0;
            view.setLayoutParams(marginLayoutParams);
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.size_16dp);
        if (view.getParent() == viewGroup) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 == null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.topMargin = dimensionPixelSize;
            view.setLayoutParams(marginLayoutParams2);
            return;
        }
        ViewParent parent2 = view.getParent();
        viewGroup3 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup3 != null) {
            viewGroup3.removeView(view);
        }
        View viewFindViewById = viewGroup.findViewById(R.id.notice_collapsing_toolbar);
        if (viewFindViewById == null && (viewFindViewById = viewGroup.findViewById(R.id.consent_collapsing_toolbar)) == null && (viewFindViewById = viewGroup.findViewById(R.id.permissions_collapsing_toolbar)) == null) {
            viewFindViewById = viewGroup.findViewById(R.id.nps_collapsing_toolbar);
        }
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, -2);
        layoutParams3.t = 0;
        layoutParams3.v = 0;
        if (viewFindViewById != null) {
            layoutParams3.j = viewFindViewById.getId();
        } else {
            layoutParams3.i = 0;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = dimensionPixelSize;
        viewGroup.addView(view, layoutParams3);
    }

    public final void e0(boolean z) {
        ConstraintLayout constraintLayout;
        ActivityLandingPageBinding activityLandingPageBinding = this.S;
        if (activityLandingPageBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        NpsSurveyLayoutBinding npsSurveyLayoutBinding = activityLandingPageBinding.A;
        View view = npsSurveyLayoutBinding.E;
        if (view == null || (constraintLayout = npsSurveyLayoutBinding.F) == null) {
            return;
        }
        NestedScrollView nestedScrollView = npsSurveyLayoutBinding.I;
        View childAt = nestedScrollView != null ? nestedScrollView.getChildAt(0) : null;
        ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup == null) {
            return;
        }
        if (!z) {
            if (view.getParent() != viewGroup) {
                ViewParent parent = view.getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(view);
                }
                viewGroup.addView(view, 0);
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = 0;
            view.setLayoutParams(marginLayoutParams);
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.size_16dp);
        if (view.getParent() == constraintLayout) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 == null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.topMargin = dimensionPixelSize;
            view.setLayoutParams(marginLayoutParams2);
            return;
        }
        ViewParent parent2 = view.getParent();
        ViewGroup viewGroup3 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup3 != null) {
            viewGroup3.removeView(view);
        }
        ActivityLandingPageBinding activityLandingPageBinding2 = this.S;
        if (activityLandingPageBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        View view2 = activityLandingPageBinding2.A.K.j;
        view2.getClass();
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, -2);
        layoutParams3.t = 0;
        layoutParams3.v = 0;
        layoutParams3.j = view2.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = dimensionPixelSize;
        constraintLayout.addView(view, layoutParams3);
    }

    public final void f0() {
        if (Build.VERSION.SDK_INT < 33) {
            m0();
            return;
        }
        PermissionUtils permissionUtils = new PermissionUtils(this);
        String[] strArr = PermissionUtils.c;
        if (permissionUtils.a(strArr)) {
            m0();
        } else {
            P().f().edit().putBoolean("notification_permission_requested", true).apply();
            ActivityCompat.j(this, strArr, 123);
        }
    }

    public final void g0() {
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "requestPermissions");
        if (l0()) {
            Q().g.k(LandingPageViewModel.DialogType.g);
            return;
        }
        String[] strArr = this.X;
        if (strArr == null) {
            Intrinsics.f("mPermissionsList");
            throw null;
        }
        if (strArr.length == 0) {
            return;
        }
        try {
            ActivityResultRegistry$register$2 activityResultRegistry$register$2 = this.Y;
            if (activityResultRegistry$register$2 != null) {
                activityResultRegistry$register$2.a(strArr);
            } else {
                Intrinsics.f("mRequestMultiplePermissionLauncher");
                throw null;
            }
        } catch (Exception e) {
            boolean z2 = Logger.a;
            Log.e(Logger.Companion.a(), "permission launcher exception " + e);
        }
    }

    public final void h0(Toolbar toolbar, CollapsingToolbarLayout collapsingToolbarLayout) {
        ViewGroup.LayoutParams layoutParams = collapsingToolbarLayout.getLayoutParams();
        if (layoutParams == null) {
            h9.l("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = -2;
        collapsingToolbarLayout.setLayoutParams(layoutParams);
        collapsingToolbarLayout.setTitle("");
        toolbar.setNavigationIcon(ContextCompat.e(this, R.drawable.ic_arrow_back));
        toolbar.setNavigationOnClickListener(new m8(2, this));
    }

    public final void i0(int i) {
        ActivityLandingPageBinding activityLandingPageBinding = this.S;
        if (activityLandingPageBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding.z.B.setVisibility(8);
        ActivityLandingPageBinding activityLandingPageBinding2 = this.S;
        if (activityLandingPageBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding2.D.I.setVisibility(8);
        ActivityLandingPageBinding activityLandingPageBinding3 = this.S;
        if (activityLandingPageBinding3 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding3.C.L.setVisibility(8);
        ActivityLandingPageBinding activityLandingPageBinding4 = this.S;
        if (activityLandingPageBinding4 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding4.A.H.setVisibility(8);
        ActivityLandingPageBinding activityLandingPageBinding5 = this.S;
        if (activityLandingPageBinding5 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding5.B.I.setVisibility(8);
        if (i < 0 || i >= 4) {
            EdgeToEdge.a(this, SystemBarStyle.Companion.b(), SystemBarStyle.Companion.b());
        } else {
            EdgeToEdge.a(this, SystemBarStyle.Companion.a(), SystemBarStyle.Companion.a());
        }
        int iC = ContextCompat.c(this, R.color.dynamic_surface);
        ActivityLandingPageBinding activityLandingPageBinding6 = this.S;
        if (activityLandingPageBinding6 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding6.j.setBackgroundColor(iC);
        getWindow().setBackgroundDrawable(new ColorDrawable(iC));
        getWindow().setNavigationBarColor(iC);
        if (i == 0) {
            ActivityLandingPageBinding activityLandingPageBinding7 = this.S;
            if (activityLandingPageBinding7 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityLandingPageBinding7.D.I.setVisibility(0);
        } else if (i != 1) {
            ActivityLandingPageBinding activityLandingPageBinding8 = this.S;
            if (i != 2) {
                if (i != 3) {
                    if (activityLandingPageBinding8 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityLandingPageBinding8.z.B.setVisibility(0);
                } else {
                    if (activityLandingPageBinding8 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityLandingPageBinding8.A.H.setVisibility(0);
                }
            } else {
                if (activityLandingPageBinding8 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityLandingPageBinding8.C.L.setVisibility(0);
            }
        } else {
            ActivityLandingPageBinding activityLandingPageBinding9 = this.S;
            if (activityLandingPageBinding9 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityLandingPageBinding9.B.I.setVisibility(0);
        }
        n0((WindowStateManager.WindowState) H().h.getValue());
        ActivityLandingPageBinding activityLandingPageBinding10 = this.S;
        if (activityLandingPageBinding10 != null) {
            ViewCompat.v(activityLandingPageBinding10.j);
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    public final void j0(TextView textView, final int i) {
        String string = StringsKt.f0(textView.getText().toString()).toString();
        int iS = S(string);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(string, TextView.BufferType.SPANNABLE);
        CharSequence text = textView.getText();
        text.getClass();
        ((Spannable) text).setSpan(new ClickableSpan() { // from class: com.motorola.motobuds.ui.activity.LandingPageActivity$showNoticeDetails$myClickableSpan$1
            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                view.getClass();
                LandingPageActivity landingPageActivity = this;
                int i2 = i;
                if (i2 == 0) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse("https://help.motorola.com/hc/apps/settings/privacy/en-us/terms.html"));
                    landingPageActivity.startActivity(intent);
                } else if (i2 == 1) {
                    String str = LandingPageActivity.c0;
                    landingPageActivity.k0();
                } else {
                    if (i2 != 2) {
                        return;
                    }
                    String str2 = LandingPageActivity.c0;
                    LandingPageViewModel landingPageViewModelQ = landingPageActivity.Q();
                    landingPageViewModelQ.g.k(LandingPageViewModel.DialogType.h);
                }
            }
        }, iS, string.length(), 33);
    }

    public final void k0() {
        Intent intent = new Intent("android.intent.action.VIEW");
        String language = Locale.getDefault().getLanguage();
        language.getClass();
        Locale locale = Locale.ROOT;
        String lowerCase = language.toLowerCase(locale);
        lowerCase.getClass();
        String country = Locale.getDefault().getCountry();
        country.getClass();
        String lowerCase2 = country.toLowerCase(locale);
        lowerCase2.getClass();
        Set set = Utils.a;
        Set set2 = Utils.b;
        StringBuilder sb = new StringBuilder();
        sb.append(lowerCase);
        sb.append("-");
        sb.append(lowerCase2);
        intent.setData(Uri.parse(set2.contains(sb.toString()) ? l.l("https://help.motorola.com/hc/apps/privacy/product/", lowerCase, "-", lowerCase2) : "https://help.motorola.com/hc/apps/privacy/product/en-us"));
        startActivity(intent);
    }

    public final boolean l0() {
        String[] strArr = this.X;
        if (strArr == null) {
            Intrinsics.f("mPermissionsList");
            throw null;
        }
        for (String str : strArr) {
            if (!ArraysKt.h(PermissionUtils.c, str) && ActivityCompat.k(this, str)) {
                return true;
            }
        }
        return false;
    }

    public final void m0() {
        boolean zA = new PermissionUtils(this).a(PermissionUtils.b);
        boolean zA2 = new PermissionUtils(this).a(PermissionUtils.c);
        ActivityLandingPageBinding activityLandingPageBinding = this.S;
        if (activityLandingPageBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        ConstraintLayout constraintLayout = activityLandingPageBinding.B.D;
        constraintLayout.getClass();
        ActivityLandingPageBinding activityLandingPageBinding2 = this.S;
        if (activityLandingPageBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        AppCompatImageView appCompatImageView = activityLandingPageBinding2.B.B;
        appCompatImageView.getClass();
        p0(constraintLayout, appCompatImageView, zA, R.drawable.ic_bluetooth);
        ActivityLandingPageBinding activityLandingPageBinding3 = this.S;
        if (activityLandingPageBinding3 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        ConstraintLayout constraintLayout2 = activityLandingPageBinding3.B.E;
        constraintLayout2.getClass();
        ActivityLandingPageBinding activityLandingPageBinding4 = this.S;
        if (activityLandingPageBinding4 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        AppCompatImageView appCompatImageView2 = activityLandingPageBinding4.B.L;
        appCompatImageView2.getClass();
        p0(constraintLayout2, appCompatImageView2, zA2, R.drawable.ic_notification);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0259  */
    /* JADX WARN: Code duplicated, block: B:110:0x027a  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:123:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:124:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:132:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:133:0x0307  */
    /* JADX WARN: Code duplicated, block: B:135:0x0314  */
    /* JADX WARN: Code duplicated, block: B:136:0x0320  */
    /* JADX WARN: Code duplicated, block: B:139:0x032f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0337  */
    /* JADX WARN: Code duplicated, block: B:143:0x033d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0349  */
    /* JADX WARN: Code duplicated, block: B:148:0x0351  */
    /* JADX WARN: Code duplicated, block: B:159:0x037a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0389  */
    /* JADX WARN: Code duplicated, block: B:170:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:171:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:173:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:174:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:176:0x03da  */
    /* JADX WARN: Code duplicated, block: B:177:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:180:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:189:0x0416  */
    /* JADX WARN: Code duplicated, block: B:200:0x043f  */
    /* JADX WARN: Code duplicated, block: B:202:0x044c  */
    /* JADX WARN: Code duplicated, block: B:203:0x0458  */
    /* JADX WARN: Code duplicated, block: B:205:0x0465  */
    /* JADX WARN: Code duplicated, block: B:206:0x0471  */
    /* JADX WARN: Code duplicated, block: B:208:0x047e  */
    /* JADX WARN: Code duplicated, block: B:209:0x048a  */
    /* JADX WARN: Code duplicated, block: B:212:0x0499  */
    /* JADX WARN: Code duplicated, block: B:221:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:232:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:235:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:237:0x051e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0530  */
    /* JADX WARN: Code duplicated, block: B:242:0x053d  */
    /* JADX WARN: Code duplicated, block: B:244:0x054a  */
    /* JADX WARN: Code duplicated, block: B:246:0x0557  */
    /* JADX WARN: Code duplicated, block: B:248:0x087d  */
    /* JADX WARN: Code duplicated, block: B:250:0x0881  */
    /* JADX WARN: Code duplicated, block: B:252:0x0885  */
    /* JADX WARN: Code duplicated, block: B:254:0x0889  */
    /* JADX WARN: Code duplicated, block: B:256:0x088d  */
    /* JADX WARN: Code duplicated, block: B:258:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:260:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:262:0x08db  */
    /* JADX WARN: Code duplicated, block: B:264:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:267:0x0ab4  */
    /* JADX WARN: Code duplicated, block: B:268:0x0ad1  */
    /* JADX WARN: Code duplicated, block: B:270:0x0ae4  */
    /* JADX WARN: Code duplicated, block: B:272:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:274:0x0aec  */
    /* JADX WARN: Code duplicated, block: B:276:0x0af0  */
    /* JADX WARN: Code duplicated, block: B:278:0x0af4  */
    /* JADX WARN: Code duplicated, block: B:280:0x0af8  */
    /* JADX WARN: Code duplicated, block: B:282:0x0afc  */
    /* JADX WARN: Code duplicated, block: B:284:0x0b00  */
    /* JADX WARN: Code duplicated, block: B:286:0x0b04  */
    /* JADX WARN: Code duplicated, block: B:288:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:290:0x0b0c  */
    /* JADX WARN: Code duplicated, block: B:292:0x0b10  */
    /* JADX WARN: Code duplicated, block: B:294:0x0b14  */
    /* JADX WARN: Code duplicated, block: B:296:0x0b18  */
    /* JADX WARN: Code duplicated, block: B:298:0x0b1c  */
    /* JADX WARN: Code duplicated, block: B:300:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:302:0x0b24  */
    /* JADX WARN: Code duplicated, block: B:66:0x017c  */
    /* JADX WARN: Code duplicated, block: B:74:0x018f  */
    /* JADX WARN: Code duplicated, block: B:80:0x019e  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:91:0x020c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0218  */
    /* JADX WARN: Code duplicated, block: B:94:0x0225  */
    /* JADX WARN: Code duplicated, block: B:95:0x0231  */
    /* JADX WARN: Code duplicated, block: B:97:0x023e  */
    /* JADX WARN: Code duplicated, block: B:98:0x024a  */
    public final void n0(WindowStateManager.WindowState windowState) {
        Rect bounds;
        View view;
        boolean z;
        boolean z2;
        boolean zY;
        boolean z3;
        ActivityLandingPageBinding activityLandingPageBinding;
        ActivityLandingPageBinding activityLandingPageBinding2;
        ActivityLandingPageBinding activityLandingPageBinding3;
        ActivityLandingPageBinding activityLandingPageBinding4;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        ActivityLandingPageBinding activityLandingPageBinding5;
        NestedScrollView nestedScrollView;
        ActivityLandingPageBinding activityLandingPageBinding6;
        LinearLayout linearLayout;
        int dimensionPixelSize4;
        int dimensionPixelSize5;
        int dimensionPixelSize6;
        int dimensionPixelSize7;
        int dimensionPixelSize8;
        ActivityLandingPageBinding activityLandingPageBinding7;
        ImageView imageView;
        ActivityLandingPageBinding activityLandingPageBinding8;
        LinearLayout linearLayout2;
        ActivityLandingPageBinding activityLandingPageBinding9;
        TextView textView;
        int dimensionPixelSize9;
        int dimensionPixelSize10;
        int dimensionPixelSize11;
        ActivityLandingPageBinding activityLandingPageBinding10;
        NestedScrollView nestedScrollView2;
        ActivityLandingPageBinding activityLandingPageBinding11;
        LinearLayout linearLayout3;
        int dimensionPixelSize12;
        int dimensionPixelSize13;
        int dimensionPixelSize14;
        ActivityLandingPageBinding activityLandingPageBinding12;
        NestedScrollView nestedScrollView3;
        ActivityLandingPageBinding activityLandingPageBinding13;
        LinearLayout linearLayout4;
        View view2;
        ConstraintSet constraintSet;
        View view3;
        ConstraintSet constraintSet2;
        View view4;
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout constraintLayout;
        int i;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        View view5;
        View view6;
        ConstraintSet constraintSet3;
        int dimensionPixelSize15;
        int dimensionPixelSize16;
        int iApplyDimension;
        int dimensionPixelSize17;
        ViewGroup.LayoutParams layoutParams5;
        ViewGroup.LayoutParams layoutParams6;
        ViewGroup.LayoutParams layoutParams7;
        ViewGroup.LayoutParams layoutParams8;
        ViewGroup.LayoutParams layoutParams9;
        String str = c0;
        Log.d(str, "updateLayoutForOrientation: " + windowState);
        ActivityLandingPageBinding activityLandingPageBinding14 = this.S;
        if (activityLandingPageBinding14 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        UserNoticeScreenLayoutBinding userNoticeScreenLayoutBinding = activityLandingPageBinding14.D;
        ConstraintLayout constraintLayout2 = userNoticeScreenLayoutBinding.I;
        if (constraintLayout2 == null) {
            return;
        }
        LinearLayout linearLayout5 = userNoticeScreenLayoutBinding.D;
        linearLayout5.getClass();
        ActivityLandingPageBinding activityLandingPageBinding15 = this.S;
        if (activityLandingPageBinding15 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        TextView textView2 = activityLandingPageBinding15.D.S;
        textView2.getClass();
        ActivityLandingPageBinding activityLandingPageBinding16 = this.S;
        if (activityLandingPageBinding16 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        TextView textView3 = activityLandingPageBinding16.D.P;
        textView3.getClass();
        View viewR = R(constraintLayout2);
        ConstraintSet constraintSet4 = new ConstraintSet();
        constraintSet4.d(constraintLayout2);
        ActivityLandingPageBinding activityLandingPageBinding17 = this.S;
        if (activityLandingPageBinding17 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        ConstraintLayout constraintLayout3 = activityLandingPageBinding17.C.L;
        if (constraintLayout3 == null) {
            return;
        }
        View viewR2 = R(constraintLayout3);
        ConstraintSet constraintSet5 = new ConstraintSet();
        constraintSet5.d(constraintLayout3);
        ActivityLandingPageBinding activityLandingPageBinding18 = this.S;
        if (activityLandingPageBinding18 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        LinearLayout linearLayout6 = activityLandingPageBinding18.C.E;
        linearLayout6.getClass();
        ActivityLandingPageBinding activityLandingPageBinding19 = this.S;
        if (activityLandingPageBinding19 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        TextView textView4 = activityLandingPageBinding19.C.D;
        textView4.getClass();
        ActivityLandingPageBinding activityLandingPageBinding20 = this.S;
        if (activityLandingPageBinding20 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        TextView textView5 = activityLandingPageBinding20.C.K;
        textView5.getClass();
        ActivityLandingPageBinding activityLandingPageBinding21 = this.S;
        if (activityLandingPageBinding21 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        LayoutAppPermissionBinding layoutAppPermissionBinding = activityLandingPageBinding21.B;
        ConstraintLayout constraintLayout4 = layoutAppPermissionBinding.I;
        if (constraintLayout4 == null) {
            return;
        }
        LinearLayout linearLayout7 = layoutAppPermissionBinding.F;
        linearLayout7.getClass();
        ActivityLandingPageBinding activityLandingPageBinding22 = this.S;
        if (activityLandingPageBinding22 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        TextView textView6 = activityLandingPageBinding22.B.N;
        textView6.getClass();
        ActivityLandingPageBinding activityLandingPageBinding23 = this.S;
        if (activityLandingPageBinding23 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        TextView textView7 = activityLandingPageBinding23.B.M;
        textView7.getClass();
        View viewR3 = R(constraintLayout4);
        ConstraintSet constraintSet6 = new ConstraintSet();
        constraintSet6.d(constraintLayout4);
        ActivityLandingPageBinding activityLandingPageBinding24 = this.S;
        if (activityLandingPageBinding24 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        NpsSurveyLayoutBinding npsSurveyLayoutBinding = activityLandingPageBinding24.A;
        ConstraintLayout constraintLayout5 = npsSurveyLayoutBinding.H;
        if (constraintLayout5 == null) {
            return;
        }
        LinearLayout linearLayout8 = npsSurveyLayoutBinding.E;
        linearLayout8.getClass();
        ActivityLandingPageBinding activityLandingPageBinding25 = this.S;
        if (activityLandingPageBinding25 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        TextView textView8 = activityLandingPageBinding25.A.N;
        textView8.getClass();
        ActivityLandingPageBinding activityLandingPageBinding26 = this.S;
        if (activityLandingPageBinding26 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        AppCompatTextView appCompatTextView = activityLandingPageBinding26.A.M;
        appCompatTextView.getClass();
        View viewR4 = R(constraintLayout5);
        ConstraintSet constraintSet7 = new ConstraintSet();
        constraintSet7.d(constraintLayout5);
        Set set = Utils.a;
        boolean zM = Utils.m(this);
        boolean zA = DisplayUtil.a(this);
        Utils.o(this);
        boolean zV = Utils.v(this);
        boolean z4 = windowState.o;
        boolean z5 = windowState.m;
        boolean z6 = z4 || ((WindowStateManager.WindowState) H().h.getValue()).o || DisplayUtil.b(this);
        try {
            bounds = getWindowManager().getMaximumWindowMetrics().getBounds();
        } catch (Exception unused) {
            bounds = null;
        }
        if (bounds != null) {
            view = viewR;
            boolean z7 = bounds.width() > bounds.height();
            boolean z8 = z7;
            if (getResources().getConfiguration().orientation != 2 || z5 || (zV && z8)) {
                z = true;
            } else {
                z = false;
            }
            if (!zV && z && z6) {
                Set set2 = Utils.a;
                if (Utils.n(this)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            boolean z9 = z;
            zY = Y(windowState);
            if (zV || !z6 || z9) {
                z3 = false;
            } else {
                z3 = true;
            }
            e0(zY);
            activityLandingPageBinding = this.S;
            if (activityLandingPageBinding != null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            UserNoticeScreenLayoutBinding userNoticeScreenLayoutBinding2 = activityLandingPageBinding.D;
            d0(linearLayout5, userNoticeScreenLayoutBinding2.G, userNoticeScreenLayoutBinding2.H, zY);
            activityLandingPageBinding2 = this.S;
            if (activityLandingPageBinding2 != null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            UserConsentLayoutBinding userConsentLayoutBinding = activityLandingPageBinding2.C;
            d0(linearLayout6, userConsentLayoutBinding.G, userConsentLayoutBinding.I, zY);
            activityLandingPageBinding3 = this.S;
            if (activityLandingPageBinding3 != null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            LayoutAppPermissionBinding layoutAppPermissionBinding2 = activityLandingPageBinding3.B;
            d0(linearLayout7, layoutAppPermissionBinding2.G, layoutAppPermissionBinding2.H, zY);
            activityLandingPageBinding4 = this.S;
            if (activityLandingPageBinding4 != null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            NpsSurveyLayoutBinding npsSurveyLayoutBinding2 = activityLandingPageBinding4.A;
            d0(linearLayout8, npsSurveyLayoutBinding2.F, npsSurveyLayoutBinding2.G, zY);
            StringBuilder sb = new StringBuilder("updateLayoutForOrientation: isTwoColumnSupported=");
            sb.append(zY);
            sb.append(", isFullLargeFontAndDisplay=");
            sb.append(z2);
            sb.append(", isParker=");
            e3.C(sb, zV, ", isBigScreenFoldable=", zA, ", isDeviceUnfolded=");
            e3.C(sb, z6, ", isFoldable=", zM, ", state.isLandscape=");
            sb.append(z5);
            Log.d(str, sb.toString());
            if (z3) {
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.user_notice_nested_scroll_padding_parker_unfold);
            } else {
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.user_notice_nested_scroll_padding_candybar);
            }
            if (z3) {
                dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.user_notice_bottom_buttons_padding_parker_unfold);
            } else {
                dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.user_notice_bottom_buttons_padding_candybar);
            }
            if (z3) {
                dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.user_notice_header_text_padding_parker_unfold);
            } else {
                dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.user_notice_header_text_padding_candybar);
            }
            activityLandingPageBinding5 = this.S;
            if (activityLandingPageBinding5 != null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            nestedScrollView = activityLandingPageBinding5.D.K;
            if (nestedScrollView != null && (nestedScrollView.getPaddingLeft() != dimensionPixelSize || nestedScrollView.getPaddingRight() != dimensionPixelSize)) {
                nestedScrollView.setPadding(dimensionPixelSize, nestedScrollView.getPaddingTop(), dimensionPixelSize, nestedScrollView.getPaddingBottom());
            }
            activityLandingPageBinding6 = this.S;
            if (activityLandingPageBinding6 != null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            linearLayout = activityLandingPageBinding6.D.A;
            if (linearLayout != null && (linearLayout.getPaddingLeft() != dimensionPixelSize2 || linearLayout.getPaddingRight() != dimensionPixelSize2)) {
                linearLayout.setPadding(dimensionPixelSize2, linearLayout.getPaddingTop(), dimensionPixelSize2, linearLayout.getPaddingBottom());
            }
            if (linearLayout5.getPaddingLeft() == dimensionPixelSize3 || linearLayout5.getPaddingRight() != dimensionPixelSize3) {
                linearLayout5.setPadding(dimensionPixelSize3, linearLayout5.getPaddingTop(), dimensionPixelSize3, linearLayout5.getPaddingBottom());
            }
            if (z3) {
                dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.user_consent_image_size_parker_unfold);
            } else {
                dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.user_consent_image_size_candybar);
            }
            if (z3) {
                dimensionPixelSize5 = getResources().getDimensionPixelSize(R.dimen.user_consent_image_top_margin_parker_unfold);
            } else {
                dimensionPixelSize5 = getResources().getDimensionPixelSize(R.dimen.user_consent_image_top_margin_candybar);
            }
            if (z3) {
                dimensionPixelSize6 = getResources().getDimensionPixelSize(R.dimen.user_consent_bottom_buttons_padding_parker_unfold);
            } else {
                dimensionPixelSize6 = getResources().getDimensionPixelSize(R.dimen.user_consent_bottom_buttons_padding_candybar);
            }
            if (z3) {
                dimensionPixelSize7 = getResources().getDimensionPixelSize(R.dimen.user_consent_header_text_padding_parker_unfold);
            } else {
                dimensionPixelSize7 = getResources().getDimensionPixelSize(R.dimen.user_consent_header_text_padding_candybar);
            }
            if (z3) {
                dimensionPixelSize8 = getResources().getDimensionPixelSize(R.dimen.user_consent_privacy_url_padding_parker_unfold);
            } else {
                dimensionPixelSize8 = getResources().getDimensionPixelSize(R.dimen.user_consent_privacy_url_padding_candybar);
            }
            activityLandingPageBinding7 = this.S;
            if (activityLandingPageBinding7 != null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            imageView = activityLandingPageBinding7.C.F;
            if (imageView != null) {
                layoutParams9 = imageView.getLayoutParams();
                if (layoutParams9 != null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams9;
                marginLayoutParams.width = dimensionPixelSize4;
                marginLayoutParams.height = dimensionPixelSize4;
                marginLayoutParams.topMargin = dimensionPixelSize5;
                imageView.setLayoutParams(marginLayoutParams);
            }
            activityLandingPageBinding8 = this.S;
            if (activityLandingPageBinding8 != null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            linearLayout2 = activityLandingPageBinding8.C.H;
            if (linearLayout2 != null && (linearLayout2.getPaddingLeft() != dimensionPixelSize6 || linearLayout2.getPaddingRight() != dimensionPixelSize6)) {
                linearLayout2.setPadding(dimensionPixelSize6, linearLayout2.getPaddingTop(), dimensionPixelSize6, linearLayout2.getPaddingBottom());
            }
            if (linearLayout6.getPaddingLeft() == dimensionPixelSize7 || linearLayout6.getPaddingRight() != dimensionPixelSize7) {
                linearLayout6.setPadding(dimensionPixelSize7, linearLayout6.getPaddingTop(), dimensionPixelSize7, linearLayout6.getPaddingBottom());
            }
            activityLandingPageBinding9 = this.S;
            if (activityLandingPageBinding9 != null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            textView = activityLandingPageBinding9.C.J;
            if (textView != null && (textView.getPaddingLeft() != dimensionPixelSize8 || textView.getPaddingRight() != dimensionPixelSize8)) {
                textView.setPadding(dimensionPixelSize8, textView.getPaddingTop(), dimensionPixelSize8, textView.getPaddingBottom());
            }
            if (z3) {
                dimensionPixelSize9 = getResources().getDimensionPixelSize(R.dimen.app_permission_nested_scroll_padding_parker_unfold);
            } else {
                dimensionPixelSize9 = getResources().getDimensionPixelSize(R.dimen.app_permission_nested_scroll_padding_candybar);
            }
            if (z3) {
                dimensionPixelSize10 = getResources().getDimensionPixelSize(R.dimen.app_permission_bottom_buttons_padding_parker_unfold);
            } else {
                dimensionPixelSize10 = getResources().getDimensionPixelSize(R.dimen.app_permission_bottom_buttons_padding_candybar);
            }
            if (z3) {
                dimensionPixelSize11 = getResources().getDimensionPixelSize(R.dimen.app_permission_header_text_padding_parker_unfold);
            } else {
                dimensionPixelSize11 = getResources().getDimensionPixelSize(R.dimen.app_permission_header_text_padding_candybar);
            }
            activityLandingPageBinding10 = this.S;
            if (activityLandingPageBinding10 != null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            nestedScrollView2 = activityLandingPageBinding10.B.J;
            if (nestedScrollView2 != null && (nestedScrollView2.getPaddingLeft() != dimensionPixelSize9 || nestedScrollView2.getPaddingRight() != dimensionPixelSize9)) {
                nestedScrollView2.setPadding(dimensionPixelSize9, nestedScrollView2.getPaddingTop(), dimensionPixelSize9, nestedScrollView2.getPaddingBottom());
            }
            activityLandingPageBinding11 = this.S;
            if (activityLandingPageBinding11 != null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            linearLayout3 = activityLandingPageBinding11.B.C;
            if (linearLayout3 != null && (linearLayout3.getPaddingLeft() != dimensionPixelSize10 || linearLayout3.getPaddingRight() != dimensionPixelSize10)) {
                linearLayout3.setPadding(dimensionPixelSize10, linearLayout3.getPaddingTop(), dimensionPixelSize10, linearLayout3.getPaddingBottom());
            }
            if (linearLayout7.getPaddingLeft() == dimensionPixelSize11 || linearLayout7.getPaddingRight() != dimensionPixelSize11) {
                linearLayout7.setPadding(dimensionPixelSize11, linearLayout7.getPaddingTop(), dimensionPixelSize11, linearLayout7.getPaddingBottom());
            }
            if (z3) {
                dimensionPixelSize12 = getResources().getDimensionPixelSize(R.dimen.nps_nested_scroll_padding_parker_unfold);
            } else {
                dimensionPixelSize12 = getResources().getDimensionPixelSize(R.dimen.nps_nested_scroll_padding_candybar);
            }
            if (z3) {
                dimensionPixelSize13 = getResources().getDimensionPixelSize(R.dimen.nps_bottom_buttons_padding_parker_unfold);
            } else {
                dimensionPixelSize13 = getResources().getDimensionPixelSize(R.dimen.nps_bottom_buttons_padding_candybar);
            }
            if (z3) {
                dimensionPixelSize14 = getResources().getDimensionPixelSize(R.dimen.nps_header_text_padding_parker_unfold);
            } else {
                dimensionPixelSize14 = getResources().getDimensionPixelSize(R.dimen.nps_header_text_padding_candybar);
            }
            activityLandingPageBinding12 = this.S;
            if (activityLandingPageBinding12 != null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            nestedScrollView3 = activityLandingPageBinding12.A.I;
            if (nestedScrollView3 != null && (nestedScrollView3.getPaddingLeft() != dimensionPixelSize12 || nestedScrollView3.getPaddingRight() != dimensionPixelSize12)) {
                nestedScrollView3.setPadding(dimensionPixelSize12, nestedScrollView3.getPaddingTop(), dimensionPixelSize12, nestedScrollView3.getPaddingBottom());
            }
            activityLandingPageBinding13 = this.S;
            if (activityLandingPageBinding13 != null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            linearLayout4 = activityLandingPageBinding13.A.A;
            if (linearLayout4 != null && (linearLayout4.getPaddingLeft() != dimensionPixelSize13 || linearLayout4.getPaddingRight() != dimensionPixelSize13)) {
                linearLayout4.setPadding(dimensionPixelSize13, linearLayout4.getPaddingTop(), dimensionPixelSize13, linearLayout4.getPaddingBottom());
            }
            if (linearLayout8.getPaddingLeft() == dimensionPixelSize14 || linearLayout8.getPaddingRight() != dimensionPixelSize14) {
                linearLayout8.setPadding(dimensionPixelSize14, linearLayout8.getPaddingTop(), dimensionPixelSize14, linearLayout8.getPaddingBottom());
            }
            if (zY) {
                dimensionPixelSize15 = getResources().getDimensionPixelSize(R.dimen.size_104dp);
                dimensionPixelSize16 = getResources().getDimensionPixelSize(R.dimen.size_16dp);
                iApplyDimension = (int) TypedValue.applyDimension(1, 1.5f, getResources().getDisplayMetrics());
                if (iApplyDimension < 2) {
                    iApplyDimension = 2;
                }
                dimensionPixelSize17 = getResources().getDimensionPixelSize(R.dimen.size_48dp);
                layoutParams5 = linearLayout5.getLayoutParams();
                if (layoutParams5 != null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5;
                marginLayoutParams2.topMargin = dimensionPixelSize16;
                linearLayout5.setLayoutParams(marginLayoutParams2);
                layoutParams6 = linearLayout6.getLayoutParams();
                if (layoutParams6 != null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams6;
                marginLayoutParams3.topMargin = dimensionPixelSize16;
                linearLayout6.setLayoutParams(marginLayoutParams3);
                layoutParams7 = linearLayout7.getLayoutParams();
                if (layoutParams7 != null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams7;
                marginLayoutParams4.topMargin = dimensionPixelSize16;
                linearLayout7.setLayoutParams(marginLayoutParams4);
                layoutParams8 = linearLayout8.getLayoutParams();
                if (layoutParams8 != null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams8;
                marginLayoutParams5.topMargin = dimensionPixelSize16;
                linearLayout8.setLayoutParams(marginLayoutParams5);
                constraintSet4.e(R.id.left_header_container, 6, 0, 6);
                constraintSet4.e(R.id.left_header_container, 3, 0, 3);
                constraintSet4.c(R.id.left_header_container, 4);
                constraintSet4.e(R.id.left_header_container, 7, view.getId(), 6);
                constraintSet4.i(R.id.left_header_container, 0);
                constraintSet4.g(R.id.left_header_container, -2);
                constraintSet4.h(0.5f);
                linearLayout5.setGravity(8388611);
                textView2.setGravity(8388611);
                textView3.setGravity(8388611);
                View view7 = view;
                view7.setVisibility(0);
                view7.bringToFront();
                constraintSet4.e(view7.getId(), 6, R.id.left_header_container, 7);
                constraintSet4.e(view7.getId(), 7, R.id.nestedScrollView, 6);
                view2 = viewR2;
                constraintSet4.f(view7.getId(), 3, 0, 3, dimensionPixelSize17);
                constraintSet4.f(view7.getId(), 4, 0, 4, dimensionPixelSize17);
                constraintSet4.i(view7.getId(), iApplyDimension);
                constraintSet4.g(view7.getId(), 0);
                constraintSet4.e(R.id.nestedScrollView, 6, view7.getId(), 7);
                constraintSet4.e(R.id.nestedScrollView, 7, 0, 7);
                constraintSet4.f(R.id.nestedScrollView, 3, 0, 3, dimensionPixelSize15);
                constraintSet4.q(R.id.nestedScrollView, 3, dimensionPixelSize15);
                constraintSet4.e(R.id.nestedScrollView, 4, R.id.bottom_buttons_layout, 3);
                constraintSet4.i(R.id.nestedScrollView, 0);
                constraintSet4.g(R.id.nestedScrollView, 0);
                constraintSet4.e(R.id.bottom_buttons_layout, 6, view7.getId(), 7);
                constraintSet4.e(R.id.bottom_buttons_layout, 7, 0, 7);
                constraintSet4.e(R.id.bottom_buttons_layout, 4, 0, 4);
                constraintSet4.c(R.id.bottom_buttons_layout, 3);
                constraintSet4.i(R.id.bottom_buttons_layout, 0);
                constraintSet4.g(R.id.bottom_buttons_layout, -2);
                constraintSet5.e(R.id.left_header_container, 6, 0, 6);
                constraintSet5.e(R.id.left_header_container, 3, 0, 3);
                constraintSet5.c(R.id.left_header_container, 4);
                constraintSet5.e(R.id.left_header_container, 7, view2.getId(), 6);
                constraintSet5.i(R.id.left_header_container, 0);
                constraintSet5.g(R.id.left_header_container, -2);
                constraintSet5.h(0.5f);
                linearLayout6.setGravity(8388611);
                textView4.setGravity(8388611);
                textView5.setGravity(8388611);
                view2.setVisibility(0);
                view2.bringToFront();
                constraintSet5.e(view2.getId(), 6, R.id.left_header_container, 7);
                constraintSet5.e(view2.getId(), 7, R.id.scrollview, 6);
                constraintSet5.f(view2.getId(), 3, 0, 3, dimensionPixelSize17);
                constraintSet5.f(view2.getId(), 4, 0, 4, dimensionPixelSize17);
                constraintSet = constraintSet5;
                constraintSet.i(view2.getId(), iApplyDimension);
                constraintSet.g(view2.getId(), 0);
                constraintSet.e(R.id.scrollview, 6, view2.getId(), 7);
                constraintSet.e(R.id.scrollview, 7, 0, 7);
                constraintSet.e(R.id.scrollview, 3, 0, 3);
                constraintSet.e(R.id.scrollview, 4, R.id.ll_btn, 3);
                constraintSet.q(R.id.scrollview, 3, dimensionPixelSize15);
                constraintSet.i(R.id.scrollview, 0);
                constraintSet.g(R.id.scrollview, 0);
                constraintSet.e(R.id.ll_btn, 6, view2.getId(), 7);
                constraintSet.e(R.id.ll_btn, 7, 0, 7);
                constraintSet.e(R.id.ll_btn, 4, 0, 4);
                constraintSet.c(R.id.ll_btn, 3);
                constraintSet.i(R.id.ll_btn, 0);
                constraintSet.g(R.id.ll_btn, -2);
                constraintSet2 = constraintSet6;
                constraintSet2.e(R.id.left_header_container, 6, 0, 6);
                constraintSet2.e(R.id.left_header_container, 3, 0, 3);
                constraintSet2.c(R.id.left_header_container, 4);
                constraintSet2.e(R.id.left_header_container, 7, viewR3.getId(), 6);
                constraintSet2.i(R.id.left_header_container, 0);
                constraintSet2.g(R.id.left_header_container, -2);
                constraintSet2.h(0.5f);
                linearLayout7.setGravity(8388611);
                textView6.setGravity(8388611);
                textView7.setGravity(8388611);
                view3 = viewR3;
                view3.setVisibility(0);
                view3.bringToFront();
                constraintSet2.e(view3.getId(), 6, R.id.left_header_container, 7);
                constraintSet2.e(view3.getId(), 7, R.id.nestedScrollView, 6);
                constraintSet2.f(view3.getId(), 3, 0, 3, dimensionPixelSize17);
                constraintSet2.f(view3.getId(), 4, 0, 4, dimensionPixelSize17);
                constraintSet2.i(view3.getId(), iApplyDimension);
                constraintSet2.g(view3.getId(), 0);
                constraintSet2.e(R.id.nestedScrollView, 6, view3.getId(), 7);
                constraintSet2.e(R.id.nestedScrollView, 7, 0, 7);
                constraintSet2.f(R.id.nestedScrollView, 3, 0, 3, dimensionPixelSize15);
                constraintSet2.q(R.id.nestedScrollView, 3, dimensionPixelSize15);
                constraintSet2.e(R.id.nestedScrollView, 4, R.id.bottom_buttons_layout, 3);
                constraintSet2.i(R.id.nestedScrollView, 0);
                constraintSet2.g(R.id.nestedScrollView, 0);
                constraintSet2.e(R.id.bottom_buttons_layout, 6, view3.getId(), 7);
                constraintSet2.e(R.id.bottom_buttons_layout, 7, 0, 7);
                constraintSet2.e(R.id.bottom_buttons_layout, 4, 0, 4);
                constraintSet2.c(R.id.bottom_buttons_layout, 3);
                constraintSet2.i(R.id.bottom_buttons_layout, 0);
                constraintSet2.g(R.id.bottom_buttons_layout, -2);
                constraintSet7.e(R.id.left_header_container, 6, 0, 6);
                constraintSet7.e(R.id.left_header_container, 3, 0, 3);
                constraintSet7.c(R.id.left_header_container, 4);
                constraintSet7.e(R.id.left_header_container, 7, viewR4.getId(), 6);
                constraintSet7.i(R.id.left_header_container, 0);
                constraintSet7.g(R.id.left_header_container, -2);
                constraintSet7.h(0.5f);
                linearLayout8.setGravity(8388611);
                textView8.setGravity(8388611);
                appCompatTextView.setGravity(8388611);
                viewR4.setVisibility(0);
                viewR4.bringToFront();
                constraintSet7.e(viewR4.getId(), 6, R.id.left_header_container, 7);
                constraintSet7.e(viewR4.getId(), 7, R.id.nestedScrollView, 6);
                constraintSet7.f(viewR4.getId(), 3, 0, 3, dimensionPixelSize17);
                constraintSet7.f(viewR4.getId(), 4, 0, 4, dimensionPixelSize17);
                constraintSet7.i(viewR4.getId(), iApplyDimension);
                constraintSet7.g(viewR4.getId(), 0);
                constraintSet7.e(R.id.nestedScrollView, 6, viewR4.getId(), 7);
                constraintSet7.e(R.id.nestedScrollView, 7, 0, 7);
                constraintSet7.f(R.id.nestedScrollView, 3, 0, 3, dimensionPixelSize15);
                constraintSet7.q(R.id.nestedScrollView, 3, dimensionPixelSize15);
                constraintSet7.e(R.id.nestedScrollView, 4, R.id.bottomButtonsLayout, 3);
                constraintSet7.i(R.id.nestedScrollView, 0);
                constraintSet7.g(R.id.nestedScrollView, 0);
                constraintSet7.e(R.id.bottomButtonsLayout, 6, viewR4.getId(), 7);
                constraintSet7.e(R.id.bottomButtonsLayout, 7, 0, 7);
                constraintSet7.e(R.id.bottomButtonsLayout, 4, 0, 4);
                constraintSet7.c(R.id.bottomButtonsLayout, 3);
                constraintSet7.i(R.id.bottomButtonsLayout, 0);
                constraintSet7.g(R.id.bottomButtonsLayout, -2);
                view6 = viewR4;
                constraintSet3 = constraintSet7;
                view5 = view7;
                constraintLayout = constraintLayout3;
                i = 0;
            } else {
                view2 = viewR2;
                constraintSet = constraintSet5;
                view3 = viewR3;
                constraintSet2 = constraintSet6;
                view4 = view;
                layoutParams = linearLayout5.getLayoutParams();
                if (layoutParams != null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams;
                constraintLayout = constraintLayout3;
                i = 0;
                marginLayoutParams6.topMargin = 0;
                linearLayout5.setLayoutParams(marginLayoutParams6);
                layoutParams2 = linearLayout6.getLayoutParams();
                if (layoutParams2 != null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams7.topMargin = 0;
                linearLayout6.setLayoutParams(marginLayoutParams7);
                layoutParams3 = linearLayout7.getLayoutParams();
                if (layoutParams3 != null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams8 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams8.topMargin = 0;
                linearLayout7.setLayoutParams(marginLayoutParams8);
                layoutParams4 = linearLayout8.getLayoutParams();
                if (layoutParams4 != null) {
                    h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams9 = (ViewGroup.MarginLayoutParams) layoutParams4;
                marginLayoutParams9.topMargin = 0;
                linearLayout8.setLayoutParams(marginLayoutParams9);
                view4.setVisibility(8);
                view2.setVisibility(8);
                view3.setVisibility(8);
                viewR4.setVisibility(8);
                constraintSet4.e(R.id.left_header_container, 6, 0, 6);
                constraintSet4.e(R.id.left_header_container, 7, 0, 7);
                constraintSet4.e(R.id.left_header_container, 3, 0, 3);
                constraintSet4.c(R.id.left_header_container, 4);
                constraintSet4.i(R.id.left_header_container, 0);
                constraintSet4.g(R.id.left_header_container, -2);
                constraintSet4.h(1.0f);
                linearLayout5.setGravity(1);
                textView2.setGravity(17);
                textView3.setGravity(17);
                constraintSet4.e(R.id.nestedScrollView, 6, 0, 6);
                constraintSet4.e(R.id.nestedScrollView, 7, 0, 7);
                view5 = view4;
                view6 = viewR4;
                constraintSet4.f(R.id.nestedScrollView, 3, R.id.left_header_container, 4, 0);
                constraintSet4.q(R.id.nestedScrollView, 3, 0);
                constraintSet4.e(R.id.nestedScrollView, 4, R.id.bottom_buttons_layout, 3);
                constraintSet4.i(R.id.nestedScrollView, 0);
                constraintSet4.g(R.id.nestedScrollView, 0);
                constraintSet4.e(R.id.bottom_buttons_layout, 6, 0, 6);
                constraintSet4.e(R.id.bottom_buttons_layout, 7, 0, 7);
                constraintSet4.e(R.id.bottom_buttons_layout, 4, 0, 4);
                constraintSet4.c(R.id.bottom_buttons_layout, 3);
                constraintSet4.i(R.id.bottom_buttons_layout, 0);
                constraintSet4.g(R.id.bottom_buttons_layout, -2);
                constraintSet.e(R.id.left_header_container, 6, 0, 6);
                constraintSet.e(R.id.left_header_container, 7, 0, 7);
                constraintSet.e(R.id.left_header_container, 3, 0, 3);
                constraintSet.c(R.id.left_header_container, 4);
                constraintSet.i(R.id.left_header_container, 0);
                constraintSet.g(R.id.left_header_container, -2);
                constraintSet.h(1.0f);
                linearLayout6.setGravity(1);
                textView4.setGravity(17);
                textView5.setGravity(17);
                constraintSet.e(R.id.scrollview, 6, 0, 6);
                constraintSet.e(R.id.scrollview, 7, 0, 7);
                constraintSet.e(R.id.scrollview, 3, R.id.left_header_container, 4);
                constraintSet.q(R.id.scrollview, 3, 0);
                constraintSet.e(R.id.scrollview, 4, R.id.ll_btn, 3);
                constraintSet.i(R.id.scrollview, 0);
                constraintSet.g(R.id.scrollview, 0);
                constraintSet.e(R.id.ll_btn, 6, 0, 6);
                constraintSet.e(R.id.ll_btn, 7, 0, 7);
                constraintSet.e(R.id.ll_btn, 4, 0, 4);
                constraintSet.c(R.id.ll_btn, 3);
                constraintSet.i(R.id.ll_btn, 0);
                constraintSet.g(R.id.ll_btn, -2);
                constraintSet2.e(R.id.left_header_container, 6, 0, 6);
                constraintSet2.e(R.id.left_header_container, 7, 0, 7);
                constraintSet2.e(R.id.left_header_container, 3, 0, 3);
                constraintSet2.c(R.id.left_header_container, 4);
                constraintSet2.i(R.id.left_header_container, 0);
                constraintSet2.g(R.id.left_header_container, -2);
                constraintSet2.h(1.0f);
                linearLayout7.setGravity(1);
                textView6.setGravity(17);
                textView7.setGravity(17);
                constraintSet2.e(R.id.nestedScrollView, 6, 0, 6);
                constraintSet2.e(R.id.nestedScrollView, 7, 0, 7);
                constraintSet2.f(R.id.nestedScrollView, 3, R.id.left_header_container, 4, 0);
                constraintSet2.q(R.id.nestedScrollView, 3, 0);
                constraintSet2.e(R.id.nestedScrollView, 4, R.id.bottom_buttons_layout, 3);
                constraintSet2.i(R.id.nestedScrollView, 0);
                constraintSet2.g(R.id.nestedScrollView, 0);
                constraintSet2.e(R.id.bottom_buttons_layout, 6, 0, 6);
                constraintSet2.e(R.id.bottom_buttons_layout, 7, 0, 7);
                constraintSet2.e(R.id.bottom_buttons_layout, 4, 0, 4);
                constraintSet2.c(R.id.bottom_buttons_layout, 3);
                constraintSet2.i(R.id.bottom_buttons_layout, 0);
                constraintSet2.g(R.id.bottom_buttons_layout, -2);
                constraintSet7.e(R.id.left_header_container, 6, 0, 6);
                constraintSet7.e(R.id.left_header_container, 7, 0, 7);
                constraintSet7.e(R.id.left_header_container, 3, 0, 3);
                constraintSet7.c(R.id.left_header_container, 4);
                constraintSet7.i(R.id.left_header_container, 0);
                constraintSet7.g(R.id.left_header_container, -2);
                constraintSet7.h(1.0f);
                linearLayout8.setGravity(1);
                textView8.setGravity(17);
                appCompatTextView.setGravity(17);
                constraintSet7.e(R.id.nestedScrollView, 6, 0, 6);
                constraintSet7.e(R.id.nestedScrollView, 7, 0, 7);
                constraintSet7.f(R.id.nestedScrollView, 3, R.id.left_header_container, 4, 0);
                constraintSet3 = constraintSet7;
                constraintSet3.q(R.id.nestedScrollView, 3, 0);
                constraintSet3.e(R.id.nestedScrollView, 4, R.id.bottomButtonsLayout, 3);
                constraintSet3.i(R.id.nestedScrollView, 0);
                constraintSet3.g(R.id.nestedScrollView, 0);
                constraintSet3.e(R.id.bottomButtonsLayout, 6, 0, 6);
                constraintSet3.e(R.id.bottomButtonsLayout, 7, 0, 7);
                constraintSet3.e(R.id.bottomButtonsLayout, 4, 0, 4);
                constraintSet3.c(R.id.bottomButtonsLayout, 3);
                constraintSet3.i(R.id.bottomButtonsLayout, 0);
                constraintSet3.g(R.id.bottomButtonsLayout, -2);
            }
            constraintSet4.a(constraintLayout2);
            constraintSet.a(constraintLayout);
            constraintSet2.a(constraintLayout4);
            constraintSet3.a(constraintLayout5);
            if (zY) {
                view5.setVisibility(8);
                view2.setVisibility(8);
                view3.setVisibility(8);
                view6.setVisibility(8);
                return;
            }
            View view8 = view5;
            view8.setVisibility(i);
            view8.bringToFront();
            view2.setVisibility(i);
            view2.bringToFront();
            view3.setVisibility(i);
            view3.bringToFront();
            View view9 = view6;
            view9.setVisibility(i);
            view9.bringToFront();
        }
        view = viewR;
        boolean z10 = z7;
        if (getResources().getConfiguration().orientation != 2) {
            z = true;
        } else {
            z = true;
        }
        if (!zV) {
            z2 = false;
        } else {
            z2 = false;
        }
        boolean z11 = z;
        zY = Y(windowState);
        if (zV) {
            z3 = false;
        } else {
            z3 = false;
        }
        e0(zY);
        activityLandingPageBinding = this.S;
        if (activityLandingPageBinding != null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        UserNoticeScreenLayoutBinding userNoticeScreenLayoutBinding3 = activityLandingPageBinding.D;
        d0(linearLayout5, userNoticeScreenLayoutBinding3.G, userNoticeScreenLayoutBinding3.H, zY);
        activityLandingPageBinding2 = this.S;
        if (activityLandingPageBinding2 != null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        UserConsentLayoutBinding userConsentLayoutBinding2 = activityLandingPageBinding2.C;
        d0(linearLayout6, userConsentLayoutBinding2.G, userConsentLayoutBinding2.I, zY);
        activityLandingPageBinding3 = this.S;
        if (activityLandingPageBinding3 != null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        LayoutAppPermissionBinding layoutAppPermissionBinding3 = activityLandingPageBinding3.B;
        d0(linearLayout7, layoutAppPermissionBinding3.G, layoutAppPermissionBinding3.H, zY);
        activityLandingPageBinding4 = this.S;
        if (activityLandingPageBinding4 != null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        NpsSurveyLayoutBinding npsSurveyLayoutBinding3 = activityLandingPageBinding4.A;
        d0(linearLayout8, npsSurveyLayoutBinding3.F, npsSurveyLayoutBinding3.G, zY);
        StringBuilder sb2 = new StringBuilder("updateLayoutForOrientation: isTwoColumnSupported=");
        sb2.append(zY);
        sb2.append(", isFullLargeFontAndDisplay=");
        sb2.append(z2);
        sb2.append(", isParker=");
        e3.C(sb2, zV, ", isBigScreenFoldable=", zA, ", isDeviceUnfolded=");
        e3.C(sb2, z6, ", isFoldable=", zM, ", state.isLandscape=");
        sb2.append(z5);
        Log.d(str, sb2.toString());
        if (z3) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.user_notice_nested_scroll_padding_parker_unfold);
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.user_notice_nested_scroll_padding_candybar);
        }
        if (z3) {
            dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.user_notice_bottom_buttons_padding_parker_unfold);
        } else {
            dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.user_notice_bottom_buttons_padding_candybar);
        }
        if (z3) {
            dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.user_notice_header_text_padding_parker_unfold);
        } else {
            dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.user_notice_header_text_padding_candybar);
        }
        activityLandingPageBinding5 = this.S;
        if (activityLandingPageBinding5 != null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        nestedScrollView = activityLandingPageBinding5.D.K;
        if (nestedScrollView != null) {
            nestedScrollView.setPadding(dimensionPixelSize, nestedScrollView.getPaddingTop(), dimensionPixelSize, nestedScrollView.getPaddingBottom());
        }
        activityLandingPageBinding6 = this.S;
        if (activityLandingPageBinding6 != null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        linearLayout = activityLandingPageBinding6.D.A;
        if (linearLayout != null) {
            linearLayout.setPadding(dimensionPixelSize2, linearLayout.getPaddingTop(), dimensionPixelSize2, linearLayout.getPaddingBottom());
        }
        if (linearLayout5.getPaddingLeft() == dimensionPixelSize3) {
            linearLayout5.setPadding(dimensionPixelSize3, linearLayout5.getPaddingTop(), dimensionPixelSize3, linearLayout5.getPaddingBottom());
        } else {
            linearLayout5.setPadding(dimensionPixelSize3, linearLayout5.getPaddingTop(), dimensionPixelSize3, linearLayout5.getPaddingBottom());
        }
        if (z3) {
            dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.user_consent_image_size_parker_unfold);
        } else {
            dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.user_consent_image_size_candybar);
        }
        if (z3) {
            dimensionPixelSize5 = getResources().getDimensionPixelSize(R.dimen.user_consent_image_top_margin_parker_unfold);
        } else {
            dimensionPixelSize5 = getResources().getDimensionPixelSize(R.dimen.user_consent_image_top_margin_candybar);
        }
        if (z3) {
            dimensionPixelSize6 = getResources().getDimensionPixelSize(R.dimen.user_consent_bottom_buttons_padding_parker_unfold);
        } else {
            dimensionPixelSize6 = getResources().getDimensionPixelSize(R.dimen.user_consent_bottom_buttons_padding_candybar);
        }
        if (z3) {
            dimensionPixelSize7 = getResources().getDimensionPixelSize(R.dimen.user_consent_header_text_padding_parker_unfold);
        } else {
            dimensionPixelSize7 = getResources().getDimensionPixelSize(R.dimen.user_consent_header_text_padding_candybar);
        }
        if (z3) {
            dimensionPixelSize8 = getResources().getDimensionPixelSize(R.dimen.user_consent_privacy_url_padding_parker_unfold);
        } else {
            dimensionPixelSize8 = getResources().getDimensionPixelSize(R.dimen.user_consent_privacy_url_padding_candybar);
        }
        activityLandingPageBinding7 = this.S;
        if (activityLandingPageBinding7 != null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        imageView = activityLandingPageBinding7.C.F;
        if (imageView != null) {
            layoutParams9 = imageView.getLayoutParams();
            if (layoutParams9 != null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams10 = (ViewGroup.MarginLayoutParams) layoutParams9;
            marginLayoutParams10.width = dimensionPixelSize4;
            marginLayoutParams10.height = dimensionPixelSize4;
            marginLayoutParams10.topMargin = dimensionPixelSize5;
            imageView.setLayoutParams(marginLayoutParams10);
        }
        activityLandingPageBinding8 = this.S;
        if (activityLandingPageBinding8 != null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        linearLayout2 = activityLandingPageBinding8.C.H;
        if (linearLayout2 != null) {
            linearLayout2.setPadding(dimensionPixelSize6, linearLayout2.getPaddingTop(), dimensionPixelSize6, linearLayout2.getPaddingBottom());
        }
        if (linearLayout6.getPaddingLeft() == dimensionPixelSize7) {
            linearLayout6.setPadding(dimensionPixelSize7, linearLayout6.getPaddingTop(), dimensionPixelSize7, linearLayout6.getPaddingBottom());
        } else {
            linearLayout6.setPadding(dimensionPixelSize7, linearLayout6.getPaddingTop(), dimensionPixelSize7, linearLayout6.getPaddingBottom());
        }
        activityLandingPageBinding9 = this.S;
        if (activityLandingPageBinding9 != null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        textView = activityLandingPageBinding9.C.J;
        if (textView != null) {
            textView.setPadding(dimensionPixelSize8, textView.getPaddingTop(), dimensionPixelSize8, textView.getPaddingBottom());
        }
        if (z3) {
            dimensionPixelSize9 = getResources().getDimensionPixelSize(R.dimen.app_permission_nested_scroll_padding_parker_unfold);
        } else {
            dimensionPixelSize9 = getResources().getDimensionPixelSize(R.dimen.app_permission_nested_scroll_padding_candybar);
        }
        if (z3) {
            dimensionPixelSize10 = getResources().getDimensionPixelSize(R.dimen.app_permission_bottom_buttons_padding_parker_unfold);
        } else {
            dimensionPixelSize10 = getResources().getDimensionPixelSize(R.dimen.app_permission_bottom_buttons_padding_candybar);
        }
        if (z3) {
            dimensionPixelSize11 = getResources().getDimensionPixelSize(R.dimen.app_permission_header_text_padding_parker_unfold);
        } else {
            dimensionPixelSize11 = getResources().getDimensionPixelSize(R.dimen.app_permission_header_text_padding_candybar);
        }
        activityLandingPageBinding10 = this.S;
        if (activityLandingPageBinding10 != null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        nestedScrollView2 = activityLandingPageBinding10.B.J;
        if (nestedScrollView2 != null) {
            nestedScrollView2.setPadding(dimensionPixelSize9, nestedScrollView2.getPaddingTop(), dimensionPixelSize9, nestedScrollView2.getPaddingBottom());
        }
        activityLandingPageBinding11 = this.S;
        if (activityLandingPageBinding11 != null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        linearLayout3 = activityLandingPageBinding11.B.C;
        if (linearLayout3 != null) {
            linearLayout3.setPadding(dimensionPixelSize10, linearLayout3.getPaddingTop(), dimensionPixelSize10, linearLayout3.getPaddingBottom());
        }
        if (linearLayout7.getPaddingLeft() == dimensionPixelSize11) {
            linearLayout7.setPadding(dimensionPixelSize11, linearLayout7.getPaddingTop(), dimensionPixelSize11, linearLayout7.getPaddingBottom());
        } else {
            linearLayout7.setPadding(dimensionPixelSize11, linearLayout7.getPaddingTop(), dimensionPixelSize11, linearLayout7.getPaddingBottom());
        }
        if (z3) {
            dimensionPixelSize12 = getResources().getDimensionPixelSize(R.dimen.nps_nested_scroll_padding_parker_unfold);
        } else {
            dimensionPixelSize12 = getResources().getDimensionPixelSize(R.dimen.nps_nested_scroll_padding_candybar);
        }
        if (z3) {
            dimensionPixelSize13 = getResources().getDimensionPixelSize(R.dimen.nps_bottom_buttons_padding_parker_unfold);
        } else {
            dimensionPixelSize13 = getResources().getDimensionPixelSize(R.dimen.nps_bottom_buttons_padding_candybar);
        }
        if (z3) {
            dimensionPixelSize14 = getResources().getDimensionPixelSize(R.dimen.nps_header_text_padding_parker_unfold);
        } else {
            dimensionPixelSize14 = getResources().getDimensionPixelSize(R.dimen.nps_header_text_padding_candybar);
        }
        activityLandingPageBinding12 = this.S;
        if (activityLandingPageBinding12 != null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        nestedScrollView3 = activityLandingPageBinding12.A.I;
        if (nestedScrollView3 != null) {
            nestedScrollView3.setPadding(dimensionPixelSize12, nestedScrollView3.getPaddingTop(), dimensionPixelSize12, nestedScrollView3.getPaddingBottom());
        }
        activityLandingPageBinding13 = this.S;
        if (activityLandingPageBinding13 != null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        linearLayout4 = activityLandingPageBinding13.A.A;
        if (linearLayout4 != null) {
            linearLayout4.setPadding(dimensionPixelSize13, linearLayout4.getPaddingTop(), dimensionPixelSize13, linearLayout4.getPaddingBottom());
        }
        if (linearLayout8.getPaddingLeft() == dimensionPixelSize14) {
            linearLayout8.setPadding(dimensionPixelSize14, linearLayout8.getPaddingTop(), dimensionPixelSize14, linearLayout8.getPaddingBottom());
        } else {
            linearLayout8.setPadding(dimensionPixelSize14, linearLayout8.getPaddingTop(), dimensionPixelSize14, linearLayout8.getPaddingBottom());
        }
        if (zY) {
            dimensionPixelSize15 = getResources().getDimensionPixelSize(R.dimen.size_104dp);
            dimensionPixelSize16 = getResources().getDimensionPixelSize(R.dimen.size_16dp);
            iApplyDimension = (int) TypedValue.applyDimension(1, 1.5f, getResources().getDisplayMetrics());
            if (iApplyDimension < 2) {
                iApplyDimension = 2;
            }
            dimensionPixelSize17 = getResources().getDimensionPixelSize(R.dimen.size_48dp);
            layoutParams5 = linearLayout5.getLayoutParams();
            if (layoutParams5 != null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams11 = (ViewGroup.MarginLayoutParams) layoutParams5;
            marginLayoutParams11.topMargin = dimensionPixelSize16;
            linearLayout5.setLayoutParams(marginLayoutParams11);
            layoutParams6 = linearLayout6.getLayoutParams();
            if (layoutParams6 != null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams12 = (ViewGroup.MarginLayoutParams) layoutParams6;
            marginLayoutParams12.topMargin = dimensionPixelSize16;
            linearLayout6.setLayoutParams(marginLayoutParams12);
            layoutParams7 = linearLayout7.getLayoutParams();
            if (layoutParams7 != null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams13 = (ViewGroup.MarginLayoutParams) layoutParams7;
            marginLayoutParams13.topMargin = dimensionPixelSize16;
            linearLayout7.setLayoutParams(marginLayoutParams13);
            layoutParams8 = linearLayout8.getLayoutParams();
            if (layoutParams8 != null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams14 = (ViewGroup.MarginLayoutParams) layoutParams8;
            marginLayoutParams14.topMargin = dimensionPixelSize16;
            linearLayout8.setLayoutParams(marginLayoutParams14);
            constraintSet4.e(R.id.left_header_container, 6, 0, 6);
            constraintSet4.e(R.id.left_header_container, 3, 0, 3);
            constraintSet4.c(R.id.left_header_container, 4);
            constraintSet4.e(R.id.left_header_container, 7, view.getId(), 6);
            constraintSet4.i(R.id.left_header_container, 0);
            constraintSet4.g(R.id.left_header_container, -2);
            constraintSet4.h(0.5f);
            linearLayout5.setGravity(8388611);
            textView2.setGravity(8388611);
            textView3.setGravity(8388611);
            View view10 = view;
            view10.setVisibility(0);
            view10.bringToFront();
            constraintSet4.e(view10.getId(), 6, R.id.left_header_container, 7);
            constraintSet4.e(view10.getId(), 7, R.id.nestedScrollView, 6);
            view2 = viewR2;
            constraintSet4.f(view10.getId(), 3, 0, 3, dimensionPixelSize17);
            constraintSet4.f(view10.getId(), 4, 0, 4, dimensionPixelSize17);
            constraintSet4.i(view10.getId(), iApplyDimension);
            constraintSet4.g(view10.getId(), 0);
            constraintSet4.e(R.id.nestedScrollView, 6, view10.getId(), 7);
            constraintSet4.e(R.id.nestedScrollView, 7, 0, 7);
            constraintSet4.f(R.id.nestedScrollView, 3, 0, 3, dimensionPixelSize15);
            constraintSet4.q(R.id.nestedScrollView, 3, dimensionPixelSize15);
            constraintSet4.e(R.id.nestedScrollView, 4, R.id.bottom_buttons_layout, 3);
            constraintSet4.i(R.id.nestedScrollView, 0);
            constraintSet4.g(R.id.nestedScrollView, 0);
            constraintSet4.e(R.id.bottom_buttons_layout, 6, view10.getId(), 7);
            constraintSet4.e(R.id.bottom_buttons_layout, 7, 0, 7);
            constraintSet4.e(R.id.bottom_buttons_layout, 4, 0, 4);
            constraintSet4.c(R.id.bottom_buttons_layout, 3);
            constraintSet4.i(R.id.bottom_buttons_layout, 0);
            constraintSet4.g(R.id.bottom_buttons_layout, -2);
            constraintSet5.e(R.id.left_header_container, 6, 0, 6);
            constraintSet5.e(R.id.left_header_container, 3, 0, 3);
            constraintSet5.c(R.id.left_header_container, 4);
            constraintSet5.e(R.id.left_header_container, 7, view2.getId(), 6);
            constraintSet5.i(R.id.left_header_container, 0);
            constraintSet5.g(R.id.left_header_container, -2);
            constraintSet5.h(0.5f);
            linearLayout6.setGravity(8388611);
            textView4.setGravity(8388611);
            textView5.setGravity(8388611);
            view2.setVisibility(0);
            view2.bringToFront();
            constraintSet5.e(view2.getId(), 6, R.id.left_header_container, 7);
            constraintSet5.e(view2.getId(), 7, R.id.scrollview, 6);
            constraintSet5.f(view2.getId(), 3, 0, 3, dimensionPixelSize17);
            constraintSet5.f(view2.getId(), 4, 0, 4, dimensionPixelSize17);
            constraintSet = constraintSet5;
            constraintSet.i(view2.getId(), iApplyDimension);
            constraintSet.g(view2.getId(), 0);
            constraintSet.e(R.id.scrollview, 6, view2.getId(), 7);
            constraintSet.e(R.id.scrollview, 7, 0, 7);
            constraintSet.e(R.id.scrollview, 3, 0, 3);
            constraintSet.e(R.id.scrollview, 4, R.id.ll_btn, 3);
            constraintSet.q(R.id.scrollview, 3, dimensionPixelSize15);
            constraintSet.i(R.id.scrollview, 0);
            constraintSet.g(R.id.scrollview, 0);
            constraintSet.e(R.id.ll_btn, 6, view2.getId(), 7);
            constraintSet.e(R.id.ll_btn, 7, 0, 7);
            constraintSet.e(R.id.ll_btn, 4, 0, 4);
            constraintSet.c(R.id.ll_btn, 3);
            constraintSet.i(R.id.ll_btn, 0);
            constraintSet.g(R.id.ll_btn, -2);
            constraintSet2 = constraintSet6;
            constraintSet2.e(R.id.left_header_container, 6, 0, 6);
            constraintSet2.e(R.id.left_header_container, 3, 0, 3);
            constraintSet2.c(R.id.left_header_container, 4);
            constraintSet2.e(R.id.left_header_container, 7, viewR3.getId(), 6);
            constraintSet2.i(R.id.left_header_container, 0);
            constraintSet2.g(R.id.left_header_container, -2);
            constraintSet2.h(0.5f);
            linearLayout7.setGravity(8388611);
            textView6.setGravity(8388611);
            textView7.setGravity(8388611);
            view3 = viewR3;
            view3.setVisibility(0);
            view3.bringToFront();
            constraintSet2.e(view3.getId(), 6, R.id.left_header_container, 7);
            constraintSet2.e(view3.getId(), 7, R.id.nestedScrollView, 6);
            constraintSet2.f(view3.getId(), 3, 0, 3, dimensionPixelSize17);
            constraintSet2.f(view3.getId(), 4, 0, 4, dimensionPixelSize17);
            constraintSet2.i(view3.getId(), iApplyDimension);
            constraintSet2.g(view3.getId(), 0);
            constraintSet2.e(R.id.nestedScrollView, 6, view3.getId(), 7);
            constraintSet2.e(R.id.nestedScrollView, 7, 0, 7);
            constraintSet2.f(R.id.nestedScrollView, 3, 0, 3, dimensionPixelSize15);
            constraintSet2.q(R.id.nestedScrollView, 3, dimensionPixelSize15);
            constraintSet2.e(R.id.nestedScrollView, 4, R.id.bottom_buttons_layout, 3);
            constraintSet2.i(R.id.nestedScrollView, 0);
            constraintSet2.g(R.id.nestedScrollView, 0);
            constraintSet2.e(R.id.bottom_buttons_layout, 6, view3.getId(), 7);
            constraintSet2.e(R.id.bottom_buttons_layout, 7, 0, 7);
            constraintSet2.e(R.id.bottom_buttons_layout, 4, 0, 4);
            constraintSet2.c(R.id.bottom_buttons_layout, 3);
            constraintSet2.i(R.id.bottom_buttons_layout, 0);
            constraintSet2.g(R.id.bottom_buttons_layout, -2);
            constraintSet7.e(R.id.left_header_container, 6, 0, 6);
            constraintSet7.e(R.id.left_header_container, 3, 0, 3);
            constraintSet7.c(R.id.left_header_container, 4);
            constraintSet7.e(R.id.left_header_container, 7, viewR4.getId(), 6);
            constraintSet7.i(R.id.left_header_container, 0);
            constraintSet7.g(R.id.left_header_container, -2);
            constraintSet7.h(0.5f);
            linearLayout8.setGravity(8388611);
            textView8.setGravity(8388611);
            appCompatTextView.setGravity(8388611);
            viewR4.setVisibility(0);
            viewR4.bringToFront();
            constraintSet7.e(viewR4.getId(), 6, R.id.left_header_container, 7);
            constraintSet7.e(viewR4.getId(), 7, R.id.nestedScrollView, 6);
            constraintSet7.f(viewR4.getId(), 3, 0, 3, dimensionPixelSize17);
            constraintSet7.f(viewR4.getId(), 4, 0, 4, dimensionPixelSize17);
            constraintSet7.i(viewR4.getId(), iApplyDimension);
            constraintSet7.g(viewR4.getId(), 0);
            constraintSet7.e(R.id.nestedScrollView, 6, viewR4.getId(), 7);
            constraintSet7.e(R.id.nestedScrollView, 7, 0, 7);
            constraintSet7.f(R.id.nestedScrollView, 3, 0, 3, dimensionPixelSize15);
            constraintSet7.q(R.id.nestedScrollView, 3, dimensionPixelSize15);
            constraintSet7.e(R.id.nestedScrollView, 4, R.id.bottomButtonsLayout, 3);
            constraintSet7.i(R.id.nestedScrollView, 0);
            constraintSet7.g(R.id.nestedScrollView, 0);
            constraintSet7.e(R.id.bottomButtonsLayout, 6, viewR4.getId(), 7);
            constraintSet7.e(R.id.bottomButtonsLayout, 7, 0, 7);
            constraintSet7.e(R.id.bottomButtonsLayout, 4, 0, 4);
            constraintSet7.c(R.id.bottomButtonsLayout, 3);
            constraintSet7.i(R.id.bottomButtonsLayout, 0);
            constraintSet7.g(R.id.bottomButtonsLayout, -2);
            view6 = viewR4;
            constraintSet3 = constraintSet7;
            view5 = view10;
            constraintLayout = constraintLayout3;
            i = 0;
        } else {
            view2 = viewR2;
            constraintSet = constraintSet5;
            view3 = viewR3;
            constraintSet2 = constraintSet6;
            view4 = view;
            layoutParams = linearLayout5.getLayoutParams();
            if (layoutParams != null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams15 = (ViewGroup.MarginLayoutParams) layoutParams;
            constraintLayout = constraintLayout3;
            i = 0;
            marginLayoutParams15.topMargin = 0;
            linearLayout5.setLayoutParams(marginLayoutParams15);
            layoutParams2 = linearLayout6.getLayoutParams();
            if (layoutParams2 != null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams16 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams16.topMargin = 0;
            linearLayout6.setLayoutParams(marginLayoutParams16);
            layoutParams3 = linearLayout7.getLayoutParams();
            if (layoutParams3 != null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams17 = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams17.topMargin = 0;
            linearLayout7.setLayoutParams(marginLayoutParams17);
            layoutParams4 = linearLayout8.getLayoutParams();
            if (layoutParams4 != null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams18 = (ViewGroup.MarginLayoutParams) layoutParams4;
            marginLayoutParams18.topMargin = 0;
            linearLayout8.setLayoutParams(marginLayoutParams18);
            view4.setVisibility(8);
            view2.setVisibility(8);
            view3.setVisibility(8);
            viewR4.setVisibility(8);
            constraintSet4.e(R.id.left_header_container, 6, 0, 6);
            constraintSet4.e(R.id.left_header_container, 7, 0, 7);
            constraintSet4.e(R.id.left_header_container, 3, 0, 3);
            constraintSet4.c(R.id.left_header_container, 4);
            constraintSet4.i(R.id.left_header_container, 0);
            constraintSet4.g(R.id.left_header_container, -2);
            constraintSet4.h(1.0f);
            linearLayout5.setGravity(1);
            textView2.setGravity(17);
            textView3.setGravity(17);
            constraintSet4.e(R.id.nestedScrollView, 6, 0, 6);
            constraintSet4.e(R.id.nestedScrollView, 7, 0, 7);
            view5 = view4;
            view6 = viewR4;
            constraintSet4.f(R.id.nestedScrollView, 3, R.id.left_header_container, 4, 0);
            constraintSet4.q(R.id.nestedScrollView, 3, 0);
            constraintSet4.e(R.id.nestedScrollView, 4, R.id.bottom_buttons_layout, 3);
            constraintSet4.i(R.id.nestedScrollView, 0);
            constraintSet4.g(R.id.nestedScrollView, 0);
            constraintSet4.e(R.id.bottom_buttons_layout, 6, 0, 6);
            constraintSet4.e(R.id.bottom_buttons_layout, 7, 0, 7);
            constraintSet4.e(R.id.bottom_buttons_layout, 4, 0, 4);
            constraintSet4.c(R.id.bottom_buttons_layout, 3);
            constraintSet4.i(R.id.bottom_buttons_layout, 0);
            constraintSet4.g(R.id.bottom_buttons_layout, -2);
            constraintSet.e(R.id.left_header_container, 6, 0, 6);
            constraintSet.e(R.id.left_header_container, 7, 0, 7);
            constraintSet.e(R.id.left_header_container, 3, 0, 3);
            constraintSet.c(R.id.left_header_container, 4);
            constraintSet.i(R.id.left_header_container, 0);
            constraintSet.g(R.id.left_header_container, -2);
            constraintSet.h(1.0f);
            linearLayout6.setGravity(1);
            textView4.setGravity(17);
            textView5.setGravity(17);
            constraintSet.e(R.id.scrollview, 6, 0, 6);
            constraintSet.e(R.id.scrollview, 7, 0, 7);
            constraintSet.e(R.id.scrollview, 3, R.id.left_header_container, 4);
            constraintSet.q(R.id.scrollview, 3, 0);
            constraintSet.e(R.id.scrollview, 4, R.id.ll_btn, 3);
            constraintSet.i(R.id.scrollview, 0);
            constraintSet.g(R.id.scrollview, 0);
            constraintSet.e(R.id.ll_btn, 6, 0, 6);
            constraintSet.e(R.id.ll_btn, 7, 0, 7);
            constraintSet.e(R.id.ll_btn, 4, 0, 4);
            constraintSet.c(R.id.ll_btn, 3);
            constraintSet.i(R.id.ll_btn, 0);
            constraintSet.g(R.id.ll_btn, -2);
            constraintSet2.e(R.id.left_header_container, 6, 0, 6);
            constraintSet2.e(R.id.left_header_container, 7, 0, 7);
            constraintSet2.e(R.id.left_header_container, 3, 0, 3);
            constraintSet2.c(R.id.left_header_container, 4);
            constraintSet2.i(R.id.left_header_container, 0);
            constraintSet2.g(R.id.left_header_container, -2);
            constraintSet2.h(1.0f);
            linearLayout7.setGravity(1);
            textView6.setGravity(17);
            textView7.setGravity(17);
            constraintSet2.e(R.id.nestedScrollView, 6, 0, 6);
            constraintSet2.e(R.id.nestedScrollView, 7, 0, 7);
            constraintSet2.f(R.id.nestedScrollView, 3, R.id.left_header_container, 4, 0);
            constraintSet2.q(R.id.nestedScrollView, 3, 0);
            constraintSet2.e(R.id.nestedScrollView, 4, R.id.bottom_buttons_layout, 3);
            constraintSet2.i(R.id.nestedScrollView, 0);
            constraintSet2.g(R.id.nestedScrollView, 0);
            constraintSet2.e(R.id.bottom_buttons_layout, 6, 0, 6);
            constraintSet2.e(R.id.bottom_buttons_layout, 7, 0, 7);
            constraintSet2.e(R.id.bottom_buttons_layout, 4, 0, 4);
            constraintSet2.c(R.id.bottom_buttons_layout, 3);
            constraintSet2.i(R.id.bottom_buttons_layout, 0);
            constraintSet2.g(R.id.bottom_buttons_layout, -2);
            constraintSet7.e(R.id.left_header_container, 6, 0, 6);
            constraintSet7.e(R.id.left_header_container, 7, 0, 7);
            constraintSet7.e(R.id.left_header_container, 3, 0, 3);
            constraintSet7.c(R.id.left_header_container, 4);
            constraintSet7.i(R.id.left_header_container, 0);
            constraintSet7.g(R.id.left_header_container, -2);
            constraintSet7.h(1.0f);
            linearLayout8.setGravity(1);
            textView8.setGravity(17);
            appCompatTextView.setGravity(17);
            constraintSet7.e(R.id.nestedScrollView, 6, 0, 6);
            constraintSet7.e(R.id.nestedScrollView, 7, 0, 7);
            constraintSet7.f(R.id.nestedScrollView, 3, R.id.left_header_container, 4, 0);
            constraintSet3 = constraintSet7;
            constraintSet3.q(R.id.nestedScrollView, 3, 0);
            constraintSet3.e(R.id.nestedScrollView, 4, R.id.bottomButtonsLayout, 3);
            constraintSet3.i(R.id.nestedScrollView, 0);
            constraintSet3.g(R.id.nestedScrollView, 0);
            constraintSet3.e(R.id.bottomButtonsLayout, 6, 0, 6);
            constraintSet3.e(R.id.bottomButtonsLayout, 7, 0, 7);
            constraintSet3.e(R.id.bottomButtonsLayout, 4, 0, 4);
            constraintSet3.c(R.id.bottomButtonsLayout, 3);
            constraintSet3.i(R.id.bottomButtonsLayout, 0);
            constraintSet3.g(R.id.bottomButtonsLayout, -2);
        }
        constraintSet4.a(constraintLayout2);
        constraintSet.a(constraintLayout);
        constraintSet2.a(constraintLayout4);
        constraintSet3.a(constraintLayout5);
        if (zY) {
            view5.setVisibility(8);
            view2.setVisibility(8);
            view3.setVisibility(8);
            view6.setVisibility(8);
            return;
        }
        View view11 = view5;
        view11.setVisibility(i);
        view11.bringToFront();
        view2.setVisibility(i);
        view2.bringToFront();
        view3.setVisibility(i);
        view3.bringToFront();
        View view12 = view6;
        view12.setVisibility(i);
        view12.bringToFront();
    }

    public final void o0(String str, boolean z) {
        Triple triple;
        Set set = Utils.a;
        str.getClass();
        boolean zMatches = Patterns.EMAIL_ADDRESS.matcher(str).matches();
        boolean z2 = str.length() == 0;
        ActivityLandingPageBinding activityLandingPageBinding = this.S;
        if (activityLandingPageBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        LinearLayout linearLayout = activityLandingPageBinding.A.C;
        linearLayout.getClass();
        ActivityLandingPageBinding activityLandingPageBinding2 = this.S;
        if (activityLandingPageBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        CardView cardView = activityLandingPageBinding2.A.z;
        cardView.getClass();
        ActivityLandingPageBinding activityLandingPageBinding3 = this.S;
        if (activityLandingPageBinding3 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        MaterialButton materialButton = activityLandingPageBinding3.A.J;
        materialButton.getClass();
        if (zMatches) {
            materialButton.setEnabled(true);
            materialButton.setBackgroundColor(ContextCompat.c(this, R.color.dynamic_primary));
            materialButton.setTextColor(ContextCompat.c(this, R.color.dynamic_on_primary));
        } else {
            materialButton.setEnabled(false);
            materialButton.setBackgroundColor(ContextCompat.c(this, R.color.widget_gray));
            materialButton.setTextColor(ContextCompat.c(this, R.color.black));
        }
        int i = R.color.nps_edit_text_bg;
        if (z2 || zMatches) {
            int i2 = z ? R.color.nps_border_color : R.color.grey_border;
            if (z) {
                i = R.color.nps_bg;
            }
            triple = new Triple(Integer.valueOf(i2), Integer.valueOf(i), Boolean.FALSE);
        } else {
            triple = new Triple(Integer.valueOf(R.color.color_error_40), Integer.valueOf(R.color.nps_edit_text_bg), Boolean.TRUE);
        }
        int iIntValue = ((Number) triple.f).intValue();
        int iIntValue2 = ((Number) triple.g).intValue();
        boolean zBooleanValue = ((Boolean) triple.h).booleanValue();
        Utils.H(this, cardView, ContextCompat.c(this, iIntValue), ContextCompat.c(this, iIntValue2));
        linearLayout.setVisibility(zBooleanValue ? 0 : 8);
    }

    @Override // com.motorola.motobuds.ui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        boolean z = !((WindowStateManager.WindowState) H().h.getValue()).o;
        try {
            ParkerPostureRepository.e.setValue(Boolean.valueOf(z));
            MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
            mutableStateFlow.setValue(PostureState.a((PostureState) mutableStateFlow.getValue(), z, false, false, false, 125));
        } catch (Exception e) {
            Log.e(c0, "Failed to update ParkerPostureRepository: " + e.getMessage());
        }
        E(z);
        ActivityLandingPageBinding activityLandingPageBinding = this.S;
        if (activityLandingPageBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        ConstraintLayout constraintLayout = activityLandingPageBinding.z.B;
        constraintLayout.getClass();
        if (constraintLayout.getVisibility() == 0) {
            M((WindowStateManager.WindowState) H().h.getValue());
        } else {
            n0((WindowStateManager.WindowState) H().h.getValue());
        }
    }

    @Override // com.motorola.motobuds.ui.activity.Hilt_LandingPageActivity, com.motorola.motobuds.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        MotoCtaDialog motoCtaDialog;
        MotoCtaDialog motoCtaDialog2;
        Window window;
        View decorView;
        String str = c0;
        super.onCreate(bundle);
        Object systemService = getSystemService("user");
        systemService.getClass();
        final int i = 1;
        if (!((UserManager) systemService).isSystemUser()) {
            Toast.makeText(this, getString(R.string.primary_user_text), 1).show();
            finish();
            return;
        }
        ViewDataBinding viewDataBindingC = DataBindingUtil.c(this, R.layout.activity_landing_page);
        viewDataBindingC.getClass();
        ActivityLandingPageBinding activityLandingPageBinding = (ActivityLandingPageBinding) viewDataBindingC;
        this.S = activityLandingPageBinding;
        activityLandingPageBinding.g();
        ActivityLandingPageBinding activityLandingPageBinding2 = this.S;
        if (activityLandingPageBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityLandingPageBinding2.z.g();
        try {
            Typeface typefaceD = ResourcesCompat.d(this, R.font.motosansapp_regular);
            ActivityLandingPageBinding activityLandingPageBinding3 = this.S;
            if (activityLandingPageBinding3 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityLandingPageBinding3.z.F.setTypeface(typefaceD);
            if (P().d() == null) {
                WidgetUtil.i(this);
            }
            EdgeToEdge.a(this, SystemBarStyle.Companion.a(), SystemBarStyle.Companion.a());
            final int i2 = 0;
            WindowCompat.a(getWindow(), false);
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
            getWindow().setNavigationBarContrastEnforced(false);
            this.Y = (ActivityResultRegistry$register$2) x(new l8(this), new ActivityResultContracts.RequestMultiplePermissions());
            String[] strArr = PermissionUtils.c;
            String[] strArr2 = PermissionUtils.b;
            this.X = (String[]) ArraysKt.N(strArr2, strArr);
            this.a0 = P().f().getBoolean("user_notice_launch_state", false) && P().f().getBoolean("app_permission_launch_state", false) && P().f().getBoolean("nps_state", false);
            int i3 = 8;
            if (P().f().getBoolean("force_into_launch", false)) {
                PermissionUtils permissionUtils = this.U;
                if (permissionUtils == null) {
                    Intrinsics.f("mPermissionUtils");
                    throw null;
                }
                if (!permissionUtils.a(strArr2)) {
                    P().f().edit().putBoolean("app_permission_launch_state", false).apply();
                    b0();
                } else if (X()) {
                    b0();
                } else {
                    boolean z = Logger.a;
                    Log.d(Logger.Companion.a(), "start home activity");
                    startActivity(new Intent(this, (Class<?>) HomeActivity.class));
                    finish();
                }
            } else if (this.a0) {
                a0(false);
            } else {
                Set set = Utils.a;
                if (!Utils.w() || P().f().getBoolean("cta_dialog_agreed", false)) {
                    Z();
                } else {
                    ActivityLandingPageBinding activityLandingPageBinding4 = this.S;
                    if (activityLandingPageBinding4 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityLandingPageBinding4.z.B.setVisibility(8);
                    EdgeToEdge.a(this, SystemBarStyle.Companion.a(), SystemBarStyle.Companion.a());
                    Log.d(str, "showCTADialog: ");
                    MotoCtaDialog motoCtaDialog3 = this.Z;
                    if (motoCtaDialog3 != null && motoCtaDialog3.isShowing()) {
                        MotoCtaDialog motoCtaDialog4 = this.Z;
                        if (motoCtaDialog4 != null) {
                            motoCtaDialog4.dismiss();
                        }
                        this.Z = null;
                    }
                    HashMap map = new HashMap();
                    map.put(l.h(R.string.cta_perm_bluetooth, map, l.h(R.string.cta_perm_internet, map, 1001, 1034), 1036), Integer.valueOf(R.string.cta_perm_nearby));
                    final MotoCtaDialog motoCtaDialog5 = new MotoCtaDialog(this);
                    this.Z = motoCtaDialog5;
                    motoCtaDialog5.m = R.mipmap.ic_launcher;
                    motoCtaDialog5.n = motoCtaDialog5.getContext().getString(R.string.app_name);
                    motoCtaDialog5.q = getString(R.string.cta_perm_header_desc);
                    motoCtaDialog5.t = getString(R.string.cta_perm_supp_desc);
                    motoCtaDialog5.o = motoCtaDialog5.getContext().getString(R.string.cta_privacy_name);
                    map.entrySet().stream().sorted(Comparator.comparingInt(new da())).forEach(new Consumer() { // from class: ga
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            int i4 = i2;
                            MotoCtaDialog motoCtaDialog6 = motoCtaDialog5;
                            Map.Entry entry = (Map.Entry) obj;
                            switch (i4) {
                                case 0:
                                    motoCtaDialog6.r.put((Integer) entry.getKey(), motoCtaDialog6.getContext().getString(((Integer) entry.getValue()).intValue()));
                                    break;
                                default:
                                    motoCtaDialog6.s.put((Integer) entry.getKey(), motoCtaDialog6.getContext().getString(((Integer) entry.getValue()).intValue()));
                                    break;
                            }
                        }
                    });
                    EmptySet.f.stream().sorted(Comparator.comparingInt(new da())).forEach(new Consumer() { // from class: ga
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            int i4 = i;
                            MotoCtaDialog motoCtaDialog6 = motoCtaDialog5;
                            Map.Entry entry = (Map.Entry) obj;
                            switch (i4) {
                                case 0:
                                    motoCtaDialog6.r.put((Integer) entry.getKey(), motoCtaDialog6.getContext().getString(((Integer) entry.getValue()).intValue()));
                                    break;
                                default:
                                    motoCtaDialog6.s.put((Integer) entry.getKey(), motoCtaDialog6.getContext().getString(((Integer) entry.getValue()).intValue()));
                                    break;
                            }
                        }
                    });
                    motoCtaDialog5.p = new m8(i, this);
                    MotoCtaDialog motoCtaDialog6 = this.Z;
                    if (motoCtaDialog6 != null) {
                        o8 o8Var = new o8(i2, this);
                        motoCtaDialog6.v = motoCtaDialog6.getContext().getString(R.string.cta_decline);
                        motoCtaDialog6.w = o8Var;
                    }
                    MotoCtaDialog motoCtaDialog7 = this.Z;
                    if (motoCtaDialog7 != null) {
                        motoCtaDialog7.u = new o8(i, this);
                    }
                    if (Utils.u() && (motoCtaDialog2 = this.Z) != null && (window = motoCtaDialog2.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                        decorView.setOnApplyWindowInsetsListener(new u7(i));
                    }
                    if (!isFinishing() && (motoCtaDialog = this.Z) != null) {
                        motoCtaDialog.show();
                    }
                }
            }
            int i4 = 3;
            Q().g.e(this, new LandingPageActivity$sam$androidx_lifecycle_Observer$0(new d8(i4, this)));
            boolean zC = DisplayUtil.c(this);
            ActivityLandingPageBinding activityLandingPageBinding5 = this.S;
            if (activityLandingPageBinding5 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityLandingPageBinding5.z.J.setSelected(zC);
            float dimension = getResources().getDimension(R.dimen.landing_page_button_corner_radius);
            float f = getResources().getDisplayMetrics().density;
            ActivityLandingPageBinding activityLandingPageBinding6 = this.S;
            if (activityLandingPageBinding6 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityLandingPageBinding6.z.z.setBackground(new AcrylicOutlineDrawable(dimension, f));
            ActivityLandingPageBinding activityLandingPageBinding7 = this.S;
            if (activityLandingPageBinding7 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityLandingPageBinding7.z.I.setOnClickListener(new m8(i3, this));
            getH().a(this, new OnBackPressedCallback() { // from class: com.motorola.motobuds.ui.activity.LandingPageActivity.onCreate.5
                @Override // androidx.activity.OnBackPressedCallback
                public final void e() {
                    LandingPageActivity landingPageActivity = LandingPageActivity.this;
                    ActivityLandingPageBinding activityLandingPageBinding8 = landingPageActivity.S;
                    if (activityLandingPageBinding8 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    ConstraintLayout constraintLayout = activityLandingPageBinding8.D.I;
                    constraintLayout.getClass();
                    if (constraintLayout.getVisibility() == 0) {
                        landingPageActivity.i0(-1);
                        return;
                    }
                    ActivityLandingPageBinding activityLandingPageBinding9 = landingPageActivity.S;
                    if (activityLandingPageBinding9 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    ConstraintLayout constraintLayout2 = activityLandingPageBinding9.C.L;
                    constraintLayout2.getClass();
                    if (constraintLayout2.getVisibility() == 0) {
                        landingPageActivity.W();
                    } else {
                        h();
                        landingPageActivity.getH().c();
                    }
                }
            });
            P().f().edit().putBoolean("app_used", true).apply();
            try {
                startService(new Intent(this, (Class<?>) MotoAICheckService.class));
            } catch (Exception e) {
                e.printStackTrace();
                Log.e(str, "unable to start the Moto Ai Check service : " + Unit.a);
            }
            ActivityLandingPageBinding activityLandingPageBinding8 = this.S;
            if (activityLandingPageBinding8 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            ViewCompat.E(activityLandingPageBinding8.j, new l8(this));
            ActivityLandingPageBinding activityLandingPageBinding9 = this.S;
            if (activityLandingPageBinding9 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityLandingPageBinding9.j.post(new u8(i4, this));
            BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new AnonymousClass8(null), 3);
        } catch (Exception e2) {
            Log.e(str, "Failed to apply motosansapp_regular typeface in onCreate: " + e2.getMessage());
        }
    }

    @Override // com.motorola.motobuds.ui.activity.Hilt_LandingPageActivity, com.motorola.motobuds.ui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        AlertDialog alertDialog = this.W;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        MotoCtaDialog motoCtaDialog = this.Z;
        if (motoCtaDialog != null && motoCtaDialog.isShowing()) {
            MotoCtaDialog motoCtaDialog2 = this.Z;
            if (motoCtaDialog2 != null) {
                motoCtaDialog2.dismiss();
            }
            this.Z = null;
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 101) {
            if (i != 123) {
                return;
            }
            P().f().edit().putBoolean("notification_permission_requested", true).apply();
            m0();
            return;
        }
        m0();
        if (iArr.length != 0) {
            for (int i2 : iArr) {
                if (i2 == 0) {
                }
            }
            f0();
            boolean z = Logger.a;
            Log.e(Logger.Companion.a(), "Granted Bluetooth permission");
            return;
        }
        this.X = PermissionUtils.b;
        g0();
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        bundle.getClass();
        try {
            super.onRestoreInstanceState(bundle);
        } catch (Exception e) {
            Log.e(c0, "Caught exception during onRestoreInstanceState: " + e.getMessage());
        }
    }

    @Override // com.motorola.motobuds.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        Set set = Utils.a;
        if (!Utils.w() && P().f().getBoolean("landing_page_layout_pref", false)) {
            Log.d(c0, "showLandingPageLayout: ");
            BaseActivity.G(this, true);
            P().f().edit().putBoolean("landing_page_layout_pref", true).apply();
        }
        ActivityLandingPageBinding activityLandingPageBinding = this.S;
        if (activityLandingPageBinding == null || activityLandingPageBinding.B.I.getVisibility() != 0) {
            return;
        }
        m0();
    }

    public final void p0(View view, ImageView imageView, boolean z, int i) {
        MaterialCardView materialCardView = view instanceof MaterialCardView ? (MaterialCardView) view : null;
        if (materialCardView == null) {
            ViewParent parent = view.getParent();
            materialCardView = parent instanceof MaterialCardView ? (MaterialCardView) parent : null;
        }
        int iC = ContextCompat.c(this, R.color.dynamic_primary);
        int iC2 = ContextCompat.c(this, R.color.dynamic_border);
        if (materialCardView != null) {
            if (!z) {
                iC = iC2;
            }
            materialCardView.setStrokeColor(iC);
        }
        if (materialCardView != null) {
            materialCardView.setActivated(z);
        }
        if (materialCardView != null) {
            materialCardView.setSelected(z);
        }
        view.setActivated(z);
        view.setSelected(z);
        if (z) {
            imageView.setImageResource(R.drawable.ic_permission_granted);
            imageView.setImageTintList(null);
        } else {
            imageView.setImageResource(i);
            imageView.setImageTintList(ColorStateList.valueOf(ContextCompat.c(this, R.color.dynamic_on_surface)));
        }
    }
}
