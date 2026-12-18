package coil3.map;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.Uri;
import coil3.request.Options;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcoil3/map/Mapper;", "", "T", "V", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public interface Mapper<T, V> {
    Uri a(Object obj, Options options);
}
