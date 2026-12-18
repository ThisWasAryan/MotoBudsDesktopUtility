package com.motorola.motobuds.viewmodel;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.MutableLiveData;
import com.motorola.motobuds.common.Logger;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0007\n\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/motorola/motobuds/viewmodel/EqualizerViewModel$_equalizerGainsLiveData$1", "Landroidx/lifecycle/MutableLiveData;", "", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class EqualizerViewModel$_equalizerGainsLiveData$1 extends MutableLiveData<Float[]> {
    public final /* synthetic */ EqualizerViewModel l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EqualizerViewModel$_equalizerGainsLiveData$1(EqualizerViewModel equalizerViewModel, Float[] fArr) {
        super(fArr);
        this.l = equalizerViewModel;
    }

    @Override // androidx.lifecycle.LiveData
    public final void k(Object obj) {
        Float[] fArr = (Float[]) obj;
        fArr.getClass();
        super.k(fArr);
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "setSelected customSettings=".concat(ArraysKt.I(63, fArr)));
        this.l.s.i(fArr);
    }
}
