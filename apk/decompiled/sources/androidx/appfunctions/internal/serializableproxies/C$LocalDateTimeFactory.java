package androidx.appfunctions.internal.serializableproxies;

import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.time.LocalDateTime;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.appfunctions.internal.serializableproxies.$LocalDateTimeFactory, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"androidx/appfunctions/internal/serializableproxies/$LocalDateTimeFactory", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "Ljava/time/LocalDateTime;", "<init>", "()V", "fromAppFunctionData", "appFunctionData", "Landroidx/appfunctions/AppFunctionData;", "toAppFunctionData", "appFunctionSerializable", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public final class C$LocalDateTimeFactory implements AppFunctionSerializableFactory<LocalDateTime> {
    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final LocalDateTime fromAppFunctionData(@NotNull AppFunctionData appFunctionData) {
        appFunctionData.getClass();
        AppFunctionData appFunctionDataWithSpec = super.getAppFunctionDataWithSpec(appFunctionData, "java.time.LocalDateTime");
        Integer numL = appFunctionDataWithSpec.l("year");
        if (numL == null) {
            j.m("Required value was null.");
            return null;
        }
        int iIntValue = numL.intValue();
        Integer numL2 = appFunctionDataWithSpec.l("month");
        if (numL2 == null) {
            j.m("Required value was null.");
            return null;
        }
        int iIntValue2 = numL2.intValue();
        Integer numL3 = appFunctionDataWithSpec.l("dayOfMonth");
        if (numL3 == null) {
            j.m("Required value was null.");
            return null;
        }
        int iIntValue3 = numL3.intValue();
        Integer numL4 = appFunctionDataWithSpec.l("hour");
        if (numL4 == null) {
            j.m("Required value was null.");
            return null;
        }
        int iIntValue4 = numL4.intValue();
        Integer numL5 = appFunctionDataWithSpec.l("minute");
        if (numL5 == null) {
            j.m("Required value was null.");
            return null;
        }
        int iIntValue5 = numL5.intValue();
        Integer numL6 = appFunctionDataWithSpec.l("second");
        if (numL6 == null) {
            j.m("Required value was null.");
            return null;
        }
        int iIntValue6 = numL6.intValue();
        Integer numL7 = appFunctionDataWithSpec.l("nanoOfSecond");
        if (numL7 == null) {
            j.m("Required value was null.");
            return null;
        }
        LocalDateTime localDateTimeOf = LocalDateTime.of(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, numL7.intValue());
        localDateTimeOf.getClass();
        return localDateTimeOf;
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
    public final AppFunctionData toAppFunctionData(@NotNull LocalDateTime appFunctionSerializable) {
        appFunctionSerializable.getClass();
        int year = appFunctionSerializable.getYear();
        int monthValue = appFunctionSerializable.getMonthValue();
        int dayOfMonth = appFunctionSerializable.getDayOfMonth();
        int hour = appFunctionSerializable.getHour();
        int minute = appFunctionSerializable.getMinute();
        int second = appFunctionSerializable.getSecond();
        int nano = appFunctionSerializable.getNano();
        AppFunctionData.Builder appFunctionDataBuilder = super.getAppFunctionDataBuilder("java.time.LocalDateTime");
        appFunctionDataBuilder.g(year, "year");
        appFunctionDataBuilder.g(monthValue, "month");
        appFunctionDataBuilder.g(dayOfMonth, "dayOfMonth");
        appFunctionDataBuilder.g(hour, "hour");
        appFunctionDataBuilder.g(minute, "minute");
        appFunctionDataBuilder.g(second, "second");
        appFunctionDataBuilder.g(nano, "nanoOfSecond");
        return appFunctionDataBuilder.a();
    }
}
