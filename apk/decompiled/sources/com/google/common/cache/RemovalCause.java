package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public enum RemovalCause {
    f { // from class: com.google.common.cache.RemovalCause.1
        @Override // com.google.common.cache.RemovalCause
        public final boolean a() {
            return false;
        }
    },
    g { // from class: com.google.common.cache.RemovalCause.2
        @Override // com.google.common.cache.RemovalCause
        public final boolean a() {
            return false;
        }
    },
    h { // from class: com.google.common.cache.RemovalCause.3
        @Override // com.google.common.cache.RemovalCause
        public final boolean a() {
            return true;
        }
    },
    /* JADX INFO: Fake field, exist only in values array */
    EF3 { // from class: com.google.common.cache.RemovalCause.4
        @Override // com.google.common.cache.RemovalCause
        public final boolean a() {
            return true;
        }
    },
    i { // from class: com.google.common.cache.RemovalCause.5
        @Override // com.google.common.cache.RemovalCause
        public final boolean a() {
            return true;
        }
    };

    public abstract boolean a();
}
