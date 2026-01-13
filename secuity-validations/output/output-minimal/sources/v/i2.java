package v;

import m3.g;
import v.n1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i2 implements n1 {

    /* renamed from: m, reason: collision with root package name */
    private final n1 f5321m;

    /* renamed from: n, reason: collision with root package name */
    private final j1 f5322n = new j1();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.d {

        /* renamed from: p, reason: collision with root package name */
        Object f5323p;

        /* renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f5324q;

        /* renamed from: s, reason: collision with root package name */
        int f5326s;

        a(m3.d dVar) {
            super(dVar);
        }

        @Override // o3.a
        public final Object r(Object obj) {
            this.f5324q = obj;
            this.f5326s |= Integer.MIN_VALUE;
            return i2.this.y(null, this);
        }
    }

    public i2(n1 n1Var) {
        this.f5321m = n1Var;
    }

    @Override // m3.g.b, m3.g
    public g.b a(g.c cVar) {
        return n1.a.b(this, cVar);
    }

    public final void d() {
        this.f5322n.d();
    }

    public final void g() {
        this.f5322n.f();
    }

    @Override // m3.g
    public m3.g h(g.c cVar) {
        return n1.a.c(this, cVar);
    }

    @Override // m3.g
    public m3.g t(m3.g gVar) {
        return n1.a.d(this, gVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // v.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object y(u3.l r6, m3.d r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof v.i2.a
            if (r0 == 0) goto L13
            r0 = r7
            v.i2$a r0 = (v.i2.a) r0
            int r1 = r0.f5326s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5326s = r1
            goto L18
        L13:
            v.i2$a r0 = new v.i2$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f5324q
            java.lang.Object r1 = n3.b.e()
            int r2 = r0.f5326s
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            i3.q.b(r7)
            return r7
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.f5323p
            u3.l r6 = (u3.l) r6
            i3.q.b(r7)
            goto L4c
        L3c:
            i3.q.b(r7)
            v.j1 r7 = r5.f5322n
            r0.f5323p = r6
            r0.f5326s = r4
            java.lang.Object r7 = r7.c(r0)
            if (r7 != r1) goto L4c
            goto L59
        L4c:
            v.n1 r7 = r5.f5321m
            r2 = 0
            r0.f5323p = r2
            r0.f5326s = r3
            java.lang.Object r6 = r7.y(r6, r0)
            if (r6 != r1) goto L5a
        L59:
            return r1
        L5a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: v.i2.y(u3.l, m3.d):java.lang.Object");
    }

    @Override // m3.g
    public Object z(Object obj, u3.p pVar) {
        return n1.a.a(this, obj, pVar);
    }
}
