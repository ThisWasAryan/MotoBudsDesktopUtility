package androidx.appfunctions.service;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appfunctions.AppFunctionAppUnknownException;
import androidx.appfunctions.AppFunctionCancelledException;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.AppFunctionDataSpec;
import androidx.appfunctions.AppFunctionException;
import androidx.appfunctions.AppFunctionFunctionNotFoundException;
import androidx.appfunctions.AppFunctionInvalidArgumentException;
import androidx.appfunctions.ExecuteAppFunctionRequest;
import androidx.appfunctions.ExecuteAppFunctionResponse;
import androidx.appfunctions.internal.AggregatedAppFunctionInventory;
import androidx.appfunctions.internal.Translator;
import androidx.appfunctions.internal.TranslatorSelector;
import androidx.appfunctions.metadata.AppFunctionArrayTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionBooleanTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionBytesTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionComponentsMetadata;
import androidx.appfunctions.metadata.AppFunctionDataTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionDoubleTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionFloatTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionIntTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionLongTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionObjectTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionParameterMetadata;
import androidx.appfunctions.metadata.AppFunctionParcelableTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionReferenceTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionResponseMetadata;
import androidx.appfunctions.metadata.AppFunctionSchemaMetadata;
import androidx.appfunctions.metadata.AppFunctionStringTypeMetadata;
import androidx.appfunctions.metadata.CompileTimeAppFunctionMetadata;
import androidx.appfunctions.service.internal.AggregatedAppFunctionInvoker;
import androidx.appfunctions.service.internal.AppFunctionDataParameterExtractorKt;
import androidx.appfunctions.service.internal.AppFunctionResponseMetadataReturnValueBuilderKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/service/AppFunctionServiceDelegate;", "", "appfunctions-service"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RequiresApi
@RestrictTo
@SourceDebugExtension
public final class AppFunctionServiceDelegate {
    public final CoroutineContext a;
    public final AggregatedAppFunctionInventory b;
    public final AggregatedAppFunctionInvoker c;
    public final TranslatorSelector d;
    public final Context e;

