package com.google.android.appfunctions.schema.clock.alarms.v1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.C$SetFieldFactory;
import com.google.android.appfunctions.schema.types.v1.C$TimeOfDayFactory;
import com.google.android.appfunctions.schema.types.v1.SetField;
import com.google.android.appfunctions.schema.types.v1.TimeOfDay;
import defpackage.j;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.google.android.appfunctions.schema.clock.alarms.v1.$UpdateAlarmParamsFactory, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/google/android/appfunctions/schema/clock/alarms/v1/$UpdateAlarmParamsFactory", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "Lcom/google/android/appfunctions/schema/clock/alarms/v1/UpdateAlarmParams;", "<init>", "()V", "fromAppFunctionData", "appFunctionData", "Landroidx/appfunctions/AppFunctionData;", "toAppFunctionData", "appFunctionSerializable", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.clock.alarms.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class C$UpdateAlarmParamsFactory implements AppFunctionSerializableFactory<UpdateAlarmParams> {
    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final UpdateAlarmParams fromAppFunctionData(@NonNull AppFunctionData appFunctionData) {
        appFunctionData.getClass();
        AppFunctionData appFunctionDataWithSpec = super.getAppFunctionDataWithSpec(appFunctionData, "com.google.android.appfunctions.schema.clock.alarms.v1.UpdateAlarmParams");
        C$SetFieldFactory c$SetFieldFactory = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.PrimitiveTypeParameter(String.class));
        C$SetFieldFactory c$SetFieldFactory2 = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.SerializableTypeParameter(TimeOfDay.class, new C$TimeOfDayFactory()));
        C$SetFieldFactory c$SetFieldFactory3 = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.SerializableTypeParameter(DayPattern.class, new C$DayPatternFactory()));
        String strQ = appFunctionDataWithSpec.q("alarmId");
        if (strQ == null) {
            j.m("Required value was null.");
            return null;
        }
        AppFunctionData appFunctionDataB = appFunctionDataWithSpec.b("label");
        SetField setFieldFromAppFunctionData = appFunctionDataB != null ? c$SetFieldFactory.fromAppFunctionData(appFunctionDataB) : null;
        AppFunctionData appFunctionDataB2 = appFunctionDataWithSpec.b("time");
        SetField setFieldFromAppFunctionData2 = appFunctionDataB2 != null ? c$SetFieldFactory2.fromAppFunctionData(appFunctionDataB2) : null;
        AppFunctionData appFunctionDataB3 = appFunctionDataWithSpec.b("alarmStatus");
        SetField setFieldFromAppFunctionData3 = appFunctionDataB3 != null ? c$SetFieldFactory.fromAppFunctionData(appFunctionDataB3) : null;
        AppFunctionData appFunctionDataB4 = appFunctionDataWithSpec.b("dayPattern");
        return new UpdateAlarmParams(strQ, setFieldFromAppFunctionData, setFieldFromAppFunctionData2, setFieldFromAppFunctionData3, appFunctionDataB4 != null ? c$SetFieldFactory3.fromAppFunctionData(appFunctionDataB4) : null);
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
    public final AppFunctionData toAppFunctionData(@NonNull UpdateAlarmParams appFunctionSerializable) {
        appFunctionSerializable.getClass();
        C$SetFieldFactory c$SetFieldFactory = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.PrimitiveTypeParameter(String.class));
        C$SetFieldFactory c$SetFieldFactory2 = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.SerializableTypeParameter(TimeOfDay.class, new C$TimeOfDayFactory()));
        C$SetFieldFactory c$SetFieldFactory3 = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.SerializableTypeParameter(DayPattern.class, new C$DayPatternFactory()));
        AppFunctionData.Builder appFunctionDataBuilder = super.getAppFunctionDataBuilder("com.google.android.appfunctions.schema.clock.alarms.v1.UpdateAlarmParams");
        appFunctionDataBuilder.j("alarmId", appFunctionSerializable.a);
        SetField setField = appFunctionSerializable.b;
        if (setField != null) {
            appFunctionDataBuilder.b(c$SetFieldFactory.toAppFunctionData(setField), "label");
        }
        SetField setField2 = appFunctionSerializable.c;
        if (setField2 != null) {
            appFunctionDataBuilder.b(c$SetFieldFactory2.toAppFunctionData(setField2), "time");
        }
        SetField setField3 = appFunctionSerializable.d;
        if (setField3 != null) {
            appFunctionDataBuilder.b(c$SetFieldFactory.toAppFunctionData(setField3), "alarmStatus");
        }
        SetField setField4 = appFunctionSerializable.e;
        if (setField4 != null) {
            appFunctionDataBuilder.b(c$SetFieldFactory3.toAppFunctionData(setField4), "dayPattern");
        }
        return appFunctionDataBuilder.a();
    }
}
