package com.motorola.motobuds.adapters;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.data.BTDeviceDetails;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BondedDevicesAdapter$setData$$inlined$sortedBy$2<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt.a(((BTDeviceDetails) obj).h, ((BTDeviceDetails) obj2).h);
    }
}
