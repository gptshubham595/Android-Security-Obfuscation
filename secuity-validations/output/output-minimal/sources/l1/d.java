package l1;

import i.d0;
import i.n;
import y1.m;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final d0 f3388a = n.c();

    /* renamed from: b, reason: collision with root package name */
    private long f3389b = -1;

    /* renamed from: c, reason: collision with root package name */
    private long f3390c;

    /* renamed from: d, reason: collision with root package name */
    private long f3391d;

    /* renamed from: e, reason: collision with root package name */
    private long f3392e;

    /* renamed from: f, reason: collision with root package name */
    private float[] f3393f;

    public d() {
        m.a aVar = m.f6131b;
        this.f3390c = aVar.b();
        this.f3391d = aVar.b();
    }

    public final void b(long j5) {
        d0 d0Var = this.f3388a;
        Object[] objArr = d0Var.f2596c;
        long[] jArr = d0Var.f2594a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j6 = jArr[i5];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j6) < 128) {
                        e.b.a(objArr[(i5 << 3) + i7]);
                    }
                    j6 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    public final void c(int i5, long j5, long j6, long j7) {
        e.b.a(this.f3388a.b(i5));
    }

    public final long d() {
        return this.f3389b;
    }

    public final d0 e() {
        return this.f3388a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(long r13) {
        /*
            r12 = this;
            long r0 = r12.f3389b
            int r13 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r13 <= 0) goto L7
            return
        L7:
            i.d0 r13 = r12.f3388a
            java.lang.Object[] r14 = r13.f2596c
            long[] r13 = r13.f2594a
            int r0 = r13.length
            int r0 = r0 + (-2)
            if (r0 < 0) goto L4c
            r1 = 0
            r2 = r1
        L14:
            r3 = r13[r2]
            long r5 = ~r3
            r7 = 7
            long r5 = r5 << r7
            long r5 = r5 & r3
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r7
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L47
            int r5 = r2 - r0
            int r5 = ~r5
            int r5 = r5 >>> 31
            r6 = 8
            int r5 = 8 - r5
            r7 = r1
        L2e:
            if (r7 >= r5) goto L45
            r8 = 255(0xff, double:1.26E-321)
            long r8 = r8 & r3
            r10 = 128(0x80, double:6.3E-322)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 >= 0) goto L41
            int r8 = r2 << 3
            int r8 = r8 + r7
            r8 = r14[r8]
            e.b.a(r8)
        L41:
            long r3 = r3 >> r6
            int r7 = r7 + 1
            goto L2e
        L45:
            if (r5 != r6) goto L4c
        L47:
            if (r2 == r0) goto L4c
            int r2 = r2 + 1
            goto L14
        L4c:
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r13 > r13 ? 1 : (r13 == r13 ? 0 : -1))
            if (r0 != 0) goto L57
            r13 = -1
        L57:
            r12.f3389b = r13
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.d.f(long):void");
    }

    public final boolean g(long j5, long j6, float[] fArr, int i5, int i6) {
        boolean z4;
        if (m.f(j6, this.f3390c)) {
            z4 = false;
        } else {
            this.f3390c = j6;
            z4 = true;
        }
        if (!m.f(j5, this.f3391d)) {
            this.f3391d = j5;
            z4 = true;
        }
        if (fArr != null) {
            this.f3393f = fArr;
            z4 = true;
        }
        long j7 = (i5 << 32) | (i6 & 4294967295L);
        if (j7 == this.f3392e) {
            return z4;
        }
        this.f3392e = j7;
        return true;
    }

    public final void a(long j5) {
    }
}
