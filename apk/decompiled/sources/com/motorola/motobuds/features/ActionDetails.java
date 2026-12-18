package com.motorola.motobuds.features;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/motorola/motobuds/features/ActionDetails;", "", "actionType", "", "targetPackage", "targetAction", "targetClass", "extrasJson", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActionType", "()Ljava/lang/String;", "getTargetPackage", "getTargetAction", "getTargetClass", "getExtrasJson", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class ActionDetails {
    public static final int $stable = 0;

    @SerializedName("action_type")
    @NotNull
    private final String actionType;

    @SerializedName("extras_json")
    @Nullable
    private final String extrasJson;

    @SerializedName("target_action")
    @NotNull
    private final String targetAction;

    @SerializedName("target_class")
    @Nullable
    private final String targetClass;

    @SerializedName("target_package")
    @Nullable
    private final String targetPackage;

    public ActionDetails(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5) {
        str.getClass();
        str3.getClass();
        this.actionType = str;
        this.targetPackage = str2;
        this.targetAction = str3;
        this.targetClass = str4;
        this.extrasJson = str5;
    }

    public static /* synthetic */ ActionDetails copy$default(ActionDetails actionDetails, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = actionDetails.actionType;
        }
        if ((i & 2) != 0) {
            str2 = actionDetails.targetPackage;
        }
        if ((i & 4) != 0) {
            str3 = actionDetails.targetAction;
        }
        if ((i & 8) != 0) {
            str4 = actionDetails.targetClass;
        }
        if ((i & 16) != 0) {
            str5 = actionDetails.extrasJson;
        }
        String str6 = str5;
        String str7 = str3;
        return actionDetails.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActionType() {
        return this.actionType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTargetPackage() {
        return this.targetPackage;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTargetAction() {
        return this.targetAction;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTargetClass() {
        return this.targetClass;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExtrasJson() {
        return this.extrasJson;
    }

    @NotNull
    public final ActionDetails copy(@NotNull String actionType, @Nullable String targetPackage, @NotNull String targetAction, @Nullable String targetClass, @Nullable String extrasJson) {
        actionType.getClass();
        targetAction.getClass();
        return new ActionDetails(actionType, targetPackage, targetAction, targetClass, extrasJson);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionDetails)) {
            return false;
        }
        ActionDetails actionDetails = (ActionDetails) other;
        return Intrinsics.a(this.actionType, actionDetails.actionType) && Intrinsics.a(this.targetPackage, actionDetails.targetPackage) && Intrinsics.a(this.targetAction, actionDetails.targetAction) && Intrinsics.a(this.targetClass, actionDetails.targetClass) && Intrinsics.a(this.extrasJson, actionDetails.extrasJson);
    }

    @NotNull
    public final String getActionType() {
        return this.actionType;
    }

    @Nullable
    public final String getExtrasJson() {
        return this.extrasJson;
    }

    @NotNull
    public final String getTargetAction() {
        return this.targetAction;
    }

    @Nullable
    public final String getTargetClass() {
        return this.targetClass;
    }

    @Nullable
    public final String getTargetPackage() {
        return this.targetPackage;
    }

    public int hashCode() {
        int iHashCode = this.actionType.hashCode() * 31;
        String str = this.targetPackage;
        int iE = l.e(this.targetAction, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.targetClass;
        int iHashCode2 = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extrasJson;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.actionType;
        String str2 = this.targetPackage;
        String str3 = this.targetAction;
        String str4 = this.targetClass;
        String str5 = this.extrasJson;
        StringBuilder sbT = l.t("ActionDetails(actionType=", str, ", targetPackage=", str2, ", targetAction=");
        wa.o(sbT, str3, ", targetClass=", str4, ", extrasJson=");
        return l.p(sbT, str5, ")");
    }
}
