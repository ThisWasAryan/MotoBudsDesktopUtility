package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/room/AmbiguousColumnResolver;", "", "ResultColumn", "Match", "Solution", "room-common"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
@SourceDebugExtension
public final class AmbiguousColumnResolver {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/AmbiguousColumnResolver$Match;", "", "room-common"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Match {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/AmbiguousColumnResolver$ResultColumn;", "", "room-common"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ResultColumn {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ResultColumn);
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return "ResultColumn(name=null, index=0)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/room/AmbiguousColumnResolver$Solution;", "", "Companion", "room-common"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Solution implements Comparable<Solution> {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/AmbiguousColumnResolver$Solution$Companion;", "", "room-common"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
        @SourceDebugExtension
        public static final class Companion {
        }

        @Override // java.lang.Comparable
        public final int compareTo(Solution solution) {
            solution.getClass();
            return Intrinsics.b(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }
    }
}
