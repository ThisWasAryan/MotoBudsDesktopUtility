package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.internal.DecimalFraction;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/datetime/format/TimeFieldContainer;", "", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public interface TimeFieldContainer {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class DefaultImpls {
    }

    void a(AmPmMarker amPmMarker);

    AmPmMarker b();

    void d(Integer num);

    Integer g();

    void h(Integer num);

    DecimalFraction k();

    Integer l();

    void r(Integer num);

    Integer t();

    void v(DecimalFraction decimalFraction);

    Integer w();

    void y(Integer num);
}
