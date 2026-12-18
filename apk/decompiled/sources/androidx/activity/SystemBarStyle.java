package androidx.activity;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/activity/SystemBarStyle;", "", "Companion", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SystemBarStyle {
    public final int a;
    public final Function1 b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/activity/SystemBarStyle$Companion;", "", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static SystemBarStyle a() {
            return new SystemBarStyle(0, SystemBarStyle$Companion$auto$1.g);
        }

        public static SystemBarStyle b() {
            return new SystemBarStyle(2, SystemBarStyle$Companion$dark$1.g);
        }

        public static SystemBarStyle c() {
            return new SystemBarStyle(1, SystemBarStyle$Companion$light$1.g);
        }
    }

    public SystemBarStyle(int i, Function1 function1) {
        this.a = i;
        this.b = function1;
    }
}
