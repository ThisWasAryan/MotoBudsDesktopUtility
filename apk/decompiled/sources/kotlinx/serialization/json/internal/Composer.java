package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0010\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/Composer;", "", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public class Composer {
    public final InternalJsonWriter a;
    public boolean b = true;

    public Composer(InternalJsonWriter internalJsonWriter) {
        this.a = internalJsonWriter;
    }

    public void a() {
        this.b = true;
    }

    public void b() {
        this.b = false;
    }

    public void c() {
        this.b = false;
    }

    public void d(byte b) {
        this.a.writeLong(b);
    }

    public final void e(char c) {
        this.a.a(c);
    }

    public void f(int i) {
        this.a.writeLong(i);
    }

    public void g(long j) {
        this.a.writeLong(j);
    }

    public void h(short s) {
        this.a.writeLong(s);
    }

    public void i(String str) {
        str.getClass();
        this.a.b(str);
    }

    public void j() {
    }

    public void k() {
    }
}
