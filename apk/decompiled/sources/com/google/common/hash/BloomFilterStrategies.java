package com.google.common.hash;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
enum BloomFilterStrategies implements BloomFilter.Strategy {
    /* JADX INFO: Fake field, exist only in values array */
    EF2 { // from class: com.google.common.hash.BloomFilterStrategies.1
    },
    /* JADX INFO: Fake field, exist only in values array */
    EF7 { // from class: com.google.common.hash.BloomFilterStrategies.2
    };

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class LockFreeBitArray {
        public final boolean equals(Object obj) {
            if (obj instanceof LockFreeBitArray) {
                throw null;
            }
            return false;
        }

        public final int hashCode() {
            throw null;
        }
    }
}
