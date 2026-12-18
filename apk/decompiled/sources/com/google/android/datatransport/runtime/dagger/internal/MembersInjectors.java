package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.MembersInjector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class MembersInjectors {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class NoOpMembersInjector implements MembersInjector<Object> {
        public static final /* synthetic */ NoOpMembersInjector[] f = {new NoOpMembersInjector("INSTANCE", 0)};

        /* JADX INFO: Fake field, exist only in values array */
        NoOpMembersInjector EF5;

        public static NoOpMembersInjector valueOf(String str) {
            return (NoOpMembersInjector) Enum.valueOf(NoOpMembersInjector.class, str);
        }

        public static NoOpMembersInjector[] values() {
            return (NoOpMembersInjector[]) f.clone();
        }
    }
}
