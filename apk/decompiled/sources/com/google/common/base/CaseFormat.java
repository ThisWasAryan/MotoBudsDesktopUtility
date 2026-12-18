package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class CaseFormat {
    public static final /* synthetic */ CaseFormat[] f;

    /* JADX INFO: Fake field, exist only in values array */
    CaseFormat EF0;

    /* JADX INFO: renamed from: com.google.common.base.CaseFormat$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final enum AnonymousClass1 extends CaseFormat {
    }

    /* JADX INFO: renamed from: com.google.common.base.CaseFormat$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final enum AnonymousClass2 extends CaseFormat {
    }

    /* JADX INFO: renamed from: com.google.common.base.CaseFormat$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final enum AnonymousClass3 extends CaseFormat {
    }

    /* JADX INFO: renamed from: com.google.common.base.CaseFormat$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final enum AnonymousClass4 extends CaseFormat {
    }

    /* JADX INFO: renamed from: com.google.common.base.CaseFormat$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final enum AnonymousClass5 extends CaseFormat {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class StringConverter extends Converter<String, String> implements Serializable {
        @Override // com.google.common.base.Converter
        public final Object b(Object obj) {
            throw null;
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public final boolean equals(Object obj) {
            if (obj instanceof StringConverter) {
                throw null;
            }
            return false;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return "null.converterTo(null)";
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("LOWER_HYPHEN", 0);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2("LOWER_UNDERSCORE", 1);
        new CharMatcher.InRange('A', 'Z');
        AnonymousClass3 anonymousClass3 = new AnonymousClass3("LOWER_CAMEL", 2);
        new CharMatcher.InRange('A', 'Z');
        f = new CaseFormat[]{anonymousClass1, anonymousClass2, anonymousClass3, new AnonymousClass4("UPPER_CAMEL", 3), new AnonymousClass5("UPPER_UNDERSCORE", 4)};
    }

    public static CaseFormat valueOf(String str) {
        return (CaseFormat) Enum.valueOf(CaseFormat.class, str);
    }

    public static CaseFormat[] values() {
        return (CaseFormat[]) f.clone();
    }
}
