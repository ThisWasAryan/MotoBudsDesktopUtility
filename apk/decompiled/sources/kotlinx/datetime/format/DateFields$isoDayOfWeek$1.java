package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public /* synthetic */ class DateFields$isoDayOfWeek$1 extends MutablePropertyReference1Impl {
    public static final DateFields$isoDayOfWeek$1 n = new DateFields$isoDayOfWeek$1(DateFieldContainer.class, "isoDayOfWeek", "getIsoDayOfWeek()Ljava/lang/Integer;", 0);

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
    public final Object get(Object obj) {
        return ((DateFieldContainer) obj).m();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
    public final void n(Object obj, Object obj2) {
        ((DateFieldContainer) obj).s((Integer) obj2);
    }
}
