package b;

import android.window.OnBackInvokedDispatcher;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f1266a;

    /* renamed from: b, reason: collision with root package name */
    private final j2.a f1267b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1268c;

    /* renamed from: d, reason: collision with root package name */
    private final y2.c f1269d;

    /* renamed from: e, reason: collision with root package name */
    private final a f1270e;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class a extends y2.g {
        public a() {
        }

        @Override // y2.g
        protected void j(boolean z4) {
            g0.this.f1268c = z4;
            j2.a aVar = g0.this.f1267b;
            if (aVar != null) {
                aVar.accept(Boolean.valueOf(z4));
            }
        }
    }

    public g0(Runnable runnable, j2.a aVar) {
        this.f1266a = runnable;
        this.f1267b = aVar;
        y2.c cVar = new y2.c(new y2.p() { // from class: b.f0
            @Override // y2.p
            public final void a() {
                g0.d(this.f1264a);
            }
        });
        this.f1269d = cVar;
        a aVar2 = new a();
        this.f1270e = aVar2;
        cVar.a(aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(g0 g0Var) {
        Runnable runnable = g0Var.f1266a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final y2.c e() {
        return this.f1269d;
    }

    public final void f(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        v3.n.e(onBackInvokedDispatcher, "invoker");
        this.f1269d.b(new y2.q(onBackInvokedDispatcher), 1);
        this.f1269d.b(new y2.w(onBackInvokedDispatcher), 0);
    }

    public g0(Runnable runnable) {
        this(runnable, null);
    }
}
