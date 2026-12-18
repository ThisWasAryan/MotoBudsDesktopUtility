package androidx.compose.ui;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bç\u0080\u0001\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/Alignment;", "", "Companion", "Horizontal", "Vertical", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public interface Alignment {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/Alignment$Companion;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final BiasAlignment a = new BiasAlignment(-1.0f, -1.0f);
        public static final BiasAlignment b = new BiasAlignment(0.0f, -1.0f);
        public static final BiasAlignment c = new BiasAlignment(-1.0f, 0.0f);
        public static final BiasAlignment d = new BiasAlignment(0.0f, 0.0f);
        public static final BiasAlignment e = new BiasAlignment(1.0f, 0.0f);
        public static final BiasAlignment f = new BiasAlignment(-1.0f, 1.0f);
        public static final BiasAlignment g = new BiasAlignment(0.0f, 1.0f);
        public static final BiasAlignment.Vertical h;
        public static final BiasAlignment.Vertical i;
        public static final BiasAlignment.Vertical j;
        public static final BiasAlignment.Horizontal k;
        public static final BiasAlignment.Horizontal l;
        public static final BiasAlignment.Horizontal m;

        static {
            new BiasAlignment(1.0f, 1.0f);
            h = new BiasAlignment.Vertical(-1.0f);
            i = new BiasAlignment.Vertical(0.0f);
            j = new BiasAlignment.Vertical(1.0f);
            k = new BiasAlignment.Horizontal(-1.0f);
            l = new BiasAlignment.Horizontal(0.0f);
            m = new BiasAlignment.Horizontal(1.0f);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Stable
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/Alignment$Horizontal;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public interface Horizontal {
        int a(int i, int i2, LayoutDirection layoutDirection);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Stable
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/Alignment$Vertical;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public interface Vertical {
        int a(int i, int i2);
    }

    long a(long j, long j2, LayoutDirection layoutDirection);
}
