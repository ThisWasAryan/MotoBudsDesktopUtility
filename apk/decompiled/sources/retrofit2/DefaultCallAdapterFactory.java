package retrofit2;

import okhttp3.Request;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
final class DefaultCallAdapterFactory extends CallAdapter.Factory {

    /* JADX INFO: renamed from: retrofit2.DefaultCallAdapterFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements CallAdapter<Object, Call<?>> {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ExecutorCallbackCall<T> implements Call<T> {
        public final Call f;

        /* JADX INFO: renamed from: retrofit2.DefaultCallAdapterFactory$ExecutorCallbackCall$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 implements Callback<Object> {
            @Override // retrofit2.Callback
            public final void a(Call call, Throwable th) {
                throw null;
            }

            @Override // retrofit2.Callback
            public final void b(Call call, Response response) {
                throw null;
            }
        }

        public ExecutorCallbackCall(Call call) {
            this.f = call;
        }

        @Override // retrofit2.Call
        public final void cancel() {
            this.f.cancel();
        }

        @Override // retrofit2.Call
        public final Call clone() {
            return new ExecutorCallbackCall(this.f.clone());
        }

        @Override // retrofit2.Call
        public final Request e() {
            return this.f.e();
        }
    }
}
