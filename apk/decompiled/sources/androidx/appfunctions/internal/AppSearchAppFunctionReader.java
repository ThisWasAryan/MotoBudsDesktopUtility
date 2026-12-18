package androidx.appfunctions.internal;

import android.content.Context;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionFunctionNotFoundException;
import androidx.appfunctions.metadata.AppFunctionComponentsMetadata;
import androidx.appfunctions.metadata.AppFunctionDataTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionDeprecationMetadata;
import androidx.appfunctions.metadata.AppFunctionDeprecationMetadataDocument;
import androidx.appfunctions.metadata.AppFunctionMetadata;
import androidx.appfunctions.metadata.AppFunctionMetadataDocument;
import androidx.appfunctions.metadata.AppFunctionName;
import androidx.appfunctions.metadata.AppFunctionPackageMetadata;
import androidx.appfunctions.metadata.AppFunctionParameterMetadata;
import androidx.appfunctions.metadata.AppFunctionParameterMetadataDocument;
import androidx.appfunctions.metadata.AppFunctionResponseMetadata;
import androidx.appfunctions.metadata.AppFunctionResponseMetadataDocument;
import androidx.appfunctions.metadata.AppFunctionRuntimeMetadata;
import androidx.appfunctions.metadata.AppFunctionSchemaMetadata;
import androidx.appfunctions.metadata.CompileTimeAppFunctionMetadata;
import androidx.appsearch.app.AppSearchBatchResult;
import androidx.appsearch.app.DocumentClassFactoryRegistry;
import androidx.appsearch.app.DocumentClassMappingContext;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.app.GetByDocumentIdRequest;
import androidx.appsearch.app.GlobalSearchSession;
import androidx.appsearch.app.SearchResults;
import androidx.appsearch.app.SearchSpec;
import androidx.appsearch.observer.DocumentChangeInfo;
import androidx.appsearch.observer.ObserverCallback;
import androidx.appsearch.observer.SchemaChangeInfo;
import androidx.appsearch.util.BundleUtil;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.concurrent.futures.ResolvableFuture;
import defpackage.j;
import defpackage.k;
import defpackage.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.guava.ListenableFutureKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/appfunctions/internal/AppSearchAppFunctionReader;", "Landroidx/appfunctions/internal/AppFunctionReader;", "AppSearchChannelObserver", "Companion", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AppSearchAppFunctionReader implements AppFunctionReader {
    public static final /* synthetic */ int c = 0;
    public final Context a;
    public final SchemaAppFunctionInventory b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/internal/AppSearchAppFunctionReader$AppSearchChannelObserver;", "Landroidx/appsearch/observer/ObserverCallback;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class AppSearchChannelObserver implements ObserverCallback {
        @Override // androidx.appsearch.observer.ObserverCallback
        public final void a(DocumentChangeInfo documentChangeInfo) {
            throw null;
        }

        @Override // androidx.appsearch.observer.ObserverCallback
        public final void b(SchemaChangeInfo schemaChangeInfo) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Landroidx/appfunctions/internal/AppSearchAppFunctionReader$Companion;", "", "", "SYSTEM_PACKAGE_NAME", "Ljava/lang/String;", "APP_FUNCTIONS_NAMESPACE", "APP_FUNCTIONS_RUNTIME_NAMESPACE", "APP_FUNCTIONS_STATIC_DATABASE_NAME", "APP_FUNCTIONS_RUNTIME_DATABASE_NAME", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        Duration.Companion companion = Duration.g;
        DurationKt.e(1, DurationUnit.SECONDS);
        SearchSpec.Builder builder = new SearchSpec.Builder();
        builder.a("app_functions_runtime");
        builder.e();
        List listAsList = Arrays.asList(AppFunctionRuntimeMetadata.class);
        listAsList.getClass();
        builder.e();
        ArrayList arrayList = new ArrayList(listAsList.size());
        DocumentClassFactoryRegistry documentClassFactoryRegistryA = DocumentClassFactoryRegistry.a();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add(documentClassFactoryRegistryA.b((Class) it.next()).b());
        }
        builder.e();
        builder.a.addAll(arrayList);
        builder.b("android");
        builder.d("VERBATIM_SEARCH");
        builder.c();
    }

    public AppSearchAppFunctionReader(Context context, SchemaAppFunctionInventory schemaAppFunctionInventory) {
        this.a = context;
        this.b = schemaAppFunctionInventory;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:104:0x02da  */
    /* JADX WARN: Code duplicated, block: B:106:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:108:0x02e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:119:0x031f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0332  */
    /* JADX WARN: Code duplicated, block: B:124:0x033a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0340  */
    /* JADX WARN: Code duplicated, block: B:130:0x034c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0351  */
    /* JADX WARN: Code duplicated, block: B:135:0x0355  */
    /* JADX WARN: Code duplicated, block: B:136:0x035e  */
    /* JADX WARN: Code duplicated, block: B:139:0x036e  */
    /* JADX WARN: Code duplicated, block: B:140:0x0371  */
    /* JADX WARN: Code duplicated, block: B:143:0x0377  */
    /* JADX WARN: Code duplicated, block: B:145:0x037a  */
    /* JADX WARN: Code duplicated, block: B:147:0x037d  */
    /* JADX WARN: Code duplicated, block: B:148:0x037f  */
    /* JADX WARN: Code duplicated, block: B:150:0x039a  */
    /* JADX WARN: Code duplicated, block: B:151:0x039c  */
    /* JADX WARN: Code duplicated, block: B:154:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:156:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x01b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0297 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x014c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0161  */
    /* JADX WARN: Code duplicated, block: B:40:0x0190  */
    /* JADX WARN: Code duplicated, block: B:43:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x021b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0231 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x023e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0240 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x0246  */
    /* JADX WARN: Code duplicated, block: B:74:0x0264  */
    /* JADX WARN: Code duplicated, block: B:76:0x0268  */
    /* JADX WARN: Code duplicated, block: B:79:0x027d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code duplicated, block: B:81:0x0295  */
    /* JADX WARN: Code duplicated, block: B:84:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:85:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:87:0x02a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:96:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:98:0x02c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x02c7  */
    /* JADX WARN: Instruction removed from duplicated block: B:148:0x037f, please report this as an issue */
    public final Object a(String str, String str2, ContinuationImpl continuationImpl) throws Throwable {
        AppSearchAppFunctionReader$getAppFunctionMetadata$1 appSearchAppFunctionReader$getAppFunctionMetadata$1;
        String str3;
        String str4;
        Object objA;
        GlobalSearchSession globalSearchSession;
        String str5;
        String str6;
        GlobalSearchSession globalSearchSession2;
        AppSearchBatchResult appSearchBatchResult;
        GetByDocumentIdRequest.Builder builder;
        Object objA2;
        String str7;
        String str8;
        AppSearchBatchResult appSearchBatchResult2;
        AppSearchBatchResult appSearchBatchResult3;
        GenericDocument genericDocument;
        GenericDocument genericDocument2;
        Object objK;
        AppFunctionMetadataDocument appFunctionMetadataDocument;
        Object objK2;
        AppFunctionRuntimeMetadata appFunctionRuntimeMetadata;
        String strG;
        String strG2;
        long jF;
        AppFunctionSchemaMetadata appFunctionSchemaMetadata;
        AppFunctionResponseMetadataDocument appFunctionResponseMetadataDocument;
        AppSearchAppFunctionReader appSearchAppFunctionReader;
        List list;
        Map<AppFunctionSchemaMetadata, CompileTimeAppFunctionMetadata> schemaFunctionsMap;
        CompileTimeAppFunctionMetadata compileTimeAppFunctionMetadata;
        AppFunctionResponseMetadataDocument appFunctionResponseMetadataDocument2;
        Map<AppFunctionSchemaMetadata, CompileTimeAppFunctionMetadata> schemaFunctionsMap2;
        CompileTimeAppFunctionMetadata compileTimeAppFunctionMetadata2;
        AppFunctionResponseMetadata appFunctionResponseMetadata;
        AppFunctionResponseMetadata appFunctionResponseMetadata2;
        Object objB;
        List list2;
        AppFunctionMetadataDocument appFunctionMetadataDocument2;
        AppFunctionRuntimeMetadata appFunctionRuntimeMetadata2;
        String str9;
        String str10;
        String str11;
        AppFunctionSchemaMetadata appFunctionSchemaMetadata2;
        String str12;
        List list3;
        ArrayList arrayList;
        Iterator it;
        String str13;
        AppFunctionResponseMetadata appFunctionResponseMetadata3;
        Map map;
        AppFunctionComponentsMetadata a;
        SchemaAppFunctionInventory schemaAppFunctionInventory;
        AppFunctionDeprecationMetadataDocument appFunctionDeprecationMetadataDocument;
        AppFunctionDeprecationMetadata appFunctionDeprecationMetadata;
        String str14;
        String str15;
        int i;
        boolean z;
        if (continuationImpl instanceof AppSearchAppFunctionReader$getAppFunctionMetadata$1) {
            appSearchAppFunctionReader$getAppFunctionMetadata$1 = (AppSearchAppFunctionReader$getAppFunctionMetadata$1) continuationImpl;
            int i2 = appSearchAppFunctionReader$getAppFunctionMetadata$1.v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appSearchAppFunctionReader$getAppFunctionMetadata$1.v = i2 - Integer.MIN_VALUE;
            } else {
                appSearchAppFunctionReader$getAppFunctionMetadata$1 = new AppSearchAppFunctionReader$getAppFunctionMetadata$1(this, continuationImpl);
            }
        } else {
            appSearchAppFunctionReader$getAppFunctionMetadata$1 = new AppSearchAppFunctionReader$getAppFunctionMetadata$1(this, continuationImpl);
        }
        Object obj = appSearchAppFunctionReader$getAppFunctionMetadata$1.t;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = appSearchAppFunctionReader$getAppFunctionMetadata$1.v;
        String str16 = "";
        if (i3 == 0) {
            ResultKt.b(obj);
            str3 = str;
            appSearchAppFunctionReader$getAppFunctionMetadata$1.i = str3;
            str4 = str2;
            appSearchAppFunctionReader$getAppFunctionMetadata$1.j = str4;
            appSearchAppFunctionReader$getAppFunctionMetadata$1.v = 1;
            objA = AppSearchUtilsKt.a(this.a, appSearchAppFunctionReader$getAppFunctionMetadata$1);
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            str4 = appSearchAppFunctionReader$getAppFunctionMetadata$1.j;
            String str17 = appSearchAppFunctionReader$getAppFunctionMetadata$1.i;
            ResultKt.b(obj);
            objA = obj;
            str3 = str17;
        } else {
            if (i3 == 2) {
                String str18 = (String) appSearchAppFunctionReader$getAppFunctionMetadata$1.l;
                globalSearchSession = (GlobalSearchSession) appSearchAppFunctionReader$getAppFunctionMetadata$1.k;
                String str19 = appSearchAppFunctionReader$getAppFunctionMetadata$1.j;
                str5 = appSearchAppFunctionReader$getAppFunctionMetadata$1.i;
                ResultKt.b(obj);
                str6 = str18;
                str16 = "";
                str4 = str19;
                globalSearchSession2 = globalSearchSession;
                appSearchBatchResult = (AppSearchBatchResult) obj;
                builder = new GetByDocumentIdRequest.Builder("app_functions_runtime");
                List listAsList = Arrays.asList(str6);
                listAsList.getClass();
                if (builder.d) {
                    builder.b = new ArrayList(builder.b);
                    builder.c = BundleUtil.a(builder.c);
                    builder.d = false;
                }
                builder.b.addAll(listAsList);
                builder.d = true;
                ResolvableFuture resolvableFutureF1 = globalSearchSession2.F1("appfunctions-db", new GetByDocumentIdRequest(builder.a, builder.b, builder.c));
                appSearchAppFunctionReader$getAppFunctionMetadata$1.i = str5;
                appSearchAppFunctionReader$getAppFunctionMetadata$1.j = str4;
                appSearchAppFunctionReader$getAppFunctionMetadata$1.k = globalSearchSession2;
                appSearchAppFunctionReader$getAppFunctionMetadata$1.l = str6;
                appSearchAppFunctionReader$getAppFunctionMetadata$1.m = appSearchBatchResult;
                appSearchAppFunctionReader$getAppFunctionMetadata$1.v = 3;
                objA2 = ListenableFutureKt.a(resolvableFutureF1, appSearchAppFunctionReader$getAppFunctionMetadata$1);
                if (objA2 != coroutineSingletons) {
                    str7 = str5;
                    str8 = str4;
                    appSearchBatchResult2 = appSearchBatchResult;
                    obj = objA2;
                    appSearchBatchResult3 = (AppSearchBatchResult) obj;
                    genericDocument = (GenericDocument) Collections.unmodifiableMap(appSearchBatchResult2.a).get(str6);
                    if (genericDocument == null) {
                        throw new AppFunctionFunctionNotFoundException(l.l("Function ", str7, " is not available under ", str8));
                    }
                    genericDocument2 = (GenericDocument) Collections.unmodifiableMap(appSearchBatchResult3.a).get(str6);
                    if (genericDocument2 == null) {
                        throw new AppFunctionFunctionNotFoundException(l.l("Function ", str7, " is not available under ", str8));
                    }
                    objK = genericDocument.k(AppFunctionMetadataDocument.class, DocumentClassMappingContext.c);
                    appFunctionMetadataDocument = (AppFunctionMetadataDocument) objK;
                    if (appFunctionMetadataDocument != null) {
                        objK2 = genericDocument2.k(AppFunctionRuntimeMetadata.class, DocumentClassMappingContext.c);
                        appFunctionRuntimeMetadata = (AppFunctionRuntimeMetadata) objK2;
                        if (appFunctionRuntimeMetadata != null) {
                            strG = genericDocument.g("schemaName");
                            strG2 = genericDocument.g("schemaCategory");
                            jF = genericDocument.f("schemaVersion");
                            if (strG != null) {
                                if (strG == null) {
                                    StringBuilder sbT = l.t("Unexpected state: schemaName=", strG, ", schemaCategory=", strG2, ", schemaVersion=");
                                    sbT.append(jF);
                                    Log.e("AppFunctions", sbT.toString());
                                } else {
                                    StringBuilder sbT2 = l.t("Unexpected state: schemaName=", strG, ", schemaCategory=", strG2, ", schemaVersion=");
                                    sbT2.append(jF);
                                    Log.e("AppFunctions", sbT2.toString());
                                }
                                appFunctionSchemaMetadata = null;
                            } else {
                                if (strG == null) {
                                    StringBuilder sbT3 = l.t("Unexpected state: schemaName=", strG, ", schemaCategory=", strG2, ", schemaVersion=");
                                    sbT3.append(jF);
                                    Log.e("AppFunctions", sbT3.toString());
                                } else {
                                    StringBuilder sbT4 = l.t("Unexpected state: schemaName=", strG, ", schemaCategory=", strG2, ", schemaVersion=");
                                    sbT4.append(jF);
                                    Log.e("AppFunctions", sbT4.toString());
                                }
                                appFunctionSchemaMetadata = null;
                            }
                            appFunctionResponseMetadataDocument = appFunctionMetadataDocument.h;
                            appSearchAppFunctionReader = this;
                            SchemaAppFunctionInventory schemaAppFunctionInventory2 = appSearchAppFunctionReader.b;
                            if (appFunctionResponseMetadataDocument != null) {
                                list3 = appFunctionMetadataDocument.g;
                                if (list3 != null) {
                                    arrayList = new ArrayList(CollectionsKt.o(list3, 10));
                                    it = list3.iterator();
                                    while (it.hasNext()) {
                                        AppFunctionParameterMetadataDocument appFunctionParameterMetadataDocument = (AppFunctionParameterMetadataDocument) it.next();
                                        String str20 = appFunctionParameterMetadataDocument.c;
                                        boolean z2 = appFunctionParameterMetadataDocument.d;
                                        Iterator it2 = it;
                                        AppFunctionDataTypeMetadata appFunctionDataTypeMetadataA = appFunctionParameterMetadataDocument.e.a();
                                        str13 = appFunctionParameterMetadataDocument.f;
                                        if (str13 == null) {
                                            str13 = str16;
                                        }
                                        arrayList.add(new AppFunctionParameterMetadata(str20, z2, appFunctionDataTypeMetadataA, str13));
                                        it = it2;
                                    }
                                    list = arrayList;
                                } else {
                                    list = EmptyList.f;
                                }
                            } else if (appFunctionSchemaMetadata != null) {
                                list = null;
                            } else {
                                list = compileTimeAppFunctionMetadata.d;
                            }
                            if (list != null) {
                                appFunctionResponseMetadataDocument2 = appFunctionMetadataDocument.h;
                                if (appFunctionResponseMetadataDocument2 != null) {
                                    if (appFunctionSchemaMetadata == null) {
                                        appFunctionResponseMetadata = compileTimeAppFunctionMetadata2.e;
                                        appFunctionResponseMetadata2 = appFunctionResponseMetadata;
                                    }
                                    appFunctionResponseMetadata2 = null;
                                } else if (appFunctionResponseMetadataDocument2 != null) {
                                    AppFunctionDataTypeMetadata appFunctionDataTypeMetadataA2 = appFunctionResponseMetadataDocument2.c.a();
                                    str12 = appFunctionResponseMetadataDocument2.d;
                                    if (str12 == null) {
                                        str12 = str16;
                                    }
                                    appFunctionResponseMetadata = new AppFunctionResponseMetadata(appFunctionDataTypeMetadataA2, str12);
                                    appFunctionResponseMetadata2 = appFunctionResponseMetadata;
                                } else {
                                    j.m("Required value was null.");
                                    appFunctionResponseMetadata2 = null;
                                }
                                if (appFunctionResponseMetadata2 != null) {
                                    Set setD = SetsKt.d(str8);
                                    appSearchAppFunctionReader$getAppFunctionMetadata$1.i = str7;
                                    appSearchAppFunctionReader$getAppFunctionMetadata$1.j = str8;
                                    appSearchAppFunctionReader$getAppFunctionMetadata$1.k = appFunctionMetadataDocument;
                                    appSearchAppFunctionReader$getAppFunctionMetadata$1.l = appFunctionRuntimeMetadata;
                                    appSearchAppFunctionReader$getAppFunctionMetadata$1.m = appFunctionSchemaMetadata;
                                    appSearchAppFunctionReader$getAppFunctionMetadata$1.n = list;
                                    appSearchAppFunctionReader$getAppFunctionMetadata$1.o = appFunctionResponseMetadata2;
                                    appSearchAppFunctionReader$getAppFunctionMetadata$1.p = appSearchAppFunctionReader;
                                    appSearchAppFunctionReader$getAppFunctionMetadata$1.q = str8;
                                    appSearchAppFunctionReader$getAppFunctionMetadata$1.r = appFunctionMetadataDocument;
                                    appSearchAppFunctionReader$getAppFunctionMetadata$1.s = appFunctionSchemaMetadata;
                                    appSearchAppFunctionReader$getAppFunctionMetadata$1.v = 4;
                                    objB = appSearchAppFunctionReader.b(globalSearchSession2, setD, appSearchAppFunctionReader$getAppFunctionMetadata$1);
                                    if (objB != coroutineSingletons) {
                                        list2 = list;
                                        obj = objB;
                                        appFunctionMetadataDocument2 = appFunctionMetadataDocument;
                                        appFunctionRuntimeMetadata2 = appFunctionRuntimeMetadata;
                                        str9 = str7;
                                        str10 = str8;
                                        str11 = str10;
                                        appFunctionSchemaMetadata2 = appFunctionSchemaMetadata;
                                    }
                                }
                            }
                        }
                    }
                    return null;
                }
                return coroutineSingletons;
            }
            if (i3 == 3) {
                appSearchBatchResult2 = (AppSearchBatchResult) appSearchAppFunctionReader$getAppFunctionMetadata$1.m;
                str6 = (String) appSearchAppFunctionReader$getAppFunctionMetadata$1.l;
                globalSearchSession2 = (GlobalSearchSession) appSearchAppFunctionReader$getAppFunctionMetadata$1.k;
                str8 = appSearchAppFunctionReader$getAppFunctionMetadata$1.j;
                str7 = appSearchAppFunctionReader$getAppFunctionMetadata$1.i;
                ResultKt.b(obj);
                str16 = "";
                appSearchBatchResult3 = (AppSearchBatchResult) obj;
                genericDocument = (GenericDocument) Collections.unmodifiableMap(appSearchBatchResult2.a).get(str6);
                if (genericDocument == null) {
                    throw new AppFunctionFunctionNotFoundException(l.l("Function ", str7, " is not available under ", str8));
                }
                genericDocument2 = (GenericDocument) Collections.unmodifiableMap(appSearchBatchResult3.a).get(str6);
                if (genericDocument2 == null) {
                    throw new AppFunctionFunctionNotFoundException(l.l("Function ", str7, " is not available under ", str8));
                }
                try {
                    objK = genericDocument.k(AppFunctionMetadataDocument.class, DocumentClassMappingContext.c);
                } catch (Exception e) {
                    Log.w("AppFunctions", "Failed to convert search result " + genericDocument.a.g + " to " + Reflection.a(AppFunctionMetadataDocument.class).j(), e);
                    objK = null;
                }
                appFunctionMetadataDocument = (AppFunctionMetadataDocument) objK;
                if (appFunctionMetadataDocument != null) {
                    try {
                        objK2 = genericDocument2.k(AppFunctionRuntimeMetadata.class, DocumentClassMappingContext.c);
                    } catch (Exception e2) {
                        Log.w("AppFunctions", "Failed to convert search result " + genericDocument2.a.g + " to " + Reflection.a(AppFunctionRuntimeMetadata.class).j(), e2);
                        objK2 = null;
                    }
                    appFunctionRuntimeMetadata = (AppFunctionRuntimeMetadata) objK2;
                    if (appFunctionRuntimeMetadata != null) {
                        strG = genericDocument.g("schemaName");
                        strG2 = genericDocument.g("schemaCategory");
                        jF = genericDocument.f("schemaVersion");
                        if (strG != null || strG2 == null || jF == 0) {
                            if (strG == null || strG2 != null || jF != 0) {
                                StringBuilder sbT5 = l.t("Unexpected state: schemaName=", strG, ", schemaCategory=", strG2, ", schemaVersion=");
                                sbT5.append(jF);
                                Log.e("AppFunctions", sbT5.toString());
                            }
                            appFunctionSchemaMetadata = null;
                        } else {
                            appFunctionSchemaMetadata = new AppFunctionSchemaMetadata(jF, strG2, strG);
                        }
                        appFunctionResponseMetadataDocument = appFunctionMetadataDocument.h;
                        appSearchAppFunctionReader = this;
                        SchemaAppFunctionInventory schemaAppFunctionInventory3 = appSearchAppFunctionReader.b;
                        if (appFunctionResponseMetadataDocument != null) {
                            list3 = appFunctionMetadataDocument.g;
                            if (list3 != null) {
                                arrayList = new ArrayList(CollectionsKt.o(list3, 10));
                                it = list3.iterator();
                                while (it.hasNext()) {
                                    AppFunctionParameterMetadataDocument appFunctionParameterMetadataDocument2 = (AppFunctionParameterMetadataDocument) it.next();
                                    String str21 = appFunctionParameterMetadataDocument2.c;
                                    boolean z3 = appFunctionParameterMetadataDocument2.d;
                                    Iterator it3 = it;
                                    AppFunctionDataTypeMetadata appFunctionDataTypeMetadataA3 = appFunctionParameterMetadataDocument2.e.a();
                                    str13 = appFunctionParameterMetadataDocument2.f;
                                    if (str13 == null) {
                                        str13 = str16;
                                    }
                                    arrayList.add(new AppFunctionParameterMetadata(str21, z3, appFunctionDataTypeMetadataA3, str13));
                                    it = it3;
                                }
                                list = arrayList;
                            } else {
                                list = EmptyList.f;
                            }
                        } else if (appFunctionSchemaMetadata != null || schemaAppFunctionInventory3 == null || (schemaFunctionsMap = schemaAppFunctionInventory3.getSchemaFunctionsMap()) == null || (compileTimeAppFunctionMetadata = schemaFunctionsMap.get(appFunctionSchemaMetadata)) == null) {
                            list = null;
                        } else {
                            list = compileTimeAppFunctionMetadata.d;
                        }
                        if (list != null) {
                            appFunctionResponseMetadataDocument2 = appFunctionMetadataDocument.h;
                            if (appFunctionResponseMetadataDocument2 != null) {
                                if (appFunctionResponseMetadataDocument2 != null) {
                                    AppFunctionDataTypeMetadata appFunctionDataTypeMetadataA4 = appFunctionResponseMetadataDocument2.c.a();
                                    str12 = appFunctionResponseMetadataDocument2.d;
                                    if (str12 == null) {
                                        str12 = str16;
                                    }
                                    appFunctionResponseMetadata = new AppFunctionResponseMetadata(appFunctionDataTypeMetadataA4, str12);
                                    appFunctionResponseMetadata2 = appFunctionResponseMetadata;
                                } else {
                                    j.m("Required value was null.");
                                    appFunctionResponseMetadata2 = null;
                                }
                            } else if (appFunctionSchemaMetadata == null || schemaAppFunctionInventory3 == null || (schemaFunctionsMap2 = schemaAppFunctionInventory3.getSchemaFunctionsMap()) == null || (compileTimeAppFunctionMetadata2 = schemaFunctionsMap2.get(appFunctionSchemaMetadata)) == null) {
                                appFunctionResponseMetadata2 = null;
                            } else {
                                appFunctionResponseMetadata = compileTimeAppFunctionMetadata2.e;
                                appFunctionResponseMetadata2 = appFunctionResponseMetadata;
                            }
                            if (appFunctionResponseMetadata2 != null) {
                                Set setD2 = SetsKt.d(str8);
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.i = str7;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.j = str8;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.k = appFunctionMetadataDocument;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.l = appFunctionRuntimeMetadata;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.m = appFunctionSchemaMetadata;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.n = list;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.o = appFunctionResponseMetadata2;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.p = appSearchAppFunctionReader;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.q = str8;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.r = appFunctionMetadataDocument;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.s = appFunctionSchemaMetadata;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.v = 4;
                                objB = appSearchAppFunctionReader.b(globalSearchSession2, setD2, appSearchAppFunctionReader$getAppFunctionMetadata$1);
                                if (objB != coroutineSingletons) {
                                    list2 = list;
                                    obj = objB;
                                    appFunctionMetadataDocument2 = appFunctionMetadataDocument;
                                    appFunctionRuntimeMetadata2 = appFunctionRuntimeMetadata;
                                    str9 = str7;
                                    str10 = str8;
                                    str11 = str10;
                                    appFunctionSchemaMetadata2 = appFunctionSchemaMetadata;
                                }
                                return coroutineSingletons;
                            }
                        }
                    }
                }
                return null;
            }
            if (i3 != 4) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            appFunctionSchemaMetadata = appSearchAppFunctionReader$getAppFunctionMetadata$1.s;
            AppFunctionMetadataDocument appFunctionMetadataDocument3 = appSearchAppFunctionReader$getAppFunctionMetadata$1.r;
            str10 = appSearchAppFunctionReader$getAppFunctionMetadata$1.q;
            AppSearchAppFunctionReader appSearchAppFunctionReader2 = appSearchAppFunctionReader$getAppFunctionMetadata$1.p;
            appFunctionResponseMetadata2 = appSearchAppFunctionReader$getAppFunctionMetadata$1.o;
            List list4 = appSearchAppFunctionReader$getAppFunctionMetadata$1.n;
            AppFunctionSchemaMetadata appFunctionSchemaMetadata3 = (AppFunctionSchemaMetadata) appSearchAppFunctionReader$getAppFunctionMetadata$1.m;
            AppFunctionRuntimeMetadata appFunctionRuntimeMetadata3 = (AppFunctionRuntimeMetadata) appSearchAppFunctionReader$getAppFunctionMetadata$1.l;
            appFunctionMetadataDocument2 = (AppFunctionMetadataDocument) appSearchAppFunctionReader$getAppFunctionMetadata$1.k;
            str11 = appSearchAppFunctionReader$getAppFunctionMetadata$1.j;
            str9 = appSearchAppFunctionReader$getAppFunctionMetadata$1.i;
            ResultKt.b(obj);
            str16 = "";
            list2 = list4;
            appFunctionMetadataDocument = appFunctionMetadataDocument3;
            appSearchAppFunctionReader = appSearchAppFunctionReader2;
            appFunctionRuntimeMetadata2 = appFunctionRuntimeMetadata3;
            appFunctionSchemaMetadata2 = appFunctionSchemaMetadata3;
        }
        appFunctionResponseMetadata3 = appFunctionResponseMetadata2;
        map = (Map) obj;
        appSearchAppFunctionReader.getClass();
        if (appFunctionMetadataDocument.h != null) {
            a = (AppFunctionComponentsMetadata) map.get(str10);
            if (a == null) {
                a = new AppFunctionComponentsMetadata();
            }
        } else if (appFunctionSchemaMetadata == null && (schemaAppFunctionInventory = appSearchAppFunctionReader.b) != null) {
            a = schemaAppFunctionInventory.getA();
        } else {
            a = null;
        }
        if (a != null) {
            appFunctionDeprecationMetadataDocument = appFunctionMetadataDocument2.j;
            if (appFunctionDeprecationMetadataDocument != null) {
                appFunctionDeprecationMetadata = new AppFunctionDeprecationMetadata(appFunctionDeprecationMetadataDocument.c);
            } else {
                appFunctionDeprecationMetadata = null;
            }
            AppFunctionName appFunctionName = new AppFunctionName(str11, str9);
            AppFunctionPackageMetadata appFunctionPackageMetadata = new AppFunctionPackageMetadata(str11, a);
            str14 = appFunctionMetadataDocument2.i;
            if (str14 == null) {
                str15 = str16;
            } else {
                str15 = str14;
            }
            i = (int) appFunctionRuntimeMetadata2.e;
            if (i != 0) {
                z = appFunctionMetadataDocument2.c;
            } else if (i != 1) {
                z = true;
            } else {
                if (i == 2) {
                    throw new IllegalStateException("Unknown AppFunction state: " + appFunctionRuntimeMetadata2.e + '.');
                }
                z = false;
            }
            return new AppFunctionMetadata(appFunctionName, appFunctionSchemaMetadata2, list2, appFunctionResponseMetadata3, appFunctionPackageMetadata, z, str15, appFunctionDeprecationMetadata);
        }
        return null;
        globalSearchSession = (GlobalSearchSession) objA;
        String str22 = str4 + '/' + str3;
        GetByDocumentIdRequest.Builder builder2 = new GetByDocumentIdRequest.Builder("app_functions");
        List listAsList2 = Arrays.asList(str22);
        listAsList2.getClass();
        if (builder2.d) {
            builder2.b = new ArrayList(builder2.b);
            builder2.c = BundleUtil.a(builder2.c);
            builder2.d = false;
        }
        builder2.b.addAll(listAsList2);
        builder2.d = true;
        ResolvableFuture resolvableFutureF2 = globalSearchSession.F1("apps-db", new GetByDocumentIdRequest(builder2.a, builder2.b, builder2.c));
        appSearchAppFunctionReader$getAppFunctionMetadata$1.i = str3;
        appSearchAppFunctionReader$getAppFunctionMetadata$1.j = str4;
        appSearchAppFunctionReader$getAppFunctionMetadata$1.k = globalSearchSession;
        appSearchAppFunctionReader$getAppFunctionMetadata$1.l = str22;
        appSearchAppFunctionReader$getAppFunctionMetadata$1.v = 2;
        Object objA3 = ListenableFutureKt.a(resolvableFutureF2, appSearchAppFunctionReader$getAppFunctionMetadata$1);
        if (objA3 != coroutineSingletons) {
            str5 = str3;
            obj = objA3;
            str6 = str22;
            globalSearchSession2 = globalSearchSession;
            appSearchBatchResult = (AppSearchBatchResult) obj;
            builder = new GetByDocumentIdRequest.Builder("app_functions_runtime");
            List listAsList3 = Arrays.asList(str6);
            listAsList3.getClass();
            if (builder.d) {
                builder.b = new ArrayList(builder.b);
                builder.c = BundleUtil.a(builder.c);
                builder.d = false;
            }
            builder.b.addAll(listAsList3);
            builder.d = true;
            ResolvableFuture resolvableFutureF3 = globalSearchSession2.F1("appfunctions-db", new GetByDocumentIdRequest(builder.a, builder.b, builder.c));
            appSearchAppFunctionReader$getAppFunctionMetadata$1.i = str5;
            appSearchAppFunctionReader$getAppFunctionMetadata$1.j = str4;
            appSearchAppFunctionReader$getAppFunctionMetadata$1.k = globalSearchSession2;
            appSearchAppFunctionReader$getAppFunctionMetadata$1.l = str6;
            appSearchAppFunctionReader$getAppFunctionMetadata$1.m = appSearchBatchResult;
            appSearchAppFunctionReader$getAppFunctionMetadata$1.v = 3;
            objA2 = ListenableFutureKt.a(resolvableFutureF3, appSearchAppFunctionReader$getAppFunctionMetadata$1);
            if (objA2 != coroutineSingletons) {
                str7 = str5;
                str8 = str4;
                appSearchBatchResult2 = appSearchBatchResult;
                obj = objA2;
                appSearchBatchResult3 = (AppSearchBatchResult) obj;
                genericDocument = (GenericDocument) Collections.unmodifiableMap(appSearchBatchResult2.a).get(str6);
                if (genericDocument == null) {
                    throw new AppFunctionFunctionNotFoundException(l.l("Function ", str7, " is not available under ", str8));
                }
                genericDocument2 = (GenericDocument) Collections.unmodifiableMap(appSearchBatchResult3.a).get(str6);
                if (genericDocument2 == null) {
                    throw new AppFunctionFunctionNotFoundException(l.l("Function ", str7, " is not available under ", str8));
                }
                objK = genericDocument.k(AppFunctionMetadataDocument.class, DocumentClassMappingContext.c);
                appFunctionMetadataDocument = (AppFunctionMetadataDocument) objK;
                if (appFunctionMetadataDocument != null) {
                    objK2 = genericDocument2.k(AppFunctionRuntimeMetadata.class, DocumentClassMappingContext.c);
                    appFunctionRuntimeMetadata = (AppFunctionRuntimeMetadata) objK2;
                    if (appFunctionRuntimeMetadata != null) {
                        strG = genericDocument.g("schemaName");
                        strG2 = genericDocument.g("schemaCategory");
                        jF = genericDocument.f("schemaVersion");
                        if (strG != null) {
                            if (strG == null) {
                                StringBuilder sbT6 = l.t("Unexpected state: schemaName=", strG, ", schemaCategory=", strG2, ", schemaVersion=");
                                sbT6.append(jF);
                                Log.e("AppFunctions", sbT6.toString());
                            } else {
                                StringBuilder sbT7 = l.t("Unexpected state: schemaName=", strG, ", schemaCategory=", strG2, ", schemaVersion=");
                                sbT7.append(jF);
                                Log.e("AppFunctions", sbT7.toString());
                            }
                            appFunctionSchemaMetadata = null;
                        } else {
                            if (strG == null) {
                                StringBuilder sbT8 = l.t("Unexpected state: schemaName=", strG, ", schemaCategory=", strG2, ", schemaVersion=");
                                sbT8.append(jF);
                                Log.e("AppFunctions", sbT8.toString());
                            } else {
                                StringBuilder sbT9 = l.t("Unexpected state: schemaName=", strG, ", schemaCategory=", strG2, ", schemaVersion=");
                                sbT9.append(jF);
                                Log.e("AppFunctions", sbT9.toString());
                            }
                            appFunctionSchemaMetadata = null;
                        }
                        appFunctionResponseMetadataDocument = appFunctionMetadataDocument.h;
                        appSearchAppFunctionReader = this;
                        SchemaAppFunctionInventory schemaAppFunctionInventory4 = appSearchAppFunctionReader.b;
                        if (appFunctionResponseMetadataDocument != null) {
                            list3 = appFunctionMetadataDocument.g;
                            if (list3 != null) {
                                arrayList = new ArrayList(CollectionsKt.o(list3, 10));
                                it = list3.iterator();
                                while (it.hasNext()) {
                                    AppFunctionParameterMetadataDocument appFunctionParameterMetadataDocument3 = (AppFunctionParameterMetadataDocument) it.next();
                                    String str23 = appFunctionParameterMetadataDocument3.c;
                                    boolean z4 = appFunctionParameterMetadataDocument3.d;
                                    Iterator it4 = it;
                                    AppFunctionDataTypeMetadata appFunctionDataTypeMetadataA5 = appFunctionParameterMetadataDocument3.e.a();
                                    str13 = appFunctionParameterMetadataDocument3.f;
                                    if (str13 == null) {
                                        str13 = str16;
                                    }
                                    arrayList.add(new AppFunctionParameterMetadata(str23, z4, appFunctionDataTypeMetadataA5, str13));
                                    it = it4;
                                }
                                list = arrayList;
                            } else {
                                list = EmptyList.f;
                            }
                        } else if (appFunctionSchemaMetadata != null) {
                            list = null;
                        } else {
                            list = compileTimeAppFunctionMetadata.d;
                        }
                        if (list != null) {
                            appFunctionResponseMetadataDocument2 = appFunctionMetadataDocument.h;
                            if (appFunctionResponseMetadataDocument2 != null) {
                                if (appFunctionSchemaMetadata == null) {
                                    appFunctionResponseMetadata = compileTimeAppFunctionMetadata2.e;
                                    appFunctionResponseMetadata2 = appFunctionResponseMetadata;
                                }
                                appFunctionResponseMetadata2 = null;
                            } else if (appFunctionResponseMetadataDocument2 != null) {
                                AppFunctionDataTypeMetadata appFunctionDataTypeMetadataA6 = appFunctionResponseMetadataDocument2.c.a();
                                str12 = appFunctionResponseMetadataDocument2.d;
                                if (str12 == null) {
                                    str12 = str16;
                                }
                                appFunctionResponseMetadata = new AppFunctionResponseMetadata(appFunctionDataTypeMetadataA6, str12);
                                appFunctionResponseMetadata2 = appFunctionResponseMetadata;
                            } else {
                                j.m("Required value was null.");
                                appFunctionResponseMetadata2 = null;
                            }
                            if (appFunctionResponseMetadata2 != null) {
                                Set setD3 = SetsKt.d(str8);
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.i = str7;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.j = str8;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.k = appFunctionMetadataDocument;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.l = appFunctionRuntimeMetadata;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.m = appFunctionSchemaMetadata;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.n = list;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.o = appFunctionResponseMetadata2;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.p = appSearchAppFunctionReader;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.q = str8;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.r = appFunctionMetadataDocument;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.s = appFunctionSchemaMetadata;
                                appSearchAppFunctionReader$getAppFunctionMetadata$1.v = 4;
                                objB = appSearchAppFunctionReader.b(globalSearchSession2, setD3, appSearchAppFunctionReader$getAppFunctionMetadata$1);
                                if (objB != coroutineSingletons) {
                                    list2 = list;
                                    obj = objB;
                                    appFunctionMetadataDocument2 = appFunctionMetadataDocument;
                                    appFunctionRuntimeMetadata2 = appFunctionRuntimeMetadata;
                                    str9 = str7;
                                    str10 = str8;
                                    str11 = str10;
                                    appFunctionSchemaMetadata2 = appFunctionSchemaMetadata;
                                    appFunctionResponseMetadata3 = appFunctionResponseMetadata2;
                                    map = (Map) obj;
                                    appSearchAppFunctionReader.getClass();
                                    if (appFunctionMetadataDocument.h != null) {
                                        a = (AppFunctionComponentsMetadata) map.get(str10);
                                        if (a == null) {
                                            a = new AppFunctionComponentsMetadata();
                                        }
                                    } else if (appFunctionSchemaMetadata == null) {
                                        a = null;
                                    } else {
                                        a = schemaAppFunctionInventory.getA();
                                    }
                                    if (a != null) {
                                        appFunctionDeprecationMetadataDocument = appFunctionMetadataDocument2.j;
                                        if (appFunctionDeprecationMetadataDocument != null) {
                                            appFunctionDeprecationMetadata = new AppFunctionDeprecationMetadata(appFunctionDeprecationMetadataDocument.c);
                                        } else {
                                            appFunctionDeprecationMetadata = null;
                                        }
                                        AppFunctionName appFunctionName2 = new AppFunctionName(str11, str9);
                                        AppFunctionPackageMetadata appFunctionPackageMetadata2 = new AppFunctionPackageMetadata(str11, a);
                                        str14 = appFunctionMetadataDocument2.i;
                                        if (str14 == null) {
                                            str15 = str16;
                                        } else {
                                            str15 = str14;
                                        }
                                        i = (int) appFunctionRuntimeMetadata2.e;
                                        if (i != 0) {
                                            z = appFunctionMetadataDocument2.c;
                                        } else if (i != 1) {
                                            z = true;
                                        } else {
                                            if (i == 2) {
                                                throw new IllegalStateException("Unknown AppFunction state: " + appFunctionRuntimeMetadata2.e + '.');
                                            }
                                            z = false;
                                        }
                                        return new AppFunctionMetadata(appFunctionName2, appFunctionSchemaMetadata2, list2, appFunctionResponseMetadata3, appFunctionPackageMetadata2, z, str15, appFunctionDeprecationMetadata);
                                    }
                                }
                            }
                        }
                    }
                }
                return null;
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(GlobalSearchSession globalSearchSession, Set set, ContinuationImpl continuationImpl) throws Throwable {
        AppSearchAppFunctionReader$searchTopLevelComponent$1 appSearchAppFunctionReader$searchTopLevelComponent$1;
        if (continuationImpl instanceof AppSearchAppFunctionReader$searchTopLevelComponent$1) {
            appSearchAppFunctionReader$searchTopLevelComponent$1 = (AppSearchAppFunctionReader$searchTopLevelComponent$1) continuationImpl;
            int i = appSearchAppFunctionReader$searchTopLevelComponent$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                appSearchAppFunctionReader$searchTopLevelComponent$1.k = i - Integer.MIN_VALUE;
            } else {
                appSearchAppFunctionReader$searchTopLevelComponent$1 = new AppSearchAppFunctionReader$searchTopLevelComponent$1(this, continuationImpl);
            }
        } else {
            appSearchAppFunctionReader$searchTopLevelComponent$1 = new AppSearchAppFunctionReader$searchTopLevelComponent$1(this, continuationImpl);
        }
        Object objB = appSearchAppFunctionReader$searchTopLevelComponent$1.i;
        Object obj = CoroutineSingletons.f;
        int i2 = appSearchAppFunctionReader$searchTopLevelComponent$1.k;
        if (i2 == 0) {
            ResultKt.b(objB);
            SearchSpec.Builder builder = new SearchSpec.Builder();
            builder.a("app_functions");
            if (set == null) {
                set = EmptySet.f;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                CollectionsKt.i(arrayList, CollectionsKt.G("AppFunctionComponentMetadataDocument-" + ((String) it.next())));
            }
            builder.e();
            builder.a.addAll(arrayList);
            builder.b("android");
            builder.d("VERBATIM_SEARCH");
            builder.d("NUMERIC_SEARCH");
            builder.d("LIST_FILTER_QUERY_LANGUAGE");
            SearchResults searchResultsQ1 = globalSearchSession.q1("", builder.c());
            k kVar = new k(this);
            appSearchAppFunctionReader$searchTopLevelComponent$1.k = 1;
            objB = AppSearchUtilsKt.b(searchResultsQ1, kVar, appSearchAppFunctionReader$searchTopLevelComponent$1);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objB);
        }
        return MapsKt.l(CollectionsKt.u((Iterable) objB));
    }
}
