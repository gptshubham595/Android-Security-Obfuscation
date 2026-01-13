package f0;

import java.util.Arrays;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    private final i.f0 f2085a;

    public o(long[] jArr) {
        i.f0 f0Var;
        if (jArr != null) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            f0Var = new i.f0(jArrCopyOf.length);
            f0Var.e(f0Var.f2642b, jArrCopyOf);
        } else {
            f0Var = new i.f0(0, 1, null);
        }
        this.f2085a = f0Var;
    }

    public final void a(long j5) {
        this.f2085a.d(j5);
    }

    public final long[] b() {
        i.f0 f0Var = this.f2085a;
        int i5 = f0Var.f2642b;
        if (i5 == 0) {
            return null;
        }
        long[] jArr = new long[i5];
        long[] jArr2 = f0Var.f2641a;
        for (int i6 = 0; i6 < i5; i6++) {
            jArr[i6] = jArr2[i6];
        }
        return jArr;
    }
}
