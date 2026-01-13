package j1;

import i3.x;
import u3.p;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class g {

    /* renamed from: a, reason: collision with root package name */
    private final int f2927a;

    /* renamed from: b, reason: collision with root package name */
    private final p f2928b;

    /* renamed from: c, reason: collision with root package name */
    private float f2929c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.d {

        /* renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f2930p;

        /* renamed from: r, reason: collision with root package name */
        int f2932r;

        a(m3.d dVar) {
            super(dVar);
        }

        @Override // o3.a
        public final Object r(Object obj) {
            this.f2930p = obj;
            this.f2932r |= Integer.MIN_VALUE;
            return g.this.e(0.0f, this);
        }
    }

    public g(int i5, p pVar) {
        this.f2927a = i5;
        this.f2928b = pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(float r5, m3.d r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof j1.g.a
            if (r0 == 0) goto L13
            r0 = r6
            j1.g$a r0 = (j1.g.a) r0
            int r1 = r0.f2932r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2932r = r1
            goto L18
        L13:
            j1.g$a r0 = new j1.g$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f2930p
            java.lang.Object r1 = n3.b.e()
            int r2 = r0.f2932r
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            i3.q.b(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            i3.q.b(r6)
            u3.p r6 = r4.f2928b
            java.lang.Float r5 = o3.b.b(r5)
            r0.f2932r = r3
            java.lang.Object r6 = r6.f(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.lang.Number r6 = (java.lang.Number) r6
            float r5 = r6.floatValue()
            float r6 = r4.f2929c
            float r6 = r6 + r5
            r4.f2929c = r6
            i3.x r5 = i3.x.f2830a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.g.e(float, m3.d):java.lang.Object");
    }

    public final float b() {
        return this.f2929c;
    }

    public final int c(int i5) {
        return y3.g.l(i5 - x3.a.b(this.f2929c), 0, this.f2927a);
    }

    public final void d() {
        this.f2929c = 0.0f;
    }

    public final Object f(int i5, int i6, m3.d dVar) {
        if (i5 > i6) {
            throw new IllegalArgumentException(("Expected min=" + i5 + " ≤ max=" + i6).toString());
        }
        int i7 = i6 - i5;
        int i8 = this.f2927a;
        if (i7 > i8) {
            throw new IllegalArgumentException(("Expected range (" + i7 + ") to be ≤ viewportSize=" + this.f2927a).toString());
        }
        float f5 = i5;
        float f6 = this.f2929c;
        if (f5 >= f6 && i6 <= i8 + f6) {
            return x.f2830a;
        }
        if (f5 >= f6) {
            i5 = i6 - i8;
        }
        Object objG = g(i5, dVar);
        return objG == n3.b.e() ? objG : x.f2830a;
    }

    public final Object g(float f5, m3.d dVar) {
        Object objE = e(f5 - this.f2929c, dVar);
        return objE == n3.b.e() ? objE : x.f2830a;
    }
}
