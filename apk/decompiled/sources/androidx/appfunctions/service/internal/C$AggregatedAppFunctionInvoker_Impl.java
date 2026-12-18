package androidx.appfunctions.service.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.appfunctions.deviceassistance.C$DeviceStateAppFunctions_AppFunctionInvoker;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.appfunctions.service.internal.$AggregatedAppFunctionInvoker_Impl, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"androidx/appfunctions/service/internal/$AggregatedAppFunctionInvoker_Impl", "Landroidx/appfunctions/service/internal/AggregatedAppFunctionInvoker;", "<init>", "()V", "", "Landroidx/appfunctions/service/internal/AppFunctionInvoker;", "a", "Ljava/util/List;", "getInvokers", "()Ljava/util/List;", "invokers", "appFunction_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class C$AggregatedAppFunctionInvoker_Impl extends AggregatedAppFunctionInvoker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List invokers = CollectionsKt.G(new C$DeviceStateAppFunctions_AppFunctionInvoker());

    @Override // androidx.appfunctions.service.internal.AggregatedAppFunctionInvoker
    @NotNull
    public final List<AppFunctionInvoker> getInvokers() {
        return this.invokers;
    }
}
