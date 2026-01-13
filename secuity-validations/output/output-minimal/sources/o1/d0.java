package o1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class d0 {

    /* renamed from: a, reason: collision with root package name */
    private final h1 f3851a;

    /* renamed from: b, reason: collision with root package name */
    private int f3852b = -1;

    /* renamed from: c, reason: collision with root package name */
    private float f3853c;

    public d0(h1 h1Var) {
        this.f3851a = h1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final float a(int r6, boolean r7, boolean r8, boolean r9) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            if (r7 == 0) goto L1f
            o1.h1 r2 = r5.f3851a
            android.text.Layout r2 = r2.h()
            int r2 = o1.f0.a(r2, r6, r7)
            o1.h1 r3 = r5.f3851a
            int r3 = r3.u(r2)
            o1.h1 r4 = r5.f3851a
            int r2 = r4.o(r2)
            if (r6 == r3) goto L21
            if (r6 != r2) goto L1f
            goto L21
        L1f:
            r2 = r1
            goto L22
        L21:
            r2 = r0
        L22:
            int r3 = r6 * 4
            if (r9 == 0) goto L2a
            if (r2 == 0) goto L2f
            r0 = r1
            goto L2f
        L2a:
            if (r2 == 0) goto L2e
            r0 = 2
            goto L2f
        L2e:
            r0 = 3
        L2f:
            int r3 = r3 + r0
            int r0 = r5.f3852b
            if (r0 != r3) goto L37
            float r6 = r5.f3853c
            return r6
        L37:
            if (r9 == 0) goto L40
            o1.h1 r9 = r5.f3851a
            float r6 = r9.y(r6, r7)
            goto L46
        L40:
            o1.h1 r9 = r5.f3851a
            float r6 = r9.A(r6, r7)
        L46:
            if (r8 == 0) goto L4c
            r5.f3852b = r3
            r5.f3853c = r6
        L4c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.d0.a(int, boolean, boolean, boolean):float");
    }

    public final float b(int i5) {
        return a(i5, false, false, true);
    }

    public final float c(int i5) {
        return a(i5, true, true, true);
    }

    public final float d(int i5) {
        return a(i5, false, false, false);
    }

    public final float e(int i5) {
        return a(i5, true, true, false);
    }
}
