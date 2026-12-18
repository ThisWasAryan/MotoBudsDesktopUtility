package com.motorola.motobuds.data.model;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureUiModel;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class GestureUiModel {
    public final GestureType a;
    public final GestureAction b;
    public final boolean c;
    public final Integer d;

    public GestureUiModel(GestureType gestureType, GestureAction gestureAction, boolean z, Integer num) {
        gestureType.getClass();
        this.a = gestureType;
        this.b = gestureAction;
        this.c = z;
        this.d = num;
    }

    public static GestureUiModel a(GestureUiModel gestureUiModel, GestureAction gestureAction, boolean z, Integer num, int i) {
        GestureType gestureType = gestureUiModel.a;
        if ((i & 2) != 0) {
            gestureAction = gestureUiModel.b;
        }
        if ((i & 8) != 0) {
            num = gestureUiModel.d;
        }
        gestureType.getClass();
        return new GestureUiModel(gestureType, gestureAction, z, num);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GestureUiModel)) {
            return false;
        }
        GestureUiModel gestureUiModel = (GestureUiModel) obj;
        return Intrinsics.a(this.a, gestureUiModel.a) && this.b.equals(gestureUiModel.b) && this.c == gestureUiModel.c && Intrinsics.a(this.d, gestureUiModel.d);
    }

    public final int hashCode() {
        int iC = l.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        Integer num = this.d;
        return iC + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "GestureUiModel(type=" + this.a + ", currentAction=" + this.b + ", isEnabled=" + this.c + ", subTextResId=" + this.d + ")";
    }
}
