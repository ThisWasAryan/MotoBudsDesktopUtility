package com.motorola.otalib;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.main.LibCussm;
import com.motorola.otalib.main.checkUpdate.CheckRequestObj;
import com.motorola.otalib.main.checkUpdate.CheckUpdateHandler;
import com.motorola.otalib.platform.OTALogger;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.OTALibrary$checkForUpdate$1", f = "OTALibrary.kt", l = {93, 94}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class OTALibrary$checkForUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public CheckRequestObj j;
    public int k;
    public final /* synthetic */ OTALibrary l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTALibrary$checkForUpdate$1(OTALibrary oTALibrary, String str, Continuation continuation) {
        super(2, continuation);
        this.l = oTALibrary;
        this.m = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OTALibrary$checkForUpdate$1(this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OTALibrary$checkForUpdate$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CheckRequestObj checkRequestObj;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        Unit unit = Unit.a;
        String str = this.m;
        OTALibrary oTALibrary = this.l;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                CheckRequestObj checkRequestObjA = OTALibrary.a(oTALibrary, str);
                checkRequestObjA.getClass();
                if (checkRequestObjA.F()) {
                    if (OTALibrary.c(oTALibrary, checkRequestObjA)) {
                        LibCussm libCussm = oTALibrary.f;
                        this.j = checkRequestObjA;
                        this.k = 1;
                        Object objN = libCussm.n(this);
                        if (objN != coroutineSingletons) {
                            objN = unit;
                        }
                        if (objN != coroutineSingletons) {
                            checkRequestObj = checkRequestObjA;
                        }
                    }
                }
                String contextKey = checkRequestObjA.getContextKey();
                String str2 = "unknown";
                if (StringsKt.B(contextKey)) {
                    contextKey = "unknown";
                }
                String accsSerialNumber = checkRequestObjA.getAccsSerialNumber();
                if (!StringsKt.B(accsSerialNumber)) {
                    str2 = accsSerialNumber;
                }
                OTALibrary.b(oTALibrary, contextKey, str2, "Invalid check request ".concat(str));
                return unit;
            }
            if (i != 1) {
                if (i == 2) {
                    ResultKt.b(obj);
                    return unit;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            checkRequestObj = this.j;
            ResultKt.b(obj);
            CheckUpdateHandler checkUpdateHandler = oTALibrary.g;
            this.j = null;
            this.k = 2;
            return checkUpdateHandler.b(checkRequestObj, this) == coroutineSingletons ? coroutineSingletons : unit;
        } catch (Exception e) {
            String strE = OTALibrary.e();
            StringBuilder sbT = l.t("checkForUpdate failure [", Reflection.a(e.getClass()).j(), "]: ", e.getMessage(), " | raw JSON: ");
            sbT.append(str);
            OTALogger.b(com.motorola.otalib.cdsservice.utils.OTALogger.b(strE), sbT.toString());
            OTALibrary.b(oTALibrary, "", null, "Invalid check request");
            return unit;
        }
    }
}
