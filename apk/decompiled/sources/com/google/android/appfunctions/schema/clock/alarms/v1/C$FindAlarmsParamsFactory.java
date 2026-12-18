package com.google.android.appfunctions.schema.clock.alarms.v1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.C$DateTimeFactory;
import com.google.android.appfunctions.schema.types.v1.DateTime;
import defpackage.j;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.google.android.appfunctions.schema.clock.alarms.v1.$FindAlarmsParamsFactory, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/google/android/appfunctions/schema/clock/alarms/v1/$FindAlarmsParamsFactory", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "Lcom/google/android/appfunctions/schema/clock/alarms/v1/FindAlarmsParams;", "<init>", "()V", "fromAppFunctionData", "appFunctionData", "Landroidx/appfunctions/AppFunctionData;", "toAppFunctionData", "appFunctionSerializable", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.clock.alarms.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class C$FindAlarmsParamsFactory implements AppFunctionSerializableFactory<FindAlarmsParams> {
    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final FindAlarmsParams fromAppFunctionData(@NonNull AppFunctionData appFunctionData) {
        appFunctionData.getClass();
        AppFunctionData appFunctionDataWithSpec = super.getAppFunctionDataWithSpec(appFunctionData, "com.google.android.appfunctions.schema.clock.alarms.v1.FindAlarmsParams");
        C$DateTimeFactory c$DateTimeFactory = new C$DateTimeFactory();
        C$DayPatternFactory c$DayPatternFactory = new C$DayPatternFactory();
        AppFunctionData appFunctionDataB = appFunctionDataWithSpec.b("startTime");
        DateTime dateTimeFromAppFunctionData = appFunctionDataB != null ? c$DateTimeFactory.fromAppFunctionData(appFunctionDataB) : null;
        AppFunctionData appFunctionDataB2 = appFunctionDataWithSpec.b("endTime");
        DateTime dateTimeFromAppFunctionData2 = appFunctionDataB2 != null ? c$DateTimeFactory.fromAppFunctionData(appFunctionDataB2) : null;
        String strQ = appFunctionDataWithSpec.q("label");
        String strQ2 = appFunctionDataWithSpec.q("alarmStatus");
        AppFunctionData appFunctionDataB3 = appFunctionDataWithSpec.b("dayPattern");
        DayPattern dayPatternFromAppFunctionData = appFunctionDataB3 != null ? c$DayPatternFactory.fromAppFunctionData(appFunctionDataB3) : null;
        Integer numL = appFunctionDataWithSpec.l("maxCount");
        if (numL != null) {
            return new FindAlarmsParams(dateTimeFromAppFunctionData, dateTimeFromAppFunctionData2, strQ, strQ2, dayPatternFromAppFunctionData, numL.intValue(), appFunctionDataWithSpec.q("sortingOrder"));
        }
        j.m("Required value was null.");
        return null;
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
    public final AppFunctionData toAppFunctionData(@NonNull FindAlarmsParams appFunctionSerializable) {
        appFunctionSerializable.getClass();
        C$DateTimeFactory c$DateTimeFactory = new C$DateTimeFactory();
        C$DayPatternFactory c$DayPatternFactory = new C$DayPatternFactory();
        AppFunctionData.Builder appFunctionDataBuilder = super.getAppFunctionDataBuilder("com.google.android.appfunctions.schema.clock.alarms.v1.FindAlarmsParams");
        DateTime dateTime = appFunctionSerializable.a;
        if (dateTime != null) {
            appFunctionDataBuilder.b(c$DateTimeFactory.toAppFunctionData(dateTime), "startTime");
        }
        DateTime dateTime2 = appFunctionSerializable.b;
        if (dateTime2 != null) {
            appFunctionDataBuilder.b(c$DateTimeFactory.toAppFunctionData(dateTime2), "endTime");
        }
        String str = appFunctionSerializable.c;
        if (str != null) {
            appFunctionDataBuilder.j("label", str);
        }
        String str2 = appFunctionSerializable.d;
        if (str2 != null) {
            appFunctionDataBuilder.j("alarmStatus", str2);
        }
        DayPattern dayPattern = appFunctionSerializable.e;
        if (dayPattern != null) {
            appFunctionDataBuilder.b(c$DayPatternFactory.toAppFunctionData(dayPattern), "dayPattern");
        }
        appFunctionDataBuilder.g(appFunctionSerializable.f, "maxCount");
        String str3 = appFunctionSerializable.g;
        if (str3 != null) {
            appFunctionDataBuilder.j("sortingOrder", str3);
        }
        return appFunctionDataBuilder.a();
    }
}
