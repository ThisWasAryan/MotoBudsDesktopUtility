package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.c;
import defpackage.h9;
import defpackage.j;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.http.BadContentTypeFormatException;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.cio.CIOMultipartDataBase;
import io.ktor.http.content.MultiPartData;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteChannelUtilsKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelKt;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.WriterJob;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.io.Source;
import kotlinx.io.Utf8Kt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "<destruct>"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2", f = "DefaultTransform.kt", l = {75, 79, 79, 84, 84, 88, 95, 121, 126, 142}, m = "invokeSuspend", v = 1)
final class DefaultTransformKt$defaultTransformers$2 extends SuspendLambda implements Function3<PipelineContext<HttpResponseContainer, HttpClientCall>, HttpResponseContainer, Continuation<? super Unit>, Object> {
    public TypeInfo j;
    public PipelineContext k;
    public TypeInfo l;
    public int m;
    public /* synthetic */ PipelineContext n;
    public /* synthetic */ HttpResponseContainer o;
    public final /* synthetic */ HttpClient p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTransformKt$defaultTransformers$2(HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.p = httpClient;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        DefaultTransformKt$defaultTransformers$2 defaultTransformKt$defaultTransformers$2 = new DefaultTransformKt$defaultTransformers$2(this.p, (Continuation) obj3);
        defaultTransformKt$defaultTransformers$2.n = (PipelineContext) obj;
        defaultTransformKt$defaultTransformers$2.o = (HttpResponseContainer) obj2;
        return defaultTransformKt$defaultTransformers$2.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x011b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0190  */
    /* JADX WARN: Code duplicated, block: B:93:0x02db  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e5  */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x02e5, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws BadContentTypeFormatException {
        TypeInfo typeInfo;
        Object objY;
        TypeInfo typeInfo2;
        PipelineContext pipelineContext;
        TypeInfo typeInfo3;
        Object objD;
        Object objY2;
        TypeInfo typeInfo4;
        PipelineContext pipelineContext2;
        Object objF;
        Object objF2;
        Object objF3;
        PipelineContext pipelineContext3 = this.n;
        HttpResponseContainer httpResponseContainer = this.o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.m;
        Unit unit = Unit.a;
        HttpResponseContainer httpResponseContainer2 = null;
        switch (i) {
            case 0:
                ResultKt.b(obj);
                typeInfo = httpResponseContainer.a;
                Object obj2 = httpResponseContainer.b;
                if (obj2 instanceof ByteReadChannel) {
                    Object obj3 = pipelineContext3.f;
                    HttpResponse httpResponseE = ((HttpClientCall) obj3).e();
                    KClass kClass = typeInfo.a;
                    if (kClass.equals(Reflection.a(Unit.class))) {
                        ByteReadChannelKt.a((ByteReadChannel) obj2);
                        HttpResponseContainer httpResponseContainer3 = new HttpResponseContainer(typeInfo, unit);
                        this.n = pipelineContext3;
                        this.o = null;
                        this.j = typeInfo;
                        this.m = 1;
                        Object objF4 = pipelineContext3.f(httpResponseContainer3, this);
                        if (objF4 != coroutineSingletons) {
                            obj = objF4;
                            typeInfo3 = typeInfo;
                            httpResponseContainer2 = (HttpResponseContainer) obj;
                            typeInfo = typeInfo3;
                            if (httpResponseContainer2 != null) {
                                DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                            }
                        }
                    } else if (kClass.equals(Reflection.a(Integer.TYPE))) {
                        this.n = pipelineContext3;
                        this.o = null;
                        this.j = typeInfo;
                        this.k = pipelineContext3;
                        this.l = typeInfo;
                        this.m = 2;
                        objY2 = ByteReadChannelOperationsKt.y((ByteReadChannel) obj2, this);
                        if (objY2 != coroutineSingletons) {
                            typeInfo4 = typeInfo;
                            pipelineContext2 = pipelineContext3;
                            Source source = (Source) objY2;
                            source.getClass();
                            HttpResponseContainer httpResponseContainer4 = new HttpResponseContainer(typeInfo4, new Integer(Integer.parseInt(Utf8Kt.c(source))));
                            this.n = pipelineContext3;
                            this.o = null;
                            this.j = typeInfo;
                            this.k = null;
                            this.l = null;
                            this.m = 3;
                            objF = pipelineContext2.f(httpResponseContainer4, this);
                            if (objF != coroutineSingletons) {
                                TypeInfo typeInfo5 = typeInfo;
                                obj = objF;
                                typeInfo3 = typeInfo5;
                                httpResponseContainer2 = (HttpResponseContainer) obj;
                                typeInfo = typeInfo3;
                                if (httpResponseContainer2 != null) {
                                    DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                                }
                            }
                        }
                    } else if (kClass.equals(Reflection.a(Source.class)) || kClass.equals(Reflection.a(Source.class))) {
                        this.n = pipelineContext3;
                        this.o = null;
                        this.j = typeInfo;
                        this.k = pipelineContext3;
                        this.l = typeInfo;
                        this.m = 4;
                        objY = ByteReadChannelOperationsKt.y((ByteReadChannel) obj2, this);
                        if (objY != coroutineSingletons) {
                            typeInfo2 = typeInfo;
                            pipelineContext = pipelineContext3;
                            HttpResponseContainer httpResponseContainer5 = new HttpResponseContainer(typeInfo2, objY);
                            this.n = pipelineContext3;
                            this.o = null;
                            this.j = typeInfo;
                            this.k = null;
                            this.l = null;
                            this.m = 5;
                            objF2 = pipelineContext.f(httpResponseContainer5, this);
                            if (objF2 != coroutineSingletons) {
                                TypeInfo typeInfo6 = typeInfo;
                                obj = objF2;
                                typeInfo3 = typeInfo6;
                                httpResponseContainer2 = (HttpResponseContainer) obj;
                                typeInfo = typeInfo3;
                                if (httpResponseContainer2 != null) {
                                    DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                                }
                            }
                        }
                    } else if (kClass.equals(Reflection.a(byte[].class))) {
                        this.n = pipelineContext3;
                        this.o = null;
                        this.j = typeInfo;
                        this.m = 6;
                        objD = ByteReadChannelOperationsKt.D((ByteReadChannel) obj2, this);
                        if (objD != coroutineSingletons) {
                            byte[] bArr = (byte[]) objD;
                            UtilsKt.a(HttpMessagePropertiesKt.b(((HttpClientCall) pipelineContext3.f).e()), bArr.length, ((HttpClientCall) pipelineContext3.f).d().getF());
                            HttpResponseContainer httpResponseContainer6 = new HttpResponseContainer(typeInfo, bArr);
                            this.n = pipelineContext3;
                            this.o = null;
                            this.j = typeInfo;
                            this.k = null;
                            this.m = 7;
                            objF3 = pipelineContext3.f(httpResponseContainer6, this);
                            if (objF3 != coroutineSingletons) {
                                TypeInfo typeInfo7 = typeInfo;
                                obj = objF3;
                                typeInfo3 = typeInfo7;
                                httpResponseContainer2 = (HttpResponseContainer) obj;
                                typeInfo = typeInfo3;
                                if (httpResponseContainer2 != null) {
                                    DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                                }
                            }
                        }
                    } else if (kClass.equals(Reflection.a(ByteReadChannel.class))) {
                        JobImpl jobImpl = new JobImpl(JobKt.g(httpResponseE.getM()));
                        WriterJob writerJobK = ByteWriteChannelOperationsKt.k(pipelineContext3, this.p.h, new DefaultTransformKt$defaultTransformers$2$result$channel$1(obj2, httpResponseE, null), 2);
                        ((JobSupport) writerJobK.b).L0(new c(17, jobImpl));
                        ByteChannelUtilsKt.a((ByteReadChannel) obj2, writerJobK);
                        HttpResponseContainer httpResponseContainer7 = new HttpResponseContainer(typeInfo, writerJobK.a);
                        this.n = pipelineContext3;
                        this.o = null;
                        this.j = typeInfo;
                        this.k = null;
                        this.l = null;
                        this.m = 8;
                        Object objF5 = pipelineContext3.f(httpResponseContainer7, this);
                        if (objF5 != coroutineSingletons) {
                            obj = objF5;
                            typeInfo3 = typeInfo;
                            httpResponseContainer2 = (HttpResponseContainer) obj;
                            typeInfo = typeInfo3;
                            if (httpResponseContainer2 != null) {
                                DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                            }
                        }
                    } else if (kClass.equals(Reflection.a(HttpStatusCode.class))) {
                        ByteReadChannelKt.a((ByteReadChannel) obj2);
                        HttpResponseContainer httpResponseContainer8 = new HttpResponseContainer(typeInfo, httpResponseE.getH());
                        this.n = pipelineContext3;
                        this.o = null;
                        this.j = typeInfo;
                        this.m = 9;
                        Object objF6 = pipelineContext3.f(httpResponseContainer8, this);
                        if (objF6 != coroutineSingletons) {
                            obj = objF6;
                            typeInfo3 = typeInfo;
                            httpResponseContainer2 = (HttpResponseContainer) obj;
                            typeInfo = typeInfo3;
                            if (httpResponseContainer2 != null) {
                                DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                            }
                        }
                    } else if (kClass.equals(Reflection.a(MultiPartData.class))) {
                        HttpClientCall httpClientCall = (HttpClientCall) obj3;
                        String strC = httpClientCall.e().getJ().c("Content-Type");
                        if (strC == null) {
                            j.m("No content type provided for multipart");
                            return null;
                        }
                        ContentType contentType = ContentType.e;
                        ContentType contentTypeA = ContentType.Companion.a(strC);
                        if (!contentTypeA.b(ContentType.MultiPart.a)) {
                            h9.t(contentTypeA, "Expected multipart/form-data, got ");
                            return null;
                        }
                        String strC2 = httpClientCall.e().getJ().c("Content-Length");
                        HttpResponseContainer httpResponseContainer9 = new HttpResponseContainer(typeInfo, new CIOMultipartDataBase(pipelineContext3.getM(), (ByteReadChannel) obj2, strC, strC2 != null ? new Long(Long.parseLong(strC2)) : null));
                        this.n = pipelineContext3;
                        this.o = null;
                        this.j = typeInfo;
                        this.k = null;
                        this.l = null;
                        this.m = 10;
                        Object objF7 = pipelineContext3.f(httpResponseContainer9, this);
                        if (objF7 != coroutineSingletons) {
                            obj = objF7;
                            typeInfo3 = typeInfo;
                            httpResponseContainer2 = (HttpResponseContainer) obj;
                            typeInfo = typeInfo3;
                            if (httpResponseContainer2 != null) {
                                DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                            }
                        }
                    } else if (httpResponseContainer2 != null) {
                        DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                    }
                    return coroutineSingletons;
                }
                return unit;
            case 1:
                typeInfo3 = this.j;
                ResultKt.b(obj);
                httpResponseContainer2 = (HttpResponseContainer) obj;
                typeInfo = typeInfo3;
                if (httpResponseContainer2 != null) {
                    DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                }
                return unit;
            case 2:
                TypeInfo typeInfo8 = this.l;
                PipelineContext pipelineContext4 = this.k;
                TypeInfo typeInfo9 = this.j;
                ResultKt.b(obj);
                objY2 = obj;
                typeInfo = typeInfo9;
                pipelineContext2 = pipelineContext4;
                typeInfo4 = typeInfo8;
                Source source2 = (Source) objY2;
                source2.getClass();
                HttpResponseContainer httpResponseContainer10 = new HttpResponseContainer(typeInfo4, new Integer(Integer.parseInt(Utf8Kt.c(source2))));
                this.n = pipelineContext3;
                this.o = null;
                this.j = typeInfo;
                this.k = null;
                this.l = null;
                this.m = 3;
                objF = pipelineContext2.f(httpResponseContainer10, this);
                if (objF != coroutineSingletons) {
                    TypeInfo typeInfo10 = typeInfo;
                    obj = objF;
                    typeInfo3 = typeInfo10;
                    httpResponseContainer2 = (HttpResponseContainer) obj;
                    typeInfo = typeInfo3;
                    if (httpResponseContainer2 != null) {
                        DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                    }
                    return unit;
                }
                return coroutineSingletons;
            case 3:
                typeInfo3 = this.j;
                ResultKt.b(obj);
                httpResponseContainer2 = (HttpResponseContainer) obj;
                typeInfo = typeInfo3;
                if (httpResponseContainer2 != null) {
                    DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                }
                return unit;
            case 4:
                TypeInfo typeInfo11 = this.l;
                PipelineContext pipelineContext5 = this.k;
                TypeInfo typeInfo12 = this.j;
                ResultKt.b(obj);
                objY = obj;
                typeInfo = typeInfo12;
                pipelineContext = pipelineContext5;
                typeInfo2 = typeInfo11;
                HttpResponseContainer httpResponseContainer11 = new HttpResponseContainer(typeInfo2, objY);
                this.n = pipelineContext3;
                this.o = null;
                this.j = typeInfo;
                this.k = null;
                this.l = null;
                this.m = 5;
                objF2 = pipelineContext.f(httpResponseContainer11, this);
                if (objF2 != coroutineSingletons) {
                    TypeInfo typeInfo13 = typeInfo;
                    obj = objF2;
                    typeInfo3 = typeInfo13;
                    httpResponseContainer2 = (HttpResponseContainer) obj;
                    typeInfo = typeInfo3;
                    if (httpResponseContainer2 != null) {
                        DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                    }
                    return unit;
                }
                return coroutineSingletons;
            case 5:
                typeInfo3 = this.j;
                ResultKt.b(obj);
                httpResponseContainer2 = (HttpResponseContainer) obj;
                typeInfo = typeInfo3;
                if (httpResponseContainer2 != null) {
                    DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                }
                return unit;
            case 6:
                TypeInfo typeInfo14 = this.j;
                ResultKt.b(obj);
                objD = obj;
                typeInfo = typeInfo14;
                byte[] bArr2 = (byte[]) objD;
                UtilsKt.a(HttpMessagePropertiesKt.b(((HttpClientCall) pipelineContext3.f).e()), bArr2.length, ((HttpClientCall) pipelineContext3.f).d().getF());
                HttpResponseContainer httpResponseContainer12 = new HttpResponseContainer(typeInfo, bArr2);
                this.n = pipelineContext3;
                this.o = null;
                this.j = typeInfo;
                this.k = null;
                this.m = 7;
                objF3 = pipelineContext3.f(httpResponseContainer12, this);
                if (objF3 != coroutineSingletons) {
                    TypeInfo typeInfo15 = typeInfo;
                    obj = objF3;
                    typeInfo3 = typeInfo15;
                    httpResponseContainer2 = (HttpResponseContainer) obj;
                    typeInfo = typeInfo3;
                    if (httpResponseContainer2 != null) {
                        DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                    }
                    return unit;
                }
                return coroutineSingletons;
            case 7:
                typeInfo3 = this.j;
                ResultKt.b(obj);
                httpResponseContainer2 = (HttpResponseContainer) obj;
                typeInfo = typeInfo3;
                if (httpResponseContainer2 != null) {
                    DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                }
                return unit;
            case 8:
                typeInfo3 = this.j;
                ResultKt.b(obj);
                httpResponseContainer2 = (HttpResponseContainer) obj;
                typeInfo = typeInfo3;
                if (httpResponseContainer2 != null) {
                    DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                }
                return unit;
            case 9:
                typeInfo3 = this.j;
                ResultKt.b(obj);
                httpResponseContainer2 = (HttpResponseContainer) obj;
                typeInfo = typeInfo3;
                if (httpResponseContainer2 != null) {
                    DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                }
                return unit;
            case 10:
                typeInfo3 = this.j;
                ResultKt.b(obj);
                httpResponseContainer2 = (HttpResponseContainer) obj;
                typeInfo = typeInfo3;
                if (httpResponseContainer2 != null) {
                    DefaultTransformKt.a.j("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext3.f).d().getG() + " to " + typeInfo.a);
                }
                return unit;
            default:
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
