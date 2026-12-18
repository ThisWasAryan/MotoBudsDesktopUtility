package com.google.android.appfunctions.schema.calendar.v1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.C$DateTimeFactory;
import com.google.android.appfunctions.schema.types.v1.C$SetFieldFactory;
import com.google.android.appfunctions.schema.types.v1.DateTime;
import com.google.android.appfunctions.schema.types.v1.SetField;
import defpackage.j;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.google.android.appfunctions.schema.calendar.v1.$UpdateEventParamsFactory, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/google/android/appfunctions/schema/calendar/v1/$UpdateEventParamsFactory", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "Lcom/google/android/appfunctions/schema/calendar/v1/UpdateEventParams;", "<init>", "()V", "fromAppFunctionData", "appFunctionData", "Landroidx/appfunctions/AppFunctionData;", "toAppFunctionData", "appFunctionSerializable", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.calendar.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class C$UpdateEventParamsFactory implements AppFunctionSerializableFactory<UpdateEventParams> {
    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final UpdateEventParams fromAppFunctionData(@NonNull AppFunctionData appFunctionData) {
        appFunctionData.getClass();
        AppFunctionData appFunctionDataWithSpec = super.getAppFunctionDataWithSpec(appFunctionData, "com.google.android.appfunctions.schema.calendar.v1.UpdateEventParams");
        C$SetFieldFactory c$SetFieldFactory = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.PrimitiveTypeParameter(String.class));
        C$SetFieldFactory c$SetFieldFactory2 = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.PrimitiveTypeParameter(String.class));
        C$SetFieldFactory c$SetFieldFactory3 = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.SerializableTypeParameter(DateTime.class, new C$DateTimeFactory()));
        C$SetFieldFactory c$SetFieldFactory4 = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.PrimitiveListTypeParameter());
        C$SetFieldFactory c$SetFieldFactory5 = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.PrimitiveTypeParameter(Boolean.TYPE));
        String strQ = appFunctionDataWithSpec.q("eventId");
        if (strQ == null) {
            j.m("Required value was null.");
            return null;
        }
        AppFunctionData appFunctionDataB = appFunctionDataWithSpec.b("title");
        SetField setFieldFromAppFunctionData = appFunctionDataB != null ? c$SetFieldFactory.fromAppFunctionData(appFunctionDataB) : null;
        AppFunctionData appFunctionDataB2 = appFunctionDataWithSpec.b("description");
        SetField setFieldFromAppFunctionData2 = appFunctionDataB2 != null ? c$SetFieldFactory2.fromAppFunctionData(appFunctionDataB2) : null;
        AppFunctionData appFunctionDataB3 = appFunctionDataWithSpec.b("startDate");
        SetField setFieldFromAppFunctionData3 = appFunctionDataB3 != null ? c$SetFieldFactory3.fromAppFunctionData(appFunctionDataB3) : null;
        AppFunctionData appFunctionDataB4 = appFunctionDataWithSpec.b("endDate");
        SetField setFieldFromAppFunctionData4 = appFunctionDataB4 != null ? c$SetFieldFactory3.fromAppFunctionData(appFunctionDataB4) : null;
        AppFunctionData appFunctionDataB5 = appFunctionDataWithSpec.b("attendeeIds");
        SetField setFieldFromAppFunctionData5 = appFunctionDataB5 != null ? c$SetFieldFactory4.fromAppFunctionData(appFunctionDataB5) : null;
        AppFunctionData appFunctionDataB6 = appFunctionDataWithSpec.b("allDay");
        SetField setFieldFromAppFunctionData6 = appFunctionDataB6 != null ? c$SetFieldFactory5.fromAppFunctionData(appFunctionDataB6) : null;
        AppFunctionData appFunctionDataB7 = appFunctionDataWithSpec.b("location");
        SetField setFieldFromAppFunctionData7 = appFunctionDataB7 != null ? c$SetFieldFactory2.fromAppFunctionData(appFunctionDataB7) : null;
        AppFunctionData appFunctionDataB8 = appFunctionDataWithSpec.b("recurrenceSchedule");
        SetField setFieldFromAppFunctionData8 = appFunctionDataB8 != null ? c$SetFieldFactory2.fromAppFunctionData(appFunctionDataB8) : null;
        AppFunctionData appFunctionDataB9 = appFunctionDataWithSpec.b("eventStatus");
        return new UpdateEventParams(strQ, setFieldFromAppFunctionData, setFieldFromAppFunctionData2, setFieldFromAppFunctionData3, setFieldFromAppFunctionData4, setFieldFromAppFunctionData5, setFieldFromAppFunctionData6, setFieldFromAppFunctionData7, setFieldFromAppFunctionData8, appFunctionDataB9 != null ? c$SetFieldFactory.fromAppFunctionData(appFunctionDataB9) : null);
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
    public final AppFunctionData toAppFunctionData(@NonNull UpdateEventParams appFunctionSerializable) {
        appFunctionSerializable.getClass();
        C$SetFieldFactory c$SetFieldFactory = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.PrimitiveTypeParameter(String.class));
        C$SetFieldFactory c$SetFieldFactory2 = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.PrimitiveTypeParameter(String.class));
        C$SetFieldFactory c$SetFieldFactory3 = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.SerializableTypeParameter(DateTime.class, new C$DateTimeFactory()));
        C$SetFieldFactory c$SetFieldFactory4 = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.PrimitiveListTypeParameter());
        C$SetFieldFactory c$SetFieldFactory5 = new C$SetFieldFactory(new AppFunctionSerializableFactory.TypeParameter.PrimitiveTypeParameter(Boolean.TYPE));
        AppFunctionData.Builder appFunctionDataBuilder = super.getAppFunctionDataBuilder("com.google.android.appfunctions.schema.calendar.v1.UpdateEventParams");
        appFunctionDataBuilder.j("eventId", appFunctionSerializable.a);
        SetField setField = appFunctionSerializable.b;
        if (setField != null) {
            appFunctionDataBuilder.b(c$SetFieldFactory.toAppFunctionData(setField), "title");
        }
        SetField setField2 = appFunctionSerializable.c;
        if (setField2 != null) {
            appFunctionDataBuilder.b(c$SetFieldFactory2.toAppFunctionData(setField2), "description");
        }
        SetField setField3 = appFunctionSerializable.d;
        if (setField3 != null) {
            appFunctionDataBuilder.b(c$SetFieldFactory3.toAppFunctionData(setField3), "startDate");
        }
        SetField setField4 = appFunctionSerializable.e;
        if (setField4 != null) {
            appFunctionDataBuilder.b(c$SetFieldFactory3.toAppFunctionData(setField4), "endDate");
        }
        SetField setField5 = appFunctionSerializable.f;
        if (setField5 != null) {
            appFunctionDataBuilder.b(c$SetFieldFactory4.toAppFunctionData(setField5), "attendeeIds");
        }
        SetField setField6 = appFunctionSerializable.g;
        if (setField6 != null) {
            appFunctionDataBuilder.b(c$SetFieldFactory5.toAppFunctionData(setField6), "allDay");
        }
        SetField setField7 = appFunctionSerializable.h;
        if (setField7 != null) {
            appFunctionDataBuilder.b(c$SetFieldFactory2.toAppFunctionData(setField7), "location");
        }
        SetField setField8 = appFunctionSerializable.i;
        if (setField8 != null) {
            appFunctionDataBuilder.b(c$SetFieldFactory2.toAppFunctionData(setField8), "recurrenceSchedule");
        }
        SetField setField9 = appFunctionSerializable.j;
        if (setField9 != null) {
            appFunctionDataBuilder.b(c$SetFieldFactory.toAppFunctionData(setField9), "eventStatus");
        }
        return appFunctionDataBuilder.a();
    }
}
