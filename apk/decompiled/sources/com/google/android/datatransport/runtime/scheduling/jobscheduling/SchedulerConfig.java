package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.auto.value.AutoValue;
import defpackage.h9;
import defpackage.j;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class SchedulerConfig {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Builder {
        public Clock a;
        public HashMap b;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @AutoValue
    public static abstract class ConfigValue {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @AutoValue.Builder
        public static abstract class Builder {
        }

        public abstract long a();

        public abstract Set b();

        public abstract long c();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Flag {
        public static final Flag f;
        public static final Flag g;
        public static final Flag h;
        public static final /* synthetic */ Flag[] i;

        static {
            Flag flag = new Flag("NETWORK_UNMETERED", 0);
            f = flag;
            Flag flag2 = new Flag("DEVICE_IDLE", 1);
            g = flag2;
            Flag flag3 = new Flag("DEVICE_CHARGING", 2);
            h = flag3;
            i = new Flag[]{flag, flag2, flag3};
        }

        public static Flag valueOf(String str) {
            return (Flag) Enum.valueOf(Flag.class, str);
        }

        public static Flag[] values() {
            return (Flag[]) i.clone();
        }
    }

    public static SchedulerConfig b(Clock clock) {
        Builder builder = new Builder();
        builder.b = new HashMap();
        AutoValue_SchedulerConfig_ConfigValue.Builder builder2 = new AutoValue_SchedulerConfig_ConfigValue.Builder();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            h9.l("Null flags");
            return null;
        }
        builder2.c = set;
        builder2.a = 30000L;
        builder2.b = 86400000L;
        builder.b.put(Priority.f, builder2.a());
        AutoValue_SchedulerConfig_ConfigValue.Builder builder3 = new AutoValue_SchedulerConfig_ConfigValue.Builder();
        if (set == null) {
            h9.l("Null flags");
            return null;
        }
        builder3.c = set;
        builder3.a = 1000L;
        builder3.b = 86400000L;
        builder.b.put(Priority.h, builder3.a());
        AutoValue_SchedulerConfig_ConfigValue.Builder builder4 = new AutoValue_SchedulerConfig_ConfigValue.Builder();
        if (set == null) {
            h9.l("Null flags");
            return null;
        }
        builder4.c = set;
        builder4.a = 86400000L;
        builder4.b = 86400000L;
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(Flag.g)));
        if (setUnmodifiableSet == null) {
            h9.l("Null flags");
            return null;
        }
        builder4.c = setUnmodifiableSet;
        builder.b.put(Priority.g, builder4.a());
        builder.a = clock;
        if (clock == null) {
            h9.l("missing required property: clock");
            return null;
        }
        if (builder.b.keySet().size() < Priority.values().length) {
            j.m("Not all priorities have been configured");
            return null;
        }
        HashMap map = builder.b;
        builder.b = new HashMap();
        return new AutoValue_SchedulerConfig(builder.a, map);
    }

    public abstract Clock a();

    public final long c(Priority priority, long j, int i) {
        long jA = j - a().a();
        ConfigValue configValue = (ConfigValue) d().get(priority);
        long jA2 = configValue.a();
        int i2 = i - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * jA2 * Math.max(1.0d, Math.log(10000.0d) / Math.log((jA2 > 1 ? jA2 : 2L) * ((long) i2)))), jA), configValue.c());
    }

    public abstract Map d();
}
