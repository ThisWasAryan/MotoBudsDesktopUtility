package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class BatchingListUpdateCallback implements ListUpdateCallback {
    public final ListUpdateCallback f;
    public int g = 0;
    public int h = -1;
    public int i = -1;
    public Object j = null;

    public BatchingListUpdateCallback(ListUpdateCallback listUpdateCallback) {
        this.f = listUpdateCallback;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void a(int i, int i2) {
        e();
        this.f.a(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void b(int i, int i2) {
        int i3;
        if (this.g == 1 && i >= (i3 = this.h)) {
            int i4 = this.i;
            if (i <= i3 + i4) {
                this.i = i4 + i2;
                this.h = Math.min(i, i3);
                return;
            }
        }
        e();
        this.h = i;
        this.i = i2;
        this.g = 1;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void c(int i, int i2) {
        int i3;
        if (this.g == 2 && (i3 = this.h) >= i && i3 <= i + i2) {
            this.i += i2;
            this.h = i;
        } else {
            e();
            this.h = i;
            this.i = i2;
            this.g = 2;
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void d(int i, int i2, Object obj) {
        int i3;
        int i4;
        int i5;
        if (this.g == 3 && i <= (i4 = this.i + (i3 = this.h)) && (i5 = i + i2) >= i3 && this.j == obj) {
            this.h = Math.min(i, i3);
            this.i = Math.max(i4, i5) - this.h;
            return;
        }
        e();
        this.h = i;
        this.i = i2;
        this.j = obj;
        this.g = 3;
    }

    public final void e() {
        int i = this.g;
        if (i == 0) {
            return;
        }
        ListUpdateCallback listUpdateCallback = this.f;
        if (i == 1) {
            listUpdateCallback.b(this.h, this.i);
        } else if (i == 2) {
            listUpdateCallback.c(this.h, this.i);
        } else if (i == 3) {
            listUpdateCallback.d(this.h, this.i, this.j);
        }
        this.j = null;
        this.g = 0;
    }
}
