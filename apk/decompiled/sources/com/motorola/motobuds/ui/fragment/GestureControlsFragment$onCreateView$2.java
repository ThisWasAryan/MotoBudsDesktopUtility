package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.util.Log;
import android.widget.TextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.FlowLiveDataConversions;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.model.GestureAction;
import com.motorola.motobuds.data.model.GestureType;
import com.motorola.motobuds.data.model.GestureUiModel;
import com.motorola.motobuds.databinding.FragmentGestureControlsBinding;
import com.motorola.motobuds.layouts.CustomSwitchCardView;
import defpackage.j;
import defpackage.l;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.GestureControlsFragment$onCreateView$2", f = "GestureControlsFragment.kt", l = {321}, m = "invokeSuspend", v = 2)
final class GestureControlsFragment$onCreateView$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ GestureControlsFragment k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureControlsFragment$onCreateView$2(GestureControlsFragment gestureControlsFragment, Continuation continuation) {
        super(2, continuation);
        this.k = gestureControlsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureControlsFragment$onCreateView$2(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((GestureControlsFragment$onCreateView$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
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
        final GestureControlsFragment gestureControlsFragment = this.k;
        SharedFlow sharedFlow = gestureControlsFragment.y0().n;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.fragment.GestureControlsFragment$onCreateView$2.1
            /* JADX WARN: Code duplicated, block: B:74:0x01b0 A[PHI: r0
  0x01b0: PHI (r0v20 int) = (r0v11 int), (r0v13 int), (r0v11 int) binds: [B:70:0x019c, B:72:0x01a9, B:68:0x018f] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                CustomSwitchCardView customSwitchCardView;
                boolean z;
                boolean z2;
                for (Map.Entry entry : ((Map) obj2).entrySet()) {
                    GestureType gestureType = (GestureType) entry.getKey();
                    GestureUiModel gestureUiModel = (GestureUiModel) entry.getValue();
                    boolean zA = Intrinsics.a(gestureType, GestureType.SingleTap.b);
                    GestureType.LongPress longPress = GestureType.LongPress.b;
                    GestureControlsFragment gestureControlsFragment2 = gestureControlsFragment;
                    if (zA) {
                        ViewDataBinding viewDataBinding = gestureControlsFragment2.l0;
                        viewDataBinding.getClass();
                        customSwitchCardView = ((FragmentGestureControlsBinding) viewDataBinding).D;
                    } else if (Intrinsics.a(gestureType, GestureType.DoubleTap.b)) {
                        ViewDataBinding viewDataBinding2 = gestureControlsFragment2.l0;
                        viewDataBinding2.getClass();
                        customSwitchCardView = ((FragmentGestureControlsBinding) viewDataBinding2).A;
                    } else if (Intrinsics.a(gestureType, GestureType.TripleTap.b)) {
                        ViewDataBinding viewDataBinding3 = gestureControlsFragment2.l0;
                        viewDataBinding3.getClass();
                        customSwitchCardView = ((FragmentGestureControlsBinding) viewDataBinding3).E;
                    } else if (Intrinsics.a(gestureType, longPress)) {
                        ViewDataBinding viewDataBinding4 = gestureControlsFragment2.l0;
                        viewDataBinding4.getClass();
                        customSwitchCardView = ((FragmentGestureControlsBinding) viewDataBinding4).C;
                    } else if (Intrinsics.a(gestureType, GestureType.BothLongTap.b)) {
                        ViewDataBinding viewDataBinding5 = gestureControlsFragment2.l0;
                        viewDataBinding5.getClass();
                        customSwitchCardView = ((FragmentGestureControlsBinding) viewDataBinding5).z;
                    } else {
                        customSwitchCardView = null;
                    }
                    if (customSwitchCardView != null) {
                        if (customSwitchCardView.getBinding().z.isChecked() != gestureUiModel.c) {
                            customSwitchCardView.getBinding().z.setChecked(gestureUiModel.c);
                        }
                        Integer num = gestureUiModel.d;
                        String strX = num != null ? gestureControlsFragment2.x(num.intValue()) : null;
                        Log.d(gestureControlsFragment2.B0, "Gesture UiState updated - Type: " + gestureType + ", SubText: " + strX);
                        if (!Intrinsics.a(customSwitchCardView.getSubText(), strX)) {
                            customSwitchCardView.setSubText(strX);
                        }
                        GestureAction gestureAction = gestureUiModel.b;
                        boolean z3 = (gestureAction instanceof GestureAction.MotoAi) || gestureAction.a == 15;
                        if (Intrinsics.a(gestureType, longPress)) {
                            TextView textView = customSwitchCardView.getBinding().A;
                            textView.getClass();
                            if ((textView.getVisibility() == 0) != z3) {
                                customSwitchCardView.setBudsToneAiVisibility(z3);
                            }
                            if ((customSwitchCardView.getBinding().C.getCompoundDrawablesRelative()[2] != null) != z3) {
                                customSwitchCardView.setInfoIconVisibility(z3);
                            }
                        } else {
                            TextView textView2 = customSwitchCardView.getBinding().A;
                            textView2.getClass();
                            if (textView2.getVisibility() == 0) {
                                customSwitchCardView.setBudsToneAiVisibility(false);
                            }
                            if (customSwitchCardView.getBinding().C.getCompoundDrawablesRelative()[2] != null) {
                                customSwitchCardView.setInfoIconVisibility(false);
                            }
                        }
                        if (Intrinsics.a(gestureType, longPress)) {
                            Set set = Utils.a;
                            Context contextD0 = gestureControlsFragment2.d0();
                            String address = gestureControlsFragment2.w0().B().getAddress();
                            address.getClass();
                            boolean zK = Utils.k(contextD0, address);
                            boolean z4 = (gestureControlsFragment2.w().getConfiguration().uiMode & 48) == 32;
                            ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
                            int iA = BudsAccentColorManager.a(gestureControlsFragment2.v0(), (String) gestureControlsFragment2.w0().p1.g, z4);
                            float f = 1.0f;
                            if ((gestureControlsFragment2.w0().J() || gestureControlsFragment2.w0 == 0) && !Intrinsics.a(strX, gestureControlsFragment2.x(R.string.voice_assistant))) {
                                iA = gestureControlsFragment2.d0().getColor(R.color.n2_700);
                                if (zK) {
                                    z2 = true;
                                    z = false;
                                } else {
                                    f = 0.5f;
                                    z = true;
                                    z2 = false;
                                }
                            } else {
                                z2 = true;
                                z = false;
                            }
                            customSwitchCardView.setSubTextColor(iA);
                            TextView textView3 = customSwitchCardView.getBinding().E;
                            textView3.getClass();
                            if ((textView3.getVisibility() == 0) != z) {
                                if (!z) {
                                    customSwitchCardView.setWarningText(null);
                                }
                                customSwitchCardView.setWarningTextVisibility(z);
                            }
                            if (customSwitchCardView.getAlpha() != f) {
                                customSwitchCardView.setAlpha(f);
                            }
                            if (customSwitchCardView.getBinding().z.isClickable() != z2) {
                                customSwitchCardView.getBinding().z.setClickable(z2);
                                customSwitchCardView.getBinding().z.setFocusable(z2);
                            }
                            Object obj3 = gestureControlsFragment2.w0().n1.g;
                            MotoBudsModel.Companion companion = MotoBudsModel.i;
                            if (Intrinsics.a(obj3, "XT2545-1") && strX != null && !Intrinsics.a(FlowLiveDataConversions.b(gestureControlsFragment2.w0().A0).d(), strX)) {
                                gestureControlsFragment2.w0().X(strX);
                            }
                        }
                    }
                }
                return Unit.a;
            }
        };
        this.j = 1;
        sharedFlow.b(flowCollector, this);
        return coroutineSingletons;
    }
}
