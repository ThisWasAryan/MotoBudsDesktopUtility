package io.ktor.http.content;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import io.ktor.http.HeaderValue;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.content.PartData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lio/ktor/http/content/PartData;", "", "FormItem", "FileItem", "BinaryItem", "BinaryChannelItem", "Lio/ktor/http/content/PartData$BinaryChannelItem;", "Lio/ktor/http/content/PartData$BinaryItem;", "Lio/ktor/http/content/PartData$FileItem;", "Lio/ktor/http/content/PartData$FormItem;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class PartData {
    public final Function0 a;
    public final Headers b;
    public final Function1 c;
    public final Lazy d;
    public final Lazy e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/PartData$BinaryChannelItem;", "Lio/ktor/http/content/PartData;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class BinaryChannelItem extends PartData {

        /* JADX INFO: renamed from: io.ktor.http.content.PartData$BinaryChannelItem$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "io.ktor.http.content.PartData$BinaryChannelItem$2", f = "Multipart.kt", l = {}, m = "invokeSuspend", v = 1)
        final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new AnonymousClass2(1, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((Continuation) obj);
                Unit unit = Unit.a;
                anonymousClass2.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                ResultKt.b(obj);
                return Unit.a;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/PartData$BinaryItem;", "Lio/ktor/http/content/PartData;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class BinaryItem extends PartData {

        /* JADX INFO: renamed from: io.ktor.http.content.PartData$BinaryItem$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "io.ktor.http.content.PartData$BinaryItem$1", f = "Multipart.kt", l = {}, m = "invokeSuspend", v = 1)
        final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new AnonymousClass1(1, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((Continuation) obj);
                Unit unit = Unit.a;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                ResultKt.b(obj);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: io.ktor.http.content.PartData$BinaryItem$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "io.ktor.http.content.PartData$BinaryItem$2", f = "Multipart.kt", l = {}, m = "invokeSuspend", v = 1)
        final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new AnonymousClass2(1, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((Continuation) obj);
                Unit unit = Unit.a;
                anonymousClass2.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                ResultKt.b(obj);
                return Unit.a;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/PartData$FileItem;", "Lio/ktor/http/content/PartData;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class FileItem extends PartData {

        /* JADX INFO: renamed from: io.ktor.http.content.PartData$FileItem$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "io.ktor.http.content.PartData$FileItem$1", f = "Multipart.kt", l = {}, m = "invokeSuspend", v = 1)
        final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new AnonymousClass1(1, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((Continuation) obj);
                Unit unit = Unit.a;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                ResultKt.b(obj);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: io.ktor.http.content.PartData$FileItem$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "io.ktor.http.content.PartData$FileItem$2", f = "Multipart.kt", l = {}, m = "invokeSuspend", v = 1)
        final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new AnonymousClass2(1, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((Continuation) obj);
                Unit unit = Unit.a;
                anonymousClass2.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                ResultKt.b(obj);
                return Unit.a;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/PartData$FormItem;", "Lio/ktor/http/content/PartData;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class FormItem extends PartData {

        /* JADX INFO: renamed from: io.ktor.http.content.PartData$FormItem$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "io.ktor.http.content.PartData$FormItem$1", f = "Multipart.kt", l = {}, m = "invokeSuspend", v = 1)
        final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new AnonymousClass1(1, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((Continuation) obj);
                Unit unit = Unit.a;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                ResultKt.b(obj);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: io.ktor.http.content.PartData$FormItem$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "io.ktor.http.content.PartData$FormItem$2", f = "Multipart.kt", l = {}, m = "invokeSuspend", v = 1)
        final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new AnonymousClass2(1, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((Continuation) obj);
                Unit unit = Unit.a;
                anonymousClass2.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                ResultKt.b(obj);
                return Unit.a;
            }
        }
    }

    public PartData(Function0 function0, Headers headers, Function1 function1) {
        this.a = function0;
        this.b = headers;
        this.c = function1;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.g;
        final int i = 0;
        this.d = LazyKt.a(lazyThreadSafetyMode, new Function0(this) { // from class: fb
            public final /* synthetic */ PartData g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = i;
                PartData partData = this.g;
                switch (i2) {
                    case 0:
                        String strC = partData.b.c("Content-Disposition");
                        if (strC == null) {
                            return null;
                        }
                        int i3 = ContentDisposition.c;
                        HeaderValue headerValue = (HeaderValue) CollectionsKt.E(HttpHeaderValueParserKt.a(strC));
                        return new ContentDisposition(headerValue.a, headerValue.b);
                    default:
                        String strC2 = partData.b.c("Content-Type");
                        if (strC2 == null) {
                            return null;
                        }
                        ContentType contentType = ContentType.e;
                        return ContentType.Companion.a(strC2);
                }
            }
        });
        final int i2 = 1;
        this.e = LazyKt.a(lazyThreadSafetyMode, new Function0(this) { // from class: fb
            public final /* synthetic */ PartData g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                PartData partData = this.g;
                switch (i3) {
                    case 0:
                        String strC = partData.b.c("Content-Disposition");
                        if (strC == null) {
                            return null;
                        }
                        int i4 = ContentDisposition.c;
                        HeaderValue headerValue = (HeaderValue) CollectionsKt.E(HttpHeaderValueParserKt.a(strC));
                        return new ContentDisposition(headerValue.a, headerValue.b);
                    default:
                        String strC2 = partData.b.c("Content-Type");
                        if (strC2 == null) {
                            return null;
                        }
                        ContentType contentType = ContentType.e;
                        return ContentType.Companion.a(strC2);
                }
            }
        });
    }
}
