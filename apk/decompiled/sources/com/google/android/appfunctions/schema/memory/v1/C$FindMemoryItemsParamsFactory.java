package com.google.android.appfunctions.schema.memory.v1;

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

/* JADX INFO: renamed from: com.google.android.appfunctions.schema.memory.v1.$FindMemoryItemsParamsFactory, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/google/android/appfunctions/schema/memory/v1/$FindMemoryItemsParamsFactory", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "Lcom/google/android/appfunctions/schema/memory/v1/FindMemoryItemsParams;", "<init>", "()V", "fromAppFunctionData", "appFunctionData", "Landroidx/appfunctions/AppFunctionData;", "toAppFunctionData", "appFunctionSerializable", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.memory.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class C$FindMemoryItemsParamsFactory implements AppFunctionSerializableFactory<FindMemoryItemsParams> {
    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final FindMemoryItemsParams fromAppFunctionData(@NonNull AppFunctionData appFunctionData) {
        appFunctionData.getClass();
        AppFunctionData appFunctionDataWithSpec = super.getAppFunctionDataWithSpec(appFunctionData, "com.google.android.appfunctions.schema.memory.v1.FindMemoryItemsParams");
        C$DateTimeFactory c$DateTimeFactory = new C$DateTimeFactory();
        String strQ = appFunctionDataWithSpec.q("query");
        if (strQ == null) {
            j.m("Required value was null.");
            return null;
        }
        AppFunctionData appFunctionDataB = appFunctionDataWithSpec.b("updatedAfter");
        DateTime dateTimeFromAppFunctionData = appFunctionDataB != null ? c$DateTimeFactory.fromAppFunctionData(appFunctionDataB) : null;
        AppFunctionData appFunctionDataB2 = appFunctionDataWithSpec.b("updatedBefore");
        return new FindMemoryItemsParams(strQ, dateTimeFromAppFunctionData, appFunctionDataB2 != null ? c$DateTimeFactory.fromAppFunctionData(appFunctionDataB2) : null, appFunctionDataWithSpec.l("maxCount"), appFunctionDataWithSpec.q("queryLocale"));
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
    public final AppFunctionData toAppFunctionData(@NonNull FindMemoryItemsParams appFunctionSerializable) {
        appFunctionSerializable.getClass();
        C$DateTimeFactory c$DateTimeFactory = new C$DateTimeFactory();
        AppFunctionData.Builder appFunctionDataBuilder = super.getAppFunctionDataBuilder("com.google.android.appfunctions.schema.memory.v1.FindMemoryItemsParams");
        appFunctionDataBuilder.j("query", appFunctionSerializable.a);
        DateTime dateTime = appFunctionSerializable.b;
        if (dateTime != null) {
            appFunctionDataBuilder.b(c$DateTimeFactory.toAppFunctionData(dateTime), "updatedAfter");
        }
        DateTime dateTime2 = appFunctionSerializable.c;
        if (dateTime2 != null) {
            appFunctionDataBuilder.b(c$DateTimeFactory.toAppFunctionData(dateTime2), "updatedBefore");
        }
        Integer num = appFunctionSerializable.d;
        if (num != null) {
            appFunctionDataBuilder.g(num.intValue(), "maxCount");
        }
        String str = appFunctionSerializable.e;
        if (str != null) {
            appFunctionDataBuilder.j("queryLocale", str);
        }
        return appFunctionDataBuilder.a();
    }
}
