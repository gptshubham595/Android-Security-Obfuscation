package y0;

import java.util.Arrays;
import v3.n;
import x0.v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private int f6114a;

    /* renamed from: b, reason: collision with root package name */
    private long[] f6115b = new long[2];

    private final long[] i(int i5) {
        long[] jArr = this.f6115b;
        long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i5, jArr.length * 2));
        n.d(jArrCopyOf, "copyOf(...)");
        this.f6115b = jArrCopyOf;
        return jArrCopyOf;
    }

    public final boolean a(long j5) {
        if (c(j5)) {
            return false;
        }
        j(this.f6114a, j5);
        return true;
    }

    public final void b() {
        this.f6114a = 0;
    }

    public final boolean c(long j5) {
        int i5 = this.f6114a;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f6115b[i6] == j5) {
                return true;
            }
        }
        return false;
    }

    public final long d(int i5) {
        return v.a(this.f6115b[i5]);
    }

    public final int e() {
        return this.f6114a;
    }

    public final boolean f() {
        return this.f6114a == 0;
    }

    public final boolean g(long j5) {
        int i5 = this.f6114a;
        int i6 = 0;
        while (i6 < i5) {
            if (j5 == this.f6115b[i6]) {
                int i7 = this.f6114a - 1;
                while (i6 < i7) {
                    long[] jArr = this.f6115b;
                    int i8 = i6 + 1;
                    jArr[i6] = jArr[i8];
                    i6 = i8;
                }
                this.f6114a--;
                return true;
            }
            i6++;
        }
        return false;
    }

    public final boolean h(int i5) {
        int i6 = this.f6114a;
        if (i5 >= i6) {
            return false;
        }
        int i7 = i6 - 1;
        while (i5 < i7) {
            long[] jArr = this.f6115b;
            int i8 = i5 + 1;
            jArr[i5] = jArr[i8];
            i5 = i8;
        }
        this.f6114a--;
        return true;
    }

    public final void j(int i5, long j5) {
        long[] jArrI = this.f6115b;
        if (i5 >= jArrI.length) {
            jArrI = i(i5 + 1);
        }
        jArrI[i5] = j5;
        if (i5 >= this.f6114a) {
            this.f6114a = i5 + 1;
        }
    }
}
