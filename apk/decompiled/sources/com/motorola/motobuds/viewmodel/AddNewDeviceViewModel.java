package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.internal.SavedStateHandleImpl;
import dagger.hilt.android.lifecycle.HiltViewModel;
import defpackage.j;
import java.util.LinkedHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/viewmodel/AddNewDeviceViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AddNewDeviceViewModel extends ViewModel {
    public final SavedStateHandle.SavingStateLiveData g;
    public final SavedStateHandle.SavingStateLiveData h;

    @Inject
    public AddNewDeviceViewModel(@NotNull SavedStateHandle savedStateHandle) {
        savedStateHandle.getClass();
        Boolean bool = Boolean.FALSE;
        SavedStateHandleImpl savedStateHandleImpl = savedStateHandle.b;
        LinkedHashMap linkedHashMap = savedStateHandleImpl.d;
        LinkedHashMap linkedHashMap2 = savedStateHandleImpl.a;
        if (linkedHashMap.containsKey("IS_IN_FAIL_STATE")) {
            j.x("StateFlow and LiveData are mutually exclusive for the same key. Please use either 'getMutableStateFlow' or 'getLiveData' for key 'IS_IN_FAIL_STATE', but not both.");
            throw null;
        }
        LinkedHashMap linkedHashMap3 = savedStateHandle.a;
        Object savingStateLiveData = linkedHashMap3.get("IS_IN_FAIL_STATE");
        if (savingStateLiveData == null) {
            if (linkedHashMap2.containsKey("IS_IN_FAIL_STATE")) {
                savingStateLiveData = new SavedStateHandle.SavingStateLiveData(savedStateHandle, linkedHashMap2.get("IS_IN_FAIL_STATE"));
            } else {
                linkedHashMap2.put("IS_IN_FAIL_STATE", bool);
                savingStateLiveData = new SavedStateHandle.SavingStateLiveData(savedStateHandle, bool);
            }
            linkedHashMap3.put("IS_IN_FAIL_STATE", savingStateLiveData);
        }
        SavedStateHandle.SavingStateLiveData savingStateLiveData2 = (SavedStateHandle.SavingStateLiveData) savingStateLiveData;
        this.g = savingStateLiveData2;
        this.h = savingStateLiveData2;
    }
}
