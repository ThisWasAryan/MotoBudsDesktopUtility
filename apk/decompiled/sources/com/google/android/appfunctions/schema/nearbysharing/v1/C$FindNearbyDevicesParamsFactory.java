package com.google.android.appfunctions.schema.nearbysharing.v1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.google.android.appfunctions.schema.nearbysharing.v1.$FindNearbyDevicesParamsFactory, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/google/android/appfunctions/schema/nearbysharing/v1/$FindNearbyDevicesParamsFactory", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "Lcom/google/android/appfunctions/schema/nearbysharing/v1/FindNearbyDevicesParams;", "<init>", "()V", "fromAppFunctionData", "appFunctionData", "Landroidx/appfunctions/AppFunctionData;", "toAppFunctionData", "appFunctionSerializable", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.nearbysharing.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class C$FindNearbyDevicesParamsFactory implements AppFunctionSerializableFactory<FindNearbyDevicesParams> {
    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final FindNearbyDevicesParams fromAppFunctionData(@NonNull AppFunctionData appFunctionData) {
        appFunctionData.getClass();
        AppFunctionData appFunctionDataWithSpec = super.getAppFunctionDataWithSpec(appFunctionData, "com.google.android.appfunctions.schema.nearbysharing.v1.FindNearbyDevicesParams");
        String strQ = appFunctionDataWithSpec.q("query");
        String strQ2 = appFunctionDataWithSpec.q("deviceType");
        Boolean boolE = appFunctionDataWithSpec.e("isMyDevice");
        Long lN = appFunctionDataWithSpec.n("maxSearchTimeMillis");
        Integer numL = appFunctionDataWithSpec.l("maxCount");
        if (numL != null) {
            return new FindNearbyDevicesParams(strQ, strQ2, boolE, lN, numL.intValue());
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
    public final AppFunctionData toAppFunctionData(@NonNull FindNearbyDevicesParams appFunctionSerializable) {
        appFunctionSerializable.getClass();
        AppFunctionData.Builder appFunctionDataBuilder = super.getAppFunctionDataBuilder("com.google.android.appfunctions.schema.nearbysharing.v1.FindNearbyDevicesParams");
        String str = appFunctionSerializable.a;
        if (str != null) {
            appFunctionDataBuilder.j("query", str);
        }
        String str2 = appFunctionSerializable.b;
        if (str2 != null) {
            appFunctionDataBuilder.j("deviceType", str2);
        }
        Boolean bool = appFunctionSerializable.c;
        if (bool != null) {
            appFunctionDataBuilder.d("isMyDevice", bool.booleanValue());
        }
        Long l = appFunctionSerializable.d;
        if (l != null) {
            appFunctionDataBuilder.i(l.longValue(), "maxSearchTimeMillis");
        }
        appFunctionDataBuilder.g(appFunctionSerializable.e, "maxCount");
        return appFunctionDataBuilder.a();
    }
}
