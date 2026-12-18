package com.google.android.gms.auth.api.signin;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zac implements Comparator<Scope> {
    @Override // java.util.Comparator
    public final int compare(Scope scope, Scope scope2) {
        return scope.g.compareTo(scope2.g);
    }
}
