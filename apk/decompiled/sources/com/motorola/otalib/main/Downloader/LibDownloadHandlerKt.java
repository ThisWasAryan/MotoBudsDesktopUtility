package com.motorola.otalib.main.Downloader;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.v5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"shared-1.03.035_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class LibDownloadHandlerKt {
    public static final DefaultIoScheduler a;
    public static final Lazy b;

    static {
        DefaultScheduler defaultScheduler = Dispatchers.a;
        a = DefaultIoScheduler.h;
        b = LazyKt.b(new v5(27));
    }
}
