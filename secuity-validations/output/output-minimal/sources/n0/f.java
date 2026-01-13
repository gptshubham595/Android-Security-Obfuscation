package n0;

import d1.k1;
import i.n0;
import i.z0;
import i3.x;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final j f3557a;

    /* renamed from: b, reason: collision with root package name */
    private final k1 f3558b;

    /* renamed from: c, reason: collision with root package name */
    private final n0 f3559c = z0.b();

    /* renamed from: d, reason: collision with root package name */
    private final n0 f3560d = z0.b();

    /* renamed from: e, reason: collision with root package name */
    private boolean f3561e;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* synthetic */ class a extends v3.l implements u3.a {
        a(Object obj) {
            super(0, obj, f.class, "invalidateNodes", "invalidateNodes()V", 0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            o();
            return x.f2830a;
        }

        public final void o() {
            ((f) this.f5604n).c();
        }
    }

    public f(j jVar, k1 k1Var) {
        this.f3557a = jVar;
        this.f3558b = k1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.f.c():void");
    }

    private final void d() {
        if (this.f3557a.l() == null || this.f3557a.u() == o.f3567p) {
            this.f3557a.a();
        }
    }

    public final boolean b() {
        return this.f3561e;
    }

    public final void e() {
        if (this.f3561e) {
            return;
        }
        this.f3558b.l(new a(this));
        this.f3561e = true;
    }

    public final void f(androidx.compose.ui.focus.j jVar) {
        if (this.f3559c.h(jVar)) {
            e();
        }
    }

    public final void g(d dVar) {
        if (this.f3560d.h(dVar)) {
            e();
        }
    }
}
