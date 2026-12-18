package com.motorola.otalib.cdsservice;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.platform.INetworkConnection;
import com.motorola.otalib.platform.OTALogger;
import com.motorola.otalib.platform.PlatformInputStream;
import com.motorola.otalib.platform.PlatformOutputStream;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.datetime.Clock;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/motorola/otalib/cdsservice/WebResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.cdsservice.WebService$performCall$2", f = "WebService.kt", l = {34}, m = "invokeSuspend", v = 1)
final class WebService$performCall$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WebResponse>, Object> {
    public Ref.ObjectRef j;
    public long k;
    public int l;
    public final /* synthetic */ WebService m;
    public final /* synthetic */ String n;
    public final /* synthetic */ Map o;
    public final /* synthetic */ String p;

    /* JADX INFO: renamed from: com.motorola.otalib.cdsservice.WebService$performCall$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/motorola/otalib/cdsservice/WebResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.otalib.cdsservice.WebService$performCall$2$1", f = "WebService.kt", l = {}, m = "invokeSuspend", v = 1)
    @SourceDebugExtension
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WebResponse>, Object> {
        public final /* synthetic */ Ref.ObjectRef j;
        public final /* synthetic */ WebService k;
        public final /* synthetic */ String l;
        public final /* synthetic */ Map m;
        public final /* synthetic */ String n;
        public final /* synthetic */ long o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef objectRef, WebService webService, String str, Map map, String str2, long j, Continuation continuation) {
            super(2, continuation);
            this.j = objectRef;
            this.k = webService;
            this.l = str;
            this.m = map;
            this.n = str2;
            this.o = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.j, this.k, this.l, this.m, this.n, this.o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x0152  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            PlatformInputStream platformInputStreamE;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            String str = this.l;
            str.getClass();
            OTALogger.a("AndroidNetworkClient", "Opening: " + str + " [POST]");
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            uRLConnectionOpenConnection.getClass();
            final HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            INetworkConnection iNetworkConnection = new INetworkConnection() { // from class: com.motorola.otalib.platform.AndroidNetworkClient$openConnection$1
                @Override // com.motorola.otalib.platform.INetworkConnection
                public final void a() {
                    httpURLConnection.disconnect();
                }

                @Override // com.motorola.otalib.platform.INetworkConnection
                public final PlatformInputStream b() {
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    if (errorStream != null) {
                        return new PlatformInputStream(errorStream);
                    }
                    return null;
                }

                @Override // com.motorola.otalib.platform.INetworkConnection
                public final void c(String str2, String str3) {
                    str2.getClass();
                    str3.getClass();
                    httpURLConnection.setRequestProperty(str2, str3);
                }

                @Override // com.motorola.otalib.platform.INetworkConnection
                public final PlatformOutputStream d() throws IOException {
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.getClass();
                    return new PlatformOutputStream(outputStream);
                }

                @Override // com.motorola.otalib.platform.INetworkConnection
                public final PlatformInputStream e() throws IOException {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    inputStream.getClass();
                    return new PlatformInputStream(inputStream);
                }

                @Override // com.motorola.otalib.platform.INetworkConnection
                public final int f() {
                    try {
                        return httpURLConnection.getResponseCode();
                    } catch (Exception unused) {
                        return -1;
                    }
                }
            };
            Ref.ObjectRef objectRef = this.j;
            objectRef.f = iNetworkConnection;
            OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), "Connection opened. timeoutMs=30000");
            Map map = this.m;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    INetworkConnection iNetworkConnection2 = (INetworkConnection) objectRef.f;
                    if (iNetworkConnection2 != null) {
                        iNetworkConnection2.c(str2, str3);
                    }
                    OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), l.l("Header set: ", str2, "=", str3));
                }
            }
            INetworkConnection iNetworkConnection3 = (INetworkConnection) objectRef.f;
            if (iNetworkConnection3 != null) {
                iNetworkConnection3.c("Content-Type", "application/json");
            }
            INetworkConnection iNetworkConnection4 = (INetworkConnection) objectRef.f;
            if (iNetworkConnection4 != null) {
                iNetworkConnection4.c("Accept", "application/json");
            }
            String str4 = this.n;
            String strA = null;
            WebService webService = this.k;
            if (str4 != null) {
                OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), wa.e(str4.length(), "Writing payload chars="));
                WebService.b(webService, "Payload", str4);
                INetworkConnection iNetworkConnection5 = (INetworkConnection) objectRef.f;
                PlatformOutputStream platformOutputStreamD = iNetworkConnection5 != null ? iNetworkConnection5.d() : null;
                if (platformOutputStreamD != null) {
                    platformOutputStreamD.a.write(StringsKt.s(str4));
                }
                if (platformOutputStreamD != null) {
                    platformOutputStreamD.a.close();
                }
                OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), "Payload stream closed");
            }
            OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), "Waiting for response code...");
            INetworkConnection iNetworkConnection6 = (INetworkConnection) objectRef.f;
            int iF = iNetworkConnection6 != null ? iNetworkConnection6.f() : 500;
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), "Response Code: " + iF + " (elapsed=" + (Clock.System.a().a() - this.o) + "ms)");
            Object obj2 = objectRef.f;
            try {
                if (iF >= 400) {
                    INetworkConnection iNetworkConnection7 = (INetworkConnection) obj2;
                    if (iNetworkConnection7 == null || (platformInputStreamE = iNetworkConnection7.b()) == null) {
                        INetworkConnection iNetworkConnection8 = (INetworkConnection) objectRef.f;
                        if (iNetworkConnection8 != null) {
                            platformInputStreamE = iNetworkConnection8.e();
                        } else {
                            platformInputStreamE = null;
                        }
                    }
                } else {
                    INetworkConnection iNetworkConnection9 = (INetworkConnection) obj2;
                    if (iNetworkConnection9 != null) {
                        platformInputStreamE = iNetworkConnection9.e();
                    } else {
                        platformInputStreamE = null;
                    }
                }
                if (platformInputStreamE != null) {
                    strA = WebService.a(webService, platformInputStreamE);
                }
            } catch (Exception e) {
                OTALogger.b(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), l.l("Failed to read response body: ", Reflection.a(e.getClass()).j(), ": ", e.getMessage()));
            }
            OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), wa.e(strA != null ? strA.length() : 0, "Response body length="));
            if (strA != null && !StringsKt.B(strA)) {
                WebService.b(webService, "Response", strA);
            }
            return new WebResponse(iF, strA);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebService$performCall$2(WebService webService, String str, Map map, String str2, Continuation continuation) {
        super(2, continuation);
        this.m = webService;
        this.n = str;
        this.o = map;
        this.p = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WebService$performCall$2(this.m, this.n, this.o, this.p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WebService$performCall$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00de A[PHI: r0 r1
  0x00de: PHI (r0v11 com.motorola.otalib.cdsservice.WebResponse) = (r0v9 com.motorola.otalib.cdsservice.WebResponse), (r0v16 com.motorola.otalib.cdsservice.WebResponse) binds: [B:34:0x00dc, B:38:0x0121] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r1v13 com.motorola.otalib.platform.INetworkConnection) = (r1v12 com.motorola.otalib.platform.INetworkConnection), (r1v20 com.motorola.otalib.platform.INetworkConnection) binds: [B:34:0x00dc, B:38:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref.ObjectRef objectRef;
        long j;
        long j2;
        Object objB;
        WebResponse webResponse;
        INetworkConnection iNetworkConnection;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.l;
        Ref.ObjectRef objectRef2 = 1;
        String str = this.n;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), "Initiating POST call to: " + str);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                long jA = Clock.System.a().a();
                try {
                    try {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(objectRef3, this.m, this.n, this.o, this.p, jA, null);
                        j = jA;
                        try {
                            this.j = objectRef3;
                            this.k = j;
                            this.l = 1;
                            objB = TimeoutKt.b(35000L, anonymousClass1, this);
                            if (objB == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            j2 = j;
                            objectRef = objectRef3;
                        } catch (TimeoutCancellationException unused) {
                            j2 = j;
                            objectRef = objectRef3;
                            OTALogger.b(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), "Web Service Timeout for " + str + " after " + (Clock.System.a().a() - j2) + "ms");
                            webResponse = new WebResponse(598, null);
                            OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), l.j("Disconnecting transport for ", str));
                            iNetworkConnection = (INetworkConnection) objectRef.f;
                            if (iNetworkConnection != null) {
                                iNetworkConnection.a();
                            }
                            return webResponse;
                        }
                    } catch (TimeoutCancellationException unused2) {
                        j = jA;
                    }
                } catch (Exception e) {
                    e = e;
                    objectRef = objectRef3;
                    OTALogger.b(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), "Web Service Failure: " + Reflection.a(e.getClass()).j() + ": " + e.getMessage());
                    webResponse = new WebResponse(500, null);
                    OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), l.j("Disconnecting transport for ", str));
                    iNetworkConnection = (INetworkConnection) objectRef.f;
                    if (iNetworkConnection != null) {
                        iNetworkConnection.a();
                    }
                    return webResponse;
                } catch (Throwable th) {
                    th = th;
                    objectRef2 = objectRef3;
                    OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), l.j("Disconnecting transport for ", str));
                    INetworkConnection iNetworkConnection2 = (INetworkConnection) objectRef2.f;
                    if (iNetworkConnection2 != null) {
                        iNetworkConnection2.a();
                    }
                    throw th;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = this.k;
                objectRef = this.j;
                try {
                    ResultKt.b(obj);
                    objB = obj;
                } catch (TimeoutCancellationException unused3) {
                    OTALogger.b(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), "Web Service Timeout for " + str + " after " + (Clock.System.a().a() - j2) + "ms");
                    webResponse = new WebResponse(598, null);
                    OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), l.j("Disconnecting transport for ", str));
                    iNetworkConnection = (INetworkConnection) objectRef.f;
                    if (iNetworkConnection != null) {
                        iNetworkConnection.a();
                    }
                    return webResponse;
                } catch (Exception e2) {
                    e = e2;
                    OTALogger.b(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), "Web Service Failure: " + Reflection.a(e.getClass()).j() + ": " + e.getMessage());
                    webResponse = new WebResponse(500, null);
                    OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), l.j("Disconnecting transport for ", str));
                    iNetworkConnection = (INetworkConnection) objectRef.f;
                    if (iNetworkConnection != null) {
                        iNetworkConnection.a();
                    }
                    return webResponse;
                }
            }
            WebResponse webResponse2 = (WebResponse) objB;
            OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), l.j("Disconnecting transport for ", str));
            INetworkConnection iNetworkConnection3 = (INetworkConnection) objectRef.f;
            if (iNetworkConnection3 != null) {
                iNetworkConnection3.a();
            }
            return webResponse2;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
