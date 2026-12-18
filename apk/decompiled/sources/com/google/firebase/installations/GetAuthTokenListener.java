package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.local.PersistedInstallationEntry;
import defpackage.h9;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class GetAuthTokenListener implements StateListener {
    public final Utils a;
    public final TaskCompletionSource b;

    public GetAuthTokenListener(Utils utils, TaskCompletionSource taskCompletionSource) {
        this.a = utils;
        this.b = taskCompletionSource;
    }

    @Override // com.google.firebase.installations.StateListener
    public final boolean a(Exception exc) {
        this.b.c(exc);
        return true;
    }

    @Override // com.google.firebase.installations.StateListener
    public final boolean b(PersistedInstallationEntry persistedInstallationEntry) {
        if (persistedInstallationEntry.f() == PersistedInstallation.RegistrationStatus.i && !this.a.a(persistedInstallationEntry)) {
            AutoValue_InstallationTokenResult.Builder builder = new AutoValue_InstallationTokenResult.Builder();
            String strA = persistedInstallationEntry.a();
            if (strA != null) {
                builder.a = strA;
                builder.b = Long.valueOf(persistedInstallationEntry.b());
                builder.c = Long.valueOf(persistedInstallationEntry.g());
                String strConcat = builder.a == null ? " token" : "";
                if (builder.b == null) {
                    strConcat = strConcat.concat(" tokenExpirationTimestamp");
                }
                if (builder.c == null) {
                    strConcat = strConcat.concat(" tokenCreationTimestamp");
                }
                if (strConcat.isEmpty()) {
                    this.b.b(new AutoValue_InstallationTokenResult(builder.b.longValue(), builder.a, builder.c.longValue()));
                    return true;
                }
                j.m("Missing required properties:".concat(strConcat));
                return false;
            }
            h9.l("Null token");
        }
        return false;
    }
}
