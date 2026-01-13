package i;

import java.util.Arrays;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f0 extends r {
    public f0(int i5) {
        super(i5, null);
    }

    public final boolean d(long j5) {
        g(this.f2642b + 1);
        long[] jArr = this.f2641a;
        int i5 = this.f2642b;
        jArr[i5] = j5;
        this.f2642b = i5 + 1;
        return true;
    }

    public final boolean e(int i5, long[] jArr) {
        v3.n.e(jArr, "elements");
        if (i5 < 0 || i5 > this.f2642b) {
            j.d.c("");
        }
        if (jArr.length == 0) {
            return false;
        }
        g(this.f2642b + jArr.length);
        long[] jArr2 = this.f2641a;
        int i6 = this.f2642b;
        if (i5 != i6) {
            j3.k.f(jArr2, jArr2, jArr.length + i5, i5, i6);
        }
        j3.k.j(jArr, jArr2, i5, 0, 0, 12, null);
        this.f2642b += jArr.length;
        return true;
    }

    public final void f() {
        this.f2642b = 0;
    }

    public final void g(int i5) {
        long[] jArr = this.f2641a;
        if (jArr.length < i5) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i5, (jArr.length * 3) / 2));
            v3.n.d(jArrCopyOf, "copyOf(...)");
            this.f2641a = jArrCopyOf;
        }
    }

    public final long h(int i5) {
        if (i5 < 0 || i5 >= this.f2642b) {
            j.d.c("Index must be between 0 and size");
        }
        long[] jArr = this.f2641a;
        long j5 = jArr[i5];
        int i6 = this.f2642b;
        if (i5 != i6 - 1) {
            j3.k.f(jArr, jArr, i5, i5 + 1, i6);
        }
        this.f2642b--;
        return j5;
    }

    public final void i(int i5, int i6) {
        int i7;
        if (i5 < 0 || i5 > (i7 = this.f2642b) || i6 < 0 || i6 > i7) {
            j.d.c("Index must be between 0 and size");
        }
        if (i6 < i5) {
            j.d.a("The end index must be < start index");
        }
        if (i6 != i5) {
            int i8 = this.f2642b;
            if (i6 < i8) {
                long[] jArr = this.f2641a;
                j3.k.f(jArr, jArr, i5, i6, i8);
            }
            this.f2642b -= i6 - i5;
        }
    }

    public /* synthetic */ f0(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 16 : i5);
    }
}
