package androidx.appfunctions.internal.serializableproxies;

import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.time.Instant;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.appfunctions.internal.serializableproxies.$InstantFactory, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"androidx/appfunctions/internal/serializableproxies/$InstantFactory", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "Ljava/time/Instant;", "<init>", "()V", "fromAppFunctionData", "appFunctionData", "Landroidx/appfunctions/AppFunctionData;", "toAppFunctionData", "appFunctionSerializable", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public final class C$InstantFactory implements AppFunctionSerializableFactory<Instant> {
    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final Instant fromAppFunctionData(@NotNull AppFunctionData appFunctionData) {
        appFunctionData.getClass();
        AppFunctionData appFunctionDataWithSpec = super.getAppFunctionDataWithSpec(appFunctionData, "java.time.Instant");
        Long lN = appFunctionDataWithSpec.n("epochSecond");
        if (lN == null) {
            j.m("Required value was null.");
            return null;
        }
        long jLongValue = lN.longValue();
        Integer numL = appFunctionDataWithSpec.l("nanoAdjustment");
        if (numL == null) {
            j.m("Required value was null.");
            return null;
        }
        Instant instantOfEpochSecond = Instant.ofEpochSecond(jLongValue, numL.intValue());
        instantOfEpochSecond.getClass();
        return instantOfEpochSecond;
    }

    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final /* bridge */ /* synthetic */ AppFunctionData.Builder getAppFunctionDataBuilder(@NotNull String str) {
        return super.getAppFunctionDataBuilder(str);
    }

    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final /* bridge */ /* synthetic */ AppFunctionData getAppFunctionDataWithSpec(@NotNull AppFunctionData appFunctionData, @NotNull String str) {
        return super.getAppFunctionDataWithSpec(appFunctionData, str);
    }

    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final AppFunctionData toAppFunctionData(@NotNull Instant appFunctionSerializable) {
        appFunctionSerializable.getClass();
        long epochSecond = appFunctionSerializable.getEpochSecond();
        int nano = appFunctionSerializable.getNano();
        AppFunctionData.Builder appFunctionDataBuilder = super.getAppFunctionDataBuilder("java.time.Instant");
        appFunctionDataBuilder.i(epochSecond, "epochSecond");
        appFunctionDataBuilder.g(nano, "nanoAdjustment");
        return appFunctionDataBuilder.a();
    }
}
