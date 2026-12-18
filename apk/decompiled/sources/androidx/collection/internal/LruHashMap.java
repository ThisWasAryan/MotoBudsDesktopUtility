package androidx.collection.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001¨\u0006\u0004"}, d2 = {"Landroidx/collection/internal/LruHashMap;", "", "K", "V", "collection"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class LruHashMap<K, V> {
    public final LinkedHashMap a = new LinkedHashMap(0, 0.75f, true);
}
