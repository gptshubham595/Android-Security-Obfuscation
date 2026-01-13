package h4;

import c4.d2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final m3.g f2493a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f2494b;

    /* renamed from: c, reason: collision with root package name */
    private final d2[] f2495c;

    /* renamed from: d, reason: collision with root package name */
    private int f2496d;

    public o0(m3.g gVar, int i5) {
        this.f2493a = gVar;
        this.f2494b = new Object[i5];
        this.f2495c = new d2[i5];
    }

    public final void a(d2 d2Var, Object obj) {
        Object[] objArr = this.f2494b;
        int i5 = this.f2496d;
        objArr[i5] = obj;
        d2[] d2VarArr = this.f2495c;
        this.f2496d = i5 + 1;
        v3.n.c(d2Var, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        d2VarArr[i5] = d2Var;
    }

    public final void b(m3.g gVar) {
        int length = this.f2495c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i5 = length - 1;
            d2 d2Var = this.f2495c[length];
            v3.n.b(d2Var);
            d2Var.x(gVar, this.f2494b[length]);
            if (i5 < 0) {
                return;
            } else {
                length = i5;
            }
        }
    }
}
