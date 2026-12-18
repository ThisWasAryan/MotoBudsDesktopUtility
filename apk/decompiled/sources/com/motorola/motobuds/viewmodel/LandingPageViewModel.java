package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/viewmodel/LandingPageViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "DialogType", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class LandingPageViewModel extends ViewModel {
    public final MutableLiveData g = new MutableLiveData(DialogType.f);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/LandingPageViewModel$DialogType;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DialogType {
        public static final DialogType f;
        public static final DialogType g;
        public static final DialogType h;
        public static final /* synthetic */ DialogType[] i;
        public static final /* synthetic */ EnumEntries j;

        static {
            DialogType dialogType = new DialogType("NONE", 0);
            f = dialogType;
            DialogType dialogType2 = new DialogType("PERMISSION", 1);
            g = dialogType2;
            DialogType dialogType3 = new DialogType("DATA_COLLECTION", 2);
            h = dialogType3;
            DialogType[] dialogTypeArr = {dialogType, dialogType2, dialogType3};
            i = dialogTypeArr;
            j = EnumEntriesKt.a(dialogTypeArr);
        }

        public static DialogType valueOf(String str) {
            return (DialogType) Enum.valueOf(DialogType.class, str);
        }

        public static DialogType[] values() {
            return (DialogType[]) i.clone();
        }
    }
}