    public AppFunctionServiceDelegate(PlatformAppFunctionService platformAppFunctionService, CoroutineDispatcher coroutineDispatcher, AggregatedAppFunctionInventory aggregatedAppFunctionInventory, AggregatedAppFunctionInvoker aggregatedAppFunctionInvoker, TranslatorSelector translatorSelector) {
        platformAppFunctionService.getClass();
        coroutineDispatcher.getClass();
        aggregatedAppFunctionInvoker.getClass();
        translatorSelector.getClass();
        this.a = coroutineDispatcher;
        this.b = aggregatedAppFunctionInventory;
        this.c = aggregatedAppFunctionInvoker;
        this.d = translatorSelector;
        this.e = platformAppFunctionService.getApplicationContext();
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0145  */
    public static MapBuilder b(ExecuteAppFunctionRequest executeAppFunctionRequest, CompileTimeAppFunctionMetadata compileTimeAppFunctionMetadata, Translator translator) throws AppFunctionInvalidArgumentException {
        AppFunctionData appFunctionDataB;
        Object objA;
        if (translator != null) {
            AppFunctionData appFunctionData = executeAppFunctionRequest.c;
            appFunctionDataB = translator.b();
            if (appFunctionDataB == null) {
                appFunctionDataB = executeAppFunctionRequest.c;
            }
        } else {
            appFunctionDataB = executeAppFunctionRequest.c;
        }
        MapBuilder mapBuilder = new MapBuilder();
        for (AppFunctionParameterMetadata appFunctionParameterMetadata : compileTimeAppFunctionMetadata.d) {
            String str = appFunctionParameterMetadata.a;
            boolean z = appFunctionParameterMetadata.b;
            AppFunctionDataTypeMetadata appFunctionDataTypeMetadata = appFunctionParameterMetadata.c;
            boolean z2 = appFunctionDataTypeMetadata.a;
            try {
                if (appFunctionDataTypeMetadata instanceof AppFunctionIntTypeMetadata) {
                    if (z || z2) {
                        objA = appFunctionDataB.l(str);
                    } else {
                        Integer numL = appFunctionDataB.l(str);
                        objA = Integer.valueOf(numL != null ? numL.intValue() : 0);
                    }
                } else if (appFunctionDataTypeMetadata instanceof AppFunctionLongTypeMetadata) {
                    if (z || z2) {
                        objA = appFunctionDataB.n(str);
                    } else {
                        Long lN = appFunctionDataB.n(str);
                        objA = Long.valueOf(lN != null ? lN.longValue() : 0L);
                    }
                } else if (appFunctionDataTypeMetadata instanceof AppFunctionFloatTypeMetadata) {
                    if (z || z2) {
                        objA = appFunctionDataB.j(str);
                    } else {
                        Float fJ = appFunctionDataB.j(str);
                        objA = Float.valueOf(fJ != null ? fJ.floatValue() : 0.0f);
                    }
                } else if (appFunctionDataTypeMetadata instanceof AppFunctionDoubleTypeMetadata) {
                    if (z || z2) {
                        objA = appFunctionDataB.h(str);
                    } else {
                        Double dH = appFunctionDataB.h(str);
                        objA = Double.valueOf(dH != null ? dH.doubleValue() : 0.0d);
                    }
                } else if (appFunctionDataTypeMetadata instanceof AppFunctionBooleanTypeMetadata) {
                    if (z || z2) {
                        objA = appFunctionDataB.e(str);
                    } else {
                        Boolean boolE = appFunctionDataB.e(str);
                        objA = Boolean.valueOf(boolE != null ? boolE.booleanValue() : false);
                    }
                } else if (appFunctionDataTypeMetadata instanceof AppFunctionBytesTypeMetadata) {
                    if (z || z2) {
                        objA = appFunctionDataB.f(str);
                    } else {
                        objA = appFunctionDataB.f(str);
                        if (objA == null) {
                            objA = new byte[0];
                        }
                    }
                } else if (appFunctionDataTypeMetadata instanceof AppFunctionStringTypeMetadata) {
                    str.getClass();
                    objA = appFunctionDataB.q(str);
                } else if (appFunctionDataTypeMetadata instanceof AppFunctionParcelableTypeMetadata) {
                    Class clsB = AppFunctionDataParameterExtractorKt.b(((AppFunctionParcelableTypeMetadata) appFunctionDataTypeMetadata).c);
                    str.getClass();
                    Bundle bundle = appFunctionDataB.c;
                    AppFunctionData appFunctionData2 = AppFunctionData.e;
                    Parcelable parcelable = (Parcelable) bundle.getParcelable(AppFunctionData.Companion.b(str), clsB);
                    AppFunctionDataSpec appFunctionDataSpec = appFunctionDataB.a;
                    if (appFunctionDataSpec != null) {
                        appFunctionDataSpec.i(str, clsB, false, parcelable);
                    }
                    objA = parcelable;
                } else if (appFunctionDataTypeMetadata instanceof AppFunctionObjectTypeMetadata) {
                    AppFunctionData appFunctionDataB2 = appFunctionDataB.b(str);
                    if (appFunctionDataB2 != null) {
                        String str2 = ((AppFunctionObjectTypeMetadata) appFunctionDataTypeMetadata).e;
                        if (str2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        objA = appFunctionDataB2.a(AppFunctionData.Companion.c(str2));
                    } else {
                        objA = null;
                    }
                } else if (appFunctionDataTypeMetadata instanceof AppFunctionArrayTypeMetadata) {
                    objA = AppFunctionDataParameterExtractorKt.a(appFunctionDataB, str, (AppFunctionArrayTypeMetadata) appFunctionDataTypeMetadata, z2, z);
                } else {
                    if (!(appFunctionDataTypeMetadata instanceof AppFunctionReferenceTypeMetadata)) {
                        throw new IllegalStateException("Unknown DataTypeMetadata: " + appFunctionDataTypeMetadata.getClass());
                    }
                    AppFunctionData appFunctionDataB3 = appFunctionDataB.b(str);
                    if (appFunctionDataB3 != null) {
                        String str3 = ((AppFunctionReferenceTypeMetadata) appFunctionDataTypeMetadata).c;
                        if (str3 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        objA = appFunctionDataB3.a(AppFunctionData.Companion.c(str3));
                    } else {
                        objA = null;
                    }
                }
                if (objA == null && z && !z2) {
                    Log.d("AppFunctions", "Parameter " + str + " is required");
                    throw new IllegalArgumentException(("Parameter " + str + " is required").toString());
                }
                mapBuilder.put(str, objA);
            } catch (IllegalArgumentException e) {
                Log.d("AppFunctions", "Parameter " + str + " should be the type of " + appFunctionDataTypeMetadata, e);
                String str4 = "Parameter " + str + " should be the type of " + appFunctionDataTypeMetadata;
                Bundle bundle2 = Bundle.EMPTY;
                bundle2.getClass();
                throw new AppFunctionInvalidArgumentException(str4, 1001, bundle2);
            }
        }
        return mapBuilder.b();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [androidx.appfunctions.service.AppFunctionServiceDelegate] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v12, types: [androidx.appfunctions.ExecuteAppFunctionRequest] */
    /* JADX WARN: Type inference failed for: r13v19, types: [androidx.appfunctions.ExecuteAppFunctionRequest] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v6, types: [androidx.appfunctions.ExecuteAppFunctionRequest] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final Object a(ExecuteAppFunctionRequest executeAppFunctionRequest, ContinuationImpl continuationImpl) {
        AppFunctionServiceDelegate$executeFunction$1 appFunctionServiceDelegate$executeFunction$1;
        Exception exc;
        CancellationException cancellationException;
        AppFunctionException appFunctionException;
        ?? r13;
        ?? r14;
        ?? r15;
        AggregatedAppFunctionInventory aggregatedAppFunctionInventory = this.b;
        if (continuationImpl instanceof AppFunctionServiceDelegate$executeFunction$1) {
            appFunctionServiceDelegate$executeFunction$1 = (AppFunctionServiceDelegate$executeFunction$1) continuationImpl;
            int i = appFunctionServiceDelegate$executeFunction$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                appFunctionServiceDelegate$executeFunction$1.l = i - Integer.MIN_VALUE;
            } else {
                appFunctionServiceDelegate$executeFunction$1 = new AppFunctionServiceDelegate$executeFunction$1(this, continuationImpl);
            }
        } else {
            appFunctionServiceDelegate$executeFunction$1 = new AppFunctionServiceDelegate$executeFunction$1(this, continuationImpl);
        }
        AppFunctionServiceDelegate$executeFunction$1 appFunctionServiceDelegate$executeFunction$2 = appFunctionServiceDelegate$executeFunction$1;
        Object objC = appFunctionServiceDelegate$executeFunction$2.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = appFunctionServiceDelegate$executeFunction$2.l;
        ?? r4 = 1;
        ?? r5 = 1;
        ?? r6 = 1;
        if (i2 == 0) {
            ResultKt.b(objC);
            try {
                Map<String, CompileTimeAppFunctionMetadata> a = aggregatedAppFunctionInventory.getA();
                String str = executeAppFunctionRequest.b;
                CompileTimeAppFunctionMetadata compileTimeAppFunctionMetadata = a.get(str);
                try {
                    if (compileTimeAppFunctionMetadata == null) {
                        Log.d("AppFunctions", str.concat(" is not available"));
                        throw new AppFunctionFunctionNotFoundException(str.concat(" is not available"));
                    }
                    AppFunctionSchemaMetadata appFunctionSchemaMetadata = compileTimeAppFunctionMetadata.c;
                    try {
                        if (!executeAppFunctionRequest.d && appFunctionSchemaMetadata != null) {
                            this.d.a(appFunctionSchemaMetadata);
                        }
                        MapBuilder mapBuilderB = b(executeAppFunctionRequest, compileTimeAppFunctionMetadata, null);
                        AppFunctionComponentsMetadata a2 = aggregatedAppFunctionInventory.getA();
                        appFunctionServiceDelegate$executeFunction$2.i = executeAppFunctionRequest;
                        appFunctionServiceDelegate$executeFunction$2.l = 1;
                        objC = c(executeAppFunctionRequest, compileTimeAppFunctionMetadata, a2, mapBuilderB, null, appFunctionServiceDelegate$executeFunction$2);
                        if (objC == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        executeAppFunctionRequest = executeAppFunctionRequest;
                    } catch (AppFunctionException e) {
                        appFunctionException = e;
                        r5 = executeAppFunctionRequest;
                        r15 = r5;
                        Log.d("AppFunctions", "Failed to invoke ".concat(r15.b), appFunctionException);
                        throw appFunctionException;
                    } catch (CancellationException e2) {
                        cancellationException = e2;
                        r6 = executeAppFunctionRequest;
                        r14 = r6;
                        Log.d("AppFunctions", "Invocation of " + r14.b + " was cancelled", cancellationException);
                        String message = cancellationException.getMessage();
                        Bundle bundle = Bundle.EMPTY;
                        bundle.getClass();
                        throw new AppFunctionCancelledException(message, 2001, bundle);
                    } catch (Exception e3) {
                        exc = e3;
                        r4 = executeAppFunctionRequest;
                        r13 = r4;
                        Log.d("AppFunctions", "Failed to invoke ".concat(r13.b), exc);
                        throw new AppFunctionAppUnknownException(exc.getMessage());
                    }
                } catch (AppFunctionException e4) {
                    appFunctionException = e4;
                } catch (CancellationException e5) {
                    cancellationException = e5;
                } catch (Exception e6) {
                    exc = e6;
                }
            } catch (AppFunctionException e7) {
                e = e7;
                appFunctionException = e;
                r15 = executeAppFunctionRequest;
            } catch (CancellationException e8) {
                e = e8;
                cancellationException = e;
                r14 = executeAppFunctionRequest;
                Log.d("AppFunctions", "Invocation of " + r14.b + " was cancelled", cancellationException);
                String message2 = cancellationException.getMessage();
                Bundle bundle2 = Bundle.EMPTY;
                bundle2.getClass();
                throw new AppFunctionCancelledException(message2, 2001, bundle2);
            } catch (Exception e9) {
                e = e9;
                exc = e;
                r13 = executeAppFunctionRequest;
                Log.d("AppFunctions", "Failed to invoke ".concat(r13.b), exc);
                throw new AppFunctionAppUnknownException(exc.getMessage());
            }
            Log.d("AppFunctions", "Failed to invoke ".concat(r15.b), appFunctionException);
            throw appFunctionException;
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        executeAppFunctionRequest = appFunctionServiceDelegate$executeFunction$2.i;
        try {
            ResultKt.b(objC);
            executeAppFunctionRequest = executeAppFunctionRequest;
        } catch (AppFunctionException e10) {
            e = e10;
            appFunctionException = e;
            r15 = executeAppFunctionRequest;
            Log.d("AppFunctions", "Failed to invoke ".concat(r15.b), appFunctionException);
            throw appFunctionException;
        } catch (CancellationException e11) {
            e = e11;
            cancellationException = e;
            r14 = executeAppFunctionRequest;
            Log.d("AppFunctions", "Invocation of " + r14.b + " was cancelled", cancellationException);
            String message3 = cancellationException.getMessage();
            Bundle bundle3 = Bundle.EMPTY;
            bundle3.getClass();
            throw new AppFunctionCancelledException(message3, 2001, bundle3);
        } catch (Exception e12) {
            e = e12;
            exc = e;
            r13 = executeAppFunctionRequest;
            Log.d("AppFunctions", "Failed to invoke ".concat(r13.b), exc);
            throw new AppFunctionAppUnknownException(exc.getMessage());
        }
        return (ExecuteAppFunctionResponse) objC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ExecuteAppFunctionRequest executeAppFunctionRequest, CompileTimeAppFunctionMetadata compileTimeAppFunctionMetadata, AppFunctionComponentsMetadata appFunctionComponentsMetadata, MapBuilder mapBuilder, Translator translator, ContinuationImpl continuationImpl) throws Throwable {
        AppFunctionServiceDelegate$unsafeInvokeFunction$1 appFunctionServiceDelegate$unsafeInvokeFunction$1;
        AppFunctionData appFunctionDataA;
        AppFunctionData appFunctionDataA2;
        if (continuationImpl instanceof AppFunctionServiceDelegate$unsafeInvokeFunction$1) {
            appFunctionServiceDelegate$unsafeInvokeFunction$1 = (AppFunctionServiceDelegate$unsafeInvokeFunction$1) continuationImpl;
            int i = appFunctionServiceDelegate$unsafeInvokeFunction$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                appFunctionServiceDelegate$unsafeInvokeFunction$1.n = i - Integer.MIN_VALUE;
            } else {
                appFunctionServiceDelegate$unsafeInvokeFunction$1 = new AppFunctionServiceDelegate$unsafeInvokeFunction$1(this, continuationImpl);
            }
        } else {
            appFunctionServiceDelegate$unsafeInvokeFunction$1 = new AppFunctionServiceDelegate$unsafeInvokeFunction$1(this, continuationImpl);
        }
        Object objF = appFunctionServiceDelegate$unsafeInvokeFunction$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = appFunctionServiceDelegate$unsafeInvokeFunction$1.n;
        if (i2 == 0) {
            ResultKt.b(objF);
            AppFunctionServiceDelegate$unsafeInvokeFunction$result$1 appFunctionServiceDelegate$unsafeInvokeFunction$result$1 = new AppFunctionServiceDelegate$unsafeInvokeFunction$result$1(this, executeAppFunctionRequest, mapBuilder, null);
            appFunctionServiceDelegate$unsafeInvokeFunction$1.i = compileTimeAppFunctionMetadata;
            appFunctionServiceDelegate$unsafeInvokeFunction$1.j = appFunctionComponentsMetadata;
            appFunctionServiceDelegate$unsafeInvokeFunction$1.k = translator;
            appFunctionServiceDelegate$unsafeInvokeFunction$1.n = 1;
            objF = BuildersKt.f(this.a, appFunctionServiceDelegate$unsafeInvokeFunction$result$1, appFunctionServiceDelegate$unsafeInvokeFunction$1);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            translator = appFunctionServiceDelegate$unsafeInvokeFunction$1.k;
            appFunctionComponentsMetadata = appFunctionServiceDelegate$unsafeInvokeFunction$1.j;
            compileTimeAppFunctionMetadata = appFunctionServiceDelegate$unsafeInvokeFunction$1.i;
            ResultKt.b(objF);
        }
        AppFunctionResponseMetadata appFunctionResponseMetadata = compileTimeAppFunctionMetadata.e;
        appFunctionResponseMetadata.getClass();
        appFunctionComponentsMetadata.getClass();
        AppFunctionDataTypeMetadata appFunctionDataTypeMetadata = appFunctionResponseMetadata.a;
        try {
            if (objF != null) {
                appFunctionDataA = AppFunctionResponseMetadataReturnValueBuilderKt.a(appFunctionDataTypeMetadata, objF, appFunctionResponseMetadata, appFunctionComponentsMetadata);
            } else {
                if (!appFunctionDataTypeMetadata.a) {
                    throw new IllegalStateException("Unexpected null for non-null return type");
                }
                appFunctionDataA = AppFunctionData.e;
            }
            if (translator != null && (appFunctionDataA2 = translator.a()) != null) {
                appFunctionDataA = appFunctionDataA2;
            }
            return new ExecuteAppFunctionResponse.Success(appFunctionDataA);
        } catch (Exception e) {
            Log.d("AppFunctions", "Something went wrong when building the return value", e);
            throw new AppFunctionAppUnknownException("Something went wrong when executing an app function");
        }
    }
}
