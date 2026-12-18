package com.motorola.uxcore.sdk.result;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/motorola/uxcore/sdk/result/CommandResult;", "Lcom/motorola/uxcore/sdk/result/Result;", "command", "", "(Ljava/lang/String;)V", "getCommand", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class CommandResult extends Result {

    @NotNull
    private final String command;

    public CommandResult(@NotNull String str) {
        str.getClass();
        this.command = str;
    }

    public static /* synthetic */ CommandResult copy$default(CommandResult commandResult, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = commandResult.command;
        }
        return commandResult.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCommand() {
        return this.command;
    }

    @NotNull
    public final CommandResult copy(@NotNull String command) {
        command.getClass();
        return new CommandResult(command);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CommandResult) && Intrinsics.a(this.command, ((CommandResult) other).command);
    }

    @NotNull
    public final String getCommand() {
        return this.command;
    }

    public int hashCode() {
        return this.command.hashCode();
    }

    @NotNull
    public String toString() {
        return l.o(new StringBuilder("CommandResult(command="), this.command, ')');
    }
}
