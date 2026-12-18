package com.google.android.appfunctions.schema.calendar.v1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.C$DateTimeFactory;
import com.google.android.appfunctions.schema.types.v1.DateTime;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.google.android.appfunctions.schema.calendar.v1.$EventFactory, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/google/android/appfunctions/schema/calendar/v1/$EventFactory", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "Lcom/google/android/appfunctions/schema/calendar/v1/Event;", "<init>", "()V", "fromAppFunctionData", "appFunctionData", "Landroidx/appfunctions/AppFunctionData;", "toAppFunctionData", "appFunctionSerializable", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.calendar.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class C$EventFactory implements AppFunctionSerializableFactory<Event> {
    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final Event fromAppFunctionData(@NonNull AppFunctionData appFunctionData) {
        appFunctionData.getClass();
        AppFunctionData appFunctionDataWithSpec = super.getAppFunctionDataWithSpec(appFunctionData, "com.google.android.appfunctions.schema.calendar.v1.Event");
        C$DateTimeFactory c$DateTimeFactory = new C$DateTimeFactory();
        String strQ = appFunctionDataWithSpec.q("id");
        if (strQ == null) {
            j.m("Required value was null.");
            return null;
        }
        String strQ2 = appFunctionDataWithSpec.q("title");
        if (strQ2 == null) {
            j.m("Required value was null.");
            return null;
        }
        String strQ3 = appFunctionDataWithSpec.q("description");
        AppFunctionData appFunctionDataB = appFunctionDataWithSpec.b("startDate");
        if (appFunctionDataB == null) {
            j.m("Required value was null.");
            return null;
        }
        DateTime dateTimeFromAppFunctionData = c$DateTimeFactory.fromAppFunctionData(appFunctionDataB);
        AppFunctionData appFunctionDataB2 = appFunctionDataWithSpec.b("endDate");
        if (appFunctionDataB2 == null) {
            j.m("Required value was null.");
            return null;
        }
        DateTime dateTimeFromAppFunctionData2 = c$DateTimeFactory.fromAppFunctionData(appFunctionDataB2);
        List listP = appFunctionDataWithSpec.p("attendeeIds");
        if (listP == null) {
            listP = EmptyList.f;
        }
        return new Event(strQ, strQ2, strQ3, dateTimeFromAppFunctionData, dateTimeFromAppFunctionData2, listP, appFunctionDataWithSpec.e("allDay"), appFunctionDataWithSpec.q("location"), appFunctionDataWithSpec.q("recurrenceSchedule"), appFunctionDataWithSpec.q("eventStatus"), appFunctionDataWithSpec.e("isReadOnly"), appFunctionDataWithSpec.e("isInPublicCalendar"), appFunctionDataWithSpec.e("isOrganizer"), appFunctionDataWithSpec.q("selfAttendeeStatus"));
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
    public final AppFunctionData toAppFunctionData(@NonNull Event appFunctionSerializable) {
        appFunctionSerializable.getClass();
        C$DateTimeFactory c$DateTimeFactory = new C$DateTimeFactory();
        AppFunctionData.Builder appFunctionDataBuilder = super.getAppFunctionDataBuilder("com.google.android.appfunctions.schema.calendar.v1.Event");
        appFunctionDataBuilder.j("id", appFunctionSerializable.a);
        appFunctionDataBuilder.j("title", appFunctionSerializable.b);
        String str = appFunctionSerializable.c;
        if (str != null) {
            appFunctionDataBuilder.j("description", str);
        }
        appFunctionDataBuilder.b(c$DateTimeFactory.toAppFunctionData(appFunctionSerializable.d), "startDate");
        appFunctionDataBuilder.b(c$DateTimeFactory.toAppFunctionData(appFunctionSerializable.e), "endDate");
        appFunctionDataBuilder.k("attendeeIds", appFunctionSerializable.f);
        Boolean bool = appFunctionSerializable.g;
        if (bool != null) {
            appFunctionDataBuilder.d("allDay", bool.booleanValue());
        }
        String str2 = appFunctionSerializable.h;
        if (str2 != null) {
            appFunctionDataBuilder.j("location", str2);
        }
        String str3 = appFunctionSerializable.i;
        if (str3 != null) {
            appFunctionDataBuilder.j("recurrenceSchedule", str3);
        }
        String str4 = appFunctionSerializable.j;
        if (str4 != null) {
            appFunctionDataBuilder.j("eventStatus", str4);
        }
        Boolean bool2 = appFunctionSerializable.k;
        if (bool2 != null) {
            appFunctionDataBuilder.d("isReadOnly", bool2.booleanValue());
        }
        Boolean bool3 = appFunctionSerializable.l;
        if (bool3 != null) {
            appFunctionDataBuilder.d("isInPublicCalendar", bool3.booleanValue());
        }
        Boolean bool4 = appFunctionSerializable.m;
        if (bool4 != null) {
            appFunctionDataBuilder.d("isOrganizer", bool4.booleanValue());
        }
        String str5 = appFunctionSerializable.n;
        if (str5 != null) {
            appFunctionDataBuilder.j("selfAttendeeStatus", str5);
        }
        return appFunctionDataBuilder.a();
    }
}
