package com.motorola.motobuds.ui.fragment;

import android.util.Log;
import android.widget.TextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.core.Preferences;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.firmware.FirmwareRepository;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentFirmwareUpdateBinding;
import com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel;
import defpackage.j;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment$updateDownloadingUI$1", f = "FirmwareUpdateFragment.kt", l = {864}, m = "invokeSuspend", v = 2)
final class FirmwareUpdateFragment$updateDownloadingUI$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ FirmwareUpdateFragment k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareUpdateFragment$updateDownloadingUI$1(FirmwareUpdateFragment firmwareUpdateFragment, Continuation continuation) {
        super(2, continuation);
        this.k = firmwareUpdateFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirmwareUpdateFragment$updateDownloadingUI$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirmwareUpdateFragment$updateDownloadingUI$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        FirmwareUpdateFragment firmwareUpdateFragment = this.k;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                FirmwareRepository firmwareRepository = BudsCore.Companion.a().b;
                String str = FirmwareUpdateFragment.C0;
                final String str2 = firmwareUpdateFragment.y0().a;
                final Flow d = firmwareRepository.a.a.getD();
                Flow<Integer> flow = new Flow<Integer>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getOtaProgress$$inlined$map$1

                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getOtaProgress$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @SourceDebugExtension
                    public final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getOtaProgress$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getOtaProgress$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                        public final class AnonymousClass1 extends ContinuationImpl {
                            public /* synthetic */ Object i;
                            public int j;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.i = obj;
                                this.j |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.f = flowCollector;
                            this.g = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.j;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.i;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i2 = anonymousClass1.j;
                            if (i2 == 0) {
                                ResultKt.b(obj2);
                                Preferences.Key key = FirmwareRepository.b;
                                Integer num = (Integer) ((Preferences) obj).b(FirmwareRepository.Companion.d(this.g));
                                Integer num2 = new Integer(num != null ? num.intValue() : 0);
                                anonymousClass1.j = 1;
                                if (this.f.emit(num2, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i2 != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                        Object objB = d.b(new AnonymousClass2(flowCollector, str2), continuation);
                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                    }
                };
                this.j = 1;
                obj = FlowKt.o(flow, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            int iIntValue = ((Number) obj).intValue();
            String str3 = FirmwareUpdateFragment.C0;
            if (firmwareUpdateFragment.A0().o.d() != FirmwareUpdateViewModel.FirmwareState.m) {
                ViewDataBinding viewDataBinding = firmwareUpdateFragment.l0;
                viewDataBinding.getClass();
                TextView textView = ((FragmentFirmwareUpdateBinding) viewDataBinding).G.A;
                Set set = Utils.a;
                textView.setText(Utils.f(new Integer(iIntValue)));
                ViewDataBinding viewDataBinding2 = firmwareUpdateFragment.l0;
                viewDataBinding2.getClass();
                ((FragmentFirmwareUpdateBinding) viewDataBinding2).G.B.setProgress(iIntValue);
            }
        } catch (Exception e) {
            Log.e(FirmwareUpdateFragment.C0, "Failed to read progress from KMP repository", e);
        }
        return Unit.a;
    }
}
