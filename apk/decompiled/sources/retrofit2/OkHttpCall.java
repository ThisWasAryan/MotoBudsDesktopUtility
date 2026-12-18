package retrofit2;

import defpackage.j;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.RealBufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
final class OkHttpCall<T> implements Call<T> {
    public Throwable f;

    /* JADX INFO: renamed from: retrofit2.OkHttpCall$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements okhttp3.Callback {
        @Override // okhttp3.Callback
        public final void b(okhttp3.Call call, okhttp3.Response response) {
            try {
                throw null;
            } catch (Throwable th) {
                Utils.b(th);
                try {
                    throw null;
                } catch (Throwable th2) {
                    Utils.b(th2);
                    th2.printStackTrace();
                }
            }
        }

        @Override // okhttp3.Callback
        public final void c(okhttp3.Call call, IOException iOException) {
            try {
                throw null;
            } catch (Throwable th) {
                Utils.b(th);
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ExceptionCatchingResponseBody extends ResponseBody {
        public final ResponseBody g;
        public final RealBufferedSource h;
        public IOException i;

        public ExceptionCatchingResponseBody(ResponseBody responseBody) {
            this.g = responseBody;
            this.h = new RealBufferedSource(new ForwardingSource(responseBody.I1()) { // from class: retrofit2.OkHttpCall.ExceptionCatchingResponseBody.1
                @Override // okio.ForwardingSource, okio.Source
                public final long p1(Buffer buffer, long j) throws IOException {
                    try {
                        return super.p1(buffer, j);
                    } catch (IOException e) {
                        ExceptionCatchingResponseBody.this.i = e;
                        throw e;
                    }
                }
            });
        }

        @Override // okhttp3.ResponseBody
        public final BufferedSource I1() {
            return this.h;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: a */
        public final long getH() {
            return this.g.getH();
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: c */
        public final MediaType getG() {
            return this.g.getG();
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.g.close();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class NoContentResponseBody extends ResponseBody {
        public final MediaType g;
        public final long h;

        public NoContentResponseBody(MediaType mediaType, long j) {
            this.g = mediaType;
            this.h = j;
        }

        @Override // okhttp3.ResponseBody
        public final BufferedSource I1() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: a */
        public final long getH() {
            return this.h;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: c */
        public final MediaType getG() {
            return this.g;
        }
    }

    public final okhttp3.Call a() throws IOException {
        Throwable th = this.f;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            throw null;
        } catch (IOException | Error | RuntimeException e) {
            Utils.b(e);
            this.f = e;
            throw e;
        }
    }

    public final Response b(okhttp3.Response response) throws IOException {
        ResponseBody responseBody = response.l;
        okhttp3.Response.Builder builderA = response.a();
        builderA.g = new NoContentResponseBody(responseBody.getG(), responseBody.getH());
        okhttp3.Response responseA = builderA.a();
        boolean z = responseA.u;
        int i = responseA.i;
        if (i < 200 || i >= 300) {
            try {
                responseBody.I1().u1(new Buffer());
                responseBody.getG();
                responseBody.getH();
                if (z) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                Response response2 = new Response(responseA, null);
                responseBody.close();
                return response2;
            } catch (Throwable th) {
                responseBody.close();
                throw th;
            }
        }
        if (i == 204 || i == 205) {
            responseBody.close();
            if (z) {
                return new Response(responseA, null);
            }
            j.x("rawResponse must be successful response");
            return null;
        }
        ExceptionCatchingResponseBody exceptionCatchingResponseBody = new ExceptionCatchingResponseBody(responseBody);
        try {
            throw null;
        } catch (RuntimeException e) {
            IOException iOException = exceptionCatchingResponseBody.i;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    @Override // retrofit2.Call
    public final void cancel() {
        synchronized (this) {
        }
    }

    public final Object clone() {
        throw null;
    }

    @Override // retrofit2.Call
    public final synchronized Request e() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return a().getG();
    }

    @Override // retrofit2.Call
    public final Call clone() {
        throw null;
    }
}
