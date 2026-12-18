package com.motorola.motobuds.viewmodel;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BudsMetricsEntity;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.budslib.kmp.sdk.constant.infos.PrimaryEarbud;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudType;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.data.GestureDialogUiState;
import com.motorola.motobuds.data.GestureOffSettings;
import com.motorola.motobuds.data.model.BudSide;
import com.motorola.motobuds.data.model.GestureAction;
import com.motorola.motobuds.data.model.GestureType;
import com.motorola.motobuds.data.model.GestureUiModel;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.features.GestureConfig;
import com.motorola.motobuds.metrics.BudsStats;
import com.motorola.motobuds.repository.GestureRepositoryImpl;
import dagger.hilt.android.lifecycle.HiltViewModel;
import defpackage.e3;
import defpackage.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/viewmodel/GestureControlsViewModel;", "Landroidx/lifecycle/ViewModel;", "AiDialogEvent", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class GestureControlsViewModel extends ViewModel {
    public final GestureRepositoryImpl g;
    public final BudsStats h;
    public final BudsFeatureManager i;
    public final String j;
    public final MutableStateFlow k;
    public final StateFlow l;
    public final SharedFlowImpl m;
    public final SharedFlow n;
    public final MutableLiveData o;
    public String p;
    public ToggleConfigs q;
    public List r;
    public final MutableLiveData s;
    public final MutableLiveData t;
    public final MutableLiveData u;
    public final MutableLiveData v;
    public BudsDatabaseManager w;
    public final BufferedChannel x;
    public final Flow y;
    public final MutableLiveData z;

    /* JADX INFO: renamed from: com.motorola.motobuds.viewmodel.GestureControlsViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.viewmodel.GestureControlsViewModel$1", f = "GestureControlsViewModel.kt", l = {108}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GestureControlsViewModel.this.new AnonymousClass1(continuation);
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
                final GestureControlsViewModel gestureControlsViewModel = GestureControlsViewModel.this;
                Flow flowA = FlowLiveDataConversions.a(gestureControlsViewModel.o);
                FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.viewmodel.GestureControlsViewModel.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        boolean z;
                        int i2;
                        Integer num = (Integer) obj2;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            GestureControlsViewModel gestureControlsViewModel2 = gestureControlsViewModel;
                            e3.y("_updateGestureSelection: newValue=", iIntValue, gestureControlsViewModel2.j);
                            switch (iIntValue) {
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                    z = true;
                                    break;
                                default:
                                    z = false;
                                    break;
                            }
                            boolean z2 = z && (iIntValue == 7 || iIntValue == 9 || iIntValue == 10);
                            boolean z3 = z && (iIntValue == 8 || iIntValue == 9 || iIntValue == 10);
                            boolean z4 = z && (iIntValue == 7 || iIntValue == 8 || iIntValue == 10);
                            List listH = CollectionsKt.H(Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4));
                            if (listH.isEmpty()) {
                                i2 = 0;
                            } else {
                                Iterator<T> it = listH.iterator();
                                i2 = 0;
                                while (it.hasNext()) {
                                    if (((Boolean) it.next()).booleanValue() && (i2 = i2 + 1) < 0) {
                                        CollectionsKt.d0();
                                        throw null;
                                    }
                                }
                            }
                            boolean z5 = i2 == 2;
                            MutableStateFlow mutableStateFlow = gestureControlsViewModel2.k;
                            mutableStateFlow.setValue(GestureDialogUiState.a((GestureDialogUiState) mutableStateFlow.getValue(), false, false, false, false, false, false, false, false, false, false, false, Integer.valueOf(iIntValue), z, z2, z3, z4, (z2 && z5) ? false : true, (z3 && z5) ? false : true, (z4 && z5) ? false : true, 2047));
                        }
                        return Unit.a;
                    }
                };
                this.j = 1;
                if (flowA.b(flowCollector, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/motobuds/viewmodel/GestureControlsViewModel$AiDialogEvent;", "", "ShowAiGestureDialog", "ShowLongTapSettingDialog", "OpenGestureSettingsDialog", "Lcom/motorola/motobuds/viewmodel/GestureControlsViewModel$AiDialogEvent$OpenGestureSettingsDialog;", "Lcom/motorola/motobuds/viewmodel/GestureControlsViewModel$AiDialogEvent$ShowAiGestureDialog;", "Lcom/motorola/motobuds/viewmodel/GestureControlsViewModel$AiDialogEvent$ShowLongTapSettingDialog;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static abstract class AiDialogEvent {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @StabilityInferred
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/GestureControlsViewModel$AiDialogEvent$OpenGestureSettingsDialog;", "Lcom/motorola/motobuds/viewmodel/GestureControlsViewModel$AiDialogEvent;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final /* data */ class OpenGestureSettingsDialog extends AiDialogEvent {
            public final GestureType a;

            public OpenGestureSettingsDialog(GestureType gestureType) {
                this.a = gestureType;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof OpenGestureSettingsDialog) && this.a.equals(((OpenGestureSettingsDialog) obj).a);
            }

            public final int hashCode() {
                return this.a.hashCode();
            }

            public final String toString() {
                return "OpenGestureSettingsDialog(type=" + this.a + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @StabilityInferred
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/GestureControlsViewModel$AiDialogEvent$ShowAiGestureDialog;", "Lcom/motorola/motobuds/viewmodel/GestureControlsViewModel$AiDialogEvent;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final /* data */ class ShowAiGestureDialog extends AiDialogEvent {
            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof ShowAiGestureDialog) {
                    throw null;
                }
                return false;
            }

            public final int hashCode() {
                throw null;
            }

            public final String toString() {
                throw null;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @StabilityInferred
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/GestureControlsViewModel$AiDialogEvent$ShowLongTapSettingDialog;", "Lcom/motorola/motobuds/viewmodel/GestureControlsViewModel$AiDialogEvent;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final /* data */ class ShowLongTapSettingDialog extends AiDialogEvent {
            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof ShowLongTapSettingDialog) {
                    throw null;
                }
                return false;
            }

            public final int hashCode() {
                throw null;
            }

            public final String toString() {
                throw null;
            }
        }
    }

    public GestureControlsViewModel(GestureRepositoryImpl gestureRepositoryImpl, BudsStats budsStats, BudsFeatureManager budsFeatureManager) {
        budsStats.getClass();
        budsFeatureManager.getClass();
        this.g = gestureRepositoryImpl;
        this.h = budsStats;
        this.i = budsFeatureManager;
        boolean z = Logger.a;
        this.j = Logger.Companion.a();
        MutableStateFlow mutableStateFlowA = StateFlowKt.a(new GestureDialogUiState(false, false, false, false, false, false, 524287));
        this.k = mutableStateFlowA;
        this.l = FlowKt.c(mutableStateFlowA);
        SharedFlowImpl sharedFlowImplA = SharedFlowKt.a(1, 1, BufferOverflow.g);
        this.m = sharedFlowImplA;
        this.n = FlowKt.b(sharedFlowImplA);
        this.o = new MutableLiveData();
        this.s = new MutableLiveData();
        this.t = new MutableLiveData();
        this.u = new MutableLiveData();
        this.v = new MutableLiveData();
        BufferedChannel bufferedChannelA = ChannelKt.a(-2, 6, null);
        this.x = bufferedChannelA;
        this.y = FlowKt.t(bufferedChannelA);
        this.z = new MutableLiveData(Integer.valueOf(R.string.moto_ai_title));
        BuildersKt.c(ViewModelKt.a(this), null, null, new AnonymousClass1(null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object o(GestureControlsViewModel gestureControlsViewModel, ToggleUnit toggleUnit, ContinuationImpl continuationImpl) {
        GestureControlsViewModel$instrumentToggleUnit$1 gestureControlsViewModel$instrumentToggleUnit$1;
        BudsStats budsStats = gestureControlsViewModel.h;
        if (continuationImpl instanceof GestureControlsViewModel$instrumentToggleUnit$1) {
            gestureControlsViewModel$instrumentToggleUnit$1 = (GestureControlsViewModel$instrumentToggleUnit$1) continuationImpl;
            int i = gestureControlsViewModel$instrumentToggleUnit$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                gestureControlsViewModel$instrumentToggleUnit$1.l = i - Integer.MIN_VALUE;
            } else {
                gestureControlsViewModel$instrumentToggleUnit$1 = new GestureControlsViewModel$instrumentToggleUnit$1(gestureControlsViewModel, continuationImpl);
            }
        } else {
            gestureControlsViewModel$instrumentToggleUnit$1 = new GestureControlsViewModel$instrumentToggleUnit$1(gestureControlsViewModel, continuationImpl);
        }
        Object objP = gestureControlsViewModel$instrumentToggleUnit$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = gestureControlsViewModel$instrumentToggleUnit$1.l;
        Unit unit = Unit.a;
        if (i2 == 0) {
            ResultKt.b(objP);
            String str = gestureControlsViewModel.p;
            if (str != null) {
                gestureControlsViewModel$instrumentToggleUnit$1.i = toggleUnit;
                gestureControlsViewModel$instrumentToggleUnit$1.l = 1;
                budsStats.getClass();
                objP = BudsCore.Companion.a().e.a.a.p(str, gestureControlsViewModel$instrumentToggleUnit$1);
                if (objP != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return unit;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.b(objP);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        toggleUnit = gestureControlsViewModel$instrumentToggleUnit$1.i;
        ResultKt.b(objP);
        BudsMetricsEntity budsMetricsEntity = (BudsMetricsEntity) objP;
        if (budsMetricsEntity != null) {
            int i3 = toggleUnit.a;
            int i4 = toggleUnit.b;
            int i5 = toggleUnit.c;
            if (i3 != 0) {
                if (i3 == 1) {
                    if (i4 == 0) {
                        budsMetricsEntity.setRightSingleTapAction(i5);
                    } else if (i4 == 1) {
                        budsMetricsEntity.setRightDoubleTapAction(i5);
                    } else if (i4 == 2) {
                        budsMetricsEntity.setRightTripleTapAction(i5);
                    } else if (i4 == 3) {
                        budsMetricsEntity.setRightLongTapAction(i5);
                    }
                }
            } else if (i4 == 0) {
                budsMetricsEntity.setLeftSingleTapAction(i5);
            } else if (i4 == 1) {
                budsMetricsEntity.setLeftDoubleTapAction(i5);
            } else if (i4 == 2) {
                budsMetricsEntity.setLeftTripleTapAction(i5);
            } else if (i4 == 3) {
                budsMetricsEntity.setLeftLongTapAction(i5);
            }
            gestureControlsViewModel$instrumentToggleUnit$1.i = null;
            gestureControlsViewModel$instrumentToggleUnit$1.l = 2;
            budsStats.getClass();
            Log.d(BudsStats.h, "updateBudsMetricEntity: " + budsMetricsEntity);
            Object objF = BudsCore.Companion.a().e.f(budsMetricsEntity, gestureControlsViewModel$instrumentToggleUnit$1);
            if (objF != coroutineSingletons) {
                objF = unit;
            }
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    public static void t(GestureControlsViewModel gestureControlsViewModel, GestureType gestureType, boolean z, boolean z2, int i) {
        ?? r6 = z;
        if ((i & 2) != 0) {
            r6 = 0;
        }
        ?? r7 = z2;
        if ((i & 4) != 0) {
            r7 = 0;
        }
        gestureControlsViewModel.getClass();
        MutableLiveData mutableLiveData = gestureControlsViewModel.s;
        int i2 = gestureType.a;
        Log.d(gestureControlsViewModel.j, "onGestureClicked: type=" + gestureType);
        Integer num = (Integer) mutableLiveData.d();
        if (num != null) {
            int iIntValue = num.intValue();
            if (!gestureType.equals(GestureType.BothLongTap.b) || r6 + r7 > 1) {
                mutableLiveData.k(num);
                gestureControlsViewModel.t.k(Integer.valueOf(i2));
                gestureControlsViewModel.x(iIntValue, i2);
                BuildersKt.c(ViewModelKt.a(gestureControlsViewModel), null, null, new GestureControlsViewModel$onGestureClicked$1(gestureControlsViewModel, gestureType, null), 3);
            }
        }
    }

    public static void u(GestureControlsViewModel gestureControlsViewModel, GestureType gestureType, boolean z, boolean z2, boolean z3, Integer num, int i) {
        int iIntValue;
        GestureOffSettings gestureOffSettings;
        Object obj;
        int i2 = gestureType.a;
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        Integer numValueOf = null;
        if ((i & 16) != 0) {
            num = null;
        }
        gestureControlsViewModel.getClass();
        String str = gestureControlsViewModel.j;
        Log.d(str, "onGestureToggle: type=" + gestureType + ", isChecked=" + z);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            Integer num2 = (Integer) gestureControlsViewModel.s.d();
            if (num2 == null) {
                return;
            } else {
                iIntValue = num2.intValue();
            }
        }
        if (z) {
            Integer numQ = gestureControlsViewModel.q(Integer.valueOf(i2), Integer.valueOf(iIntValue), gestureControlsViewModel.p);
            Log.d(str, "onGestureToggle: " + numQ);
            BudSide.Companion companion = BudSide.g;
            if (iIntValue != 2) {
                gestureControlsViewModel.y(Integer.valueOf(iIntValue), Integer.valueOf(i2), numQ);
                return;
            } else if (numQ == null || numQ.intValue() == -1 || numQ.intValue() == 0) {
                gestureControlsViewModel.y(Integer.valueOf(iIntValue), Integer.valueOf(i2), Integer.valueOf((!z3 || z2) ? 18 : 17));
                return;
            } else {
                gestureControlsViewModel.y(Integer.valueOf(iIntValue), Integer.valueOf(i2), numQ);
                return;
            }
        }
        GestureRepositoryImpl gestureRepositoryImpl = gestureControlsViewModel.g;
        e3.s(iIntValue, i2, "updateLocalToggleSetting: tagBud=", ", toggleIndex=", str);
        String str2 = gestureControlsViewModel.p;
        if (str2 != null) {
            gestureControlsViewModel.q = gestureRepositoryImpl.e(str2);
            BudSide.g.getClass();
            BudSide budSideA = BudSide.Companion.a(iIntValue);
            ArrayList arrayListC = gestureRepositoryImpl.c(str2);
            ArrayList arrayList = arrayListC != null ? new ArrayList(arrayListC) : null;
            if (arrayList != null) {
                int size = arrayList.size();
                int i3 = 0;
                do {
                    if (i3 >= size) {
                        obj = null;
                        break;
                    } else {
                        obj = arrayList.get(i3);
                        i3++;
                    }
                } while (((GestureOffSettings) obj).a != i2);
                gestureOffSettings = (GestureOffSettings) obj;
            } else {
                gestureOffSettings = null;
            }
            GestureOffSettings gestureOffSettings2 = new GestureOffSettings(i2, -1, -1);
            BudSide budSide = BudSide.LEFT;
            if (budSideA == budSide) {
                ToggleConfigs toggleConfigs = gestureControlsViewModel.q;
                if (toggleConfigs != null) {
                    gestureOffSettings2.b = toggleConfigs.b[i2];
                }
                if (gestureOffSettings != null) {
                    gestureOffSettings2.c = gestureOffSettings.c;
                }
            } else if (budSideA == BudSide.RIGHT) {
                ToggleConfigs toggleConfigs2 = gestureControlsViewModel.q;
                if (toggleConfigs2 != null) {
                    gestureOffSettings2.c = toggleConfigs2.c[i2];
                }
                if (gestureOffSettings != null) {
                    gestureOffSettings2.b = gestureOffSettings.b;
                }
            } else {
                PrimaryEarbud primaryEarbudD = gestureRepositoryImpl.d(str2);
                Integer numValueOf2 = primaryEarbudD != null ? Integer.valueOf(primaryEarbudD.a) : null;
                if (numValueOf2 != null && numValueOf2.intValue() == 0) {
                    ToggleConfigs toggleConfigs3 = gestureControlsViewModel.q;
                    if (toggleConfigs3 != null) {
                        numValueOf = Integer.valueOf(toggleConfigs3.b[i2]);
                    }
                } else {
                    ToggleConfigs toggleConfigs4 = gestureControlsViewModel.q;
                    if (toggleConfigs4 != null) {
                        numValueOf = Integer.valueOf(toggleConfigs4.c[i2]);
                    }
                }
                if (numValueOf != null) {
                    gestureOffSettings2.b = numValueOf.intValue();
                    gestureOffSettings2.c = numValueOf.intValue();
                }
            }
            if (budSideA == budSide || budSideA == BudSide.RIGHT || budSideA == BudSide.BOTH) {
                if (gestureOffSettings != null) {
                    arrayList.remove(gestureOffSettings);
                }
                if (arrayList != null) {
                    arrayList.add(gestureOffSettings2);
                }
                if (arrayList != null) {
                    gestureRepositoryImpl.g(str2, CollectionsKt.k0(arrayList));
                }
            }
        }
        gestureControlsViewModel.y(Integer.valueOf(iIntValue), Integer.valueOf(i2), 0);
    }

    public final void A(Integer num, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        GestureDialogUiState gestureDialogUiState;
        GestureDialogUiState gestureDialogUiState2;
        str.getClass();
        Log.d(this.j, "updateUiStateForTap: configIndex=" + num + ", modelId=" + str);
        BudSide.Companion companion = BudSide.g;
        Integer num2 = (Integer) this.s.d();
        int iIntValue = num2 != null ? num2.intValue() : -1;
        companion.getClass();
        BudSide budSideA = BudSide.Companion.a(iIntValue);
        if (num != null && num.intValue() == 0) {
            gestureDialogUiState = new GestureDialogUiState(false, false, false, false, false, false, 524256);
        } else {
            BudsFeatureManager budsFeatureManager = this.i;
            if (num != null && num.intValue() == 1) {
                budsFeatureManager.getClass();
                GestureConfig gestureConfigC = budsFeatureManager.b.c(str);
                gestureDialogUiState = new GestureDialogUiState(false, false, false, gestureConfigC != null ? Intrinsics.a(gestureConfigC.getNoneSupported(), Boolean.TRUE) : false, false, false, 524000);
            } else if (num != null && num.intValue() == 2) {
                gestureDialogUiState = new GestureDialogUiState(false, false, false, false, false, false, 524256);
            } else if (num != null && num.intValue() == 3) {
                if (budSideA == BudSide.RIGHT) {
                    gestureDialogUiState2 = new GestureDialogUiState(budsFeatureManager.b(str) == BudType.TWS, false, false, false, false, false, 523807);
                } else {
                    boolean z6 = budsFeatureManager.f(str, BudsFeature.AI, null) && z && (z2 || z3);
                    gestureDialogUiState2 = new GestureDialogUiState(false, z6, !z6, false, false, false, 523807);
                }
                gestureDialogUiState = gestureDialogUiState2;
            } else {
                gestureDialogUiState = (num != null && num.intValue() == 6) ? new GestureDialogUiState(false, false, false, false, z5, z4, 522751) : new GestureDialogUiState(false, false, false, false, false, false, 524287);
            }
        }
        MutableStateFlow mutableStateFlow = this.k;
        mutableStateFlow.setValue(GestureDialogUiState.a((GestureDialogUiState) mutableStateFlow.getValue(), gestureDialogUiState.a, gestureDialogUiState.b, gestureDialogUiState.c, gestureDialogUiState.d, gestureDialogUiState.e, gestureDialogUiState.f, gestureDialogUiState.g, gestureDialogUiState.h, gestureDialogUiState.i, gestureDialogUiState.j, gestureDialogUiState.k, null, false, false, false, false, false, false, false, 522240));
    }

    public final void B(Integer num, Integer num2, Integer num3) {
        GestureUiModel gestureUiModel;
        SharedFlowImpl sharedFlowImpl = this.m;
        String str = this.j;
        Log.d(str, "updateUiStateForToggle: tagBud=" + num + ", indexTap=" + num2 + ", value=" + num3);
        if (num == null || num2 == null || num3 == null) {
            return;
        }
        try {
            Integer num4 = (Integer) this.s.d();
            int iIntValue = num.intValue();
            Integer numValueOf = null;
            GestureRepositoryImpl gestureRepositoryImpl = this.g;
            if (num4 == null || iIntValue != num4.intValue()) {
                BudSide.Companion companion = BudSide.g;
                if (num4 != null && num4.intValue() == 2) {
                    Integer numValueOf2 = (Integer) this.v.d();
                    if (numValueOf2 == null) {
                        String str2 = this.p;
                        if (str2 == null) {
                            str2 = "";
                        }
                        PrimaryEarbud primaryEarbudD = gestureRepositoryImpl.d(str2);
                        numValueOf2 = primaryEarbudD != null ? Integer.valueOf(primaryEarbudD.a) : null;
                    }
                    if (!num.equals(numValueOf2)) {
                        if (num2.intValue() == 6) {
                        }
                    }
                }
                Log.d(str, "updateUiStateForToggle: tagBud (" + num + ") does not match active unit (" + num4 + ") or primary bud, ignoring.");
                return;
            }
            Map map = (Map) CollectionsKt.y(sharedFlowImpl.a());
            LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
            GestureType gestureTypeA = GestureType.Companion.a(num2.intValue());
            if (gestureTypeA == null || (gestureUiModel = (GestureUiModel) linkedHashMap.get(gestureTypeA)) == null) {
                return;
            }
            if (num3.intValue() != 0) {
                GestureAction gestureActionA = GestureAction.Companion.a(num3.intValue(), gestureRepositoryImpl.b());
                Integer num5 = gestureActionA.b;
                if (num5 != null) {
                    numValueOf = num5;
                } else if (gestureActionA instanceof GestureAction.MotoAi) {
                    numValueOf = Integer.valueOf(((GestureAction.MotoAi) gestureActionA).c);
                }
                linkedHashMap.put(gestureTypeA, GestureUiModel.a(gestureUiModel, gestureActionA, true, numValueOf, 1));
            } else {
                linkedHashMap.put(gestureTypeA, GestureUiModel.a(gestureUiModel, null, false, null, 11));
            }
            sharedFlowImpl.f(linkedHashMap);
        } catch (Exception e) {
            Log.e(str, "updateUiStateForToggle: Error", e);
        }
    }

    public final void p() {
        this.t.i(null);
        this.o.i(null);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x010f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0114  */
    /* JADX WARN: Code duplicated, block: B:77:0x0119  */
    public final Integer q(Integer num, Integer num2, String str) {
        GestureOffSettings gestureOffSettings;
        int[] iArr;
        Integer numValueOf;
        int[] iArr2;
        Object obj;
        Log.d(this.j, "deleteLocalToggleSetting: toggleIndex=" + num + ", mTagBud=" + num2);
        if (num == null || num2 == null || str == null) {
            return -1;
        }
        GestureRepositoryImpl gestureRepositoryImpl = this.g;
        ArrayList arrayListC = gestureRepositoryImpl.c(str);
        Integer numValueOf2 = null;
        ArrayList arrayList = arrayListC != null ? new ArrayList(arrayListC) : null;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            do {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i);
                i++;
            } while (((GestureOffSettings) obj).a != num.intValue());
            gestureOffSettings = (GestureOffSettings) obj;
        } else {
            gestureOffSettings = null;
        }
        GestureOffSettings gestureOffSettings2 = new GestureOffSettings(num.intValue(), -1, -1);
        if (num2.intValue() == 0) {
            gestureOffSettings2.b = -1;
            if (gestureOffSettings != null) {
                gestureOffSettings2.c = gestureOffSettings.c;
            }
            if (gestureOffSettings != null) {
                numValueOf2 = Integer.valueOf(gestureOffSettings.b);
            }
        } else if (num2.intValue() == 1) {
            gestureOffSettings2.c = -1;
            if (gestureOffSettings != null) {
                gestureOffSettings2.b = gestureOffSettings.b;
            }
            if (gestureOffSettings != null) {
                numValueOf2 = Integer.valueOf(gestureOffSettings.c);
            }
        } else {
            PrimaryEarbud primaryEarbudD = gestureRepositoryImpl.d(str);
            Integer numValueOf3 = primaryEarbudD != null ? Integer.valueOf(primaryEarbudD.a) : null;
            if (numValueOf3 != null && numValueOf3.intValue() == 0) {
                ToggleConfigs toggleConfigsE = gestureRepositoryImpl.e(str);
                if (toggleConfigsE == null || (iArr2 = toggleConfigsE.b) == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(iArr2[num.intValue()]);
                }
            } else {
                ToggleConfigs toggleConfigsE2 = gestureRepositoryImpl.e(str);
                if (toggleConfigsE2 == null || (iArr = toggleConfigsE2.c) == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(iArr[num.intValue()]);
                }
            }
            if (numValueOf != null && numValueOf.intValue() != 0) {
                gestureOffSettings2.b = numValueOf.intValue();
                gestureOffSettings2.c = numValueOf.intValue();
            }
            if (gestureOffSettings != null) {
                int i2 = gestureOffSettings.b;
                if (i2 != -1) {
                    return Integer.valueOf(i2);
                }
                int i3 = gestureOffSettings.c;
                if (i3 != -1) {
                    return Integer.valueOf(i3);
                }
            }
        }
        if (num2.intValue() == 0 || num2.intValue() == 1) {
            if (gestureOffSettings != null) {
                arrayList.remove(gestureOffSettings);
            }
            if (arrayList != null) {
                arrayList.add(gestureOffSettings2);
            }
            if (arrayList != null) {
                gestureRepositoryImpl.g(str, CollectionsKt.k0(arrayList));
            }
        } else {
            BudSide.Companion companion = BudSide.g;
            if (num2.intValue() == 2) {
                if (gestureOffSettings != null) {
                    arrayList.remove(gestureOffSettings);
                }
                if (arrayList != null) {
                    arrayList.add(gestureOffSettings2);
                }
                if (arrayList != null) {
                    gestureRepositoryImpl.g(str, CollectionsKt.k0(arrayList));
                }
            }
        }
        return numValueOf2;
    }

    public final List r(String str) {
        GestureRepositoryImpl gestureRepositoryImpl = this.g;
        ArrayList arrayListC = gestureRepositoryImpl.c(str);
        if (arrayListC != null && !arrayListC.isEmpty()) {
            return arrayListC;
        }
        Log.d(this.j, "ensureLocalSettingsInitialized: Initializing default settings for ".concat(str));
        List listH = CollectionsKt.H(0, 1, 2, 3, 6);
        ArrayList arrayList = new ArrayList(CollectionsKt.o(listH, 10));
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(new GestureOffSettings(((Number) it.next()).intValue(), -1, -1));
        }
        gestureRepositoryImpl.g(str, arrayList);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0167  */
    /* JADX WARN: Code duplicated, block: B:82:0x0249  */
    public final void s(int i, String str, Boolean bool) {
        Boolean boolValueOf;
        String string;
        String string2;
        Integer numValueOf;
        GestureOffSettings gestureOffSettings;
        int i2;
        Integer numValueOf2;
        boolean z;
        Object next;
        GestureOffSettings gestureOffSettings2;
        int[] iArr;
        int[] iArr2;
        String str2 = "init: tagBud=" + i + ", macAddress=" + this.p;
        String str3 = this.j;
        Log.d(str3, str2);
        this.s.k(Integer.valueOf(i));
        String str4 = this.p;
        if (str4 == null) {
            return;
        }
        BudSide.g.getClass();
        BudSide budSideA = BudSide.Companion.a(i);
        Log.d(str3, "init: Resolved BudSide=" + budSideA);
        Integer num = null;
        if (str != null) {
            try {
                boolValueOf = Boolean.valueOf(this.i.f(str, BudsFeature.AI, null));
            } catch (Exception e) {
                Log.e(str3, "init: Error initializing ViewModel", e);
                return;
            }
        } else {
            boolValueOf = null;
        }
        Boolean bool2 = Boolean.TRUE;
        boolean zA = Intrinsics.a(boolValueOf, bool2);
        GestureRepositoryImpl gestureRepositoryImpl = this.g;
        if (zA && bool.equals(bool2) && (gestureRepositoryImpl.f() || gestureRepositoryImpl.c.l())) {
            this.z.i(Integer.valueOf(gestureRepositoryImpl.b()));
        }
        List listR = r(str4);
        this.r = listR;
        ArrayList arrayList = (ArrayList) listR;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            Log.d(str3, "init: Fetched gestureSettings " + ((GestureOffSettings) obj));
        }
        ToggleConfigs toggleConfigsE = gestureRepositoryImpl.e(str4);
        this.q = toggleConfigsE;
        if (toggleConfigsE == null || (iArr2 = toggleConfigsE.b) == null) {
            string = null;
        } else {
            string = Arrays.toString(iArr2);
            string.getClass();
        }
        Log.d(str3, "init: -> Left Configs: " + string);
        ToggleConfigs toggleConfigs = this.q;
        if (toggleConfigs == null || (iArr = toggleConfigs.c) == null) {
            string2 = null;
        } else {
            string2 = Arrays.toString(iArr);
            string2.getClass();
        }
        Log.d(str3, "init: -> Right Configs: " + string2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (GestureType gestureType : CollectionsKt.H(GestureType.SingleTap.b, GestureType.DoubleTap.b, GestureType.TripleTap.b, GestureType.LongPress.b, GestureType.BothLongTap.b)) {
            Log.d(str3, "init: --- Processing loop for type=" + gestureType + " ---");
            if (budSideA == BudSide.LEFT) {
                ToggleConfigs toggleConfigs2 = this.q;
                if (toggleConfigs2 != null) {
                    numValueOf = Integer.valueOf(toggleConfigs2.b[gestureType.a]);
                } else {
                    numValueOf = num;
                }
            } else if (budSideA == BudSide.RIGHT) {
                ToggleConfigs toggleConfigs3 = this.q;
                if (toggleConfigs3 != null) {
                    numValueOf = Integer.valueOf(toggleConfigs3.c[gestureType.a]);
                } else {
                    numValueOf = num;
                }
            } else {
                PrimaryEarbud primaryEarbudD = gestureRepositoryImpl.d(str4);
                Integer numValueOf3 = primaryEarbudD != null ? Integer.valueOf(primaryEarbudD.a) : num;
                Log.d(str3, "init: primary bud: " + numValueOf3);
                if (numValueOf3 != null && numValueOf3.intValue() == 0) {
                    ToggleConfigs toggleConfigs4 = this.q;
                    if (toggleConfigs4 != null) {
                        numValueOf = Integer.valueOf(toggleConfigs4.b[gestureType.a]);
                    } else {
                        numValueOf = num;
                    }
                } else {
                    ToggleConfigs toggleConfigs5 = this.q;
                    if (toggleConfigs5 != null) {
                        numValueOf = Integer.valueOf(toggleConfigs5.c[gestureType.a]);
                    } else {
                        numValueOf = num;
                    }
                }
            }
            Log.d(str3, "init: Evaluated configValue=" + numValueOf);
            List list = this.r;
            if (list != null) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    gestureOffSettings2 = (GestureOffSettings) next;
                    Log.d(str3, "init: Evaluated it.toggleIndex=" + gestureOffSettings2.a);
                    Log.d(str3, "init: Evaluated type.index=" + gestureType.a);
                } while (gestureOffSettings2.a != gestureType.a);
                gestureOffSettings = (GestureOffSettings) next;
            } else {
                gestureOffSettings = null;
            }
            Log.d(str3, "init: Evaluated offSetting=" + gestureOffSettings);
            if (budSideA == BudSide.LEFT) {
                if (gestureOffSettings != null) {
                    numValueOf2 = Integer.valueOf(gestureOffSettings.b);
                } else {
                    numValueOf2 = null;
                }
            } else if (budSideA != BudSide.RIGHT) {
                if (gestureOffSettings != null && gestureOffSettings.b == -1) {
                    i2 = gestureOffSettings.c;
                } else if (gestureOffSettings != null) {
                    i2 = gestureOffSettings.b;
                } else {
                    numValueOf2 = null;
                }
                numValueOf2 = Integer.valueOf(i2);
            } else if (gestureOffSettings != null) {
                numValueOf2 = Integer.valueOf(gestureOffSettings.c);
            } else {
                numValueOf2 = null;
            }
            Log.d(str3, "init: Evaluated offSettingValue=" + numValueOf2);
            if (numValueOf != null && numValueOf.intValue() == 0) {
                numValueOf = numValueOf2;
                z = false;
            } else {
                z = true;
            }
            Log.d(str3, "init: finalValue=" + numValueOf);
            GestureAction gestureActionA = GestureAction.Companion.a(numValueOf != null ? numValueOf.intValue() : 0, gestureRepositoryImpl.b());
            Integer numValueOf4 = gestureActionA.b;
            if (numValueOf4 == null) {
                numValueOf4 = gestureActionA instanceof GestureAction.MotoAi ? Integer.valueOf(((GestureAction.MotoAi) gestureActionA).c) : null;
            }
            Log.d(str3, "init: Resolved action=" + gestureActionA + ", subTextResId=" + numValueOf4);
            linkedHashMap.put(gestureType, new GestureUiModel(gestureType, gestureActionA, z, numValueOf4));
            num = null;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Log.d(str3, "init: -> Type: " + ((GestureType) entry.getKey()) + " | Value: " + ((GestureUiModel) entry.getValue()));
        }
        this.m.f(linkedHashMap);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:75:0x0112  */
    /* JADX WARN: Code duplicated, block: B:76:0x0114  */
    /* JADX WARN: Code duplicated, block: B:81:0x011d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0127  */
    /* JADX WARN: Code duplicated, block: B:91:0x0131  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    public final void v(int i) {
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        MutableLiveData mutableLiveData;
        List listH;
        Iterator it;
        int i4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        e3.y("onNoiseControlOptionClicked: option=", i, this.j);
        MutableStateFlow mutableStateFlow = this.k;
        GestureDialogUiState gestureDialogUiState = (GestureDialogUiState) mutableStateFlow.getValue();
        if (i != 7) {
            if (i != 8) {
                if (i != 9) {
                    return;
                }
                if (gestureDialogUiState.p) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (gestureDialogUiState.o) {
                z = false;
            } else {
                z = true;
            }
        } else if (gestureDialogUiState.n) {
            z = false;
        } else {
            z = true;
        }
        boolean z9 = gestureDialogUiState.n;
        boolean z10 = gestureDialogUiState.p;
        boolean z11 = gestureDialogUiState.o;
        List listH2 = CollectionsKt.H(Boolean.valueOf(z9), Boolean.valueOf(z11), Boolean.valueOf(z10));
        if (listH2.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it2 = listH2.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (((Boolean) it2.next()).booleanValue() && (i2 = i2 + 1) < 0) {
                    CollectionsKt.d0();
                    throw null;
                }
            }
        }
        if (i2 != 1 || z) {
            boolean z12 = gestureDialogUiState.n;
            if (i != 7) {
                if (i != 8) {
                    if (i != 9) {
                        z2 = z12;
                    } else {
                        z3 = z;
                        z2 = z12;
                    }
                    z4 = z11;
                } else {
                    z4 = z;
                    z2 = z12;
                    z3 = z10;
                }
                if (!z2 && z4 && z3) {
                    i3 = 10;
                } else if (!z2 && z4) {
                    i3 = 9;
                } else if (!z2 && z3) {
                    i3 = 7;
                } else if (z4 || !z3) {
                    i3 = gestureDialogUiState.l;
                } else {
                    i3 = 8;
                }
                mutableLiveData = this.o;
                if (!Intrinsics.a(mutableLiveData.d(), i3)) {
                    mutableLiveData.k(i3);
                }
                listH = CollectionsKt.H(Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z3));
                if (listH.isEmpty()) {
                    i4 = 0;
                } else {
                    it = listH.iterator();
                    i4 = 0;
                    while (it.hasNext()) {
                        if (!((Boolean) it.next()).booleanValue() && (i4 = i4 + 1) < 0) {
                            CollectionsKt.d0();
                            throw null;
                        }
                    }
                }
                if (i4 == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z2 || !z5) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z4 || !z5) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z3 || !z5) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                mutableStateFlow.setValue(GestureDialogUiState.a(gestureDialogUiState, false, false, false, false, false, false, false, false, false, false, false, i3, false, z2, z4, z3, z6, z7, z8, 6143));
            }
            z2 = z;
            z3 = z10;
            z4 = z11;
            if (!z2) {
                if (!z2) {
                    if (!z2) {
                        if (z4) {
                            i3 = gestureDialogUiState.l;
                        } else {
                            i3 = gestureDialogUiState.l;
                        }
                    } else if (z4) {
                        i3 = gestureDialogUiState.l;
                    } else {
                        i3 = gestureDialogUiState.l;
                    }
                } else if (!z2) {
                    if (z4) {
                        i3 = gestureDialogUiState.l;
                    } else {
                        i3 = gestureDialogUiState.l;
                    }
                } else if (z4) {
                    i3 = gestureDialogUiState.l;
                } else {
                    i3 = gestureDialogUiState.l;
                }
            } else if (!z2) {
                if (!z2) {
                    if (z4) {
                        i3 = gestureDialogUiState.l;
                    } else {
                        i3 = gestureDialogUiState.l;
                    }
                } else if (z4) {
                    i3 = gestureDialogUiState.l;
                } else {
                    i3 = gestureDialogUiState.l;
                }
            } else if (!z2) {
                if (z4) {
                    i3 = gestureDialogUiState.l;
                } else {
                    i3 = gestureDialogUiState.l;
                }
            } else if (z4) {
                i3 = gestureDialogUiState.l;
            } else {
                i3 = gestureDialogUiState.l;
            }
            mutableLiveData = this.o;
            if (!Intrinsics.a(mutableLiveData.d(), i3)) {
                mutableLiveData.k(i3);
            }
            listH = CollectionsKt.H(Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z3));
            if (listH.isEmpty()) {
                i4 = 0;
            } else {
                it = listH.iterator();
                i4 = 0;
                while (it.hasNext()) {
                    if (!((Boolean) it.next()).booleanValue()) {
                    }
                }
            }
            if (i4 == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z2) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (z4) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (z3) {
                z8 = true;
            } else {
                z8 = true;
            }
            mutableStateFlow.setValue(GestureDialogUiState.a(gestureDialogUiState, false, false, false, false, false, false, false, false, false, false, false, i3, false, z2, z4, z3, z6, z7, z8, 6143));
        }
    }

    public final void w(int i) {
        e3.y("onSelectMenu: newValue=", i, this.j);
        this.o.i(Integer.valueOf(i));
    }

    public final void x(int i, int i2) {
        GestureOffSettings gestureOffSettings;
        Integer numValueOf;
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int i3;
        int[] iArr4;
        int i4;
        Object obj;
        GestureUiModel gestureUiModel;
        MutableLiveData mutableLiveData = this.u;
        GestureRepositoryImpl gestureRepositoryImpl = this.g;
        String str = this.j;
        e3.s(i, i2, "setDialogValue: tagBud=", ", index=", str);
        try {
            String str2 = this.p;
            if (str2 == null) {
                return;
            }
            Map map = (Map) CollectionsKt.y(this.m.a());
            GestureType gestureTypeA = GestureType.Companion.a(i2);
            Integer numValueOf2 = null;
            Integer numValueOf3 = (map == null || gestureTypeA == null || (gestureUiModel = (GestureUiModel) map.get(gestureTypeA)) == null) ? null : Integer.valueOf(gestureUiModel.b.a);
            if (numValueOf3 == null || numValueOf3.intValue() == -1) {
                ArrayList arrayListC = gestureRepositoryImpl.c(str2);
                this.r = arrayListC;
                if (arrayListC != null) {
                    int size = arrayListC.size();
                    int i5 = 0;
                    do {
                        if (i5 >= size) {
                            obj = null;
                            break;
                        } else {
                            obj = arrayListC.get(i5);
                            i5++;
                        }
                    } while (((GestureOffSettings) obj).a != i2);
                    gestureOffSettings = (GestureOffSettings) obj;
                } else {
                    gestureOffSettings = null;
                }
                BudSide.g.getClass();
                BudSide budSideA = BudSide.Companion.a(i);
                if (budSideA == BudSide.LEFT) {
                    if (gestureOffSettings == null || (i4 = gestureOffSettings.b) == -1) {
                        ToggleConfigs toggleConfigsE = gestureRepositoryImpl.e(str2);
                        if (toggleConfigsE != null && (iArr4 = toggleConfigsE.b) != null) {
                            numValueOf2 = Integer.valueOf(iArr4[i2]);
                        }
                    } else {
                        numValueOf2 = Integer.valueOf(i4);
                    }
                } else if (budSideA != BudSide.RIGHT) {
                    if (gestureOffSettings != null && (i = gestureOffSettings.b) != -1) {
                        numValueOf = Integer.valueOf(i);
                    } else if (gestureOffSettings != null) {
                        int i6 = gestureOffSettings.c;
                        numValueOf = Integer.valueOf(i6);
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf == null || numValueOf.intValue() == -1 || numValueOf.intValue() == 0) {
                        PrimaryEarbud primaryEarbudD = gestureRepositoryImpl.d(str2);
                        Integer numValueOf4 = primaryEarbudD != null ? Integer.valueOf(primaryEarbudD.a) : null;
                        if (numValueOf4 != null && numValueOf4.intValue() == 0) {
                            ToggleConfigs toggleConfigsE2 = gestureRepositoryImpl.e(str2);
                            if (toggleConfigsE2 != null && (iArr = toggleConfigsE2.b) != null) {
                                numValueOf2 = Integer.valueOf(iArr[i2]);
                            }
                        } else {
                            ToggleConfigs toggleConfigsE3 = gestureRepositoryImpl.e(str2);
                            if (toggleConfigsE3 != null && (iArr2 = toggleConfigsE3.c) != null) {
                                numValueOf2 = Integer.valueOf(iArr2[i2]);
                            }
                        }
                    } else {
                        numValueOf2 = numValueOf;
                    }
                } else if (gestureOffSettings == null || (i3 = gestureOffSettings.c) == -1) {
                    ToggleConfigs toggleConfigsE4 = gestureRepositoryImpl.e(str2);
                    if (toggleConfigsE4 != null && (iArr3 = toggleConfigsE4.c) != null) {
                        numValueOf2 = Integer.valueOf(iArr3[i2]);
                    }
                } else {
                    numValueOf2 = Integer.valueOf(i3);
                }
                numValueOf3 = numValueOf2;
            }
            mutableLiveData.k(numValueOf3);
            this.o.i(mutableLiveData.d());
        } catch (Exception e) {
            Log.e(str, "setDialogValue: Error", e);
        }
    }

    public final void y(Integer num, Integer num2, Integer num3) {
        String str;
        String str2 = this.j;
        Log.d(str2, "updateGestureToggleState: tagBud=" + num + ", indexTap=" + num2 + ", value=" + num3);
        if (num == null || num2 == null || num3 == null || (str = this.p) == null) {
            return;
        }
        try {
            BudSide.Companion companion = BudSide.g;
            int iIntValue = num.intValue();
            companion.getClass();
            BudSide budSideA = BudSide.Companion.a(iIntValue);
            BudSide budSide = BudSide.BOTH;
            GestureRepositoryImpl gestureRepositoryImpl = this.g;
            if (budSideA == budSide) {
                gestureRepositoryImpl.h(str, BudSide.LEFT, num2.intValue(), num3.intValue());
                gestureRepositoryImpl.h(str, BudSide.RIGHT, num2.intValue(), num3.intValue());
                CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
                DefaultScheduler defaultScheduler = Dispatchers.a;
                BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new GestureControlsViewModel$updateGestureToggleState$1(this, num2, num3, str, null), 2);
            } else {
                gestureRepositoryImpl.h(str, budSideA, num2.intValue(), num3.intValue());
                CloseableCoroutineScope closeableCoroutineScopeA2 = ViewModelKt.a(this);
                DefaultScheduler defaultScheduler2 = Dispatchers.a;
                BuildersKt.c(closeableCoroutineScopeA2, DefaultIoScheduler.h, null, new GestureControlsViewModel$updateGestureToggleState$2(this, num, num2, num3, null), 2);
            }
            B(num, num2, num3);
        } catch (Exception e) {
            Log.e(str2, "updateGestureToggleState: Error", e);
        }
    }

    public final void z() {
        GestureUiModel gestureUiModel;
        Log.d(this.j, "updateToggleUI");
        Integer num = (Integer) this.t.d();
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = (Integer) this.o.d();
            SharedFlowImpl sharedFlowImpl = this.m;
            Map map = (Map) CollectionsKt.y(sharedFlowImpl.a());
            LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
            GestureType gestureTypeA = GestureType.Companion.a(iIntValue);
            if (gestureTypeA == null || (gestureUiModel = (GestureUiModel) linkedHashMap.get(gestureTypeA)) == null) {
                return;
            }
            GestureAction gestureActionA = GestureAction.Companion.a(num2 != null ? num2.intValue() : 0, this.g.b());
            Integer numValueOf = gestureActionA.b;
            if (numValueOf == null) {
                numValueOf = gestureActionA instanceof GestureAction.MotoAi ? Integer.valueOf(((GestureAction.MotoAi) gestureActionA).c) : null;
            }
            linkedHashMap.put(gestureTypeA, GestureUiModel.a(gestureUiModel, gestureActionA, true, numValueOf, 1));
            sharedFlowImpl.f(linkedHashMap);
        }
    }
}
