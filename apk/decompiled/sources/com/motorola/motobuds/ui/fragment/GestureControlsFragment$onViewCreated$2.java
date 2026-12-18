package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.model.BudSide;
import com.motorola.motobuds.data.model.GestureType;
import com.motorola.motobuds.databinding.FragmentGestureControlsBinding;
import com.motorola.motobuds.ui.activity.TransparentActivity;
import com.motorola.motobuds.viewmodel.GestureControlsViewModel;
import defpackage.j;
import defpackage.y5;
import java.util.Set;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.GestureControlsFragment$onViewCreated$2", f = "GestureControlsFragment.kt", l = {223}, m = "invokeSuspend", v = 2)
final class GestureControlsFragment$onViewCreated$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ GestureControlsFragment k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureControlsFragment$onViewCreated$2(GestureControlsFragment gestureControlsFragment, Continuation continuation) {
        super(2, continuation);
        this.k = gestureControlsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureControlsFragment$onViewCreated$2(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GestureControlsFragment$onViewCreated$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            final GestureControlsFragment gestureControlsFragment = this.k;
            Flow flow = gestureControlsFragment.y0().y;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.fragment.GestureControlsFragment$onViewCreated$2.1
                /* JADX WARN: Code duplicated, block: B:54:0x00c6  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    int iB;
                    GestureControlsViewModel.AiDialogEvent aiDialogEvent = (GestureControlsViewModel.AiDialogEvent) obj2;
                    String summaryText = null;
                    if ((aiDialogEvent instanceof GestureControlsViewModel.AiDialogEvent.ShowAiGestureDialog) || (aiDialogEvent instanceof GestureControlsViewModel.AiDialogEvent.ShowLongTapSettingDialog)) {
                        throw null;
                    }
                    if (!(aiDialogEvent instanceof GestureControlsViewModel.AiDialogEvent.OpenGestureSettingsDialog)) {
                        y5.d();
                        return null;
                    }
                    BudSide.Companion companion = BudSide.g;
                    GestureControlsFragment gestureControlsFragment2 = gestureControlsFragment;
                    int i2 = gestureControlsFragment2.w0;
                    companion.getClass();
                    boolean zK = false;
                    boolean z = BudSide.Companion.a(i2) == BudSide.LEFT;
                    GestureType gestureType = ((GestureControlsViewModel.AiDialogEvent.OpenGestureSettingsDialog) aiDialogEvent).a;
                    GestureType.SingleTap singleTap = GestureType.SingleTap.b;
                    boolean zEquals = gestureType.equals(singleTap);
                    GestureType.LongPress longPress = GestureType.LongPress.b;
                    GestureType.TripleTap tripleTap = GestureType.TripleTap.b;
                    GestureType.DoubleTap doubleTap = GestureType.DoubleTap.b;
                    if (zEquals) {
                        GestureControlsFragment.GestureTitleStrategy gestureTitleStrategy = gestureControlsFragment2.C0;
                        if (gestureTitleStrategy == null) {
                            Intrinsics.f("gestureTitleStrategy");
                            throw null;
                        }
                        iB = gestureTitleStrategy.c(z);
                    } else if (gestureType.equals(doubleTap)) {
                        GestureControlsFragment.GestureTitleStrategy gestureTitleStrategy2 = gestureControlsFragment2.C0;
                        if (gestureTitleStrategy2 == null) {
                            Intrinsics.f("gestureTitleStrategy");
                            throw null;
                        }
                        iB = gestureTitleStrategy2.a(z);
                    } else if (gestureType.equals(tripleTap)) {
                        GestureControlsFragment.GestureTitleStrategy gestureTitleStrategy3 = gestureControlsFragment2.C0;
                        if (gestureTitleStrategy3 == null) {
                            Intrinsics.f("gestureTitleStrategy");
                            throw null;
                        }
                        iB = gestureTitleStrategy3.d(z);
                    } else if (gestureType.equals(longPress)) {
                        GestureControlsFragment.GestureTitleStrategy gestureTitleStrategy4 = gestureControlsFragment2.C0;
                        if (gestureTitleStrategy4 == null) {
                            Intrinsics.f("gestureTitleStrategy");
                            throw null;
                        }
                        iB = gestureTitleStrategy4.b(z);
                    } else if (gestureType.equals(GestureType.BothLongTap.b)) {
                        iB = R.string.long_tap_title;
                    } else if (gestureType.equals(GestureType.HeadUpAndDown.b)) {
                        iB = R.string.up_and_down_toggle_title;
                    } else {
                        if (!gestureType.equals(GestureType.HeadSideToSide.b)) {
                            y5.d();
                            return null;
                        }
                        iB = R.string.side_to_side_toggle_title;
                    }
                    if (gestureType.equals(singleTap)) {
                        ViewDataBinding viewDataBinding = gestureControlsFragment2.l0;
                        viewDataBinding.getClass();
                        if (((FragmentGestureControlsBinding) viewDataBinding).D.getSummaryTextVisibility()) {
                            ViewDataBinding viewDataBinding2 = gestureControlsFragment2.l0;
                            viewDataBinding2.getClass();
                            summaryText = ((FragmentGestureControlsBinding) viewDataBinding2).D.getSummaryText();
                        } else {
                            summaryText = "";
                        }
                    } else if (gestureType.equals(doubleTap)) {
                        ViewDataBinding viewDataBinding3 = gestureControlsFragment2.l0;
                        viewDataBinding3.getClass();
                        if (((FragmentGestureControlsBinding) viewDataBinding3).A.getSummaryTextVisibility()) {
                            ViewDataBinding viewDataBinding4 = gestureControlsFragment2.l0;
                            viewDataBinding4.getClass();
                            summaryText = ((FragmentGestureControlsBinding) viewDataBinding4).A.getSummaryText();
                        } else {
                            summaryText = "";
                        }
                    } else if (gestureType.equals(tripleTap)) {
                        ViewDataBinding viewDataBinding5 = gestureControlsFragment2.l0;
                        viewDataBinding5.getClass();
                        if (((FragmentGestureControlsBinding) viewDataBinding5).E.getSummaryTextVisibility()) {
                            ViewDataBinding viewDataBinding6 = gestureControlsFragment2.l0;
                            viewDataBinding6.getClass();
                            summaryText = ((FragmentGestureControlsBinding) viewDataBinding6).E.getSummaryText();
                        } else {
                            summaryText = "";
                        }
                    } else if (gestureType.equals(longPress)) {
                        ViewDataBinding viewDataBinding7 = gestureControlsFragment2.l0;
                        viewDataBinding7.getClass();
                        if (((FragmentGestureControlsBinding) viewDataBinding7).C.getSummaryTextVisibility()) {
                            ViewDataBinding viewDataBinding8 = gestureControlsFragment2.l0;
                            viewDataBinding8.getClass();
                            summaryText = ((FragmentGestureControlsBinding) viewDataBinding8).C.getSummaryText();
                        } else {
                            summaryText = "";
                        }
                    }
                    String strX = gestureControlsFragment2.x(iB);
                    Context contextS = gestureControlsFragment2.s();
                    if (contextS != null) {
                        Set set = Utils.a;
                        String address = gestureControlsFragment2.w0().B().getAddress();
                        address.getClass();
                        zK = Utils.k(contextS, address);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("title", strX);
                    bundle.putString("subTitle", summaryText);
                    bundle.putString("modelId", String.valueOf(gestureControlsFragment2.w0().n1.g));
                    bundle.putBoolean("isMotoAiSupported", gestureControlsFragment2.x0().l());
                    bundle.putBoolean("isDeviceCDMAssociated", zK);
                    bundle.putString("macAddress", gestureControlsFragment2.w0().B().getAddress());
                    Integer num = (Integer) gestureControlsFragment2.y0().s.d();
                    if (num != null) {
                        bundle.putInt("budsUnit", num.intValue());
                    }
                    Integer num2 = (Integer) gestureControlsFragment2.y0().t.d();
                    if (num2 != null) {
                        bundle.putInt("configIndex", num2.intValue());
                    }
                    bundle.putBoolean("isDualConnectionSelected", Intrinsics.a(gestureControlsFragment2.w0().e0.d(), Boolean.TRUE));
                    int i3 = TransparentActivity.d0;
                    gestureControlsFragment2.l0(TransparentActivity.Companion.a(gestureControlsFragment2.d0(), "SHEET_TYPE_GESTURE_SETTINGS", bundle));
                    return Unit.a;
                }
            };
            this.j = 1;
            if (flow.b(flowCollector, this) == coroutineSingletons) {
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
