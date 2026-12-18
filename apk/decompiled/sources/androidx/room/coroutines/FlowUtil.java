package androidx.room.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.RoomDatabase;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"room-runtime"}, k = 2, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@JvmName
@SourceDebugExtension
public final class FlowUtil {
    public static final FlowUtil$createFlow$$inlined$map$1 a(RoomDatabase roomDatabase, boolean z, String[] strArr, Function1 function1) {
        return new FlowUtil$createFlow$$inlined$map$1(FlowKt.d(roomDatabase.k().a((String[]) Arrays.copyOf(strArr, strArr.length)), -1), roomDatabase, z, function1);
    }
}
