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

/* JADX INFO: renamed from: com.google.android.appfunctions.schema.devicestate.v1.$PerScreenMetadataFactory, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/google/android/appfunctions/schema/devicestate/v1/$PerScreenMetadataFactory", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "Lcom/google/android/appfunctions/schema/devicestate/v1/PerScreenMetadata;", "<init>", "()V", "fromAppFunctionData", "appFunctionData", "Landroidx/appfunctions/AppFunctionData;", "toAppFunctionData", "appFunctionSerializable", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.devicestate.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class C$PerScreenMetadataFactory implements AppFunctionSerializableFactory<PerScreenMetadata> {
    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final PerScreenMetadata fromAppFunctionData(@NonNull AppFunctionData appFunctionData) {
        appFunctionData.getClass();
        AppFunctionData appFunctionDataWithSpec = super.getAppFunctionDataWithSpec(appFunctionData, "com.google.android.appfunctions.schema.devicestate.v1.PerScreenMetadata");
        C$DeviceStateItemMetadataFactory c$DeviceStateItemMetadataFactory = new C$DeviceStateItemMetadataFactory();
        String strQ = appFunctionDataWithSpec.q("description");
        if (strQ == null) {
            j.m("Required value was null.");
            return null;
        }
        String strQ2 = appFunctionDataWithSpec.q("intentUri");
        List listP = appFunctionDataWithSpec.p("itemizationTypes");
        List list = EmptyList.f;
        if (listP == null) {
            listP = list;
        }
        ArrayList arrayListC = appFunctionDataWithSpec.c("deviceStateItemsMetadata");
        if (arrayListC != null) {
            list = arrayListC;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c$DeviceStateItemMetadataFactory.fromAppFunctionData((AppFunctionData) it.next()));
        }
        return new PerScreenMetadata(strQ, strQ2, listP, arrayList);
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
    public final AppFunctionData toAppFunctionData(@NonNull PerScreenMetadata appFunctionSerializable) {
        appFunctionSerializable.getClass();
        C$DeviceStateItemMetadataFactory c$DeviceStateItemMetadataFactory = new C$DeviceStateItemMetadataFactory();
        AppFunctionData.Builder appFunctionDataBuilder = super.getAppFunctionDataBuilder("com.google.android.appfunctions.schema.devicestate.v1.PerScreenMetadata");
        appFunctionDataBuilder.j("description", appFunctionSerializable.a);
        String str = appFunctionSerializable.b;
        if (str != null) {
            appFunctionDataBuilder.j("intentUri", str);
        }
        appFunctionDataBuilder.k("itemizationTypes", appFunctionSerializable.c);
        List list = appFunctionSerializable.d;
        ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c$DeviceStateItemMetadataFactory.toAppFunctionData((DeviceStateItemMetadata) it.next()));
        }
        appFunctionDataBuilder.c("deviceStateItemsMetadata", arrayList);
        return appFunctionDataBuilder.a();
    }
}
