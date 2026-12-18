package androidx.work;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.impl.model.WorkSpec;
import defpackage.j;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/work/WorkRequest;", "", "Builder", "Companion", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public abstract class WorkRequest {
    public final UUID a;
    public final WorkSpec b;
    public final Set c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b&\u0018\u0000*\u0012\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0000*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/work/WorkRequest$Builder;", "B", "Landroidx/work/WorkRequest;", "W", "", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static abstract class Builder<B extends Builder<B, ?>, W extends WorkRequest> {
        public boolean a;
        public UUID b;
        public WorkSpec c;
        public final LinkedHashSet d;

        public Builder(Class cls) {
            UUID uuidRandomUUID = UUID.randomUUID();
            uuidRandomUUID.getClass();
            this.b = uuidRandomUUID;
            String string = this.b.toString();
            string.getClass();
            this.c = new WorkSpec(string, cls.getName());
            String[] strArr = {cls.getName()};
            LinkedHashSet linkedHashSet = new LinkedHashSet(MapsKt.e(1));
            ArraysKt.Q(strArr, linkedHashSet);
            this.d = linkedHashSet;
        }

        public final WorkRequest a() {
            WorkRequest workRequestB = b();
            Constraints constraints = this.c.constraints;
            boolean z = !constraints.i.isEmpty() || constraints.e || constraints.c || constraints.d;
            WorkSpec workSpec = this.c;
            if (workSpec.expedited) {
                if (z) {
                    j.x("Expedited jobs only support network and storage constraints");
                    return null;
                }
                if (workSpec.initialDelay > 0) {
                    j.x("Expedited jobs cannot be delayed");
                    return null;
                }
            }
            if (workSpec.getTraceTag() == null) {
                WorkSpec workSpec2 = this.c;
                List listN = StringsKt.N(workSpec2.workerClassName, new String[]{"."}, 6);
                String strA0 = listN.size() == 1 ? (String) listN.get(0) : (String) CollectionsKt.E(listN);
                if (strA0.length() > 127) {
                    strA0 = StringsKt.a0(127, strA0);
                }
                workSpec2.setTraceTag(strA0);
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            uuidRandomUUID.getClass();
            this.b = uuidRandomUUID;
            String string = uuidRandomUUID.toString();
            string.getClass();
            this.c = new WorkSpec(string, this.c);
            return workRequestB;
        }

        public abstract WorkRequest b();

        public abstract Builder c();

        public final Builder d(long j) {
            TimeUnit timeUnit = TimeUnit.HOURS;
            timeUnit.getClass();
            this.a = true;
            WorkSpec workSpec = this.c;
            workSpec.backoffPolicy = BackoffPolicy.f;
            workSpec.setBackoffDelayDuration(timeUnit.toMillis(j));
            return c();
        }

        public final Builder e(long j, TimeUnit timeUnit) {
            timeUnit.getClass();
            this.c.initialDelay = timeUnit.toMillis(j);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.c.initialDelay) {
                return (PeriodicWorkRequest.Builder) this;
            }
            j.x("The given initial delay is too large and will cause an overflow!");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0087T¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"Landroidx/work/WorkRequest$Companion;", "", "", "DEFAULT_BACKOFF_DELAY_MILLIS", "J", "MAX_BACKOFF_MILLIS", "", "MAX_TRACE_SPAN_LENGTH", "I", "MIN_BACKOFF_MILLIS", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public WorkRequest(UUID uuid, WorkSpec workSpec, LinkedHashSet linkedHashSet) {
        uuid.getClass();
        workSpec.getClass();
        linkedHashSet.getClass();
        this.a = uuid;
        this.b = workSpec;
        this.c = linkedHashSet;
    }
}
