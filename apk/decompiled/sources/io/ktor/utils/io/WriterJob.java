package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/WriterJob;", "Lio/ktor/utils/io/ChannelJob;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class WriterJob implements ChannelJob {
    public final ByteChannel a;
    public final Job b;

    public WriterJob(ByteChannel byteChannel, Job job) {
        this.a = byteChannel;
        this.b = job;
    }

    @Override // io.ktor.utils.io.ChannelJob
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Job getB() {
        return this.b;
    }
}
