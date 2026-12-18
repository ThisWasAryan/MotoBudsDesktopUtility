package com.motorola.metrics.common;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"motometricssdk-v01.00.00.41_release"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class MetricUploadUtilsKt {
    public static final SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 a(List list, long j, Function1 function1) {
        list.getClass();
        return new SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1(new MetricUploadUtilsKt$chunkByByteLimit$1(list, function1, j, null));
    }
}
