package io.ktor.client.plugins.compression;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.CaseInsensitiveMap;
import io.ktor.utils.io.KtorDsl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@KtorDsl
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/compression/ContentEncodingConfig;", "", "Mode", "ktor-client-encoding"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ContentEncodingConfig {
    public final CaseInsensitiveMap a = new CaseInsensitiveMap();
    public final CaseInsensitiveMap b = new CaseInsensitiveMap();
    public final Mode c = Mode.h;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 io.ktor.client.plugins.compression.ContentEncodingConfig$Mode[], still in use, count: 1, list:
  (r0v1 io.ktor.client.plugins.compression.ContentEncodingConfig$Mode[]) from 0x0020: INVOKE (r0v1 io.ktor.client.plugins.compression.ContentEncodingConfig$Mode[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:33)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/compression/ContentEncodingConfig$Mode;", "", "ktor-client-encoding"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Mode {
        /* JADX INFO: Fake field, exist only in values array */
        EF0(true, false),
        h(false, true),
        /* JADX INFO: Fake field, exist only in values array */
        EF23(true, true);

        public static final /* synthetic */ EnumEntries j;
        public final boolean f;
        public final boolean g;

        static {
            j = EnumEntriesKt.a(modeArr);
        }

        public Mode(boolean z, boolean z2) {
            super(str, i);
            this.f = z;
            this.g = z2;
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) i.clone();
        }
    }
}
