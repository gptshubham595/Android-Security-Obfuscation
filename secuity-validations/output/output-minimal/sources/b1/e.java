package b1;

import i3.x;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f1329a = new e();

    /* renamed from: b, reason: collision with root package name */
    private static u3.p f1330b = d0.f.b(641200809, false, a.f1331n);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        public static final a f1331n = new a();

        a() {
            super(2);
        }

        public final void c(v.l lVar, int i5) {
            if (!lVar.i((i5 & 3) != 2, i5 & 1)) {
                lVar.f();
                return;
            }
            if (v.v.L()) {
                v.v.U(641200809, i5, -1, "androidx.compose.ui.layout.ComposableSingletons$SubcomposeLayoutKt.lambda$641200809.<anonymous> (SubcomposeLayout.kt:623)");
            }
            if (v.v.L()) {
                v.v.T();
            }
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return x.f2830a;
        }
    }

    public final u3.p a() {
        return f1330b;
    }
}
