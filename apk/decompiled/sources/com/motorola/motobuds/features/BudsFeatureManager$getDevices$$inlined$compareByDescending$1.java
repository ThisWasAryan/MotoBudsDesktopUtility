package com.motorola.motobuds.features;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BudsFeatureManager$getDevices$$inlined$compareByDescending$1<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) throws IOException {
        String modelId = ((DeviceVariation) obj2).getModelId();
        StringBuilder sb = new StringBuilder();
        Integer num = 0;
        int length = modelId.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = modelId.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        Integer numD0 = StringsKt.d0(sb.toString());
        if (numD0 == null) {
            numD0 = num;
        }
        String modelId2 = ((DeviceVariation) obj).getModelId();
        StringBuilder sb2 = new StringBuilder();
        int length2 = modelId2.length();
        for (int i2 = 0; i2 < length2; i2++) {
            char cCharAt2 = modelId2.charAt(i2);
            if (Character.isDigit(cCharAt2)) {
                sb2.append(cCharAt2);
            }
        }
        Integer numD1 = StringsKt.d0(sb2.toString());
        return ComparisonsKt.a(numD0, numD1 != null ? numD1 : 0);
    }
}
