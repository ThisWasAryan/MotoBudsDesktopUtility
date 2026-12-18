package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class DiffUtil {
    public static final Comparator a = new AnonymousClass1();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.DiffUtil$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AnonymousClass1 implements Comparator<Snake> {
        @Override // java.util.Comparator
        public final int compare(Snake snake, Snake snake2) {
            Snake snake3 = snake;
            Snake snake4 = snake2;
            int i = snake3.a - snake4.a;
            return i == 0 ? snake3.b - snake4.b : i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class DiffResult {
        public final ArrayList a;
        public final int[] b;
        public final int[] c;
        public final Callback d;
        public final int e;
        public final int f;
        public final boolean g;

        public DiffResult(Callback callback, ArrayList arrayList, int[] iArr, int[] iArr2) {
            int i;
            int i2;
            this.a = arrayList;
            this.b = iArr;
            this.c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.d = callback;
            int iE = callback.e();
            this.e = iE;
            int iD = callback.d();
            this.f = iD;
            this.g = true;
            Snake snake = arrayList.isEmpty() ? null : (Snake) arrayList.get(0);
            if (snake == null || snake.a != 0 || snake.b != 0) {
                Snake snake2 = new Snake();
                snake2.a = 0;
                snake2.b = 0;
                snake2.d = false;
                snake2.c = 0;
                snake2.e = false;
                arrayList.add(0, snake2);
            }
            int size = arrayList.size() - 1;
            while (size >= 0) {
                Snake snake3 = (Snake) arrayList.get(size);
                int i3 = snake3.a;
                int i4 = snake3.c;
                int i5 = i3 + i4;
                int i6 = snake3.b + i4;
                if (this.g) {
                    while (iE > i5) {
                        if (iArr[iE - 1] == 0) {
                            a(iE, iD, size, false);
                        }
                        iE--;
                    }
                    while (iD > i6) {
                        if (iArr2[iD - 1] == 0) {
                            a(iE, iD, size, true);
                        }
                        iD--;
                    }
                }
                int i7 = 0;
                while (true) {
                    int i8 = snake3.c;
                    i = snake3.a;
                    i2 = snake3.b;
                    if (i7 < i8) {
                        int i9 = i + i7;
                        int i10 = i2 + i7;
                        int i11 = this.d.a(i9, i10) ? 1 : 2;
                        iArr[i9] = (i10 << 5) | i11;
                        iArr2[i10] = i11 | (i9 << 5);
                        i7++;
                    }
                }
                size--;
                iE = i;
                iD = i2;
            }
        }

        public static PostponedUpdate b(int i, ArrayList arrayList, boolean z) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                PostponedUpdate postponedUpdate = (PostponedUpdate) arrayList.get(size);
                if (postponedUpdate.a == i && postponedUpdate.c == z) {
                    arrayList.remove(size);
                    while (size < arrayList.size()) {
                        ((PostponedUpdate) arrayList.get(size)).b += z ? 1 : -1;
                        size++;
                    }
                    return postponedUpdate;
                }
                size--;
            }
            return null;
        }

        public final void a(int i, int i2, int i3, boolean z) {
            int i4;
            int i5;
            int i6;
            if (z) {
                i2--;
                i5 = i;
                i4 = i2;
            } else {
                i4 = i - 1;
                i5 = i4;
            }
            while (i3 >= 0) {
                Snake snake = (Snake) this.a.get(i3);
                int i7 = snake.a;
                int i8 = snake.c;
                int i9 = i7 + i8;
                int i10 = snake.b + i8;
                int[] iArr = this.b;
                int[] iArr2 = this.c;
                Callback callback = this.d;
                if (z) {
                    for (int i11 = i5 - 1; i11 >= i9; i11--) {
                        if (callback.b(i11, i4)) {
                            i6 = callback.a(i11, i4) ? 8 : 4;
                            iArr2[i4] = (i11 << 5) | 16;
                            iArr[i11] = (i4 << 5) | i6;
                            return;
                        }
                    }
                } else {
                    for (int i12 = i2 - 1; i12 >= i10; i12--) {
                        if (callback.b(i4, i12)) {
                            i6 = callback.a(i4, i12) ? 8 : 4;
                            int i13 = i - 1;
                            iArr[i13] = (i12 << 5) | 16;
                            iArr2[i12] = (i13 << 5) | i6;
                            return;
                        }
                    }
                }
                i5 = snake.a;
                i2 = snake.b;
                i3--;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class ItemCallback<T> {
        public abstract boolean a(Object obj, Object obj2);

        public abstract boolean b(Object obj, Object obj2);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class PostponedUpdate {
        public final int a;
        public int b;
        public final boolean c;

        public PostponedUpdate(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Range {
        public int a;
        public int b;
        public int c;
        public int d;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Snake {
        public int a;
        public int b;
        public int c;
        public boolean d;
        public boolean e;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Callback {
        public abstract boolean a(int i, int i2);

        public abstract boolean b(int i, int i2);

        public abstract int d();

        public abstract int e();

        public void c(int i, int i2) {
        }
    }
}
