package com.motorola.motobuds.features;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/motorola/motobuds/features/CustomAtCommand;", "", "atCommandArgument", "", "commandMetadata", "Lcom/motorola/motobuds/features/CommandMetadata;", "actionDetails", "Lcom/motorola/motobuds/features/ActionDetails;", "<init>", "(Ljava/lang/String;Lcom/motorola/motobuds/features/CommandMetadata;Lcom/motorola/motobuds/features/ActionDetails;)V", "getAtCommandArgument", "()Ljava/lang/String;", "getCommandMetadata", "()Lcom/motorola/motobuds/features/CommandMetadata;", "getActionDetails", "()Lcom/motorola/motobuds/features/ActionDetails;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class CustomAtCommand {
    public static final int $stable = 0;

    @SerializedName("action_details")
    @Nullable
    private final ActionDetails actionDetails;

    @SerializedName("at_command_argument")
    @NotNull
    private final String atCommandArgument;

    @SerializedName("command_metadata")
    @Nullable
    private final CommandMetadata commandMetadata;

    public CustomAtCommand(@NotNull String str, @Nullable CommandMetadata commandMetadata, @Nullable ActionDetails actionDetails) {
        str.getClass();
        this.atCommandArgument = str;
        this.commandMetadata = commandMetadata;
        this.actionDetails = actionDetails;
    }

    public static /* synthetic */ CustomAtCommand copy$default(CustomAtCommand customAtCommand, String str, CommandMetadata commandMetadata, ActionDetails actionDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customAtCommand.atCommandArgument;
        }
        if ((i & 2) != 0) {
            commandMetadata = customAtCommand.commandMetadata;
        }
        if ((i & 4) != 0) {
            actionDetails = customAtCommand.actionDetails;
        }
        return customAtCommand.copy(str, commandMetadata, actionDetails);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAtCommandArgument() {
        return this.atCommandArgument;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CommandMetadata getCommandMetadata() {
        return this.commandMetadata;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ActionDetails getActionDetails() {
        return this.actionDetails;
    }

    @NotNull
    public final CustomAtCommand copy(@NotNull String atCommandArgument, @Nullable CommandMetadata commandMetadata, @Nullable ActionDetails actionDetails) {
        atCommandArgument.getClass();
        return new CustomAtCommand(atCommandArgument, commandMetadata, actionDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomAtCommand)) {
            return false;
        }
        CustomAtCommand customAtCommand = (CustomAtCommand) other;
        return Intrinsics.a(this.atCommandArgument, customAtCommand.atCommandArgument) && Intrinsics.a(this.commandMetadata, customAtCommand.commandMetadata) && Intrinsics.a(this.actionDetails, customAtCommand.actionDetails);
    }

    @Nullable
    public final ActionDetails getActionDetails() {
        return this.actionDetails;
    }

    @NotNull
    public final String getAtCommandArgument() {
        return this.atCommandArgument;
    }

    @Nullable
    public final CommandMetadata getCommandMetadata() {
        return this.commandMetadata;
    }

    public int hashCode() {
        int iHashCode = this.atCommandArgument.hashCode() * 31;
        CommandMetadata commandMetadata = this.commandMetadata;
        int iHashCode2 = (iHashCode + (commandMetadata == null ? 0 : commandMetadata.hashCode())) * 31;
        ActionDetails actionDetails = this.actionDetails;
        return iHashCode2 + (actionDetails != null ? actionDetails.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CustomAtCommand(atCommandArgument=" + this.atCommandArgument + ", commandMetadata=" + this.commandMetadata + ", actionDetails=" + this.actionDetails + ")";
    }
}
