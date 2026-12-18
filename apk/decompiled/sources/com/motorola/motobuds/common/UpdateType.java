package com.motorola.motobuds.common;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/UpdateType;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class UpdateType {
    public static final UpdateType f;
    public static final UpdateType g;
    public static final UpdateType h;
    public static final /* synthetic */ UpdateType[] i;
    public static final /* synthetic */ EnumEntries j;

    static {
        UpdateType updateType = new UpdateType("APP", 0);
        f = updateType;
        UpdateType updateType2 = new UpdateType("IOT", 1);
        g = updateType2;
        UpdateType updateType3 = new UpdateType("MFP", 2);
        h = updateType3;
        UpdateType[] updateTypeArr = {updateType, updateType2, updateType3};
        i = updateTypeArr;
        j = EnumEntriesKt.a(updateTypeArr);
    }

    public static UpdateType valueOf(String str) {
        return (UpdateType) Enum.valueOf(UpdateType.class, str);
    }

    public static UpdateType[] values() {
        return (UpdateType[]) i.clone();
    }
}
