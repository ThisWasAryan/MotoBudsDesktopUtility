package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.motorola.motobuds.common.GlobalDialogEventBus;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "DialogType", "InfoDialogData", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsActivityViewModel extends ViewModel {
    public final SharedFlowImpl A;
    public final SharedFlowImpl B;
    public final MutableLiveData C;
    public final MutableLiveData D;
    public final MutableLiveData g;
    public final MutableLiveData h;
    public final MutableLiveData i;
    public final MutableLiveData j;
    public final MutableLiveData k;
    public final MutableLiveData l;
    public final MutableLiveData m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public final SharedFlowImpl q;
    public final MutableLiveData r;
    public final MutableLiveData s;
    public final MutableLiveData t;
    public final MutableLiveData u;
    public final MutableLiveData v;
    public final MutableLiveData w;
    public final MutableLiveData x;
    public final MutableLiveData y;
    public final MutableLiveData z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsActivityViewModel$DialogType;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DialogType {
        public static final DialogType f;
        public static final DialogType g;
        public static final DialogType h;
        public static final DialogType i;
        public static final DialogType j;
        public static final DialogType k;
        public static final DialogType l;
        public static final DialogType m;
        public static final DialogType n;
        public static final DialogType o;
        public static final DialogType p;
        public static final DialogType q;
        public static final DialogType r;
        public static final DialogType s;
        public static final DialogType t;
        public static final DialogType u;
        public static final /* synthetic */ DialogType[] v;
        public static final /* synthetic */ EnumEntries w;

        static {
            DialogType dialogType = new DialogType("NONE", 0);
            f = dialogType;
            DialogType dialogType2 = new DialogType("RENAME", 1);
            g = dialogType2;
            DialogType dialogType3 = new DialogType("REMOVE_DEVICE_CONFIRMATION", 2);
            h = dialogType3;
            DialogType dialogType4 = new DialogType("REMOVE_DEVICE_PROGRESS", 3);
            i = dialogType4;
            DialogType dialogType5 = new DialogType("NPS", 4);
            j = dialogType5;
            DialogType dialogType6 = new DialogType("CASE_RECORDING_DISABLE", 5);
            k = dialogType6;
            DialogType dialogType7 = new DialogType("DUAL_CONNECTION_DISABLE", 6);
            l = dialogType7;
            DialogType dialogType8 = new DialogType("RESET_EQUALIZER_CONFIRMATION", 7);
            m = dialogType8;
            DialogType dialogType9 = new DialogType("RESET_GESTURES_CONFIRMATION", 8);
            n = dialogType9;
            DialogType dialogType10 = new DialogType("FIND_MY_BUDS", 9);
            o = dialogType10;
            DialogType dialogType11 = new DialogType("FLUTE_GUITAR_TUTORIAL_TRY_AGAIN", 10);
            p = dialogType11;
            DialogType dialogType12 = new DialogType("OBOE_TUTORIAL_TRY_AGAIN", 11);
            q = dialogType12;
            DialogType dialogType13 = new DialogType("NOD_GESTURE_RESET", 12);
            r = dialogType13;
            DialogType dialogType14 = new DialogType("FIT_TEST_TRY_AGAIN", 13);
            s = dialogType14;
            DialogType dialogType15 = new DialogType("FIRMWARE_LOW_BATTERY", 14);
            t = dialogType15;
            DialogType dialogType16 = new DialogType("FIRMWARE_BUDS_OUT_OF_CASE", 15);
            u = dialogType16;
            DialogType[] dialogTypeArr = {dialogType, dialogType2, dialogType3, dialogType4, dialogType5, dialogType6, dialogType7, dialogType8, dialogType9, dialogType10, dialogType11, dialogType12, dialogType13, dialogType14, dialogType15, dialogType16, new DialogType("FIRMWARE_BUDS_REBOOTING", 16), new DialogType("INFO_DIALOG", 17), new DialogType("PERMISSION", 18), new DialogType("HI_RES_CONFIRMATION", 19), new DialogType("HI_RES_FAILED", 20), new DialogType("LOW_LATENCY_INTERMEDIATE", 21), new DialogType("DOLBY_DISABLE", 22), new DialogType("LEA_PAIRING", 23), new DialogType("LEA_SWITCHING", 24)};
            v = dialogTypeArr;
            w = EnumEntriesKt.a(dialogTypeArr);
        }

        public static DialogType valueOf(String str) {
            return (DialogType) Enum.valueOf(DialogType.class, str);
        }

        public static DialogType[] values() {
            return (DialogType[]) v.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsActivityViewModel$InfoDialogData;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class InfoDialogData {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof InfoDialogData);
        }

        public final int hashCode() {
            return Boolean.hashCode(false);
        }

        public final String toString() {
            return "InfoDialogData(title=null, message=null, positiveText=null, stateBool=false)";
        }
    }

    public BudsActivityViewModel(GlobalDialogEventBus globalDialogEventBus) {
        globalDialogEventBus.getClass();
        this.g = new MutableLiveData();
        this.h = new MutableLiveData();
        this.i = new MutableLiveData();
        this.j = new MutableLiveData();
        this.k = new MutableLiveData();
        this.l = new MutableLiveData();
        this.m = new MutableLiveData();
        this.n = new MutableLiveData();
        this.o = new MutableLiveData(Boolean.FALSE);
        this.p = new MutableLiveData();
        this.q = SharedFlowKt.b(1, 5);
        this.r = new MutableLiveData();
        this.s = new MutableLiveData();
        this.t = new MutableLiveData();
        this.u = new MutableLiveData();
        this.v = new MutableLiveData();
        this.w = new MutableLiveData();
        this.x = new MutableLiveData();
        this.y = new MutableLiveData();
        this.z = new MutableLiveData(DialogType.f);
        SharedFlowImpl sharedFlowImplA = SharedFlowKt.a(0, 1, BufferOverflow.g);
        this.A = sharedFlowImplA;
        this.B = sharedFlowImplA;
        this.C = new MutableLiveData();
        SharedFlowKt.b(1, 5);
        SharedFlowKt.b(1, 5);
        SharedFlowKt.b(1, 5);
        SharedFlowKt.b(1, 5);
        SharedFlowKt.b(1, 5);
        this.D = new MutableLiveData();
    }

    public static void u(BudsActivityViewModel budsActivityViewModel, DialogType dialogType) {
        budsActivityViewModel.getClass();
        dialogType.getClass();
        budsActivityViewModel.D.k(new InfoDialogData());
        budsActivityViewModel.z.k(dialogType);
        budsActivityViewModel.A.f(dialogType);
    }

    public final void o() {
        DialogType dialogType = DialogType.f;
        this.z.k(dialogType);
        this.A.f(dialogType);
        this.C.k(null);
        this.D.k(null);
    }

    public final void p(int i) {
        this.n.i(Integer.valueOf(i));
    }

    public final void q(int i) {
        this.m.i(Integer.valueOf(i));
    }

    public final void r(boolean z) {
        this.h.i(Boolean.valueOf(z));
    }

    public final void s(boolean z) {
        this.l.i(Boolean.valueOf(z));
    }

    public final void t(boolean z) {
        this.w.i(Boolean.valueOf(z));
    }
}
