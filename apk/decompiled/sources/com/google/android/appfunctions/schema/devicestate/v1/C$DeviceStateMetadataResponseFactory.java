package com.google.android.appfunctions.schema.devicestate.v1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.google.android.appfunctions.schema.devicestate.v1.$DeviceStateMetadataResponseFactory, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/google/android/appfunctions/schema/devicestate/v1/$DeviceStateMetadataResponseFactory", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "Lcom/google/android/appfunctions/schema/devicestate/v1/DeviceStateMetadataResponse;", "<init>", "()V", "fromAppFunctionData", "appFunctionData", "Landroidx/appfunctions/AppFunctionData;", "toAppFunctionData", "appFunctionSerializable", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.devicestate.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class C$DeviceStateMetadataResponseFactory implements AppFunctionSerializableFactory<DeviceStateMetadataResponse> {
    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final DeviceStateMetadataResponse fromAppFunctionData(@NonNull AppFunctionData appFunctionData) {
        appFunctionData.getClass();
        AppFunctionData appFunctionDataWithSpec = super.getAppFunctionDataWithSpec(appFunctionData, "com.google.android.appfunctions.schema.devicestate.v1.DeviceStateMetadataResponse");
        C$PerScreenMetadataFactory c$PerScreenMetadataFactory = new C$PerScreenMetadataFactory();
        C$ItemizationTypeFactory c$ItemizationTypeFactory = new C$ItemizationTypeFactory();
        Iterable iterableC = appFunctionDataWithSpec.c("perScreenMetadata");
        Iterable iterable = EmptyList.f;
        if (iterableC == null) {
            iterableC = iterable;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.o(iterableC, 10));
        Iterator it = iterableC.iterator();
        while (it.hasNext()) {
            arrayList.add(c$PerScreenMetadataFactory.fromAppFunctionData((AppFunctionData) it.next()));
        }
        String strQ = appFunctionDataWithSpec.q("deviceLocale");
        if (strQ == null) {
            j.m("Required value was null.");
            return null;
        }
        String strQ2 = appFunctionDataWithSpec.q("globalHintText");
        ArrayList arrayListC = appFunctionDataWithSpec.c("itemizationTypes");
        if (arrayListC != null) {
            iterable = arrayListC;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList2.add(c$ItemizationTypeFactory.fromAppFunctionData((AppFunctionData) it2.next()));
        }
        return new DeviceStateMetadataResponse(strQ, strQ2, appFunctionDataWithSpec.q("defaultValue"), arrayList, arrayList2);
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
    public final AppFunctionData toAppFunctionData(@NonNull DeviceStateMetadataResponse appFunctionSerializable) {
        appFunctionSerializable.getClass();
        C$PerScreenMetadataFactory c$PerScreenMetadataFactory = new C$PerScreenMetadataFactory();
        C$ItemizationTypeFactory c$ItemizationTypeFactory = new C$ItemizationTypeFactory();
        AppFunctionData.Builder appFunctionDataBuilder = super.getAppFunctionDataBuilder("com.google.android.appfunctions.schema.devicestate.v1.DeviceStateMetadataResponse");
        List list = appFunctionSerializable.a;
        ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c$PerScreenMetadataFactory.toAppFunctionData((PerScreenMetadata) it.next()));
        }
        appFunctionDataBuilder.c("perScreenMetadata", arrayList);
        appFunctionDataBuilder.j("deviceLocale", appFunctionSerializable.b);
        String str = appFunctionSerializable.c;
        if (str != null) {
            appFunctionDataBuilder.j("globalHintText", str);
        }
        List list2 = appFunctionSerializable.d;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(c$ItemizationTypeFactory.toAppFunctionData((ItemizationType) it2.next()));
        }
        appFunctionDataBuilder.c("itemizationTypes", arrayList2);
        String str2 = appFunctionSerializable.e;
        if (str2 != null) {
            appFunctionDataBuilder.j("defaultValue", str2);
        }
        return appFunctionDataBuilder.a();
    }
}
