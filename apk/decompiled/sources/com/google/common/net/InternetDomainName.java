package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.CharMatcher;
import com.google.common.base.Joiner;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class InternetDomainName {
    static {
        CharMatcher.c(".。．｡");
        new Joiner(String.valueOf('.'));
        CharMatcher.g('0', '9').q(CharMatcher.g('a', 'z').q(CharMatcher.g('A', 'Z'))).q(CharMatcher.c("-_"));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InternetDomainName) {
            throw null;
        }
        return false;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return null;
    }
}
