package androidx.appfunctions.internal;

import androidx.appfunctions.metadata.AppFunctionArrayTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionBooleanTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionComponentsMetadata;
import androidx.appfunctions.metadata.AppFunctionLongTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionObjectTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionParameterMetadata;
import androidx.appfunctions.metadata.AppFunctionReferenceTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionResponseMetadata;
import androidx.appfunctions.metadata.AppFunctionSchemaMetadata;
import androidx.appfunctions.metadata.AppFunctionStringTypeMetadata;
import androidx.appfunctions.metadata.CompileTimeAppFunctionMetadata;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.appfunctions.internal.$AggregatedAppFunctionInventory_Impl, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"androidx/appfunctions/internal/$AggregatedAppFunctionInventory_Impl", "Landroidx/appfunctions/internal/AggregatedAppFunctionInventory;", "<init>", "()V", "", "Landroidx/appfunctions/internal/AppFunctionInventory;", "a", "Ljava/util/List;", "getInventories", "()Ljava/util/List;", "inventories", "appFunction_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class C$AggregatedAppFunctionInventory_Impl extends AggregatedAppFunctionInventory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List inventories = CollectionsKt.G(new AppFunctionInventory() { // from class: com.motorola.motobuds.appfunctions.deviceassistance.$DeviceStateAppFunctions_AppFunctionInventory
        public final AppFunctionComponentsMetadata A;
        public final Map a = MapsKt.g(new Pair("com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions#getDeviceStateMetadata", ComMotorolaMotobudsAppfunctionsDeviceassistanceDeviceStateAppFunctionsGetDeviceStateMetadataMetadataObject.b), new Pair("com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions#getUncategorizedDeviceState", ComMotorolaMotobudsAppfunctionsDeviceassistanceDeviceStateAppFunctionsGetUncategorizedDeviceStateMetadataObject.b), new Pair("com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions#setDeviceStateItem", ComMotorolaMotobudsAppfunctionsDeviceassistanceDeviceStateAppFunctionsSetDeviceStateItemMetadataObject.b));
        public final Map b;
        public final List c;
        public final Map d;
        public final List e;
        public final Map f;
        public final List g;
        public final Map h;
        public final List i;
        public final Map j;
        public final Map k;
        public final Map l;
        public final List m;
        public final Map n;
        public final List o;
        public final Map p;
        public final List q;
        public final Map r;
        public final List s;
        public final Map t;
        public final List u;
        public final Map v;
        public final List w;
        public final Map x;
        public final List y;
        public final Map z;

        /* JADX INFO: renamed from: com.motorola.motobuds.appfunctions.deviceassistance.$DeviceStateAppFunctions_AppFunctionInventory$ComMotorolaMotobudsAppfunctionsDeviceassistanceDeviceStateAppFunctionsGetDeviceStateMetadataMetadataObject */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/motobuds/appfunctions/deviceassistance/$DeviceStateAppFunctions_AppFunctionInventory.ComMotorolaMotobudsAppfunctionsDeviceassistanceDeviceStateAppFunctionsGetDeviceStateMetadataMetadataObject", "", "appFunction_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class ComMotorolaMotobudsAppfunctionsDeviceassistanceDeviceStateAppFunctionsGetDeviceStateMetadataMetadataObject {
            public static final List a;
            public static final CompileTimeAppFunctionMetadata b;

            static {
                AppFunctionSchemaMetadata appFunctionSchemaMetadata = new AppFunctionSchemaMetadata(1L, "device_state", "getDeviceStateMetadata");
                List listG = CollectionsKt.G(new AppFunctionParameterMetadata("getDeviceStateMetadataParams", true, new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.GetDeviceStateMetadataParams", "", false), ""));
                a = listG;
                b = new CompileTimeAppFunctionMetadata("com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions#getDeviceStateMetadata", appFunctionSchemaMetadata, listG, new AppFunctionResponseMetadata(new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.DeviceStateMetadataResponse", "", false), ""));
            }
        }

        /* JADX INFO: renamed from: com.motorola.motobuds.appfunctions.deviceassistance.$DeviceStateAppFunctions_AppFunctionInventory$ComMotorolaMotobudsAppfunctionsDeviceassistanceDeviceStateAppFunctionsGetUncategorizedDeviceStateMetadataObject */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/motobuds/appfunctions/deviceassistance/$DeviceStateAppFunctions_AppFunctionInventory.ComMotorolaMotobudsAppfunctionsDeviceassistanceDeviceStateAppFunctionsGetUncategorizedDeviceStateMetadataObject", "", "appFunction_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class ComMotorolaMotobudsAppfunctionsDeviceassistanceDeviceStateAppFunctionsGetUncategorizedDeviceStateMetadataObject {
            public static final List a;
            public static final CompileTimeAppFunctionMetadata b;

            static {
                AppFunctionSchemaMetadata appFunctionSchemaMetadata = new AppFunctionSchemaMetadata(1L, "device_state", "getUncategorizedDeviceState");
                List listG = CollectionsKt.G(new AppFunctionParameterMetadata("getUncategorizedDeviceStateParams", true, new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.GetUncategorizedDeviceStateParams", "", false), ""));
                a = listG;
                b = new CompileTimeAppFunctionMetadata("com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions#getUncategorizedDeviceState", appFunctionSchemaMetadata, listG, new AppFunctionResponseMetadata(new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.DeviceStateResponse", "", false), ""));
            }
        }

        /* JADX INFO: renamed from: com.motorola.motobuds.appfunctions.deviceassistance.$DeviceStateAppFunctions_AppFunctionInventory$ComMotorolaMotobudsAppfunctionsDeviceassistanceDeviceStateAppFunctionsSetDeviceStateItemMetadataObject */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/motobuds/appfunctions/deviceassistance/$DeviceStateAppFunctions_AppFunctionInventory.ComMotorolaMotobudsAppfunctionsDeviceassistanceDeviceStateAppFunctionsSetDeviceStateItemMetadataObject", "", "appFunction_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class ComMotorolaMotobudsAppfunctionsDeviceassistanceDeviceStateAppFunctionsSetDeviceStateItemMetadataObject {
            public static final List a;
            public static final CompileTimeAppFunctionMetadata b;

            static {
                AppFunctionSchemaMetadata appFunctionSchemaMetadata = new AppFunctionSchemaMetadata(1L, "device_state", "setDeviceStateItem");
                List listG = CollectionsKt.G(new AppFunctionParameterMetadata("setDeviceStateItemParams", true, new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemParams", "", false), ""));
                a = listG;
                b = new CompileTimeAppFunctionMetadata("com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions#setDeviceStateItem", appFunctionSchemaMetadata, listG, new AppFunctionResponseMetadata(new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemResponse", "", false), ""));
            }
        }

        {
            Map mapG = MapsKt.g(new Pair("hintText", new AppFunctionStringTypeMetadata(true, "", null)), new Pair("jsonValue", new AppFunctionStringTypeMetadata(true, "", null)), new Pair("key", new AppFunctionStringTypeMetadata(true, "", null)), new Pair("lastUpdatedEpochMillis", new AppFunctionLongTypeMetadata("", true)), new Pair("name", new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.LocalizedString", "", true)), new Pair("purpose", new AppFunctionStringTypeMetadata(false, "", null)));
            this.b = mapG;
            List listG = CollectionsKt.G("purpose");
            this.c = listG;
            AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata = new AppFunctionObjectTypeMetadata(mapG, listG, "com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItem", true, "");
            Map mapG2 = MapsKt.g(new Pair("hintText", new AppFunctionStringTypeMetadata(true, "", null)), new Pair("key", new AppFunctionStringTypeMetadata(false, "", null)), new Pair("name", new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.LocalizedString", "", true)), new Pair("possibleValues", new AppFunctionStringTypeMetadata(true, "", null)), new Pair("purpose", new AppFunctionStringTypeMetadata(false, "", null)), new Pair("sensitivity", new AppFunctionStringTypeMetadata(true, "", null)), new Pair("writable", new AppFunctionBooleanTypeMetadata("", true)));
            this.d = mapG2;
            List listH = CollectionsKt.H("key", "purpose");
            this.e = listH;
            AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata2 = new AppFunctionObjectTypeMetadata(mapG2, listH, "com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItemMetadata", true, "");
            Map mapG3 = MapsKt.g(new Pair("defaultValue", new AppFunctionStringTypeMetadata(true, "", null)), new Pair("deviceLocale", new AppFunctionStringTypeMetadata(false, "", null)), new Pair("globalHintText", new AppFunctionStringTypeMetadata(true, "", null)), new Pair("itemizationTypes", new AppFunctionArrayTypeMetadata(new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.ItemizationType", "", false), false, "")), new Pair("perScreenMetadata", new AppFunctionArrayTypeMetadata(new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.PerScreenMetadata", "", false), false, "")));
            this.f = mapG3;
            List listG2 = CollectionsKt.G("deviceLocale");
            this.g = listG2;
            AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata3 = new AppFunctionObjectTypeMetadata(mapG3, listG2, "com.google.android.appfunctions.schema.devicestate.v1.DeviceStateMetadataResponse", true, "");
            Map mapG4 = MapsKt.g(new Pair("deviceLocale", new AppFunctionStringTypeMetadata(false, "", null)), new Pair("globalHintText", new AppFunctionStringTypeMetadata(true, "", null)), new Pair("perScreenDeviceStates", new AppFunctionArrayTypeMetadata(new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.PerScreenDeviceStates", "", false), false, "")));
            this.h = mapG4;
            List listG3 = CollectionsKt.G("deviceLocale");
            this.i = listG3;
            AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata4 = new AppFunctionObjectTypeMetadata(mapG4, listG3, "com.google.android.appfunctions.schema.devicestate.v1.DeviceStateResponse", true, "");
            Map mapF = MapsKt.f(new Pair("requestInitiatedWhileUnlocked", new AppFunctionBooleanTypeMetadata("", true)));
            this.j = mapF;
            EmptyList emptyList = EmptyList.f;
            AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata5 = new AppFunctionObjectTypeMetadata(mapF, emptyList, "com.google.android.appfunctions.schema.devicestate.v1.GetDeviceStateMetadataParams", true, "");
            Map mapF2 = MapsKt.f(new Pair("requestInitiatedWhileUnlocked", new AppFunctionBooleanTypeMetadata("", true)));
            this.k = mapF2;
            AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata6 = new AppFunctionObjectTypeMetadata(mapF2, emptyList, "com.google.android.appfunctions.schema.devicestate.v1.GetUncategorizedDeviceStateParams", true, "");
            Map mapG5 = MapsKt.g(new Pair("key", new AppFunctionStringTypeMetadata(false, "", null)), new Pair("value", new AppFunctionStringTypeMetadata(false, "", null)));
            this.l = mapG5;
            List listH2 = CollectionsKt.H("key", "value");
            this.m = listH2;
            AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata7 = new AppFunctionObjectTypeMetadata(mapG5, listH2, "com.google.android.appfunctions.schema.devicestate.v1.ItemizationDetail", true, "");
            Map mapG6 = MapsKt.g(new Pair("hintText", new AppFunctionStringTypeMetadata(true, "", null)), new Pair("key", new AppFunctionStringTypeMetadata(false, "", null)), new Pair("values", new AppFunctionArrayTypeMetadata(new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.ItemizationDetail", "", false), false, "")));
            this.n = mapG6;
            List listG4 = CollectionsKt.G("key");
            this.o = listG4;
            AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata8 = new AppFunctionObjectTypeMetadata(mapG6, listG4, "com.google.android.appfunctions.schema.devicestate.v1.ItemizationType", true, "");
            Map mapG7 = MapsKt.g(new Pair("english", new AppFunctionStringTypeMetadata(false, "", null)), new Pair("localized", new AppFunctionStringTypeMetadata(true, "", null)));
            this.p = mapG7;
            List listG5 = CollectionsKt.G("english");
            this.q = listG5;
            AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata9 = new AppFunctionObjectTypeMetadata(mapG7, listG5, "com.google.android.appfunctions.schema.devicestate.v1.LocalizedString", true, "");
            Map mapG8 = MapsKt.g(new Pair("description", new AppFunctionStringTypeMetadata(false, "", null)), new Pair("deviceStateItems", new AppFunctionArrayTypeMetadata(new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItem", "", false), false, "")), new Pair("intentUri", new AppFunctionStringTypeMetadata(true, "", null)));
            this.r = mapG8;
            List listG6 = CollectionsKt.G("description");
            this.s = listG6;
            AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata10 = new AppFunctionObjectTypeMetadata(mapG8, listG6, "com.google.android.appfunctions.schema.devicestate.v1.PerScreenDeviceStates", true, "");
            Map mapG9 = MapsKt.g(new Pair("description", new AppFunctionStringTypeMetadata(false, "", null)), new Pair("deviceStateItemsMetadata", new AppFunctionArrayTypeMetadata(new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItemMetadata", "", false), false, "")), new Pair("intentUri", new AppFunctionStringTypeMetadata(true, "", null)), new Pair("itemizationTypes", new AppFunctionArrayTypeMetadata(new AppFunctionStringTypeMetadata(false, "", null), false, "")));
            this.t = mapG9;
            List listG7 = CollectionsKt.G("description");
            this.u = listG7;
            AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata11 = new AppFunctionObjectTypeMetadata(mapG9, listG7, "com.google.android.appfunctions.schema.devicestate.v1.PerScreenMetadata", true, "");
            Map mapG10 = MapsKt.g(new Pair("itemizationKeys", new AppFunctionArrayTypeMetadata(new AppFunctionStringTypeMetadata(false, "", null), false, "")), new Pair("key", new AppFunctionStringTypeMetadata(false, "", null)), new Pair("requestInitiatedWhileUnlocked", new AppFunctionBooleanTypeMetadata("", true)), new Pair("value", new AppFunctionStringTypeMetadata(false, "", null)));
            this.v = mapG10;
            List listH3 = CollectionsKt.H("key", "value");
            this.w = listH3;
            AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata12 = new AppFunctionObjectTypeMetadata(mapG10, listH3, "com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemParams", true, "");
            Map mapG11 = MapsKt.g(new Pair("currentValue", new AppFunctionStringTypeMetadata(false, "", null)), new Pair("failureReason", new AppFunctionStringTypeMetadata(true, "", null)), new Pair("isSuccessful", new AppFunctionBooleanTypeMetadata("", false)));
            this.x = mapG11;
            List listH4 = CollectionsKt.H("isSuccessful", "currentValue");
            this.y = listH4;
            Map mapG12 = MapsKt.g(new Pair("com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItem", appFunctionObjectTypeMetadata), new Pair("com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItemMetadata", appFunctionObjectTypeMetadata2), new Pair("com.google.android.appfunctions.schema.devicestate.v1.DeviceStateMetadataResponse", appFunctionObjectTypeMetadata3), new Pair("com.google.android.appfunctions.schema.devicestate.v1.DeviceStateResponse", appFunctionObjectTypeMetadata4), new Pair("com.google.android.appfunctions.schema.devicestate.v1.GetDeviceStateMetadataParams", appFunctionObjectTypeMetadata5), new Pair("com.google.android.appfunctions.schema.devicestate.v1.GetUncategorizedDeviceStateParams", appFunctionObjectTypeMetadata6), new Pair("com.google.android.appfunctions.schema.devicestate.v1.ItemizationDetail", appFunctionObjectTypeMetadata7), new Pair("com.google.android.appfunctions.schema.devicestate.v1.ItemizationType", appFunctionObjectTypeMetadata8), new Pair("com.google.android.appfunctions.schema.devicestate.v1.LocalizedString", appFunctionObjectTypeMetadata9), new Pair("com.google.android.appfunctions.schema.devicestate.v1.PerScreenDeviceStates", appFunctionObjectTypeMetadata10), new Pair("com.google.android.appfunctions.schema.devicestate.v1.PerScreenMetadata", appFunctionObjectTypeMetadata11), new Pair("com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemParams", appFunctionObjectTypeMetadata12), new Pair("com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemResponse", new AppFunctionObjectTypeMetadata(mapG11, listH4, "com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemResponse", true, "")));
            this.z = mapG12;
            this.A = new AppFunctionComponentsMetadata(mapG12);
        }

        @Override // androidx.appfunctions.internal.AppFunctionInventory
        /* JADX INFO: renamed from: getComponentsMetadata, reason: from getter */
        public final AppFunctionComponentsMetadata getA() {
            return this.A;
        }

        @Override // androidx.appfunctions.internal.AppFunctionInventory
        /* JADX INFO: renamed from: getFunctionIdToMetadataMap, reason: from getter */
        public final Map getA() {
            return this.a;
        }
    });

    @Override // androidx.appfunctions.internal.AggregatedAppFunctionInventory
    @NotNull
    public final List<AppFunctionInventory> getInventories() {
        return this.inventories;
    }
}
