package androidx.compose.ui.layout;

import androidx.compose.ui.layout.y;
import i.d0;
import k2.c0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    private static final i.m f313a;

    /* renamed from: b, reason: collision with root package name */
    private static final y[] f314b;

    /* renamed from: c, reason: collision with root package name */
    private static final d0 f315c;

    static {
        d0 d0Var = new d0(8);
        int iG = c0.p.g();
        y.a aVar = y.f444a;
        d0Var.q(iG, aVar.f());
        d0Var.q(c0.p.f(), aVar.e());
        d0Var.q(c0.p.a(), aVar.a());
        d0Var.q(c0.p.c(), aVar.c());
        d0Var.q(c0.p.i(), aVar.g());
        d0Var.q(c0.p.e(), aVar.d());
        d0Var.q(c0.p.j(), aVar.h());
        f313a = d0Var;
        f314b = new y[]{aVar.f(), aVar.e(), aVar.a(), aVar.h(), aVar.g(), aVar.d(), aVar.c(), aVar.i(), aVar.b()};
        d0 d0Var2 = new d0(7);
        d0Var2.q(c0.p.g(), aVar.f());
        d0Var2.q(c0.p.f(), aVar.e());
        d0Var2.q(c0.p.a(), aVar.a());
        d0Var2.q(c0.p.i(), aVar.g());
        d0Var2.q(c0.p.j(), aVar.h());
        d0Var2.q(c0.p.e(), aVar.d());
        d0Var2.q(c0.p.c(), aVar.c());
        f315c = d0Var2;
    }

    public static final i0.k e(i0.k kVar, f fVar) {
        return kVar.e(new RulerProviderModifierElement(fVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(b1.r rVar, n nVar, long j5, int i5, int i6) {
        if (b1.t.b(j5, b1.u.a())) {
            return;
        }
        rVar.y0(nVar.a(), (int) ((j5 >>> 48) & 65535));
        rVar.y0(nVar.d(), (int) ((j5 >>> 32) & 65535));
        rVar.y0(nVar.c(), i5 - ((int) ((j5 >>> 16) & 65535)));
        rVar.y0(nVar.b(), i6 - ((int) (j5 & 65535)));
    }
}
